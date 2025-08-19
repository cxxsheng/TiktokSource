package com.ss.android.ugc.aweme.hamlet.impl.debugBall;

import X.C0HF5;
import X.C0KJK;
import X.C0WUC;
import X.C0WUD;
import X.C0XNL;
import X.C12QL;
import X.C12R8;
import X.C12RG;
import X.C12RH;
import X.C12RJ;
import X.C12TL;
import X.C12U8;
import X.C12UB;
import X.C12UP;
import X.C19762912Dw;
import X.C437800GzP;
import X.InterfaceC1775540wCD;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS258S0000000_2;
import Y.ACListenerS33S0200000_20;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS4S0300000_2;
import Y.ACListenerS57S0100000_20;
import Y.ACListenerS76S0100000_39;
import Y.ACListenerS76S1100000_39;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.scx.core.ISCXGameProxy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper;
import com.ss.android.ugc.aweme.hamlet.impl.HamletServiceImpl;
import com.ss.android.ugc.aweme.hamlet.impl.debugBall.DebugPanelManager;
import com.ss.android.ugc.aweme.hamlet.impl.model.RtcRoomInfoResponse;
import com.ss.android.ugc.aweme.hamlet.impl.net.HamletApi;
import com.ss.android.ugc.aweme.hamlet.impl.publisher.IHamletPublishCallback;
import com.ss.android.ugc.aweme.hamlet.impl.rtc.HamletWorldRtcMgr;
import com.ss.android.ugc.aweme.hamlet.impl.test.DebugHelper;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback;
import com.ss.android.ugc.aweme.hamlet.impl.view.GameShellView;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivityManager;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.permission.AwemePermissionUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS1006S0100000_20;
import kotlin.jvm.internal.ALambdaS1024S0100000_39;
import kotlin.jvm.internal.ALambdaS294S0300000_20;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class DebugPanelManager implements InterfaceC1775540wCD, C12UP, C12UB {
    public boolean LIZ;
    public boolean LIZIZ;
    public View LIZJ;
    public View LIZLLL;
    public View LJ;
    public View LJFF;
    public View LJI;
    public TextView LJII;
    public ScrollView LJIIIIZZ;
    public View LJIIIZ;
    public View LJIIJ;
    public FragmentActivity LJIIJJI;
    public Button LJIIL;
    public Button LJIILIIL;
    public Button LJIILJJIL;
    public CheckBox LJIILL;
    public boolean LJIILLIIL = true;
    public TextView LJIIZILJ;
    public TextView LJIJ;
    public TextView LJIJI;
    public TextView LJIJJ;
    public TextView LJIJJLI;
    public View LJIL;
    public TextView LJJ;

    public final void LJIJI() {
        View view = this.LIZLLL;
        if (view != null) {
            view.setEnabled(!C19762912Dw.LIZLLL());
        }
        View view2 = this.LJ;
        if (view2 != null) {
            view2.setEnabled(C19762912Dw.LIZLLL());
        }
    }

    public final void LJIJ() {
        ViewTreeObserver viewTreeObserver;
        Spanned spannedFromHtml;
        TextView textView = this.LJII;
        if (textView != null) {
            if (Build.VERSION.SDK_INT >= 24) {
                spannedFromHtml = Html.fromHtml(CollectionsKt___CollectionsKt.joinToString$default(C12RJ.LIZ, "<br>", null, null, 0, null, AFLambdaS354S0000000_2.get$arr$(125), 30, null), 0);
            } else {
                spannedFromHtml = Html.fromHtml(CollectionsKt___CollectionsKt.joinToString$default(C12RJ.LIZ, "<br>", null, null, 0, null, AFLambdaS354S0000000_2.get$arr$(125), 30, null));
            }
            textView.setText(spannedFromHtml);
        }
        ScrollView scrollView = this.LJIIIIZZ;
        if (scrollView != null && (viewTreeObserver = scrollView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.12Ro
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    ScrollView scrollView2;
                    final DebugPanelManager debugPanelManager = this.a;
                    if (debugPanelManager.LJIILLIIL && (scrollView2 = debugPanelManager.LJIIIIZZ) != null) {
                        TimonTransmit.android_view_View_post(scrollView2, new Runnable() { // from class: X.12Ru
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ScrollView scrollView3 = debugPanelManager.LJIIIIZZ;
                                if (scrollView3 != null) {
                                    scrollView3.fullScroll(130);
                                }
                            }
                        });
                    }
                }
            });
        }
        ScrollView scrollView2 = this.LJIIIIZZ;
        if (scrollView2 != null) {
            scrollView2.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: X.12Rg
                @Override // android.view.View.OnScrollChangeListener
                public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                    ScrollView scrollView3 = this.LIZ.LJIIIIZZ;
                    boolean z = false;
                    if (scrollView3 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(scrollView3, 0);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
                    }
                    DebugPanelManager debugPanelManager = this.LIZ;
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view) + view.getHeight() >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight()) {
                        z = true;
                    }
                    debugPanelManager.LJIILLIIL = z;
                }
            });
        }
    }

    public final void LJIJJ() {
        String str;
        String str2;
        Button button = this.LJIIL;
        String str3 = "On";
        if (button != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Rtc语音[");
            if (HamletWorldRtcMgr.LJI()) {
                str2 = "On";
            } else {
                str2 = "Off";
            }
            sb.append(str2);
            sb.append(']');
            button.setText(StringBuilderCache.release(sb));
        }
        Button button2 = this.LJIILIIL;
        if (button2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("麦克风[");
            if (HamletWorldRtcMgr.LJII()) {
                str = "On";
            } else {
                str = "Off";
            }
            sb2.append(str);
            sb2.append(']');
            button2.setText(StringBuilderCache.release(sb2));
        }
        Button button3 = this.LJIILJJIL;
        if (button3 != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("静音远端[");
            if (!HamletWorldRtcMgr.LJIIIIZZ()) {
                str3 = "Off";
            }
            sb3.append(str3);
            sb3.append(']');
            button3.setText(StringBuilderCache.release(sb3));
        }
        Button button4 = this.LJIILIIL;
        if (button4 != null) {
            button4.setEnabled(HamletWorldRtcMgr.LJI());
        }
        Button button5 = this.LJIILJJIL;
        if (button5 != null) {
            button5.setEnabled(HamletWorldRtcMgr.LJI());
        }
    }

    public static void LJIILL(String str) {
        C12RJ.LIZ(str, null, false, false);
        LogUtil.LIZ("DebugPanelManager", str);
    }

    @Override // X.C12UB
    public final void LIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Rtc onWarning：");
        sb.append(i);
        LJIILL(StringBuilderCache.release(sb));
    }

    @Override // X.C12UP
    public final void LIZJ(String channelId) {
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Rtc onLeaveChannel: ");
        sb.append(channelId);
        LJIILL(StringBuilderCache.release(sb));
        LJIJJ();
    }

    @Override // X.C12UP
    public final void LJII(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Rtc onLocalAudioMuteChanged：");
        sb.append(z);
        LJIILL(StringBuilderCache.release(sb));
        LJIJJ();
    }

    @Override // X.C12UP
    public final void LJIIL(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Rtc onLocalAudioEnableChanged：");
        sb.append(z);
        LJIILL(StringBuilderCache.release(sb));
        LJIJJ();
    }

    @Override // X.C12UB
    public final void LJIILIIL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Rtc onError：");
        sb.append(i);
        LJIILL(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1775540wCD
    public final void onRecordCancel(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("录制取消，message:");
        sb.append(str);
        LJIILL(StringBuilderCache.release(sb));
        LJIJI();
    }

    public final void LJIIZILJ(final FragmentActivity fragmentActivity) {
        HamletWorldRtcMgr hamletWorldRtcMgr = HamletWorldRtcMgr.LIZ;
        HamletWorldRtcMgr.LIZ(this);
        HamletWorldRtcMgr.LIZIZ(this);
        if (HamletWorldRtcMgr.LJI()) {
            HamletWorldRtcMgr.LJIIL();
            hamletWorldRtcMgr.LIZLLL();
            LJIILL("离开房间，销毁引擎成功");
            LJIJJ();
            return;
        }
        C12QL.LIZ("getRoomData", null, new VBridgeCallback() { // from class: X.12RI
            @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback
            public final void onFailed(int i, String str) {
            }

            @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback
            public final void onTimeout() {
            }

            @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback
            public final void onSuccess(JSONObject jSONObject) {
                String strOptString;
                DebugPanelManager debugPanelManager = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getRoomData onSuccess:");
                sb.append(jSONObject);
                String strRelease = StringBuilderCache.release(sb);
                debugPanelManager.getClass();
                DebugPanelManager.LJIILL(strRelease);
                String strOptString2 = null;
                if (jSONObject != null) {
                    strOptString2 = jSONObject.optString("room_id");
                }
                if (jSONObject != null && (strOptString = jSONObject.optString("conversation_id")) != null && strOptString.length() != 0) {
                    if (strOptString2 != null && strOptString2.length() != 0) {
                        Call<RtcRoomInfoResponse> rtcRoomInfo = ((HamletApi) C19797912Ri.LIZIZ.create(HamletApi.class)).getRtcRoomInfo(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("conversation_id", strOptString), TuplesKt.to("room_id", strOptString2)), new ArrayList());
                        final DebugPanelManager debugPanelManager2 = this.LIZ;
                        final FragmentActivity fragmentActivity2 = fragmentActivity;
                        rtcRoomInfo.enqueue(new Callback<RtcRoomInfoResponse>() { // from class: X.12RR
                            @Override // com.bytedance.retrofit2.Callback
                            public final void onFailure(Call<RtcRoomInfoResponse> call, Throwable t2) {
                                Intrinsics.checkNotNullParameter(call, "call");
                                Intrinsics.checkNotNullParameter(t2, "t");
                                DebugPanelManager debugPanelManager3 = debugPanelManager2;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("getRtcRoomInfo error:");
                                sb2.append(t2);
                                String strRelease2 = StringBuilderCache.release(sb2);
                                debugPanelManager3.getClass();
                                DebugPanelManager.LJIILL(strRelease2);
                            }

                            @Override // com.bytedance.retrofit2.Callback
                            public final void onResponse(Call<RtcRoomInfoResponse> call, SsResponse<RtcRoomInfoResponse> response) {
                                String secUid;
                                String secUid2;
                                Intrinsics.checkNotNullParameter(call, "call");
                                Intrinsics.checkNotNullParameter(response, "response");
                                RtcRoomInfoResponse rtcRoomInfoResponseBody = response.body();
                                Intrinsics.checkNotNullExpressionValue(rtcRoomInfoResponseBody, "body(...)");
                                RtcRoomInfoResponse rtcRoomInfoResponse = rtcRoomInfoResponseBody;
                                String strLIZ = C444950HQc.LIZ(response);
                                Lazy lazy = LogUtil.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("getRtcRoomInfo response:");
                                sb2.append(C19800512Si.LIZLLL(rtcRoomInfoResponse));
                                sb2.append(", logId:");
                                sb2.append(strLIZ);
                                LogUtil.LIZ("DebugPanelManager", StringBuilderCache.release(sb2));
                                DebugPanelManager debugPanelManager3 = debugPanelManager2;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("getRtcRoomInfo response:");
                                sb3.append(C19800512Si.LIZLLL(rtcRoomInfoResponse));
                                String strRelease2 = StringBuilderCache.release(sb3);
                                debugPanelManager3.getClass();
                                DebugPanelManager.LJIILL(strRelease2);
                                if (rtcRoomInfoResponse.isSuccess()) {
                                    final DebugPanelManager debugPanelManager4 = debugPanelManager2;
                                    final FragmentActivity fragmentActivity3 = fragmentActivity2;
                                    String rtcAppId = rtcRoomInfoResponse.getRtcAppId();
                                    String str = "";
                                    if (rtcAppId == null) {
                                        rtcAppId = "";
                                    }
                                    final String rtcRoomId = rtcRoomInfoResponse.getRtcRoomId();
                                    if (rtcRoomId == null) {
                                        rtcRoomId = "";
                                    }
                                    final String rtcToken = rtcRoomInfoResponse.getRtcToken();
                                    if (rtcToken == null) {
                                        rtcToken = "";
                                    }
                                    debugPanelManager4.getClass();
                                    if (HamletWorldRtcMgr.LIZJ(rtcAppId)) {
                                        DebugPanelManager.LJIILL("创建引擎成功");
                                        if (AwemePermissionUtils.LIZ(fragmentActivity3, new String[]{"android.permission.RECORD_AUDIO"})) {
                                            User userLIZJ = C1223300hpV.LIZJ();
                                            if (userLIZJ != null && (secUid2 = userLIZJ.getSecUid()) != null) {
                                                str = secUid2;
                                            }
                                            if (HamletWorldRtcMgr.LJIIJJI(rtcRoomId, str, rtcToken)) {
                                                StringBuilder sb4 = StringBuilderCache.get();
                                                sb4.append("加入房间成功:myUserId:");
                                                User userLIZJ2 = C1223300hpV.LIZJ();
                                                if (userLIZJ2 != null) {
                                                    secUid = userLIZJ2.getSecUid();
                                                } else {
                                                    secUid = null;
                                                }
                                                sb4.append(secUid);
                                                DebugPanelManager.LJIILL(StringBuilderCache.release(sb4));
                                            } else {
                                                DuxToast.showText(fragmentActivity3, "加入房间失败");
                                                DebugPanelManager.LJIILL("加入房间失败");
                                            }
                                        } else {
                                            AwemePermissionUtils.LIZJ(fragmentActivity3, 1001, new String[]{"android.permission.RECORD_AUDIO"}, new C0L2B() { // from class: X.12RS
                                                @Override // X.C0L2B
                                                public final void onPermissionDenied() {
                                                    DuxToast.showText(fragmentActivity3, "请先授予麦克风权限");
                                                    debugPanelManager4.getClass();
                                                    DebugPanelManager.LJIILL("请先授予麦克风权限");
                                                }

                                                @Override // X.C0L2B
                                                public final void onPermissionGranted() {
                                                    String secUid3;
                                                    String str2 = rtcRoomId;
                                                    User userLIZJ3 = C1223300hpV.LIZJ();
                                                    if (userLIZJ3 == null || (secUid3 = userLIZJ3.getSecUid()) == null) {
                                                        secUid3 = "";
                                                    }
                                                    if (HamletWorldRtcMgr.LJIIJJI(str2, secUid3, rtcToken)) {
                                                        debugPanelManager4.getClass();
                                                        DebugPanelManager.LJIILL("加入房间成功");
                                                    } else {
                                                        debugPanelManager4.getClass();
                                                        DebugPanelManager.LJIILL("加入房间失败");
                                                        DuxToast.showText(fragmentActivity3, "加入房间失败");
                                                    }
                                                }
                                            });
                                        }
                                    } else {
                                        DebugPanelManager.LJIILL("创建引擎失败");
                                    }
                                    debugPanelManager4.LJIJJ();
                                    return;
                                }
                                debugPanelManager2.getClass();
                                DebugPanelManager.LJIILL("获取RTC房间信息失败");
                            }
                        });
                        return;
                    }
                    this.LIZ.getClass();
                    DebugPanelManager.LJIILL("room_id为空");
                    return;
                }
                this.LIZ.getClass();
                DebugPanelManager.LJIILL("conversation_id为空");
            }
        });
    }

    @Override // X.C12UB
    public final void LJIIJJI(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Rtc onFirstLocalAudioFrame：");
        sb.append(str);
        sb.append(',');
        sb.append(i);
        LJIILL(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1775540wCD
    public final void onRecordError(Integer num, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("录制出错，code：");
        sb.append(num);
        sb.append(", message:");
        sb.append(str);
        LJIILL(StringBuilderCache.release(sb));
        LJIJI();
    }

    @Override // X.InterfaceC1775540wCD
    public final void onRecordStart(String str, JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("开始录制[");
        sb.append(str);
        sb.append("]:");
        sb.append(jSONObject);
        LJIILL(StringBuilderCache.release(sb));
    }

    @Override // X.C12UP
    public final void LJIIJ(String str, String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Rtc onUserJoined：");
        sb.append(str);
        sb.append(',');
        sb.append(userId);
        LJIILL(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1775540wCD
    public final void onRecordResult(String str, final String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("录制结果：");
        sb.append(str2);
        LJIILL(StringBuilderCache.release(sb));
        if (this.LJIIJJI == null) {
            return;
        }
        LJIJI();
        if (str2 == null || str2.length() == 0 || WorldActivityManager.LJIIIZ) {
            return;
        }
        FragmentActivity fragmentActivity = this.LJIIJJI;
        Intrinsics.checkNotNull(fragmentActivity);
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(fragmentActivity);
        duxAlertDialogBuilder.title("录制成功");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("缓存地址：");
        sb2.append(str2);
        duxAlertDialogBuilder.message(StringBuilderCache.release(sb2));
        duxAlertDialogBuilder.horizontalButton();
        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "保存到相册", new ACListenerS76S1100000_39(this, str2, 0), (ButtonStyleController.TextColorType) null, 4, (Object) null);
        DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "发布", new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.hamlet.impl.debugBall.DebugPanelManager.onRecordResult.2
            /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.hamlet.impl.debugBall.DebugPanelManager$onRecordResult$2$1$1] */
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                final DebugPanelManager debugPanelManager = DebugPanelManager.this;
                FragmentActivity fragmentActivity2 = debugPanelManager.LJIIJJI;
                if (fragmentActivity2 != null) {
                    C0KJK.LIZIZ(fragmentActivity2, str2, new IHamletPublishCallback() { // from class: com.ss.android.ugc.aweme.hamlet.impl.debugBall.DebugPanelManager$onRecordResult$2$1$1
                        @Override // com.ss.android.ugc.aweme.hamlet.impl.publisher.IHamletPublishCallback
                        public void onFinish(String result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            DebugPanelManager debugPanelManager2 = debugPanelManager;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("视频发布结果，result：");
                            sb3.append(result);
                            String strRelease = StringBuilderCache.release(sb3);
                            debugPanelManager2.getClass();
                            DebugPanelManager.LJIILL(strRelease);
                        }

                        @Override // com.ss.android.ugc.aweme.hamlet.impl.publisher.IHamletPublishCallback
                        public void onProgress(int i2) {
                            DebugPanelManager debugPanelManager2 = debugPanelManager;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("视频发布进度：");
                            sb3.append(i2);
                            String strRelease = StringBuilderCache.release(sb3);
                            debugPanelManager2.getClass();
                            DebugPanelManager.LJIILL(strRelease);
                        }

                        @Override // com.ss.android.ugc.aweme.hamlet.impl.publisher.IHamletPublishCallback
                        public void onStart(String creationId) {
                            Intrinsics.checkNotNullParameter(creationId, "creationId");
                            DebugPanelManager debugPanelManager2 = debugPanelManager;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("开始发布视频:");
                            sb3.append(creationId);
                            String strRelease = StringBuilderCache.release(sb3);
                            debugPanelManager2.getClass();
                            DebugPanelManager.LJIILL(strRelease);
                        }

                        @Override // com.ss.android.ugc.aweme.hamlet.impl.publisher.IHamletPublishCallback
                        public void onStageUpdate(String stage, String state) {
                            Intrinsics.checkNotNullParameter(stage, "stage");
                            Intrinsics.checkNotNullParameter(state, "state");
                            DebugPanelManager debugPanelManager2 = debugPanelManager;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("视频发布阶段：");
                            sb3.append(stage);
                            sb3.append(", state:");
                            sb3.append(state);
                            String strRelease = StringBuilderCache.release(sb3);
                            debugPanelManager2.getClass();
                            DebugPanelManager.LJIILL(strRelease);
                        }
                    });
                }
            }
        }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        duxAlertDialogBuilder.cancelable(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.build());
    }

    public final void LJIILLIIL(final FragmentActivity activity, boolean z) {
        boolean z2;
        String str;
        int i;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectLIZLLL;
        int i2;
        boolean zLJIIIZ;
        int i3;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.LIZ) {
            return;
        }
        this.LIZIZ = z;
        this.LJIIJJI = activity;
        C0WUC.LIZIZ();
        C19762912Dw.LIZ(this);
        final View viewInflate = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d1507, (ViewGroup) null);
        WindowManager windowManager = activity.getWindowManager();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.format = 1;
        layoutParams.flags = 552;
        layoutParams.gravity = 17;
        layoutParams.width = -1;
        layoutParams.height = -2;
        int i4 = 0;
        WindowViewHook.onWindowViewAdded(new Object[]{viewInflate, layoutParams});
        windowManager.addView(viewInflate, layoutParams);
        Intrinsics.checkNotNull(viewInflate);
        C12RJ.LIZIZ = new ALambdaS870S0100000_39(this, LivePhotoEditExperiments.DEFAULT);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fqv);
        this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (z) {
                i3 = 8;
            } else {
                i3 = 0;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i3);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fqx);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: X.04py
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1261904py.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1261904py viewOnClickListenerC1261904py, View view) {
                    String simpleName;
                    viewOnClickListenerC1261904py.getClass();
                    ((ArrayList) C12RJ.LIZ).clear();
                    Function0<Unit> function0 = C12RJ.LIZIZ;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1261904py.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.debugBall.DebugPanelManager$initView$2", "com_ss_android_ugc_aweme_hamlet_impl_debugBall_DebugPanelManager$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fqy), new ACListenerS40S0100000_2(activity, 2296));
        this.LJII = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fr3);
        this.LJIIIIZZ = (ScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fr2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fre);
        this.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS4S0300000_2(this, activity, viewInflate, 97));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fq__res_0x7f0a2968);
        this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS76S0100000_39(this, 18));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fra);
        this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ACListenerS43S0100000_6(this, 475));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fq_);
        this.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, new ACListenerS19S0200000_6(this, activity, 90));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fqz);
        this.LJIIIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, new ACListenerS19S0200000_6(this, activity, 91));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fq4), new View.OnClickListener(this) { // from class: com.ss.android.ugc.aweme.hamlet.impl.debugBall.DebugPanelManager$initView$9
            public final /* synthetic */ DebugPanelManager b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, DebugPanelManager$initView$9.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(DebugPanelManager$initView$9 debugPanelManager$initView$9, View view) {
                WorldActivity worldActivity;
                Map mapMapOf;
                boolean z3;
                boolean z4;
                boolean z5;
                boolean z6;
                boolean z7;
                boolean z8;
                boolean z9;
                boolean z10;
                boolean z11;
                boolean z12;
                boolean z13;
                boolean z14;
                boolean z15;
                debugPanelManager$initView$9.getClass();
                final C0WUD c0wud = new C0WUD(new ALambdaS294S0300000_20(debugPanelManager$initView$9.b, activity, viewInflate, 14));
                final FragmentActivity activity2 = activity;
                Intrinsics.checkNotNullParameter(activity2, "activity");
                String simpleName = null;
                final View viewInflate2 = LayoutInflater.from(activity2).inflate(R.layout.__res_0x7f0d1508, (ViewGroup) null);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.frm), new View.OnTouchListener() { // from class: X.0WUB
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        return true;
                    }
                });
                WindowManager windowManager2 = activity2.getWindowManager();
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
                boolean z16 = true;
                layoutParams2.format = 1;
                layoutParams2.flags = 552;
                layoutParams2.gravity = 17;
                layoutParams2.width = -1;
                layoutParams2.height = -1;
                WindowViewHook.onWindowViewAdded(new Object[]{viewInflate2, layoutParams2});
                windowManager2.addView(viewInflate2, layoutParams2);
                Intrinsics.checkNotNull(viewInflate2);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id._4___res_0x7f0acb05);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
                c0wud.LIZJ = (SeekBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id._4___res_0x7f0acb04);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
                c0wud.LIZLLL = (SeekBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
                if (activity2 instanceof WorldActivity) {
                    worldActivity = (WorldActivity) activity2;
                } else {
                    worldActivity = null;
                }
                if (worldActivity != null) {
                    Pair[] pairArr = new Pair[2];
                    GameShellView gameShellView = worldActivity.b;
                    if (gameShellView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("gameViewContainer");
                        gameShellView = null;
                    }
                    int width = gameShellView.getWidth() * 100;
                    RelativeLayout relativeLayout = worldActivity.a;
                    if (relativeLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                        relativeLayout = null;
                    }
                    pairArr[0] = TuplesKt.to("width", Integer.valueOf(width / relativeLayout.getWidth()));
                    GameShellView gameShellView2 = worldActivity.b;
                    if (gameShellView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("gameViewContainer");
                        gameShellView2 = null;
                    }
                    int height = gameShellView2.getHeight() * 100;
                    RelativeLayout relativeLayout2 = worldActivity.a;
                    if (relativeLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                        relativeLayout2 = null;
                    }
                    pairArr[1] = TuplesKt.to("height", Integer.valueOf(height / relativeLayout2.getHeight()));
                    mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                } else {
                    mapMapOf = null;
                }
                if (mapMapOf != null) {
                    SeekBar seekBar = c0wud.LIZJ;
                    if (seekBar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("widthSeekBar");
                        seekBar = null;
                    }
                    Object obj = mapMapOf.get("width");
                    Intrinsics.checkNotNull(obj);
                    seekBar.setProgress(((Number) obj).intValue());
                    SeekBar seekBar2 = c0wud.LIZLLL;
                    if (seekBar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("heightSeekBar");
                        seekBar2 = null;
                    }
                    Object obj2 = mapMapOf.get("height");
                    Intrinsics.checkNotNull(obj2);
                    seekBar2.setProgress(((Number) obj2).intValue());
                }
                SeekBar seekBar3 = c0wud.LIZJ;
                if (seekBar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("widthSeekBar");
                    seekBar3 = null;
                }
                seekBar3.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0WU6
                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public final void onStartTrackingTouch(SeekBar seekBar4) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public final void onStopTrackingTouch(SeekBar seekBar4) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public final void onProgressChanged(SeekBar seekBar4, int i5, boolean z17) {
                        WorldActivity worldActivity2;
                        FragmentActivity fragmentActivity = activity2;
                        SeekBar seekBar5 = null;
                        if ((fragmentActivity instanceof WorldActivity) && (worldActivity2 = (WorldActivity) fragmentActivity) != null) {
                            SeekBar seekBar6 = c0wud.LIZLLL;
                            if (seekBar6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("heightSeekBar");
                            } else {
                                seekBar5 = seekBar6;
                            }
                            worldActivity2.c4(i5, seekBar5.getProgress());
                        }
                    }
                });
                SeekBar seekBar4 = c0wud.LIZLLL;
                if (seekBar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("heightSeekBar");
                    seekBar4 = null;
                }
                seekBar4.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0WU7
                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public final void onStartTrackingTouch(SeekBar seekBar5) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public final void onStopTrackingTouch(SeekBar seekBar5) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public final void onProgressChanged(SeekBar seekBar5, int i5, boolean z17) {
                        WorldActivity worldActivity2;
                        FragmentActivity fragmentActivity = activity2;
                        SeekBar seekBar6 = null;
                        if ((fragmentActivity instanceof WorldActivity) && (worldActivity2 = (WorldActivity) fragmentActivity) != null) {
                            SeekBar seekBar7 = c0wud.LIZJ;
                            if (seekBar7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("widthSeekBar");
                            } else {
                                seekBar6 = seekBar7;
                            }
                            worldActivity2.c4(seekBar6.getProgress(), i5);
                        }
                    }
                });
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.fre);
                c0wud.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, new ACListenerS4S0300000_2(c0wud, activity2, viewInflate2, 98));
                }
                CheckBox checkBox = (CheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.fqw);
                c0wud.LIZIZ = checkBox;
                if (checkBox != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(checkBox, new CompoundButton.OnCheckedChangeListener() { // from class: X.0WDI
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z17) {
                            C0WUC.LJIIIIZZ = z17;
                        }
                    });
                }
                CheckBox checkBox2 = c0wud.LIZIZ;
                if (checkBox2 != null) {
                    checkBox2.setChecked(C0WUC.LJIIIIZZ);
                }
                CompoundButton compoundButton = (CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.frb);
                compoundButton.setChecked(C0WUC.LJIIIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(compoundButton, new CompoundButton.OnCheckedChangeListener() { // from class: X.0WDJ
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton2, boolean z17) {
                        C0WUC.LJIIIZ = z17;
                    }
                });
                CompoundButton compoundButton2 = (CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.frt);
                if (C0WUC.LJIIJ == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                compoundButton2.setChecked(z3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(compoundButton2, new CompoundButton.OnCheckedChangeListener() { // from class: X.0WEA
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton3, boolean z17) {
                        if (z17) {
                            C0WUC.LJIIJ = 1;
                        }
                    }
                });
                CompoundButton compoundButton3 = (CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.fru);
                if (C0WUC.LJIIJ == 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                compoundButton3.setChecked(z4);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(compoundButton3, new CompoundButton.OnCheckedChangeListener() { // from class: X.0WEB
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton4, boolean z17) {
                        if (z17) {
                            C0WUC.LJIIJ = 2;
                        }
                    }
                });
                CompoundButton compoundButton4 = (CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.frv);
                if (C0WUC.LJIIJJI == 1) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                compoundButton4.setChecked(z5);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(compoundButton4, new CompoundButton.OnCheckedChangeListener() { // from class: X.0WEC
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton5, boolean z17) {
                        if (z17) {
                            C0WUC.LJIIJJI = 1;
                        }
                    }
                });
                CompoundButton compoundButton5 = (CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.frw);
                if (C0WUC.LJIIJJI == 2) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                compoundButton5.setChecked(z6);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(compoundButton5, new CompoundButton.OnCheckedChangeListener() { // from class: X.0WED
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton6, boolean z17) {
                        if (z17) {
                            C0WUC.LJIIJJI = 2;
                        }
                    }
                });
                CompoundButton compoundButton6 = (CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.fry);
                if (C0WUC.LJIIL == 20) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                compoundButton6.setChecked(z7);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(compoundButton6, new CompoundButton.OnCheckedChangeListener() { // from class: X.0WUA
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton7, boolean z17) {
                        if (z17) {
                            C0WUC.LJIIL = 20;
                        }
                    }
                });
                CompoundButton compoundButton7 = (CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.frz);
                if (C0WUC.LJIIL == 60) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                compoundButton7.setChecked(z8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(compoundButton7, new CompoundButton.OnCheckedChangeListener() { // from class: X.0WU8
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton8, boolean z17) {
                        if (z17) {
                            C0WUC.LJIIL = 60;
                        }
                    }
                });
                CompoundButton compoundButton8 = (CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.frx);
                if (C0WUC.LJIIL == 120) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                compoundButton8.setChecked(z9);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(compoundButton8, new CompoundButton.OnCheckedChangeListener() { // from class: X.0WU9
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton9, boolean z17) {
                        if (z17) {
                            C0WUC.LJIIL = 120;
                        }
                    }
                });
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.frc), new ACListenerS57S0100000_20(activity2, 125));
                if (C12R8.LJIIJ()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.frh).setVisibility(8);
                } else {
                    CompoundButton compoundButton9 = (CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.frq);
                    if (DebugHelper.LIZIZ() == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    compoundButton9.setChecked(z10);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(compoundButton9, new CompoundButton.OnCheckedChangeListener() { // from class: X.0WUL
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton10, boolean z17) {
                            if (z17) {
                                DebugHelper.LJIIL = 0;
                                C12QL.LIZ.LJ(0);
                                c0wud.getClass();
                                C0WUD.LIZIZ();
                            }
                        }
                    });
                    CompoundButton compoundButton10 = (CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.frr);
                    if (DebugHelper.LIZIZ() == 1) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    compoundButton10.setChecked(z11);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(compoundButton10, new CompoundButton.OnCheckedChangeListener() { // from class: X.0WUM
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton11, boolean z17) {
                            if (z17) {
                                DebugHelper.LJIIL = 1;
                                C12QL.LIZ.LJ(1);
                                c0wud.getClass();
                                C0WUD.LIZIZ();
                            }
                        }
                    });
                    CompoundButton compoundButton11 = (CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.frs);
                    if (DebugHelper.LIZIZ() == 2) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    compoundButton11.setChecked(z12);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(compoundButton11, new CompoundButton.OnCheckedChangeListener() { // from class: X.0WUN
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton12, boolean z17) {
                            if (z17) {
                                DebugHelper.LJIIL = 2;
                                C12QL.LIZ.LJ(2);
                                c0wud.getClass();
                                C0WUD.LIZIZ();
                            }
                        }
                    });
                }
                CompoundButton compoundButton12 = (CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.fro);
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity2) == 0) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                compoundButton12.setChecked(z13);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(compoundButton12, new CompoundButton.OnCheckedChangeListener() { // from class: X.0WUF
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton13, boolean z17) {
                        if (z17) {
                            C0WUJ.LIZ(0, "landscape");
                            c0wud.LIZ(activity2, viewInflate2);
                            c0wud.LIZ.invoke();
                        }
                    }
                });
                CompoundButton compoundButton13 = (CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.frp);
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity2) == 11) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                compoundButton13.setChecked(z14);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(compoundButton13, new CompoundButton.OnCheckedChangeListener() { // from class: X.0WUE
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton14, boolean z17) {
                        if (z17) {
                            C0WUJ.LIZ(11, "landscape_sensor");
                            c0wud.LIZ(activity2, viewInflate2);
                            c0wud.LIZ.invoke();
                        }
                    }
                });
                CompoundButton compoundButton14 = (CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.fr0);
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity2) == 1) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                compoundButton14.setChecked(z15);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(compoundButton14, new CompoundButton.OnCheckedChangeListener() { // from class: X.0WUG
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton15, boolean z17) {
                        if (z17) {
                            C0WUJ.LIZ(1, "portrait");
                            c0wud.LIZ(activity2, viewInflate2);
                            c0wud.LIZ.invoke();
                        }
                    }
                });
                CompoundButton compoundButton15 = (CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.fr1);
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity2) != 10) {
                    z16 = false;
                }
                compoundButton15.setChecked(z16);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(compoundButton15, new CompoundButton.OnCheckedChangeListener() { // from class: X.0WUH
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton16, boolean z17) {
                        if (z17) {
                            C0WUJ.LIZ(10, "full_sensor");
                            c0wud.LIZ(activity2, viewInflate2);
                            c0wud.LIZ.invoke();
                        }
                    }
                });
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.fq7), new ACListenerS43S0100000_6(activity2, 472));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.fq8), new ACListenerS43S0100000_6(activity2, 473));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.fq9), new ACListenerS43S0100000_6(activity2, 474));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.fq__res_0x7f0a2966), new ACListenerS43S0100000_6(activity2, 476));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(debugPanelManager$initView$9.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.debugBall.DebugPanelManager$initView$9", "com_ss_android_ugc_aweme_hamlet_impl_debugBall_DebugPanelManager$initView$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        C12QL.LIZ("getRoomData", null, new VBridgeCallback() { // from class: X.05HE
            @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback
            public final void onFailed(int i5, String str2) {
            }

            @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback
            public final void onTimeout() {
            }

            @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback
            public final void onSuccess(JSONObject jSONObject) {
                String strOptString;
                String str2 = null;
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("sec_uid");
                } else {
                    strOptString = null;
                }
                if (StringExtKt.isNotNullOrEmpty(strOptString)) {
                    str2 = strOptString;
                } else {
                    DebugHelper.LIZ();
                }
                View view = this.LIZ.LJIIJ;
                if (view != null) {
                    view.setEnabled(StringExtKt.isNotNullOrEmpty(str2));
                }
                View view2 = this.LIZ.LJIIJ;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS258S0000000_2(activity, str2, 9));
                }
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.frd);
        this.LJIIJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
            DebugHelper.LIZ();
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.setEnabled(StringExtKt.isNotNullOrEmpty(null));
        }
        CheckBox checkBox = (CheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fq1);
        this.LJIILL = checkBox;
        if (checkBox != null) {
            ISCXGameProxy iSCXGameProxyLIZIZ = C12R8.LIZIZ();
            if (iSCXGameProxyLIZIZ != null) {
                zLJIIIZ = iSCXGameProxyLIZIZ.LJIIIZ();
            } else {
                zLJIIIZ = true;
            }
            checkBox.setChecked(zLJIIIZ);
        }
        CheckBox checkBox2 = this.LJIILL;
        if (checkBox2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(checkBox2, new CompoundButton.OnCheckedChangeListener() { // from class: X.12R5
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                    Boolean boolValueOf;
                    ISCXGameProxy iSCXGameProxyLIZIZ2 = C12R8.LIZIZ();
                    if (iSCXGameProxyLIZIZ2 != null) {
                        iSCXGameProxyLIZIZ2.LJIJJLI(z3);
                    }
                    DebugPanelManager debugPanelManager = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("游戏声音是否开启：");
                    ISCXGameProxy iSCXGameProxyLIZIZ3 = C12R8.LIZIZ();
                    if (iSCXGameProxyLIZIZ3 != null) {
                        boolValueOf = Boolean.valueOf(iSCXGameProxyLIZIZ3.LJIIIZ());
                    } else {
                        boolValueOf = null;
                    }
                    sb.append(boolValueOf);
                    String strRelease = StringBuilderCache.release(sb);
                    debugPanelManager.getClass();
                    DebugPanelManager.LJIILL(strRelease);
                }
            });
        }
        this.LJIIL = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fq__res_0x7f0a2969);
        this.LJIILIIL = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fq0);
        this.LJIILJJIL = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fq5);
        Button button = this.LJIIL;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.hamlet.impl.debugBall.DebugPanelManager$initRtcView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, DebugPanelManager$initRtcView$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(DebugPanelManager$initRtcView$1 debugPanelManager$initRtcView$1, View view) {
                    String simpleName;
                    debugPanelManager$initRtcView$1.getClass();
                    if (HamletWorldRtcMgr.LJIIJ()) {
                        debugPanelManager$initRtcView$1.a.LJIIZILJ(activity);
                    } else {
                        C12TL.LJ(activity, "开始加载hamlet_mars_plugin插件", new DuxToastCenterLocation(0, 0));
                        HamletWorldRtcMgr.LJIILIIL(new ALambdaS545S0200000_20(debugPanelManager$initRtcView$1.a, activity, 62));
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(debugPanelManager$initRtcView$1.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.debugBall.DebugPanelManager$initRtcView$1", "com_ss_android_ugc_aweme_hamlet_impl_debugBall_DebugPanelManager$initRtcView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        Button button2 = this.LJIILIIL;
        if (button2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, new ACListenerS33S0200000_20(activity, this, 66));
        }
        Button button3 = this.LJIILJJIL;
        if (button3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button3, new ACListenerS43S0100000_6(this, 471));
        }
        LJIJJ();
        this.LJIIZILJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fr4);
        this.LJIJI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.frl);
        this.LJIJJLI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fri);
        this.LJIJJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fr5);
        this.LJIJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.frj);
        C12RH c12rhLIZIZ = C12RG.LIZIZ("memory_main");
        if (c12rhLIZIZ != null) {
            c12rhLIZIZ.LIZJ(new ALambdaS1024S0100000_39(this, 8));
        }
        C12RH c12rhLIZIZ2 = C12RG.LIZIZ("fps");
        if (c12rhLIZIZ2 != null) {
            c12rhLIZIZ2.LIZJ(new ALambdaS1006S0100000_20(this, 2));
        }
        if (!C12R8.LJIIJ()) {
            TextView textView = this.LJIJJ;
            if (textView != null) {
                textView.setVisibility(0);
            }
            C12RH c12rhLIZIZ3 = C12RG.LIZIZ("memory_unity");
            if (c12rhLIZIZ3 != null) {
                c12rhLIZIZ3.LIZJ(new ALambdaS1006S0100000_20(this, 3));
            }
        } else {
            TextView textView2 = this.LJIJJ;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        }
        TextView textView3 = this.LJIIZILJ;
        if (textView3 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("系统内存：\r");
            sb.append(C0HF5.LIZIZ() / 1048576);
            sb.append("MB");
            textView3.setText(StringBuilderCache.release(sb));
        }
        TextView textView4 = this.LJIJ;
        if (textView4 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("剩余内存：\r");
            sb2.append(C0HF5.LIZ());
            sb2.append("MB");
            textView4.setText(StringBuilderCache.release(sb2));
        }
        TextView textView5 = this.LJIJI;
        if (textView5 != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Main内存：\r");
            sb3.append(C0WUC.LJFF);
            sb3.append("MB");
            textView5.setText(StringBuilderCache.release(sb3));
        }
        TextView textView6 = this.LJIJJ;
        if (textView6 != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("SC内存：\r");
            sb4.append(C0WUC.LJI);
            sb4.append("MB");
            textView6.setText(StringBuilderCache.release(sb4));
        }
        TextView textView7 = this.LJIJJLI;
        if (textView7 != null) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("FPS：\r");
            sb5.append(C0WUC.LJII);
            textView7.setText(StringBuilderCache.release(sb5));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fq6);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, new View.OnClickListener() { // from class: X.06Td
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1654606Td.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1654606Td viewOnClickListenerC1654606Td, View view) {
                    String simpleName;
                    viewOnClickListenerC1654606Td.getClass();
                    HamletServiceImpl.LIZLLL().LIZJ();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb6 = new StringBuilder();
                            sb6.append(System.currentTimeMillis());
                            sb6.append(",2,");
                            sb6.append(viewOnClickListenerC1654606Td.toString());
                            sb6.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb6.append(simpleName);
                            sb6.append(',');
                            sb6.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb6.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.debugBall.DebugPanelManager$initIMView$1", "com_ss_android_ugc_aweme_hamlet_impl_debugBall_DebugPanelManager$initIMView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        this.LJIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.frf);
        this.LJJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.frg);
        View view = this.LJIL;
        if (view != null) {
            if (C12R8.LJIIJ()) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            view.setVisibility(i2);
        }
        TextView textView8 = this.LJJ;
        if (textView8 != null) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("云游戏分辨率:");
            ISCXGameProxy iSCXGameProxyLIZIZ2 = C12R8.LIZIZ();
            if (iSCXGameProxyLIZIZ2 != null && (jSONObjectLIZLLL = iSCXGameProxyLIZIZ2.LIZLLL()) != null) {
                jSONObjectOptJSONObject = jSONObjectLIZLLL.optJSONObject("currentResolution");
            } else {
                jSONObjectOptJSONObject = null;
            }
            sb6.append(jSONObjectOptJSONObject);
            textView8.setText(StringBuilderCache.release(sb6));
        }
        C437800GzP.LIZ.getClass();
        Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(activity, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        Intrinsics.checkNotNull(intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver);
        int intExtra = (intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("level", -1) * 100) / intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("scale", -1);
        int intExtra2 = intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("status", -1);
        if (intExtra2 != 2 && intExtra2 != 5) {
            z2 = false;
        } else {
            z2 = true;
        }
        Pair pair = new Pair(Integer.valueOf(intExtra), Boolean.valueOf(z2));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("battery level:");
        sb7.append(((Number) pair.getFirst()).intValue());
        LJIILL(StringBuilderCache.release(sb7));
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("is_charging:");
        sb8.append(((Boolean) pair.getSecond()).booleanValue());
        LJIILL(StringBuilderCache.release(sb8));
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("network_type:");
        if (NetworkStateManager.getInstance().LIZJ()) {
            str = "wifi";
        } else if (!NetworkStateManager.getInstance().LIZ()) {
            str = "none";
        } else {
            str = "cellular";
        }
        sb9.append(str);
        LJIILL(StringBuilderCache.release(sb9));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fq2);
        if (C12R8.LJIIJ()) {
            i = 8;
        } else {
            i = 0;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10.setVisibility(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, new View.OnClickListener() { // from class: X.0BC2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws JSONException {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, C0BC2.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(C0BC2 c0bc2, View view2) throws JSONException {
                String simpleName;
                c0bc2.getClass();
                ISCXGameProxy iSCXGameProxyLIZIZ3 = C12R8.LIZIZ();
                if (iSCXGameProxyLIZIZ3 != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("cmd", "crash");
                    iSCXGameProxyLIZIZ3.LJIJJ(jSONObject);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb10 = new StringBuilder();
                        sb10.append(System.currentTimeMillis());
                        sb10.append(",2,");
                        sb10.append(c0bc2.toString());
                        sb10.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb10.append(simpleName);
                        sb10.append(',');
                        sb10.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb10.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.debugBall.DebugPanelManager$initView$13", "com_ss_android_ugc_aweme_hamlet_impl_debugBall_DebugPanelManager$initView$13_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fq3);
        if (C12R8.LJIIJ()) {
            i4 = 8;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11.setVisibility(i4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, new View.OnClickListener() { // from class: X.0BC1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws JSONException {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, C0BC1.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(C0BC1 c0bc1, View view2) throws JSONException {
                String simpleName;
                c0bc1.getClass();
                ISCXGameProxy iSCXGameProxyLIZIZ3 = C12R8.LIZIZ();
                if (iSCXGameProxyLIZIZ3 != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("cmd", BgAudioManagerClient.API_CALLBACK_EXCEPTION);
                    iSCXGameProxyLIZIZ3.LJIJJ(jSONObject);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb10 = new StringBuilder();
                        sb10.append(System.currentTimeMillis());
                        sb10.append(",2,");
                        sb10.append(c0bc1.toString());
                        sb10.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb10.append(simpleName);
                        sb10.append(',');
                        sb10.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb10.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.debugBall.DebugPanelManager$initView$15", "com_ss_android_ugc_aweme_hamlet_impl_debugBall_DebugPanelManager$initView$15_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        LJIJ();
        LJIJI();
        LJIJJ();
        this.LIZ = true;
    }

    @Override // X.C12UB
    public final void LIZIZ(String str, String userId, boolean z) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Rtc onUserEnableLocalAudio：");
        sb.append(str);
        sb.append(',');
        sb.append(userId);
        sb.append(", ");
        sb.append(z);
        LJIILL(StringBuilderCache.release(sb));
        LJIJJ();
    }

    @Override // X.C12UP
    public final void LIZLLL(String str, String userId, boolean z) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Rtc onUserMuteAudio：");
        sb.append(str);
        sb.append(',');
        sb.append(userId);
        sb.append(", ");
        sb.append(z);
        LJIILL(StringBuilderCache.release(sb));
    }

    @Override // X.C12UB
    public final void LJI(int i, String str, String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Rtc onFirstRemoteAudioFrame：");
        sb.append(str);
        sb.append(',');
        sb.append(userId);
        sb.append(", ");
        sb.append(i);
        LJIILL(StringBuilderCache.release(sb));
    }

    @Override // X.C12UP
    public final void LJIIIIZZ(int i, String str, String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Rtc onUserLeave：");
        sb.append(str);
        sb.append(',');
        sb.append(userId);
        sb.append(", ");
        sb.append(i);
        LJIILL(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1775540wCD
    public void onRecordEvent(String str, String str2, JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("正在录制，event：");
        sb.append(str);
        sb.append(", message:");
        sb.append(str2);
        sb.append(", data:");
        sb.append(jSONObject);
        LJIILL(StringBuilderCache.release(sb));
    }

    public final void LJIILJJIL(FragmentActivity fragmentActivity, View view, boolean z) {
        C12RH c12rhLIZIZ;
        WindowManager windowManager = fragmentActivity.getWindowManager();
        if (windowManager != null) {
            WindowViewHook.onWindowViewRemoved(new Object[]{view});
            windowManager.removeView(view);
        }
        if (z) {
            C0WUC.LIZ.LIZJ(fragmentActivity, false);
        }
        this.LJIIJJI = null;
        C19762912Dw.LJ(this);
        if (HamletWorldRtcMgr.LJIIIZ()) {
            C12U8.LIZ.removeEngineEventCallback(this);
        } else {
            Hive.INSTANCE.getClass();
            IHamletRtcWrapper iHamletRtcWrapper = (IHamletRtcWrapper) Hive.LIZIZ(IHamletRtcWrapper.class);
            if (iHamletRtcWrapper != null) {
                iHamletRtcWrapper.removeEngineEventCallback(this);
            } else {
                LogUtil.LIZIZ("HamletWorldRtcImpl", "removeEngineEventCallback rtcWrapper is null");
            }
        }
        if (HamletWorldRtcMgr.LJIIIZ()) {
            C12U8.LIZ.removeRtcRoomEventCallback(this);
        } else {
            Hive.INSTANCE.getClass();
            IHamletRtcWrapper iHamletRtcWrapper2 = (IHamletRtcWrapper) Hive.LIZIZ(IHamletRtcWrapper.class);
            if (iHamletRtcWrapper2 != null) {
                iHamletRtcWrapper2.removeRtcRoomEventCallback(this);
            } else {
                LogUtil.LIZIZ("HamletWorldRtcImpl", "removeRtcRoomEventCallback rtcWrapper is null");
            }
        }
        C12RJ.LIZIZ = null;
        C12RH c12rhLIZIZ2 = C12RG.LIZIZ("memory_main");
        if (c12rhLIZIZ2 != null) {
            c12rhLIZIZ2.LIZJ(null);
        }
        C12RH c12rhLIZIZ3 = C12RG.LIZIZ("fps");
        if (c12rhLIZIZ3 != null) {
            c12rhLIZIZ3.LIZJ(null);
        }
        if (!C12R8.LJIIJ() && (c12rhLIZIZ = C12RG.LIZIZ("memory_unity")) != null) {
            c12rhLIZIZ.LIZJ(null);
        }
        this.LIZ = false;
    }

    @Override // X.C12UP
    public final void LJ(int i, int i2, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Rtc onNetworkQuality：");
        sb.append(str);
        sb.append(',');
        sb.append(str2);
        sb.append(", ");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        LJIILL(StringBuilderCache.release(sb));
    }

    @Override // X.C12UP
    public final void LJIIIZ(int i, int i2, String channelId, String userId) {
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Rtc onChannelStateChanged：");
        sb.append(channelId);
        sb.append(", ");
        sb.append(userId);
        sb.append(", ");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        LJIILL(StringBuilderCache.release(sb));
        LJIJJ();
    }

    @Override // X.C12UB
    public final void LJFF(int i, int i2, int i3, int i4, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Rtc onAudioVolumeIndication：");
        sb.append(str);
        sb.append(',');
        sb.append(str2);
        sb.append(", ");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        sb.append(", ");
        sb.append(i3);
        sb.append(", ");
        sb.append(i4);
        LJIILL(StringBuilderCache.release(sb));
    }
}
