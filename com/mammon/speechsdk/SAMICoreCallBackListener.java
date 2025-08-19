package com.mammon.speechsdk;

import com.mammon.speechsdk.enums.SAMICoreCallBackEventType;
import com.mammon.speechsdk.structures.SAMICoreBlock;

/* loaded from: classes20.dex */
public interface SAMICoreCallBackListener {
    void onMessageReceived(SAMICoreCallBackEventType sAMICoreCallBackEventType, SAMICoreBlock sAMICoreBlock);
}
