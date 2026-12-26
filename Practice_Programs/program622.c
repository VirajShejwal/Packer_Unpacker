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

        iRet = read(fd,Arr,10);

        printf("Number of bytes successfully read %d\n",iRet);
       // printf("Data from file is %s\n",Arr);

       //0 - stdin(keyboard)
       //1 - stdout(console/screen/monitor)
       //2 - stderr(console/screen/monitor)
       
       write(1,Arr,iRet);

       close(fd);
    
    }
    
    return EXIT_SUCCESS;
}