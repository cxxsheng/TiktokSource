package com.bytedance.android.xr.business.manager.xr.device;

import X.AbstractC1814050xCK;
import X.C1442905e4;
import X.C1812230x9O;
import X.C1814930xDk;
import X.C1818030xIk;
import X.C1822560xQ3;
import X.C1823570xRg;
import X.InterfaceC1813980xCD;
import X.InterfaceC1823580xRh;
import Y.AObjectS173S0100000_36;
import android.app.Activity;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.livecore.api.v2.StreamOptType;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.env.XrAppEnvImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi;
import com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1S1111000_36;
import kotlin.jvm.internal.ALambdaS39S1101000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrCollectDeviceManager {
    public final XrRoomInfo LIZ;
    public final MutableLiveData<C1823570xRg> LIZIZ;
    public AbstractC1814050xCK LIZJ;
    public final MutableLiveData<C1823570xRg> LIZLLL;
    public Boolean LJ;
    public boolean LJFF;
    public final MutableLiveData<C1823570xRg> LJI;
    public final Set<InterfaceC1823580xRh> LJII;
    public final C1812230x9O LJIIIIZZ;
    public final C1818030xIk LJIIIZ;
    public final AObjectS173S0100000_36 LJIIJ;
    public final AObjectS173S0100000_36 LJIIJJI;
    public final AObjectS173S0100000_36 LJIIL;
    public final XrCollectDeviceManager$roomStateCallback$1 LJIILIIL;

    public final boolean LIZLLL() {
        C1823570xRg value;
        if (!LIZJ(RtcConfig.LJII) || (value = this.LJI.getValue()) == null || !value.LIZ) {
            return false;
        }
        return true;
    }

    public final boolean LJ() {
        C1823570xRg value;
        if (!LIZJ(RtcConfig.LJIIIIZZ) || (value = this.LIZLLL.getValue()) == null || !value.LIZ) {
            return false;
        }
        return true;
    }

    public final boolean LJFF() {
        C1823570xRg value = this.LIZIZ.getValue();
        if (value == null || !value.LIZ) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(String[] strArr) {
        IXrAppEnvApi iXrAppEnvApiLIZ = XrAppEnvImpl.LIZ();
        Activity currentActivity = XQContextImpl.LJIIIIZZ().getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        return iXrAppEnvApiLIZ.LJIILIIL(currentActivity, strArr);
    }

    public static void LJII(final Function0 function0) {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            function0.invoke();
        } else {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0JZw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        }
    }

    public final void LJI(InterfaceC1823580xRh listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJII.remove(listener);
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 本次反注册的listener = ");
        sb.append(listener);
        sb.append(" 当前剩余注册监听的数量为 ");
        sb.append(this.LJII.size());
        C1822560xQ3.LIZLLL(xrRtcLogger, "xr_collect_device", StringBuilderCache.release(sb), null, 4);
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager$roomStateCallback$1] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0x9O] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0xIk] */
    public XrCollectDeviceManager(XrRoomInfo roomInfo) {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        this.LIZ = roomInfo;
        this.LIZIZ = new MutableLiveData<>(new C1823570xRg(true, null, 14));
        this.LIZLLL = new MutableLiveData<>(new C1823570xRg(true, null, 14));
        ServerRoomParticipant serverRoomParticipantLJI = roomInfo.LJI(Long.valueOf(XrUserManager.LIZJ()));
        this.LJI = new MutableLiveData<>(new C1823570xRg((serverRoomParticipantLJI == null || serverRoomParticipantLJI.isCameraOff()) ? false : true, null, 14));
        this.LJII = new LinkedHashSet();
        this.LJIIIIZZ = new InterfaceC1823580xRh() { // from class: X.0x9O
            @Override // X.InterfaceC1823580xRh
            @Deprecated(message = "这一套还不成熟，不保证业务逻辑的正确性，慎用！")
            public final void LJIIIIZZ(String source) {
                Intrinsics.checkNotNullParameter(source, "source");
            }

            /* JADX WARN: Removed duplicated region for block: B:38:0x0083  */
            @Override // X.InterfaceC1823580xRh
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJIIZILJ(int r12, java.lang.Boolean r13, java.lang.String r14, boolean r15) throws org.json.JSONException {
                /*
                    r11 = this;
                    java.lang.String r0 = "source"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                    r0 = 1
                    if (r12 == r0) goto L9
                    return
                L9:
                    java.lang.String r0 = X.C1817500xHt.LIZ
                    if (r15 != 0) goto L8c
                    java.lang.String r8 = "close"
                Lf:
                    com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager r0 = r11.a
                    com.bytedance.android.xr.group.room.XrRoomInfo r0 = r0.LIZ
                    if (r0 == 0) goto L8a
                    X.0xDq r1 = r0.LJJIIZ
                    if (r1 == 0) goto L8a
                    boolean r0 = r1.LJFF()
                    if (r0 != 0) goto L25
                    boolean r0 = r1.LIZLLL()
                    if (r0 == 0) goto L8a
                L25:
                    r0 = 1
                L26:
                    java.lang.String r3 = "0"
                    java.lang.String r4 = "1"
                    if (r0 == 0) goto L88
                    r10 = r4
                L2d:
                    com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager r0 = r11.a
                    com.bytedance.android.xr.group.room.XrRoomInfo r0 = r0.LIZ
                    boolean r0 = r0.LJJIIZ()
                    if (r0 == 0) goto L86
                    r9 = r4
                L38:
                    com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager r0 = r11.a
                    com.bytedance.android.xr.group.room.XrRoomInfo r0 = r0.LIZ
                    java.lang.String r7 = r0.LJIIZILJ()
                    com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager r0 = r11.a
                    com.bytedance.android.xr.group.room.XrRoomInfo r0 = r0.LIZ
                    com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r0.LIZJ
                    if (r0 == 0) goto L83
                    java.lang.Integer r2 = r0.getCallType()
                    com.bytedance.android.xr.xrsdk_api.model.CallType r0 = com.bytedance.android.xr.xrsdk_api.model.CallType.Call_TYPE_1V1
                    int r1 = r0.getValue()
                    if (r2 == 0) goto L83
                    int r0 = r2.intValue()
                    if (r0 != r1) goto L83
                    java.lang.String r6 = "personal"
                L5c:
                    com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager r0 = r11.a
                    com.bytedance.android.xr.group.room.XrRoomInfo r0 = r0.LIZ
                    java.lang.String r2 = r0.LJIILIIL()
                    com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.a
                    r0.getClass()
                    boolean r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.LJIILLIIL()
                    if (r0 == 0) goto L70
                    r3 = r4
                L70:
                    java.lang.String r0 = "effect_btn_guide"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r0)
                    if (r0 == 0) goto L80
                    java.lang.String r1 = "effect_page_camera"
                L7a:
                    org.json.JSONObject r5 = new org.json.JSONObject
                    r5.<init>()
                    goto L8f
                L80:
                    java.lang.String r1 = "right_side"
                    goto L7a
                L83:
                    java.lang.String r6 = "group"
                    goto L5c
                L86:
                    r9 = r3
                    goto L38
                L88:
                    r10 = r3
                    goto L2d
                L8a:
                    r0 = 0
                    goto L26
                L8c:
                    java.lang.String r8 = "open"
                    goto Lf
                L8f:
                    java.lang.String r0 = "action"
                    r5.put(r0, r8)     // Catch: org.json.JSONException -> Lba
                    java.lang.String r0 = "is_answer"
                    r5.put(r0, r10)     // Catch: org.json.JSONException -> Lba
                    java.lang.String r0 = "is_host"
                    r5.put(r0, r9)     // Catch: org.json.JSONException -> Lba
                    if (r7 == 0) goto La5
                    java.lang.String r0 = "room_id"
                    r5.put(r0, r7)     // Catch: org.json.JSONException -> Lba
                La5:
                    java.lang.String r0 = "chat_type"
                    r5.put(r0, r6)     // Catch: org.json.JSONException -> Lba
                    java.lang.String r0 = "media_type"
                    r5.put(r0, r2)     // Catch: org.json.JSONException -> Lba
                    java.lang.String r0 = "is_feed_share"
                    r5.put(r0, r3)     // Catch: org.json.JSONException -> Lba
                    java.lang.String r0 = "enter_method"
                    r5.put(r0, r1)     // Catch: org.json.JSONException -> Lba
                    goto Lc4
                Lba:
                    r3 = move-exception
                    java.lang.String r2 = "org/json/JSONException"
                    java.lang.String r1 = "c.b.a.x.bu.ev.xr"
                    java.lang.String r0 = "lcamstachae"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r4)
                Lc4:
                    java.lang.String r0 = "video_call_change_camera_status"
                    X.C1817500xHt.LJJIIZI(r0, r5)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1812230x9O.LJIIZILJ(int, java.lang.Boolean, java.lang.String, boolean):void");
            }

            /* JADX WARN: Removed duplicated region for block: B:40:0x009d  */
            @Override // X.InterfaceC1823580xRh
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJIL(int r11, java.lang.Boolean r12, java.lang.String r13, boolean r14) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 226
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1812230x9O.LJIL(int, java.lang.Boolean, java.lang.String, boolean):void");
            }
        };
        this.LJIIIZ = new InterfaceC1823580xRh() { // from class: X.0xIk
            @Override // X.InterfaceC1823580xRh
            @Deprecated(message = "这一套还不成熟，不保证业务逻辑的正确性，慎用！")
            public final void LJIIIIZZ(String source) {
                Intrinsics.checkNotNullParameter(source, "source");
            }

            @Override // X.InterfaceC1823580xRh
            public final void LJIIZILJ(int i, Boolean bool, String source, boolean z) {
                Intrinsics.checkNotNullParameter(source, "source");
                XRLiveCoreController.a.getClass();
                IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
                if (iXRLiveCore != null && i > 0) {
                    if (!z) {
                        iXRLiveCore.stopVideoCapture("camera change");
                        iXRLiveCore.muteLocalStreamOpt(true, StreamOptType.VIDEO, null);
                    } else {
                        if (this.a.LIZ.LJJIJIIJIL()) {
                            iXRLiveCore.startVideoCapture("camera change");
                        }
                        if (this.a.LIZ.LJJ() || this.a.LIZ.LJJIIZI()) {
                            iXRLiveCore.muteLocalStreamOpt(false, StreamOptType.VIDEO, null);
                        }
                    }
                    if (!Intrinsics.areEqual(Boolean.valueOf(z), bool)) {
                        this.a.LIZ.LJJJJJL(z);
                    }
                }
            }

            @Override // X.InterfaceC1823580xRh
            public final void LJIL(int i, Boolean bool, String source, boolean z) {
                Intrinsics.checkNotNullParameter(source, "source");
                XRLiveCoreController.a.getClass();
                IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
                if (iXRLiveCore != null && i > 0) {
                    if (!z) {
                        iXRLiveCore.stopAudioCapture();
                        iXRLiveCore.muteLocalStreamOpt(true, StreamOptType.AUDIO, null);
                    } else if (this.a.LIZ.LJJ() || this.a.LIZ.LJJIIZI()) {
                        iXRLiveCore.startAudioCapture();
                        iXRLiveCore.muteLocalStreamOpt(false, StreamOptType.AUDIO, null);
                    }
                    if (!Intrinsics.areEqual(Boolean.valueOf(z), bool)) {
                        this.a.LIZ.LJJJJL(z);
                    }
                }
            }
        };
        this.LJIIJ = new AObjectS173S0100000_36(this, 3);
        this.LJIIJJI = new AObjectS173S0100000_36(this, 2);
        this.LJIIL = new AObjectS173S0100000_36(this, 1);
        this.LJIILIIL = new InterfaceC1813980xCD() { // from class: com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager$roomStateCallback$1
            @Override // X.InterfaceC1813980xCD
            public final void LJ(RoomState fromState, RoomState toState, Object obj) {
                Intrinsics.checkNotNullParameter(fromState, "fromState");
                Intrinsics.checkNotNullParameter(toState, "toState");
                RoomState.Companion.getClass();
                if (C1814930xDk.LIZIZ(toState)) {
                    XrCollectDeviceManager xrCollectDeviceManager = this.a;
                    ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(xrCollectDeviceManager, 58);
                    xrCollectDeviceManager.getClass();
                    XrCollectDeviceManager.LJII(aLambdaS867S0100000_36);
                    C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, "xr_collect_device", " 通话结束 执行监听器释放 ", null, 4);
                }
            }

            @Override // X.InterfaceC1813980xCD
            public final void LJFF(XrRoomInfo xrRoomInfo, RoomState roomState, RoomState roomState2, Object obj) {
                C1442905e4.LIZ(xrRoomInfo, roomState, roomState2);
            }
        };
        LJII(new ALambdaS867S0100000_36(this, 57));
    }

    public final void LJIIIIZZ(String source, boolean z) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(source, "source");
        C1823570xRg value = this.LIZIZ.getValue();
        if (value != null) {
            boolValueOf = Boolean.valueOf(value.LIZ);
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.valueOf(z))) {
            return;
        }
        this.LIZIZ.setValue(new C1823570xRg(z, boolValueOf, 12));
    }

    public final void LIZ(InterfaceC1823580xRh listener, boolean z) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (z) {
            C1823570xRg value = this.LJI.getValue();
            if (value != null) {
                boolean z2 = value.LIZ;
                listener.LJIIZILJ(value.LIZJ, value.LIZIZ, value.LIZLLL, z2);
            }
            C1823570xRg value2 = this.LIZLLL.getValue();
            if (value2 != null) {
                boolean z3 = value2.LIZ;
                listener.LJIL(value2.LIZJ, value2.LIZIZ, value2.LIZLLL, z3);
            }
            C1823570xRg value3 = this.LIZIZ.getValue();
            if (value3 != null) {
                listener.LJIIIIZZ(value3.LIZLLL);
            }
        }
        this.LJII.add(listener);
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 新增注册 本次注册的listener = ");
        sb.append(listener);
        sb.append(" 当前注册监听的数量为 ");
        sb.append(this.LJII.size());
        C1822560xQ3.LIZLLL(xrRtcLogger, "xr_collect_device", StringBuilderCache.release(sb), null, 4);
    }

    public static void LIZIZ(String[] strArr, String str, final Function1 function1) {
        Activity currentActivity = XQContextImpl.LJIIIIZZ().getCurrentActivity();
        if (currentActivity == null) {
            function1.invoke(Boolean.FALSE);
        } else if (LIZJ(strArr)) {
            function1.invoke(Boolean.TRUE);
        } else {
            XrAppEnvImpl.LIZ().LJIIJJI(currentActivity, strArr, new PermissionRequestCallback() { // from class: com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager$checkAndRequestPermissions$1
                @Override // com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback
                public void onDenied() {
                    function1.invoke(Boolean.FALSE);
                }

                @Override // com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback
                public void onGranted() {
                    function1.invoke(Boolean.TRUE);
                }
            }, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(int r15, java.lang.String r16, boolean r17) {
        /*
            r14 = this;
            java.lang.String r0 = "source"
            r7 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.bytedance.android.xr.log.XrRtcLogger r4 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "updateLocalCamera isCameraOn = "
            r1.append(r0)
            r5 = r17
            r1.append(r5)
            java.lang.String r0 = "  scene = "
            r1.append(r0)
            r6 = r15
            r1.append(r6)
            java.lang.String r0 = ", source = "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r1 = "xr_collect_device"
            r0 = 0
            r3 = 4
            X.C1822560xQ3.LIZLLL(r4, r1, r2, r0, r3)
            r2 = 5
            r1 = 1
            r4 = r14
            if (r6 == 0) goto L46
            if (r6 == r1) goto L5a
            r0 = 3
            if (r6 == r0) goto L50
            if (r6 == r3) goto L46
            if (r6 == r2) goto L46
        L41:
            if (r6 != r2) goto L45
            r4.LJFF = r1
        L45:
            return
        L46:
            kotlin.jvm.internal.ALambdaS1S1111000_36 r3 = new kotlin.jvm.internal.ALambdaS1S1111000_36
            r8 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            LJII(r3)
            goto L41
        L50:
            kotlin.jvm.internal.ALambdaS1S1111000_36 r3 = new kotlin.jvm.internal.ALambdaS1S1111000_36
            r8 = 2
            r3.<init>(r4, r5, r6, r7, r8)
            LJII(r3)
            return
        L5a:
            kotlin.jvm.internal.ALambdaS1S1111000_36 r8 = new kotlin.jvm.internal.ALambdaS1S1111000_36
            r13 = 1
            r9 = r5
            r10 = r4
            r11 = r6
            r12 = r7
            r8.<init>(r9, r10, r11, r12, r13)
            LJII(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager.LJIIIZ(int, java.lang.String, boolean):void");
    }

    public final void LJIIJ(int i, String source, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLocalMic  isMicOn = ");
        sb.append(z);
        sb.append("  source = ");
        sb.append(source);
        C1822560xQ3.LIZLLL(xrRtcLogger, "xr_collect_device", StringBuilderCache.release(sb), null, 4);
        if (i != 0) {
            if (i == 1) {
                if (!z) {
                    LJII(new ALambdaS39S1101000_36(this, i, source, 0));
                    return;
                } else {
                    LJII(new ALambdaS39S1101000_36(this, i, source, 1));
                    return;
                }
            }
            return;
        }
        LJII(new ALambdaS1S1111000_36(this, z, i, source, 3));
    }
}
