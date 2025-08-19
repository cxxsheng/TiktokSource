package com.bytedance.oscar.channel;

import X.C0WE2;
import X.C21713519re;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes14.dex */
public final class CaseAiChannel {
    public static final CaseAiChannel INSTANCE = new CaseAiChannel();

    public interface IAcceptCallback {
        void onAccept(int i);
    }

    public interface IDisconnectCallback {
        void onDisconnect();
    }

    public interface IReceiveMessage {
        String onReceive(String str);
    }

    public interface ISendMessageCallback {
        void onSuccess(String str, int i);
    }

    public final native void nativeCaseAiAsyncSendByUsbChannel(String str, String str2, ISendMessageCallback iSendMessageCallback);

    public final native void nativeCaseAiRegisterAcceptCallback(IAcceptCallback iAcceptCallback);

    public final native void nativeCaseAiRegisterDisconnectCallback(IDisconnectCallback iDisconnectCallback);

    public final native void nativeCaseAiRegisterReceiveCallback(IReceiveMessage iReceiveMessage);

    public final native int nativeCaseAiUsbChannelInit(int i);

    public final native int nativeCaseAiUsbChannelInitDefault();

    public final void loadSo() {
        try {
            C21713519re c21713519re = new C21713519re();
            c21713519re.LIZLLL = true;
            c21713519re.LIZIZ(C0WE2.LIZIZ, "channel");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.os.cha1.CaseAiChannel", "loso", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.LJIIIZ.getClass();
            LLog.LJFF("CaseAiChannel", th, "", new Object[0]);
        }
    }
}
