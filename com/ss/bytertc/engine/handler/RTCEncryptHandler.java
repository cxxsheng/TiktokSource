package com.ss.bytertc.engine.handler;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.engine.utils.LogUtil;

/* loaded from: classes37.dex */
public class RTCEncryptHandler {
    public IRTCEncryptionHandler mCustomizeEncryptHandler;

    public RTCEncryptHandler(IRTCEncryptionHandler iRTCEncryptionHandler) {
        this.mCustomizeEncryptHandler = iRTCEncryptionHandler;
    }

    public byte[] onDecryptData(byte[] bArr) {
        LogUtil.d("RtcEngineEncryptHandler", "onDecryptData...");
        byte[] bArrOnDecryptData = null;
        try {
            IRTCEncryptionHandler iRTCEncryptionHandler = this.mCustomizeEncryptHandler;
            if (iRTCEncryptionHandler != null) {
                bArrOnDecryptData = iRTCEncryptionHandler.onDecryptData(bArr);
                return bArrOnDecryptData;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCEncryptHandler", "onDecryptData", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcEngineEncryptHandler", O.C("onDecryptData callback catch exception.\n", e.getMessage()));
        }
        return bArrOnDecryptData;
    }

    public byte[] onEncryptData(byte[] bArr) {
        LogUtil.d("RtcEngineEncryptHandler", "onEncryptData...");
        byte[] bArrOnEncryptData = null;
        try {
            IRTCEncryptionHandler iRTCEncryptionHandler = this.mCustomizeEncryptHandler;
            if (iRTCEncryptionHandler != null) {
                bArrOnEncryptData = iRTCEncryptionHandler.onEncryptData(bArr);
                return bArrOnEncryptData;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCEncryptHandler", "onEncryptData", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcEngineEncryptHandler", O.C("onEncryptData callback catch exception.\n", e.getMessage()));
        }
        return bArrOnEncryptData;
    }
}
