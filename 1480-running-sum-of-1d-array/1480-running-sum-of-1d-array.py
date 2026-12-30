class Solution(object):
    def runningSum(self, nums):
        """
        :type nums: List[int]
        :rtype: List[int]
        """
        prefix=[]
        sum=0
        for i in nums:
            sum+=i
            prefix.append(sum)
        return prefix

        