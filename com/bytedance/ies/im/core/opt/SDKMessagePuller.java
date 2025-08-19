package com.bytedance.ies.im.core.opt;

import X.C20429814q5;
import X.C20437814rN;
import X.C20437914rO;
import X.HandlerC20434814qt;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.api.exp.PullConfigAb;
import com.bytedance.ies.im.core.api.exp.PullMsgConfigAb;
import com.bytedance.ies.im.core.api.exp.PullMsgMaxTimeAb;
import com.bytedance.ies.im.core.opt.SDKMessagePuller;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.ies.im.core.ws.WsBridge;
import com.bytedance.im.core.abtest.PullConfig;
import com.bytedance.im.core.abtest.PullMsgConfig;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.iescore.client.ClientBridgeImpl;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.NetworkDependImpl;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SDKMessagePuller {
    public static HandlerC20434814qt LIZIZ;
    public static long LIZJ;
    public static long LJI;
    public static long LJII;
    public static long LJIIIIZZ;
    public static long LJIIIZ;
    public static final SDKMessagePuller LIZ = new SDKMessagePuller();
    public static final PullConfig LIZLLL = (PullConfig) PullConfigAb.LIZIZ.getValue();
    public static final PullMsgConfig LJ = (PullMsgConfig) PullMsgConfigAb.LIZIZ.getValue();
    public static final long LJFF = ((Number) PullMsgMaxTimeAb.LIZ.getValue()).longValue();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class Reason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Reason[] $VALUES;
        public static final Reason HEART_BEAT;
        public static final Reason IM_BIZ;
        public static final Reason NET;
        public static final Reason WS;

        public static EnumEntries<Reason> getEntries() {
            return $ENTRIES;
        }

        public static Reason[] values() {
            return (Reason[]) $VALUES.clone();
        }

        static {
            Reason reason = new Reason("HEART_BEAT", 0);
            HEART_BEAT = reason;
            Reason reason2 = new Reason("IM_BIZ", 1);
            IM_BIZ = reason2;
            Reason reason3 = new Reason("NET", 2);
            NET = reason3;
            Reason reason4 = new Reason("WS", 3);
            WS = reason4;
            Reason[] reasonArr = {reason, reason2, reason3, reason4};
            $VALUES = reasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(reasonArr);
        }

        public static Reason valueOf(String str) {
            return (Reason) Enum.valueOf(Reason.class, str);
        }

        public Reason(String str, int i) {
        }
    }

    public final Handler LIZJ() {
        if (LIZIZ == null) {
            synchronized (this) {
                if (LIZIZ == null) {
                    final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                    TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.14qt
                        @Override // android.os.Handler
                        public final void handleMessage(Message message) {
                            try {
                                StackCarrier.replay(message);
                                LJI(message);
                            } finally {
                                StackCarrier.restore();
                            }
                        }

                        public final void LJI(Message msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            super.handleMessage(msg);
                            int i = msg.what;
                            if (i == 10) {
                                SDKMessagePuller.LIZ.LJ(SDKMessagePuller.Reason.HEART_BEAT, "heart_beat");
                                return;
                            }
                            if (i != 11) {
                                return;
                            }
                            int i2 = msg.getData().getInt("sdk_reason");
                            String string = msg.getData().getString("from");
                            if (string == null) {
                                string = "";
                            }
                            SDKMessagePuller sDKMessagePuller = SDKMessagePuller.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("MSG_NET_PULL_DELAY");
                            sb.append(string);
                            String strRelease = StringBuilderCache.release(sb);
                            sDKMessagePuller.getClass();
                            SDKMessagePuller.LJFF(i2, strRelease);
                            sDKMessagePuller.LIZIZ(true);
                        }
                    };
                    QmiHandler.setName2(transmitHandler, "SDKMessagePuller_getUiHandler");
                    LIZIZ = (HandlerC20434814qt) transmitHandler;
                }
            }
        }
        HandlerC20434814qt handlerC20434814qt = LIZIZ;
        Intrinsics.checkNotNull(handlerC20434814qt);
        return handlerC20434814qt;
    }

    public final void LIZIZ(boolean z) {
        HandlerC20434814qt handlerC20434814qt = LIZIZ;
        if (handlerC20434814qt != null) {
            if (!z) {
                Intrinsics.checkNotNull(handlerC20434814qt);
                if (QmiHandler.hasMessages2(handlerC20434814qt, 10)) {
                    return;
                }
            }
            HandlerC20434814qt handlerC20434814qt2 = LIZIZ;
            Intrinsics.checkNotNull(handlerC20434814qt2);
            QmiHandler.removeMessages2(handlerC20434814qt2, 10);
        }
        if (!WsBridge.a.LIZLLL()) {
            C20437814rN.LJ();
            if (NetworkDependImpl.LIZ.LIZJ()) {
                C20437814rN.LJI();
                if (!PlatformAbility.LIZIZ.getApplication().isAppBackground()) {
                    C20437814rN.LJ();
                    C20437814rN.LIZLLL();
                    C20429814q5.LIZ(C20437914rO.LIZ, ImsdkModuleTag.PullUserMsg, "delayNetPullMsg interval=15000");
                    Message messageObtainMessage = LIZJ().obtainMessage(10);
                    Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                    LIZJ().sendMessageDelayed(messageObtainMessage, 15000L);
                    return;
                }
            }
        }
        C20437814rN.LIZLLL();
        C20429814q5.LIZ(C20437914rO.LIZ, ImsdkModuleTag.PullUserMsg, "ws connected or net unavailable or in background");
    }

    public final void LIZLLL(int i, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.PullUserMsg;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("manualPullMessage: reason = ");
        sb.append(i);
        sb.append(" from = ");
        sb.append(from);
        C20429814q5.LIZ(c20437914rO, imsdkModuleTag, StringBuilderCache.release(sb));
        if (LIZ(15000, i, from)) {
            LJFF(i, from);
            LIZIZ(true);
        } else {
            LIZIZ(false);
        }
    }

    public final void LJ(Reason reason, String from) {
        int i;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(from, "from");
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.PullUserMsg;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pullMessage: reason = ");
        sb.append(reason);
        sb.append(" from = ");
        sb.append(from);
        C20429814q5.LIZ(c20437914rO, imsdkModuleTag, StringBuilderCache.release(sb));
        if (reason == Reason.HEART_BEAT) {
            i = 8;
        } else {
            i = 3;
        }
        if (LIZ(5000, i, from)) {
            LJFF(i, from);
            LIZIZ(true);
        } else {
            LIZIZ(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(final int r15, final java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.im.core.opt.SDKMessagePuller.LJFF(int, java.lang.String):void");
    }

    public final boolean LIZ(int i, int i2, String str) {
        C20437814rN.LIZIZ();
        if (!SDKManager.o.getIIMSdkEnvService().isInited(ClientBridgeImpl.LIZ.LJIJ().LIZ)) {
            C20437814rN.LIZLLL();
            C20437914rO c20437914rO = C20437914rO.LIZ;
            ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.PullUserMsg;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkCanPullMessage imsdk not init sdkReason = ");
            sb.append(i2);
            sb.append(" from = ");
            sb.append(str);
            C20429814q5.LIZ(c20437914rO, imsdkModuleTag, StringBuilderCache.release(sb));
            return false;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - LIZJ;
        long j = LJFF;
        if ((j <= 0 || jUptimeMillis < j) && !Intrinsics.areEqual("onAppForeground_at_once", str)) {
            long j2 = i;
            if (jUptimeMillis >= j2) {
                return true;
            }
            C20437814rN.LIZLLL();
            C20437914rO c20437914rO2 = C20437914rO.LIZ;
            ImsdkModuleTag imsdkModuleTag2 = ImsdkModuleTag.PullUserMsg;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkCanPullMessage imsdk interval too short interval = ");
            sb2.append(i);
            sb2.append(" sdkReason = ");
            sb2.append(i2);
            sb2.append(" from = ");
            sb2.append(str);
            C20429814q5.LIZ(c20437914rO2, imsdkModuleTag2, StringBuilderCache.release(sb2));
            if (LJ.LIZ() && !QmiHandler.hasMessages2(LIZJ(), 11)) {
                C20437814rN.LIZLLL();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("try delay sdkReason = ");
                sb3.append(i2);
                sb3.append(" from = ");
                sb3.append(str);
                C20429814q5.LIZ(c20437914rO2, imsdkModuleTag2, StringBuilderCache.release(sb3));
                Message messageObtainMessage = LIZJ().obtainMessage(11);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                Bundle bundle = new Bundle();
                bundle.putInt("sdk_reason", i2);
                bundle.putString("from", str);
                messageObtainMessage.setData(bundle);
                LIZJ().sendMessageDelayed(messageObtainMessage, j2 - jUptimeMillis);
            }
            return false;
        }
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO3 = C20437914rO.LIZ;
        ImsdkModuleTag imsdkModuleTag3 = ImsdkModuleTag.PullUserMsg;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("checkCanPullMessage pullMsgMaxTime = ");
        sb4.append(j);
        sb4.append(" pullTimeElapse = ");
        sb4.append(jUptimeMillis);
        sb4.append(" sdkReason = ");
        sb4.append(i2);
        sb4.append(" from = ");
        sb4.append(str);
        C20429814q5.LIZ(c20437914rO3, imsdkModuleTag3, StringBuilderCache.release(sb4));
        return true;
    }
}
