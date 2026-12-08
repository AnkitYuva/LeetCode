int* nextGreaterElements(int* nums, int numsSize, int* returnSize) {
    int top = -1;
    int stack[2*numsSize];
    int* ans = (int*)malloc(numsSize * sizeof(int));
    for(int i = 2 * numsSize - 1; i >= 0; i--){
        int num = nums[i % numsSize];
        while(top != -1 && stack[top] <= num){
            top--;
        }
        if(i < numsSize){
            ans[i] = top == -1 ? -1 : stack[top];
        }
        stack[++top] = num;
    }
    *returnSize = numsSize;
    return ans;
}