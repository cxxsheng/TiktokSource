package com.ss.android.agilelogger;

import com.ss.android.agilelogger.utils.FormatUtils;

/* loaded from: classes41.dex */
public class LogItem {
    public String className;
    public String lineNum;
    public FormatUtils.TYPE mFormatType;
    public int mLevel;
    public boolean mMainThread;
    public String mMsg;
    public Object mObj;
    public Object mObj2;
    public String mStackTraceInfo;
    public String mTag;
    public long mThreadId;
    public String mThreadInfo;
    public String methodName;
    public int oprationType = -1;

    public void recycle() {
    }

    public static LogItem obtain() {
        return new LogItem();
    }

    public static LogItem obtain(int i, String str, String str2, long j, boolean z) {
        LogItem logItemObtain = obtain();
        logItemObtain.mLevel = i;
        logItemObtain.mTag = str;
        logItemObtain.mMsg = str2;
        logItemObtain.mThreadId = j;
        logItemObtain.mMainThread = z;
        return logItemObtain;
    }

    public static LogItem obtain(int i, String str, String str2, String str3, String str4) {
        LogItem logItemObtain = obtain();
        logItemObtain.mLevel = i;
        logItemObtain.mTag = str;
        logItemObtain.mMsg = str2;
        logItemObtain.mThreadInfo = str3;
        logItemObtain.mStackTraceInfo = str4;
        return logItemObtain;
    }
}
