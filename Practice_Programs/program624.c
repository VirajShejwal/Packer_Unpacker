#include<stdio.h>
#include<stdlib.h>
#include<fcntl.h>
#include<unistd.h>
#include<string.h>

int main()
{
    int fd = 0;
    int iRet = 0;
    char Arr[] = "Jay Mata Di...";
        
    fd = open("LB.txt",O_RDONLY);

    if(fd == -1)
    {
        printf("Unable to Open file\n");
        return EXIT_FAILURE;
    }
    else
    {
        printf("File gets successfully opened with fd : %d\n",fd);

        lseek(fd,10,SEEK_SET);
        //SEEK_SET
        //SEEK_END
        //SEEK_CUR

        iRet = read(fd,Arr,10);

        printf("Number of bytes successfully read %d\n",iRet);
    
        write(1,Arr,iRet);

        close(fd);
    
    }
    
    return EXIT_SUCCESS;
}