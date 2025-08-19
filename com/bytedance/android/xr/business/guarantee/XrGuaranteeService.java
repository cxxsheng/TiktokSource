package com.bytedance.android.xr.business.guarantee;

import X.C1817850xIS;
import X.C1822560xQ3;
import X.C1822620xQ9;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.impl.env.XrAppEnvImpl;
import com.bytedance.android.xr.impl.settings.XrConfigFetchImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi;
import com.bytedance.android.xrsdk.api.callback.INetworkStateChangeCallback;
import com.bytedance.android.xrsdk.api.host.context.IXQContextApi;
import com.bytedance.android.xrsdk.api.model.InitScene;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrGuaranteeService {
    public static final Lazy<XrGuaranteeService> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(83));
    public static boolean LIZJ;
    public static volatile boolean LIZLLL;
    public final C1817850xIS LIZ = new INetworkStateChangeCallback() { // from class: X.0xIS
        /* JADX WARN: Removed duplicated region for block: B:33:0x00be  */
        @Override // com.bytedance.android.xrsdk.api.callback.INetworkStateChangeCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ(com.bytedance.android.xrsdk.api.callback.INetworkStateChangeCallback.NetworkType r10) {
            /*
                r9 = this;
                java.lang.String r0 = "type"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                com.bytedance.android.xr.log.XrRtcLogger r3 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
                X.0xHu r0 = X.C1817510xHu.LIZ
                java.lang.String r2 = X.C1817510xHu.LIZIZ()
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "Network Change: currentNetworkType? {"
                r1.append(r0)
                r1.append(r10)
                java.lang.String r0 = "}, isNetworkAvalible="
                r1.append(r0)
                boolean r0 = com.bytedance.android.xr.business.guarantee.XrGuaranteeService.LIZJ
                r1.append(r0)
                java.lang.String r0 = ",isLogin="
                r1.append(r0)
                com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService r0 = com.bytedance.android.xr.utils.XrHostInquireUtils.LIZ()
                boolean r0 = r0.isLogin()
                r1.append(r0)
                java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                java.lang.String r0 = "XRGuaranteeService"
                r3.LIZIZ(r2, r0, r1)
                int[] r1 = X.C1818230xJ4.LIZ
                int r0 = r10.ordinal()
                r3 = r1[r0]
                r5 = 3
                r2 = 1
                r1 = 0
                if (r3 == r2) goto L57
                r0 = 2
                if (r3 == r0) goto L57
                if (r3 != r5) goto L51
                com.bytedance.android.xr.business.guarantee.XrGuaranteeService.LIZJ = r1
                return
            L51:
                kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
                r0.<init>()
                throw r0
            L57:
                boolean r0 = com.bytedance.android.xr.business.guarantee.XrGuaranteeService.LIZJ
                if (r0 != 0) goto Lbb
                com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService r0 = com.bytedance.android.xr.utils.XrHostInquireUtils.LIZ()
                boolean r0 = r0.isLogin()
                if (r0 == 0) goto Lbb
                com.bytedance.android.xr.group.room.XrRoomInfo r4 = X.C1817510xHu.LIZJ()
                if (r4 == 0) goto Lbb
                boolean r0 = r4.LJJI()
                if (r0 != r2) goto Lbb
                com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r4.LIZJ
                if (r0 == 0) goto Lbe
                java.lang.Integer r3 = r0.getCallType()
                com.bytedance.android.xr.xrsdk_api.model.CallType r0 = com.bytedance.android.xr.xrsdk_api.model.CallType.Call_TYPE_MULT
                int r1 = r0.getValue()
                if (r3 == 0) goto Lbe
                int r0 = r3.intValue()
                if (r0 != r1) goto Lbe
                X.0xH1 r1 = r4.LJIJ()
                r0 = 0
                X.C1816960xH1.LIZLLL(r1, r0, r5)
            L8f:
                com.bytedance.android.xrsdk.api.callback.INetworkStateChangeCallback$NetworkType r0 = com.bytedance.android.xrsdk.api.callback.INetworkStateChangeCallback.NetworkType.MOBILE
                if (r10 != r0) goto Lbb
                java.lang.String r1 = "AVFeedbackPageAction"
                java.lang.String r0 = "XrGuaranteeService 非wifi环境 Toast已屏蔽"
                X.C1814570xDA.LIZ(r1, r0)
                com.bytedance.android.xr.impl.settings.IMAVShowFeedbackPageSetting r0 = com.bytedance.android.xr.impl.settings.IMAVShowFeedbackPageSetting.LIZ
                r0.getClass()
                kotlin.Lazy r0 = com.bytedance.android.xr.impl.settings.IMAVShowFeedbackPageSetting.LIZJ
                java.lang.Object r0 = r0.getValue()
                X.0xMu r0 = (X.C1820610xMu) r0
                boolean r0 = r0.LIZ()
                if (r0 != 0) goto Lbb
                com.bytedance.android.xr.utils.toast.XrToast r3 = com.bytedance.android.xr.utils.toast.XrToast.a
                r4 = 0
                r5 = 2131868490(0x7f11bb4a, float:1.9371052E38)
                com.bytedance.android.xr.utils.toast.ToastType r6 = com.bytedance.android.xr.utils.toast.ToastType.TYPE_NORMAL
                r8 = 9
                r7 = r4
                com.bytedance.android.xr.utils.toast.XrToast.LIZLLL(r3, r4, r5, r6, r7, r8)
            Lbb:
                com.bytedance.android.xr.business.guarantee.XrGuaranteeService.LIZJ = r2
                return
            Lbe:
                X.0xK5 r0 = X.C1818860xK5.LIZJ
                com.bytedance.android.xr.impl.VoipServiceImp r0 = r0.LIZIZ
                com.bytedance.android.xr.group.room.RoomUpdateReason r1 = com.bytedance.android.xr.group.room.RoomUpdateReason.PULL_RECONNECT
                r0.getClass()
                java.lang.String r0 = "reason"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                com.bytedance.android.xr.group.room.ColdStartPullDelegate.LIZ(r1)
                goto L8f
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1817850xIS.LIZ(com.bytedance.android.xrsdk.api.callback.INetworkStateChangeCallback$NetworkType):void");
        }
    };

    static {
        boolean zIsNetworkAvailable;
        IXQContextApi iXQContextApiLJIIIIZZ = XQContextImpl.LJIIIIZZ();
        if (iXQContextApiLJIIIIZZ != null) {
            zIsNetworkAvailable = iXQContextApiLJIIIIZZ.isNetworkAvailable();
        } else {
            zIsNetworkAvailable = false;
        }
        LIZJ = zIsNetworkAvailable;
    }

    public final synchronized void LIZ(InitScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XRGuaranteeService init scene ");
        sb.append(scene);
        sb.append(", hasInit = ");
        sb.append(LIZLLL);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XRGuaranteeService", StringBuilderCache.release(sb), 1);
        if (!LIZLLL) {
            XQContextImpl.LJIIIIZZ().LIZ(this.LIZ);
            XrAppEnvImpl.LIZ().LJI(AFLambdaS334S0000000_36.get$arr$(85), AFLambdaS334S0000000_36.get$arr$(86), AFLambdaS334S0000000_36.get$arr$(87));
            if (scene != InitScene.PUSH) {
                IXrConfigFetchApi iXrConfigFetchApiLJJJJI = XrConfigFetchImpl.LJJJJI();
                if (iXrConfigFetchApiLJJJJI != null) {
                    iXrConfigFetchApiLJJJJI.LJIIIIZZ();
                }
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "XrGuaranteeService_init");
                transmitHandler.postDelayed(new Runnable() { // from class: com.bytedance.android.xr.business.guarantee.XrGuaranteeService$init$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1822620xQ9.LIZIZ(AFLambdaS334S0000000_36.get$arr$(84));
                    }
                }, 0L);
            }
            LIZLLL = true;
        }
    }
}
