package com.bytedance.android.xr.fusion;

import X.AbstractC1814990xDq;
import X.C02XK;
import X.C02XM;
import X.C08GT;
import X.C0OA2;
import X.C0URW;
import X.C1442905e4;
import X.C1541590q6s;
import X.C1811890x8q;
import X.C1812070x98;
import X.C1812400x9f;
import X.C1812420x9h;
import X.C1812620xA1;
import X.C1813490xBQ;
import X.C1813510xBS;
import X.C1813540xBV;
import X.C1813570xBY;
import X.C1813610xBc;
import X.C1814110xCQ;
import X.C1814120xCR;
import X.C1814390xCs;
import X.C1815710xF0;
import X.C1816190xFm;
import X.C1816900xGv;
import X.C1817110xHG;
import X.C1822360xPj;
import X.C1822560xQ3;
import X.C1822580xQ5;
import X.C1822620xQ9;
import X.C1826506yq;
import X.C1828640xZr;
import X.C1865690yXc;
import X.C776050UPo;
import X.C782530Ug4;
import X.C837050Wlo;
import X.C837080Wlr;
import X.C837090Wls;
import X.C837100Wlt;
import X.InterfaceC1811530x8G;
import X.InterfaceC1811970x8y;
import X.InterfaceC1813140xAr;
import X.InterfaceC1813980xCD;
import X.InterfaceC1816800xGl;
import X.InterfaceC1818620xJh;
import X.InterfaceC1823580xRh;
import Y.ACListenerS73S0100000_36;
import Y.AObjectS173S0100000_36;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.ab.SettingsAcceptButtonFix;
import com.bytedance.android.xr.business.ab.SettingsCallBtnSizeConfig;
import com.bytedance.android.xr.business.ab.XrAudioOutputSwitch;
import com.bytedance.android.xr.business.ab.XrBeautyTipsExp;
import com.bytedance.android.xr.business.ab.XrCallLayoutOpt;
import com.bytedance.android.xr.business.ab.XrClearInnerPush;
import com.bytedance.android.xr.business.ab.XrEffectIconOpt;
import com.bytedance.android.xr.business.event.interceptor.XrtcCommonParamInterceptor;
import com.bytedance.android.xr.business.helper.info.XrDebugInfoType;
import com.bytedance.android.xr.business.helper.info.XrDebugInfoView;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.fusion.AvCallPanelContainer;
import com.bytedance.android.xr.fusion.FusionFeatureManager;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.fusion.view.ChatBottomBtnPanel;
import com.bytedance.android.xr.group.room.RoomRole;
import com.bytedance.android.xr.group.room.RoomUpdateReason;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.settings.XrConfigFetchImpl;
import com.bytedance.android.xr.impl.view.XrtcViewScene;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.ringtone.XrRingToneInfo;
import com.bytedance.android.xr.ringtone.view.XrRingToneTipView;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xr.utils.SystemInteractManager;
import com.bytedance.android.xr.utils.XrViewUtils;
import com.bytedance.android.xr.widget.OvalClipImageView;
import com.bytedance.android.xr.xrsdk_api.model.CallType;
import com.bytedance.android.xr.xrsdk_api.model.EBizInfo;
import com.bytedance.android.xr.xrsdk_api.model.RingToneInfoData;
import com.bytedance.android.xr.xrsdk_api.model.XrParticipantFeature;
import com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.avatar.DuxAvatarQueueViewV2WithClip;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.BaseViewService;
import com.bytedance.ies.bullet.service.base.IErrorView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.ILoadingView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.rocket.android.rtc.ui.chat.middle.ChatRoomInviteFriendView;
import com.rocket.android.rtc.ui.chat.middle.LightSweepTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.zoom.XrPageZoomLargeExp;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS212S1100000_36;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class AvCallPanelContainer implements InterfaceC1811530x8G {
    public static final /* synthetic */ int LJJZZIII = 0;
    public final Context LIZ;
    public final LifecycleOwner LIZIZ;
    public final String LIZJ;
    public final XrRoomInfo LIZLLL;
    public View LJ;
    public C1811890x8q LJFF;
    public XrRoomInfo LJI;
    public C0OA2 LJII;
    public View LJIIIIZZ;
    public View LJIIIZ;
    public View LJIIJ;
    public View LJIIJJI;
    public View LJIIL;
    public View LJIILIIL;
    public LightSweepTextView LJIILJJIL;
    public ChatRoomInviteFriendView LJIILL;
    public TextView LJIILLIIL;
    public View LJIIZILJ;
    public OvalClipImageView LJIJ;
    public AppCompatTextView LJIJI;
    public TextView LJIJJ;
    public View LJIJJLI;
    public OvalClipImageView LJIL;
    public AppCompatTextView LJJ;
    public TextView LJJI;
    public final Map<Integer, View> LJJIFFI;
    public ViewGroup LJJII;
    public ChatBottomBtnPanel LJJIII;
    public C782530Ug4 LJJIIJ;
    public DuxAvatarQueueViewV2WithClip LJJIIJZLJL;
    public ImageView LJJIIZ;
    public TextView LJJIIZI;
    public ImageView LJJIJ;
    public TextView LJJIJIIJI;
    public View LJJIJIIJIL;
    public ImageView LJJIJIL;
    public TextView LJJIJL;
    public View LJJIJLIJ;
    public View LJJIL;
    public TextView LJJIZ;
    public TextView LJJJ;
    public LinearLayout LJJJI;
    public View LJJJIL;
    public TextView LJJJJ;
    public View LJJJJI;
    public View LJJJJIZL;
    public View LJJJJJ;
    public TextView LJJJJJL;
    public ImageView LJJJJL;
    public LottieAnimationView LJJJJLI;
    public FrameLayout LJJJJLL;
    public View LJJJJZ;
    public TextView LJJJJZI;
    public SimpleDraweeView LJJJLIIL;
    public C0OA2 LJJJLL;
    public Animator LJJJLZIJ;
    public boolean LJJJZ;
    public XrDebugInfoView LJJL;
    public ViewStub LJJLI;
    public boolean LJJLIIIIJ;
    public View LJJLIIIJ;
    public ImageView LJJLIIIJILLIZJL;
    public XrRingToneTipView LJJLIIIJJI;
    public FrameLayout LJJLIIIJJIZ;
    public BulletContainerView LJJLIIIJL;
    public View LJJLIIIJLJLI;
    public FrameLayout LJJLIIIJLLLLLLLZ;
    public BulletContainerView LJJLIIJ;
    public final C1813490xBQ LJJLIL;
    public final Lazy LJJLJ;
    public final C1812400x9f LJJLJLI;
    public final AvCallPanelContainer$stateCallback$1 LJJLL;
    public final C1812420x9h LJJZ;
    public boolean LJJZZI;

    public final void LIZLLL(ViewGroup rootView, Intent intent) {
        int i;
        boolean z;
        XrRoomInfo xrRoomInfo;
        XrRoomInfo xrRoomInfo2;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        ServerRoomParticipant serverRoomParticipantLJIIJ;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ2;
        XrEvnModel xrEvnModel;
        AwemeCallExtraParam.CustomerCallParams customerCallParams;
        XrRoomInfo xrRoomInfo3;
        LifecycleCoroutineScope lifecycleScope;
        int iCoerceAtMost;
        FusionFeatureManager fusionFeatureManagerLJIIJJI;
        FusionFeatureManager fusionFeatureManagerLJIIJJI2;
        ServerRoomParticipant serverRoomParticipantLJIIJ2;
        AbstractC1814990xDq abstractC1814990xDq;
        View diggView;
        XrEvnModel xrEvnModel2;
        XrEvnModel xrEvnModel3;
        AwemeCallExtraParam.CustomerCallParams customerCallParams2;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(intent, "intent");
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        this.LJI = C1817110xHG.LIZJ(this.LIZJ);
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("attach. bizAction = ");
        XrRoomInfo xrRoomInfo4 = this.LJI;
        sb.append(((xrRoomInfo4 == null || (xrEvnModel3 = xrRoomInfo4.LJI) == null || (customerCallParams2 = xrEvnModel3.getCustomerCallParams()) == null) ? null : customerCallParams2.getImSchema()) != null);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallPanelContainer", StringBuilderCache.release(sb), 1);
        C1828640xZr c1828640xZr = XrPageZoomLargeExp.LIZ;
        View viewLIZ = C1822580xQ5.LIZ(XrPageZoomLargeExp.LIZIZ(this.LIZ), R.layout.__res_0x7f0d454f, XrtcViewScene.VOIP_COMPONENT);
        Intrinsics.checkNotNullParameter(viewLIZ, "<set-?>");
        this.LJ = viewLIZ;
        rootView.addView(LJIIZILJ());
        XrRoomInfo xrRoomInfo5 = this.LJI;
        this.LJJLIIIIJ = !((xrRoomInfo5 == null || (xrEvnModel2 = xrRoomInfo5.LJI) == null || !xrEvnModel2.isFeedShareCall()) ? false : true);
        this.LJJJZ = intent.getBooleanExtra("av_call_is_auto_accept", false);
        boolean booleanExtra = intent.getBooleanExtra("chat_room_from_window", false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id._5dh_res_0x7f0acb87);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIIIIZZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id._5dg_res_0x7f0acb86);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJIIIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJJLIIIJJI = (XrRingToneTipView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.v_g_res_0x7f0a920a);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.i_0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJIIJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.i_1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJIIJJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.dmq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJIIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.pbu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.LJIILIIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id._1ld_res_0x7f0ab38a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.LJIILJJIL = (LightSweepTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.wlv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.LJIILL = (ChatRoomInviteFriendView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        LightSweepTextView lightSweepTextView = this.LJIILJJIL;
        if (lightSweepTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("waitFriendTextView");
            lightSweepTextView = null;
        }
        lightSweepTextView.setVisibility(8);
        ChatRoomInviteFriendView chatRoomInviteFriendView = this.LJIILL;
        if (chatRoomInviteFriendView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inviteFriendView");
            chatRoomInviteFriendView = null;
        }
        chatRoomInviteFriendView.setVisibility(8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id._1ua_res_0x7f0ab4f5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.LJIILLIIL = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.itz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.LJJII = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.pbs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.LJJJI = linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id._1jb_res_0x7f0ab337);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.LJJJIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        LIZ(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id._1h__res_0x7f0ab30c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.LJJJJ = textView;
        LIZ(this, textView);
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.wov), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.f1l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.LJJLIIIJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        LIZ(this, LJIIJJI());
        this.LJJLIIIJILLIZJL = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.mg3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.l60);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.LJJJJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        LIZ(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.ic7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        this.LJJJJJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        LIZ(this, LJIILJJIL());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.ic9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
        Intrinsics.checkNotNullParameter(textView2, "<set-?>");
        this.LJJJJJL = textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.ic5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18;
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.LJJJJL = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.ic8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "findViewById(...)");
        LottieAnimationView lottieAnimationView = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19;
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<set-?>");
        this.LJJJJLI = lottieAnimationView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.ic6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20;
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.LJJJJLL = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.hjf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21, "findViewById(...)");
        this.LJJJJIZL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21;
        LIZ(this, LJIIL());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.jqq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22, "findViewById(...)");
        this.LJJJJZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22;
        LIZ(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.jqs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23, "findViewById(...)");
        TextView textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23;
        Intrinsics.checkNotNullParameter(textView3, "<set-?>");
        this.LJJJJZI = textView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.jql);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24, "findViewById(...)");
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24;
        Intrinsics.checkNotNullParameter(simpleDraweeView, "<set-?>");
        this.LJJJLIIL = simpleDraweeView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id._4bb_res_0x7f0ac4df);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25, "findViewById(...)");
        this.LJIJJLI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id._3qj_res_0x7f0ac0f9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26, "findViewById(...)");
        this.LJIL = (OvalClipImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id._3u__res_0x7f0ac1b7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27, "findViewById(...)");
        this.LJJ = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.jk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28, "findViewById(...)");
        this.LJJI = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28;
        this.LJJLI = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.fp7);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.fkg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29, "findViewById(...)");
        this.LJJLIIIJLJLI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id._4ba_res_0x7f0ac4de);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30, "findViewById(...)");
        this.LJIIZILJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id._3qi_res_0x7f0ac0f8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31, "findViewById(...)");
        this.LJIJ = (OvalClipImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id._3u__res_0x7f0ac1b6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32, "findViewById(...)");
        this.LJIJI = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id._4c3_res_0x7f0ac524);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33, "findViewById(...)");
        this.LJIJJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33;
        if (XrCallLayoutOpt.LIZ()) {
            this.LJJIJIIJIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.hpx);
            this.LJJIJIL = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.hpw);
            this.LJJIJL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.hpy);
            View view = this.LJJIJIIJIL;
            if (view != null) {
                LIZ(this, view);
            }
            this.LJJIJLIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.qo);
            this.LJJIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.qn);
            this.LJJIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.qp);
            View view2 = this.LJJIJLIJ;
            if (view2 != null) {
                LIZ(this, view2);
            }
            this.LJJIII = (ChatBottomBtnPanel) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.b3m);
            LJIIIZ().setVisibility(8);
            this.LJJIIZI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id._1i__res_0x7f0ab333);
            this.LJJIIZ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.hjg);
            this.LJJIJ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.fkh);
            this.LJJIJIIJI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id._1jr_res_0x7f0ab347);
            this.LJJJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id._1i5_res_0x7f0ab32d);
        }
        this.LJJIIJZLJL = (DuxAvatarQueueViewV2WithClip) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.m_j);
        XrRingToneTipView xrRingToneTipView = this.LJJLIIIJJI;
        if (xrRingToneTipView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(xrRingToneTipView, new ACListenerS73S0100000_36(this, 3));
        }
        XrRingToneTipView xrRingToneTipView2 = this.LJJLIIIJJI;
        if (xrRingToneTipView2 != null && (diggView = xrRingToneTipView2.getDiggView()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(diggView, new ACListenerS73S0100000_36(this, 5));
        }
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallPanelContainer", "initForState.", 1);
        XrRoomInfo xrRoomInfo6 = this.LJI;
        if ((xrRoomInfo6 != null ? xrRoomInfo6.LIZ : null) == RoomRole.CALLEE && xrRoomInfo6 != null && (abstractC1814990xDq = xrRoomInfo6.LJJIIZ) != null && abstractC1814990xDq.LJI()) {
            LJJIIJZLJL();
        }
        if (XrCallLayoutOpt.LIZ()) {
            final C782530Ug4 c782530Ug4 = new C782530Ug4(this.LIZ, LJIIZILJ(), this.LJI);
            this.LJJIIJ = c782530Ug4;
            ArrayList arrayList = new ArrayList();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ArrayList arrayList2 = new ArrayList();
            XrRoomInfo xrRoomInfo7 = c782530Ug4.LIZJ;
            XrParticipantFeature enableConfigMap = (xrRoomInfo7 == null || (serverRoomParticipantLJIIJ2 = xrRoomInfo7.LJIIJ()) == null) ? null : serverRoomParticipantLJIIJ2.getEnableConfigMap();
            if (XrAudioOutputSwitch.LIZ()) {
                arrayList2.add(new C837100Wlt(10, R.drawable.__res_0x7f087530, R.string.__res_0x7f11b9f0, 0, 24));
            } else {
                arrayList2.add(new C837100Wlt(4, R.drawable.__res_0x7f087529, R.string.__res_0x7f11bb5c, 0, 24));
            }
            int i2 = 0;
            arrayList2.add(new C837100Wlt(3, R.drawable.__res_0x7f087526, R.string.__res_0x7f11bae7, 0, 24));
            i = 2;
            arrayList2.add(new C837100Wlt(2, R.drawable.__res_0x7f087525, R.string.__res_0x7f11ba08, 0, 24));
            arrayList2.add(new C837100Wlt(1, R.drawable.__res_0x7f087557, R.string.__res_0x7f11bb1e, 0, 24));
            if (enableConfigMap != null && !enableConfigMap.hideItem(enableConfigMap.getMakeupPanel())) {
                XrRoomInfo xrRoomInfo8 = c782530Ug4.LIZJ;
                boolean z2 = (xrRoomInfo8 == null || xrRoomInfo8.LJJIIJ() || c782530Ug4.LIZJ.LJJIII() || !c782530Ug4.LIZJ.LJIIIZ().LIZLLL()) ? false : true;
                if (XrBeautyTipsExp.LIZ() && C1815710xF0.LIZJ.LIZ().getBoolean("xr_beauty_new_version_tips", true) && z2) {
                    i2 = R.layout.__res_0x7f0d451d;
                    C1815710xF0.LIZJ.LIZ().LIZ(Boolean.FALSE, "xr_beauty_new_version_tips");
                    TimonTransmit.android_view_View_postDelayed(c782530Ug4.LIZIZ, new Runnable() { // from class: X.0UZ7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34;
                            View view3 = (View) ((LinkedHashMap) c782530Ug4.LIZLLL).get(5);
                            if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._5dj_res_0x7f0acb89)) != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34.setVisibility(8);
                            }
                        }
                    }, 5000L);
                }
                arrayList2.add(new C837100Wlt(5, R.drawable.__res_0x7f087556, R.string.__res_0x7f11b9f4, i2, 16));
            }
            if (XrCallLayoutOpt.LIZ()) {
                arrayList2.add(new C837100Wlt(9, R.drawable.__res_0x7f08752c, R.string.__res_0x7f11ba7c, 0, 24));
                arrayList2.add(new C837100Wlt(8, R.drawable.__res_0x7f08752e, R.string.__res_0x7f11bab7, 0, 24));
            }
            C1813510xBS.LIZ.getClass();
            XQContextImpl.LJIIIIZZ().isDebugMode();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                C837100Wlt c837100Wlt = (C837100Wlt) it.next();
                C837090Wls c837090Wls = C837080Wlr.c;
                Context context = c782530Ug4.LIZ;
                c837090Wls.getClass();
                C837080Wlr c837080WlrLIZ = C837090Wls.LIZ(context, c837100Wlt);
                arrayList.add(c837080WlrLIZ);
                linkedHashMap.put(Integer.valueOf(c837100Wlt.LIZ), c837080WlrLIZ);
            }
            ((LinkedHashMap) c782530Ug4.LIZLLL).clear();
            c782530Ug4.LIZLLL.putAll(linkedHashMap);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c782530Ug4.LJ);
            ViewGroup viewGroup = c782530Ug4.LJ;
            Context context2 = c782530Ug4.LIZ;
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
            C837050Wlo c837050Wlo = new C837050Wlo(viewGroup, arrayList, (Activity) context2);
            c837050Wlo.LIZ();
            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initRightToolItemPanel, isFromFloatWindow=");
            sb2.append(booleanExtra);
            sb2.append(", currentRoomInfo?.isHost()=");
            XrRoomInfo xrRoomInfo9 = c782530Ug4.LIZJ;
            sb2.append(xrRoomInfo9 != null ? Boolean.valueOf(xrRoomInfo9.LJJIIZ()) : null);
            xrRtcLogger2.LJI("RightToolbarPanel", StringBuilderCache.release(sb2));
            c837050Wlo.LIZIZ(false);
            ChatBottomBtnPanel chatBottomBtnPanel = this.LJJIII;
            if (chatBottomBtnPanel != null) {
                ArrayList arrayList3 = new ArrayList();
                View view3 = this.LJJIJIIJIL;
                if (view3 != null) {
                    arrayList3.add(new C0URW(view3, 1));
                }
                View view4 = this.LJJIJLIJ;
                if (view4 != null) {
                    arrayList3.add(new C0URW(view4, 2));
                }
                arrayList3.add(new C0URW(LJIIL(), 4));
                arrayList3.add(new C0URW(LJIILJJIL(), 3));
                arrayList3.add(new C0URW(LJIIJ(), 5));
                arrayList3.add(new C0URW(LJIIJJI(), 6));
                XrRoomInfo xrRoomInfo10 = this.LJI;
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    C0URW c0urw = (C0URW) it2.next();
                    arrayList4.add(TuplesKt.to(Integer.valueOf(c0urw.LIZIZ), c0urw.LIZ));
                }
                chatBottomBtnPanel.c = MapsKt__MapsKt.toMap(arrayList4);
                chatBottomBtnPanel.d = xrRoomInfo10;
                chatBottomBtnPanel.a = xrRoomInfo10 != null && xrRoomInfo10.LJJIJL();
                ChatBottomBtnPanel.LJ(chatBottomBtnPanel, false, false, "initPanel", 3);
            }
            ChatBottomBtnPanel chatBottomBtnPanel2 = this.LJJIII;
            if (chatBottomBtnPanel2 != null) {
                LifecycleOwner lifecycleOwner = this.LIZIZ;
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                if (XrEffectIconOpt.LIZ()) {
                    XrRoomInfo xrRoomInfo11 = chatBottomBtnPanel2.d;
                    if (xrRoomInfo11 != null && (fusionFeatureManagerLJIIJJI2 = xrRoomInfo11.LJIIJJI()) != null) {
                        fusionFeatureManagerLJIIJJI2.LJI(FusionFeatureManager.FusionFeature.MAKE_UP, lifecycleOwner, new AObjectS173S0100000_36(chatBottomBtnPanel2, 4));
                    }
                    XrRoomInfo xrRoomInfo12 = chatBottomBtnPanel2.d;
                    if (xrRoomInfo12 != null && (fusionFeatureManagerLJIIJJI = xrRoomInfo12.LJIIJJI()) != null) {
                        fusionFeatureManagerLJIIJJI.LJI(FusionFeatureManager.FusionFeature.CAMERA_OFF, lifecycleOwner, new AObjectS173S0100000_36(chatBottomBtnPanel2, 5));
                    }
                }
            }
            ChatBottomBtnPanel chatBottomBtnPanel3 = this.LJJIII;
            if (chatBottomBtnPanel3 != null) {
                C1822360xPj.LJI(chatBottomBtnPanel3);
            }
            z = false;
        } else {
            ArrayList arrayList5 = new ArrayList();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            ArrayList arrayList6 = new ArrayList();
            XrRoomInfo xrRoomInfo13 = this.LJI;
            XrParticipantFeature enableConfigMap2 = (xrRoomInfo13 == null || (serverRoomParticipantLJIIJ = xrRoomInfo13.LJIIJ()) == null) ? null : serverRoomParticipantLJIIJ.getEnableConfigMap();
            if (XrAudioOutputSwitch.LIZ()) {
                arrayList6.add(new C837100Wlt(10, R.drawable.__res_0x7f087530, R.string.__res_0x7f11b9f0, 0, 24));
            } else {
                arrayList6.add(new C837100Wlt(4, R.drawable.__res_0x7f087529, R.string.__res_0x7f11bb5c, 0, 24));
            }
            int i3 = 0;
            arrayList6.add(new C837100Wlt(3, R.drawable.__res_0x7f087526, R.string.__res_0x7f11bae7, 0, 24));
            i = 2;
            arrayList6.add(new C837100Wlt(2, R.drawable.__res_0x7f087525, R.string.__res_0x7f11ba08, 0, 24));
            arrayList6.add(new C837100Wlt(1, R.drawable.__res_0x7f087557, R.string.__res_0x7f11bb1e, 0, 24));
            if (enableConfigMap2 != null && !enableConfigMap2.hideItem(enableConfigMap2.getMakeupPanel())) {
                XrRoomInfo xrRoomInfo14 = this.LJI;
                boolean z3 = (xrRoomInfo14 == null || xrRoomInfo14.LJJIIJ() || (xrRoomInfo = this.LJI) == null || xrRoomInfo.LJJIII() || (xrRoomInfo2 = this.LJI) == null || (xrCollectDeviceManagerLJIIIZ = xrRoomInfo2.LJIIIZ()) == null || !xrCollectDeviceManagerLJIIIZ.LIZLLL()) ? false : true;
                if (XrBeautyTipsExp.LIZ() && C1815710xF0.LIZJ.LIZ().getBoolean("xr_beauty_new_version_tips", true) && z3) {
                    i3 = R.layout.__res_0x7f0d451d;
                    C1815710xF0.LIZJ.LIZ().LIZ(Boolean.FALSE, "xr_beauty_new_version_tips");
                    TimonTransmit.android_view_View_postDelayed(LJIIZILJ(), new Runnable() { // from class: X.0UZq
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34;
                            View view5 = (View) ((LinkedHashMap) this.a.LJJIFFI).get(5);
                            if (view5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._5dj_res_0x7f0acb89)) != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34.setVisibility(8);
                            }
                        }
                    }, 5000L);
                }
                arrayList6.add(new C837100Wlt(5, R.drawable.__res_0x7f087556, R.string.__res_0x7f11b9f4, i3, 16));
            }
            C1813510xBS.LIZ.getClass();
            XQContextImpl.LJIIIIZZ().isDebugMode();
            Iterator it3 = arrayList6.iterator();
            while (it3.hasNext()) {
                C837100Wlt c837100Wlt2 = (C837100Wlt) it3.next();
                C837090Wls c837090Wls2 = C837080Wlr.c;
                Context context3 = this.LIZ;
                c837090Wls2.getClass();
                C837080Wlr c837080WlrLIZ2 = C837090Wls.LIZ(context3, c837100Wlt2);
                arrayList5.add(c837080WlrLIZ2);
                linkedHashMap2.put(Integer.valueOf(c837100Wlt2.LIZ), c837080WlrLIZ2);
            }
            ((LinkedHashMap) this.LJJIFFI).clear();
            this.LJJIFFI.putAll(linkedHashMap2);
            ViewGroup viewGroup2 = this.LJJII;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightBarView");
                viewGroup2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
            ViewGroup viewGroup3 = this.LJJII;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightBarView");
                viewGroup3 = null;
            }
            Context context4 = this.LIZ;
            Intrinsics.checkNotNull(context4, "null cannot be cast to non-null type android.app.Activity");
            C837050Wlo c837050Wlo2 = new C837050Wlo(viewGroup3, arrayList5, (Activity) context4);
            c837050Wlo2.LIZ();
            XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("initRightToolItemPanel, isFromFloatWindow=");
            sb3.append(booleanExtra);
            sb3.append(", currentRoomInfo?.isHost()=");
            XrRoomInfo xrRoomInfo15 = this.LJI;
            sb3.append(xrRoomInfo15 != null ? Boolean.valueOf(xrRoomInfo15.LJJIIZ()) : null);
            xrRtcLogger3.LJI("AvCallPanelContainer", StringBuilderCache.release(sb3));
            z = false;
            c837050Wlo2.LIZIZ(false);
        }
        if (XrCallLayoutOpt.LIZ()) {
            IMLog.i("xr/guyan, AvCallPanelContainerNew, enlargeBottomBtnSize");
            AhaUtil.Companion.getClass();
            int iLIZ = C1865690yXc.LIZ(((C776050UPo) SettingsCallBtnSizeConfig.LIZIZ.getValue()).LIZ());
            int screenWidth = ScreenUtils.getScreenWidth(this.LIZ);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("xr/guyan, AvCallPanelContainerNew, calculateBtnWidth, screenWidth = ");
            sb4.append(screenWidth);
            sb4.append(", maxScreenWidth = ");
            sb4.append(iLIZ);
            IMLog.i(StringBuilderCache.release(sb4));
            if (screenWidth <= 0 || (iCoerceAtMost = (int) (RangesKt___RangesKt.coerceAtMost(screenWidth, iLIZ) * 0.1846d * 1)) <= 0) {
                IMLog.i("xr/guyan, AvCallPanelContainerNew, enlargeBottomBtnSize2");
            } else {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("xr/guyan, AvCallPanelContainerNew, enlargeBottomBtnSize3 + ");
                sb5.append(iCoerceAtMost);
                IMLog.i(StringBuilderCache.release(sb5));
                ViewExtensionFunctionsKt.updateLayoutSize(iCoerceAtMost, -1, this.LJJIJIIJIL);
                ViewExtensionFunctionsKt.updateLayoutSize(iCoerceAtMost, iCoerceAtMost, this.LJJIJIL);
                ImageView imageView2 = this.LJJIJIL;
                if (imageView2 != null) {
                    imageView2.setImageResource(R.drawable.__res_0x7f087522);
                }
                LJJIL(this.LJJIJL);
                ViewExtensionFunctionsKt.updateLayoutSize(iCoerceAtMost, -1, this.LJJIJLIJ);
                ViewExtensionFunctionsKt.updateLayoutSize(iCoerceAtMost, iCoerceAtMost, this.LJJIL);
                LJJIL(this.LJJIZ);
                ViewExtensionFunctionsKt.updateLayoutSize(iCoerceAtMost, -1, LJIILJJIL());
                ViewExtensionFunctionsKt.updateLayoutSize(iCoerceAtMost, iCoerceAtMost, LJIILIIL());
                ViewExtensionFunctionsKt.updateLayoutSize(iCoerceAtMost, iCoerceAtMost, LJIILL());
                ImageView imageView3 = this.LJJJJL;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedShareImageView");
                    imageView3 = null;
                }
                ViewExtensionFunctionsKt.updateLayoutSize(iCoerceAtMost, iCoerceAtMost, imageView3);
                ImageView imageView4 = this.LJJJJL;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedShareImageView");
                    imageView4 = null;
                }
                imageView4.setImageResource(R.drawable.__res_0x7f087538);
                TextView textView4 = this.LJJJJJL;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedShareTextView");
                    textView4 = null;
                }
                LJJIL(textView4);
                ViewExtensionFunctionsKt.updateLayoutSize(iCoerceAtMost, -1, LJIIL());
                ViewExtensionFunctionsKt.updateLayoutSize(iCoerceAtMost, iCoerceAtMost, this.LJJIIZ);
                ImageView imageView5 = this.LJJIIZ;
                if (imageView5 != null) {
                    imageView5.setImageResource(R.drawable.__res_0x7f087550);
                }
                LJJIL(this.LJJIIZI);
                ViewExtensionFunctionsKt.updateLayoutSize(iCoerceAtMost, -1, LJIIJJI());
                ViewExtensionFunctionsKt.updateLayoutSize(iCoerceAtMost, iCoerceAtMost, this.LJJLIIIJILLIZJL);
                LJJIL(this.LJJJ);
                ViewExtensionFunctionsKt.updateLayoutSize(iCoerceAtMost, -1, LJIIJ());
                ViewExtensionFunctionsKt.updateLayoutSize(iCoerceAtMost, iCoerceAtMost, this.LJJIJ);
                LJJIL(this.LJJIJIIJI);
                XrRoomInfo xrRoomInfo16 = this.LIZLLL;
                if (xrRoomInfo16 != null && xrRoomInfo16.LJJIJL()) {
                    z = true;
                }
                if (XrCallLayoutOpt.LIZ()) {
                    if (z) {
                        LJIILIIL().setBackgroundResource(R.drawable.__res_0x7f08759b);
                        ImageView imageView6 = this.LJJIIZ;
                        if (imageView6 != null) {
                            imageView6.setBackgroundResource(R.drawable.__res_0x7f08759b);
                        }
                    } else {
                        LJIILIIL().setBackgroundResource(R.drawable.__res_0x7f08759a);
                        ImageView imageView7 = this.LJJIIZ;
                        if (imageView7 != null) {
                            imageView7.setBackgroundResource(R.drawable.__res_0x7f08759a);
                        }
                    }
                }
            }
        }
        ViewGroup viewGroup4 = this.LJJII;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightBarView");
            viewGroup4 = null;
        }
        C1826506yq.LIZ(this.LIZ, viewGroup4);
        View view5 = this.LJIIJ;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("floatWindowView");
            view5 = null;
        }
        C1826506yq.LIZ(this.LIZ, view5);
        View view6 = this.LJIIL;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("middleContentView");
            view6 = null;
        }
        C1826506yq.LIZ(this.LIZ, view6);
        if (XrClearInnerPush.LIZJ) {
            C08GT.LIZ(LJIJI(), (int) DuxUnitExtensionKt.LJFF(114));
        } else {
            C1826506yq.LIZ(this.LIZ, LJIJI());
        }
        int screenWidth2 = ScreenUtils.getScreenWidth(this.LIZ);
        if (screenWidth2 == 0 || (ScreenUtils.getFullScreenHeight(this.LIZ) * 1.0f) / screenWidth2 <= 1.7777778f) {
            ViewGroup.LayoutParams layoutParams = LJIIIZ().getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.bottomMargin = (int) C1814110xCQ.LIZ(Float.valueOf(36.0f));
            }
        }
        LJJ();
        LJJIJIL(i);
        View view7 = (View) ((LinkedHashMap) this.LJJIFFI).get(7);
        if (view7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view7, new View.OnClickListener() { // from class: X.05eB
                @Override // android.view.View.OnClickListener
                public final void onClick(View view8) {
                    ViewEventTracker.onViewClick(view8);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view8);
                    } else {
                        OperateMonitor.onClick(view8, ViewOnClickListenerC1443605eB.class.getName());
                        LIZ(this, view8);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1443605eB viewOnClickListenerC1443605eB, View view8) {
                    View viewInflate;
                    AvCallPanelContainer avCallPanelContainer = viewOnClickListenerC1443605eB.a;
                    avCallPanelContainer.getClass();
                    XrRtcLogger xrRtcLogger4 = XrRtcLogger.LIZ;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("showDebugView. showDebugView=");
                    sb6.append(avCallPanelContainer.LJJL);
                    String simpleName = null;
                    C1822560xQ3.LIZLLL(xrRtcLogger4, null, "AvCallPanelContainer", StringBuilderCache.release(sb6), 1);
                    if (avCallPanelContainer.LJJL == null) {
                        ViewStub viewStub = avCallPanelContainer.LJJLI;
                        if (viewStub != null) {
                            viewInflate = viewStub.inflate();
                        } else {
                            viewInflate = null;
                        }
                        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.bytedance.android.xr.business.helper.info.XrDebugInfoView");
                        avCallPanelContainer.LJJL = (XrDebugInfoView) viewInflate;
                    }
                    XrDebugInfoView xrDebugInfoView = avCallPanelContainer.LJJL;
                    if (xrDebugInfoView != null) {
                        xrDebugInfoView.LIZ(XrDebugInfoType.TYPE_ROOM, avCallPanelContainer.LJI);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb7 = new StringBuilder();
                            sb7.append(System.currentTimeMillis());
                            sb7.append(",2,");
                            sb7.append(viewOnClickListenerC1443605eB.toString());
                            sb7.append(',');
                            if (view8 != null) {
                                simpleName = view8.getClass().getSimpleName();
                            }
                            sb7.append(simpleName);
                            sb7.append(',');
                            sb7.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb7.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.x.fus.AvCallPanelContainer$initDebugHelper$1", "com_bytedance_android_xr_fusion_AvCallPanelContainer$initDebugHelper$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        LJIL();
        LJFF();
        if (!XrAudioOutputSwitch.LIZ()) {
            LJI();
        } else {
            XRLiveCoreController.a.getClass();
            LifecycleOwner lifecycleOwner2 = ViewTreeLifecycleOwner.get(rootView);
            if (lifecycleOwner2 != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner2)) != null) {
                BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new AvCallPanelContainer$updateOutputDeviceIcon$1(this, rootView, null), 3, null);
            }
        }
        XrRoomInfo xrRoomInfo17 = this.LJI;
        if (xrRoomInfo17 != null) {
            xrRoomInfo17.LJJJI(this.LJJLL);
        }
        XrRoomInfo xrRoomInfo18 = this.LJI;
        if (xrRoomInfo18 != null && (xrEvnModel = xrRoomInfo18.LJI) != null && (customerCallParams = xrEvnModel.getCustomerCallParams()) != null && customerCallParams.getImSchema() != null && (xrRoomInfo3 = this.LJI) != null) {
            xrRoomInfo3.LJJJ(this.LJJLJLI);
        }
        XrRoomInfo xrRoomInfo19 = this.LJI;
        if (xrRoomInfo19 == null || (xrCollectDeviceManagerLJIIIZ2 = xrRoomInfo19.LJIIIZ()) == null) {
            return;
        }
        xrCollectDeviceManagerLJIIIZ2.LIZ(this.LJJZ, true);
    }

    static {
        new Object() { // from class: X.0xBP
        };
    }

    @Override // X.InterfaceC1811530x8G
    public final C1811890x8q LIZIZ() {
        return LJIJ();
    }

    public final View LJIIIIZZ() {
        if (XrCallLayoutOpt.LIZ()) {
            return this.LJJIII;
        }
        return LJIIIZ();
    }

    public final LinearLayout LJIIIZ() {
        LinearLayout linearLayout = this.LJJJI;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bottomLayout");
        return null;
    }

    public final View LJIIJ() {
        View view = this.LJJLIIIJLJLI;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("customerServiceEntrance");
        return null;
    }

    public final View LJIIJJI() {
        View view = this.LJJLIIIJ;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dialEntryView");
        return null;
    }

    public final View LJIIL() {
        View view = this.LJJJJIZL;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("effectView");
        return null;
    }

    public final FrameLayout LJIILIIL() {
        FrameLayout frameLayout = this.LJJJJLL;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("feedShareImgLayout");
        return null;
    }

    public final View LJIILJJIL() {
        View view = this.LJJJJJ;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("feedShareLayout");
        return null;
    }

    public final LottieAnimationView LJIILL() {
        LottieAnimationView lottieAnimationView = this.LJJJJLI;
        if (lottieAnimationView != null) {
            return lottieAnimationView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("feedShareLottieView");
        return null;
    }

    public final View LJIIZILJ() {
        View view = this.LJ;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("layout");
        return null;
    }

    public final C1811890x8q LJIJ() {
        C1811890x8q c1811890x8q = this.LJFF;
        if (c1811890x8q != null) {
            return c1811890x8q;
        }
        Intrinsics.throwUninitializedPropertyAccessException("provider");
        return null;
    }

    public final View LJIJI() {
        View view = this.LJIJJLI;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("videoStatusTopLayout");
        return null;
    }

    @Override // X.InterfaceC1811530x8G
    public final void LIZJ() {
        XQContext.INSTANCE.getMainHandler().postDelayed(new Runnable() { // from class: X.0x88
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AvCallPanelContainer avCallPanelContainer = this.a;
                View view = avCallPanelContainer.LJIIJ;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("floatWindowView");
                    view = null;
                }
                avCallPanelContainer.getClass();
                if (view != null) {
                    view.setEnabled(true);
                }
            }
        }, 1000L);
    }

    public final void LJIJJLI() {
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallPanelContainer", "hideEffectSwitchBubble. ", 1);
        C0OA2 c0oa2 = this.LJII;
        if (c0oa2 != null && c0oa2.isShowing()) {
            c0oa2.LIZLLL();
        }
    }

    public final View LJIILLIIL() {
        if (XrCallLayoutOpt.LIZ()) {
            C1811890x8q c1811890x8qLJIJ = LJIJ();
            c1811890x8qLJIJ.getClass();
            InterfaceC1811970x8y interfaceC1811970x8y = c1811890x8qLJIJ.LJIILLIIL;
            if (interfaceC1811970x8y == null) {
                return null;
            }
            return interfaceC1811970x8y.getView();
        }
        View view = this.LJJJJZ;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("gamePlayBtnLayout");
        return null;
    }

    public final void LJ() {
        float f;
        C02XK c02xk = new C02XK(LJIIIZ());
        ArrayList arrayList = new ArrayList();
        Iterator<View> it = c02xk.iterator();
        while (it.hasNext()) {
            View next = it.next();
            if (next.getVisibility() == 0) {
                arrayList.add(next);
            }
        }
        if (arrayList.size() > 4) {
            f = 0.85714287f;
        } else {
            f = 1.0f;
        }
        Iterator<View> it2 = new C02XM(LJIIIZ()).iterator();
        while (it2.hasNext()) {
            View next2 = it2.next();
            next2.setScaleX(f);
            next2.setScaleY(f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF() {
        /*
            r4 = this;
            java.util.Map<java.lang.Integer, android.view.View> r1 = r4.LJJIFFI
            r0 = 3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r3 = r1.get(r0)
            boolean r0 = r3 instanceof X.C837080Wlr
            r2 = 0
            if (r0 == 0) goto L46
            X.0Wlr r3 = (X.C837080Wlr) r3
        L14:
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r4.LJI
            if (r0 == 0) goto L44
            com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager r0 = r0.LJIIIZ()
            if (r0 == 0) goto L44
            boolean r0 = r0.LJ()
            r1 = 1
            if (r0 != r1) goto L44
        L25:
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r4.LJI
            if (r0 == 0) goto L2d
            java.lang.String r2 = r0.LJIIZILJ()
        L2d:
            X.C1814480xD1.LIZLLL(r2)
            if (r1 == 0) goto L3b
            if (r3 == 0) goto L3a
            r0 = 2131260710(0x7f087526, float:1.8138328E38)
            r3.setIcon(r0)
        L3a:
            return
        L3b:
            if (r3 == 0) goto L3a
            r0 = 2131260711(0x7f087527, float:1.813833E38)
            r3.setIcon(r0)
            return
        L44:
            r1 = 0
            goto L25
        L46:
            r3 = r2
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.AvCallPanelContainer.LJFF():void");
    }

    public final void LJI() {
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        C837080Wlr c837080Wlr = null;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallPanelContainer", "checkSpeakerIcon.", 1);
        Object obj = ((LinkedHashMap) this.LJJIFFI).get(4);
        if (obj instanceof C837080Wlr) {
            c837080Wlr = (C837080Wlr) obj;
        }
        Lazy<SystemInteractManager> lazy = SystemInteractManager.LJIIIIZZ;
        if (C1812620xA1.LIZ().LIZLLL()) {
            if (c837080Wlr != null) {
                c837080Wlr.setAlpha(0.5f);
                c837080Wlr.setIcon(R.drawable.__res_0x7f087528);
                return;
            }
            return;
        }
        if (c837080Wlr != null) {
            c837080Wlr.setAlpha(1.0f);
        }
        XrRoomInfo xrRoomInfo = this.LJI;
        if (xrRoomInfo != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo.LJIIIZ()) != null && xrCollectDeviceManagerLJIIIZ.LJFF()) {
            if (c837080Wlr == null) {
                return;
            }
            c837080Wlr.setIcon(R.drawable.__res_0x7f087529);
        } else {
            if (c837080Wlr == null) {
                return;
            }
            c837080Wlr.setIcon(R.drawable.__res_0x7f087528);
        }
    }

    public final void LJJIFFI() {
        RoomState roomState;
        AbstractC1814990xDq abstractC1814990xDq;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFloatWindowCheck. currentStatus=");
        XrRoomInfo xrRoomInfo = this.LJI;
        if (xrRoomInfo != null) {
            roomState = xrRoomInfo.LJJIL;
        } else {
            roomState = null;
        }
        sb.append(roomState);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallPanelContainer", StringBuilderCache.release(sb), 1);
        XrRoomInfo xrRoomInfo2 = this.LJI;
        if (xrRoomInfo2 != null && (abstractC1814990xDq = xrRoomInfo2.LJJIIZ) != null && abstractC1814990xDq.LJ()) {
            LJJIII();
        }
        if (!XrAudioOutputSwitch.LIZ()) {
            LJI();
        }
        LJFF();
        XrFeedShareSceneManager.a.getClass();
        if (XrFeedShareSceneManager.LJIILLIIL()) {
            LJJIJIIJIL(1);
        }
    }

    public final void LJJIIZ() {
        Object objInflate;
        FrameLayout frameLayout;
        BulletContainerView bulletContainerView;
        XrEvnModel xrEvnModel;
        AwemeCallExtraParam.CustomerCallParams customerCallParams;
        String imSchema = null;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallPanelContainer", "preloadCustomerIMPage", 1);
        if (this.LJJLIIIJLLLLLLLZ == null) {
            try {
                objInflate = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id._45v_res_0x7f0ac9b0)).inflate();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.fus.avc", "precus7impag", "java/lang/Exception", ProfileManager.VERSION);
                objInflate = Unit.INSTANCE;
            }
            if (objInflate instanceof FrameLayout) {
                frameLayout = (FrameLayout) objInflate;
            } else {
                frameLayout = null;
            }
            this.LJJLIIIJLLLLLLLZ = frameLayout;
            if (frameLayout != null) {
                bulletContainerView = (BulletContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.k_v_res_0x7f0a4ccc);
            } else {
                bulletContainerView = null;
            }
            this.LJJLIIJ = bulletContainerView;
            BulletContainerView bulletContainerView2 = this.LJJLIIJ;
            XrRoomInfo xrRoomInfo = this.LJI;
            if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null && (customerCallParams = xrEvnModel.getCustomerCallParams()) != null) {
                imSchema = customerCallParams.getImSchema();
            }
            LJJI(bulletContainerView2, imSchema);
            FrameLayout frameLayout2 = this.LJJLIIIJLLLLLLLZ;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(4);
            }
        }
    }

    public final void LJJIJ() {
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallPanelContainer", "release. ", 1);
        LightSweepTextView lightSweepTextView = this.LJIILJJIL;
        if (lightSweepTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("waitFriendTextView");
            lightSweepTextView = null;
        }
        ObjectAnimator objectAnimator = lightSweepTextView.f;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        try {
            BulletContainerView bulletContainerView = this.LJJLIIIJL;
            if (bulletContainerView != null) {
                bulletContainerView.release();
            }
            BulletContainerView bulletContainerView2 = this.LJJLIIJ;
            if (bulletContainerView2 != null) {
                bulletContainerView2.release();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.x.fus.avc", "rel", "java/lang/Throwable", ProfileManager.VERSION);
        }
        XrRoomInfo xrRoomInfo = this.LJI;
        if (xrRoomInfo != null) {
            C1812400x9f callback = this.LJJLJLI;
            Intrinsics.checkNotNullParameter(callback, "callback");
            xrRoomInfo.LJJJJ.remove(callback);
        }
        XrRoomInfo xrRoomInfo2 = this.LJI;
        if (xrRoomInfo2 != null) {
            xrRoomInfo2.LJJJJJ(this.LJJLL);
        }
        this.LJI = null;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallPanelContainer", "cancelPointChangeTimer.", 1);
        C1813490xBQ c1813490xBQ = this.LJJLIL;
        PthreadTimer pthreadTimer = c1813490xBQ.LIZ;
        if (pthreadTimer != null) {
            pthreadTimer.cancel();
        }
        c1813490xBQ.LIZ = null;
        c1813490xBQ.getClass();
        XrRoomInfo xrRoomInfo3 = this.LJI;
        if (xrRoomInfo3 != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo3.LJIIIZ()) != null) {
            xrCollectDeviceManagerLJIIIZ.LJI(this.LJJZ);
        }
    }

    public final void LJJII() {
        C1822360xPj.LJFF(LJIJI());
        ChatRoomInviteFriendView chatRoomInviteFriendView = this.LJIILL;
        TextView textView = null;
        if (chatRoomInviteFriendView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inviteFriendView");
            chatRoomInviteFriendView = null;
        }
        chatRoomInviteFriendView.setVisibility(8);
        View view = this.LJIILIIL;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callDurationView");
            view = null;
        }
        view.setVisibility(8);
        LightSweepTextView lightSweepTextView = this.LJIILJJIL;
        if (lightSweepTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("waitFriendTextView");
            lightSweepTextView = null;
        }
        lightSweepTextView.setVisibility(8);
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallPanelContainer", "cancelPointChangeTimer.", 1);
        C1813490xBQ c1813490xBQ = this.LJJLIL;
        PthreadTimer pthreadTimer = c1813490xBQ.LIZ;
        if (pthreadTimer != null) {
            pthreadTimer.cancel();
        }
        c1813490xBQ.LIZ = null;
        c1813490xBQ.getClass();
        OvalClipImageView ovalClipImageView = this.LJIJ;
        if (ovalClipImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userAvatarLeftImageView");
            ovalClipImageView = null;
        }
        ovalClipImageView.setVisibility(0);
        AppCompatTextView appCompatTextView = this.LJIJI;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userNameLeftTextView");
            appCompatTextView = null;
        }
        appCompatTextView.setVisibility(0);
        TextView textView2 = this.LJIJJ;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoStatusLeftTextView");
            textView2 = null;
        }
        textView2.setVisibility(0);
        TextView textView3 = this.LJIJJ;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoStatusLeftTextView");
        } else {
            textView = textView3;
        }
        textView.setText(this.LIZ.getResources().getString(R.string.__res_0x7f11bb68));
        LJJIJLIJ(true);
    }

    public final void LJJIIJ() {
        XrEvnModel xrEvnModel;
        View view = null;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallPanelContainer", "onStateOnCall.", 1);
        C1822360xPj.LJFF(LJIJI());
        LightSweepTextView lightSweepTextView = this.LJIILJJIL;
        if (lightSweepTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("waitFriendTextView");
            lightSweepTextView = null;
        }
        lightSweepTextView.setVisibility(8);
        ChatRoomInviteFriendView chatRoomInviteFriendView = this.LJIILL;
        if (chatRoomInviteFriendView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inviteFriendView");
            chatRoomInviteFriendView = null;
        }
        chatRoomInviteFriendView.setVisibility(8);
        View view2 = this.LJIIZILJ;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoStatusLeftLayout");
            view2 = null;
        }
        C1822360xPj.LJFF(view2);
        ChatRoomInviteFriendView chatRoomInviteFriendView2 = this.LJIILL;
        if (chatRoomInviteFriendView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inviteFriendView");
            chatRoomInviteFriendView2 = null;
        }
        chatRoomInviteFriendView2.stopLoop();
        View view3 = this.LJIILIIL;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callDurationView");
        } else {
            view = view3;
        }
        view.setVisibility(0);
        XrRoomInfo xrRoomInfo = this.LJI;
        if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null) {
            xrEvnModel.startScheduleDurationTimer(new Function1<String, Unit>() { // from class: com.bytedance.android.xr.fusion.AvCallPanelContainer$onStateOnCall$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    String it = str;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Message.obtain((Handler) this.this$0.LJJLJ.getValue(), 10001, it).sendToTarget();
                    return Unit.INSTANCE;
                }
            });
        }
        C1822620xQ9.LJ(new ALambdaS867S0100000_36(this, 80));
        C0OA2 c0oa2 = this.LJII;
        if (c0oa2 != null && c0oa2.isShowing() && LJIIL().getVisibility() == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(LJIIL(), new int[2]);
            float fLJII = r3[0] - (C1822360xPj.LJII(123) - LJIIL().getWidth());
            float fLJII2 = r3[1] - C1822360xPj.LJII(62);
            C0OA2 c0oa22 = this.LJII;
            if (c0oa22 != null) {
                c0oa22.update((int) fLJII, (int) fLJII2, -1, -1);
            }
        }
        ChatBottomBtnPanel chatBottomBtnPanel = this.LJJIII;
        if (chatBottomBtnPanel != null) {
            chatBottomBtnPanel.LIZJ();
        }
        LJJIJLIJ(true);
    }

    public final void LJJIIZI() {
        View viewInflate;
        FrameLayout frameLayout;
        BulletContainerView bulletContainerView;
        XrEvnModel xrEvnModel;
        AwemeCallExtraParam.CustomerCallParams customerCallParams;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewStub viewStub;
        String numPadSchema = null;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallPanelContainer", "preloadKeyBoardView", 1);
        if (this.LJJLIIIJJIZ == null) {
            try {
                viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id._45x_res_0x7f0ac9b2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.fus.avc", "prekboav", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (viewStub != null) {
                viewInflate = viewStub.inflate();
            } else {
                viewInflate = null;
            }
            if (viewInflate instanceof FrameLayout) {
                frameLayout = (FrameLayout) viewInflate;
            } else {
                frameLayout = null;
            }
            this.LJJLIIIJJIZ = frameLayout;
            if (frameLayout != null) {
                bulletContainerView = (BulletContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.fl0);
            } else {
                bulletContainerView = null;
            }
            this.LJJLIIIJL = bulletContainerView;
            if (bulletContainerView != null && (layoutParams2 = bulletContainerView.getLayoutParams()) != null) {
                layoutParams2.width = UIUtils.getScreenWidth(this.LIZ);
            }
            BulletContainerView bulletContainerView2 = this.LJJLIIIJL;
            if (bulletContainerView2 != null && (layoutParams = bulletContainerView2.getLayoutParams()) != null) {
                layoutParams.height = (UIUtils.getScreenWidth(this.LIZ) * 448) / 375;
            }
            XrRoomInfo xrRoomInfo = this.LJI;
            if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null && (customerCallParams = xrEvnModel.getCustomerCallParams()) != null) {
                numPadSchema = customerCallParams.getNumPadSchema();
            }
            LJJI(this.LJJLIIIJL, numPadSchema);
            FrameLayout frameLayout2 = this.LJJLIIIJJIZ;
            if (frameLayout2 != null) {
                frameLayout2.setClickable(false);
            }
            FrameLayout frameLayout3 = this.LJJLIIIJJIZ;
            if (frameLayout3 != null) {
                frameLayout3.setVisibility(4);
            }
        }
    }

    public final void LJJIJL() {
        XrRoomInfo xrRoomInfo;
        ServerRoom serverRoom;
        Integer numValueOf;
        ArrayList arrayList;
        long jLongValue;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallPanelContainer", "updateMultiAVCallMember. ", 1);
        XrRoomInfo xrRoomInfo2 = this.LJI;
        if (xrRoomInfo2 != null && !xrRoomInfo2.LJJIJIL() && (xrRoomInfo = this.LJI) != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("buildStatusTopViewNew list: ");
            List<ServerRoomParticipant> participantList = serverRoom.getParticipantList();
            if (participantList != null) {
                numValueOf = Integer.valueOf(participantList.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallPanelContainer", StringBuilderCache.release(sb), 1);
            List<ServerRoomParticipant> participantList2 = serverRoom.getParticipantList();
            if (participantList2 != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : participantList2) {
                    Long userId = ((ServerRoomParticipant) obj).getUserId();
                    long jLIZJ = XrUserManager.LIZJ();
                    if (userId == null || userId.longValue() != jLIZJ) {
                        arrayList2.add(obj);
                    }
                }
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ServerRoomParticipant serverRoomParticipant = (ServerRoomParticipant) it.next();
                    arrayList.add(new C1816190xFm(Long.valueOf(serverRoomParticipant.getUserImUid()), serverRoomParticipant.getUserSecUid(), serverRoomParticipant.getExternalUserDisPlayInfo()));
                }
            } else {
                arrayList = new ArrayList();
            }
            DuxAvatarQueueViewV2WithClip duxAvatarQueueViewV2WithClip = this.LJJIIJZLJL;
            if (duxAvatarQueueViewV2WithClip != null) {
                XrViewUtils.LIZLLL(duxAvatarQueueViewV2WithClip, arrayList);
                C1822360xPj.LJI(duxAvatarQueueViewV2WithClip);
            }
            Long fromImUid = serverRoom.getFromImUid();
            if (fromImUid != null) {
                jLongValue = fromImUid.longValue();
            } else {
                jLongValue = -1;
            }
            XrUserManager.LJI(jLongValue, serverRoom.getFromSecUid(), new InterfaceC1818620xJh() { // from class: X.0xA3
                @Override // X.InterfaceC1818620xJh
                public final void onFail(String str) {
                    XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("buildStatusTopView onFail: ");
                    sb2.append(str);
                    C1822560xQ3.LIZLLL(xrRtcLogger2, null, "AvCallPanelContainer", StringBuilderCache.release(sb2), 1);
                }

                @Override // X.InterfaceC1818620xJh
                public final void LIZ(C1824700xTV user) {
                    Intrinsics.checkNotNullParameter(user, "user");
                    AppCompatTextView appCompatTextView = this.LIZ.LJJ;
                    if (appCompatTextView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("userNameTopTextView");
                        appCompatTextView = null;
                    }
                    appCompatTextView.setText(user.LIZJ());
                    XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("buildStatusTopView onSuccess: ");
                    sb2.append(user.LIZJ());
                    C1822560xQ3.LIZLLL(xrRtcLogger2, null, "AvCallPanelContainer", StringBuilderCache.release(sb2), 1);
                }
            });
        }
    }

    public final void LJJIII() {
        boolean zLJJIJIL;
        boolean z;
        Boolean boolValueOf;
        ServerRoom serverRoom;
        C1816900xGv roomMetaData;
        ServerRoom serverRoom2;
        C1816900xGv roomMetaData2;
        long jLongValue;
        String toImSecUid;
        ServerRoom serverRoom3;
        ServerRoom serverRoom4;
        Long toImUid;
        if (this.LJJLIIIIJ) {
            ChatRoomInviteFriendView chatRoomInviteFriendView = this.LJIILL;
            View view = null;
            if (chatRoomInviteFriendView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inviteFriendView");
                chatRoomInviteFriendView = null;
            }
            chatRoomInviteFriendView.setVisibility(8);
            View view2 = this.LJIILIIL;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callDurationView");
                view2 = null;
            }
            view2.setVisibility(8);
            LightSweepTextView lightSweepTextView = this.LJIILJJIL;
            if (lightSweepTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("waitFriendTextView");
                lightSweepTextView = null;
            }
            lightSweepTextView.setVisibility(8);
            XrRoomInfo xrRoomInfo = this.LJI;
            if (xrRoomInfo != null) {
                zLJJIJIL = xrRoomInfo.LJJIJIL();
            } else {
                zLJJIJIL = true;
            }
            if (!zLJJIJIL) {
                View view3 = this.LJIIZILJ;
                if (view3 != null) {
                    view = view3;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("videoStatusLeftLayout");
                }
                C1822360xPj.LJFF(view);
            } else {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallPanelContainer", "onStateWaiting.", 1);
                XrRoomInfo xrRoomInfo2 = this.LJI;
                if (xrRoomInfo2 != null && xrRoomInfo2.LJJIJIL()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    XrRoomInfo xrRoomInfo3 = this.LJI;
                    if (xrRoomInfo3 != null && (serverRoom4 = xrRoomInfo3.LIZJ) != null && (toImUid = serverRoom4.getToImUid()) != null) {
                        jLongValue = toImUid.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    XrRoomInfo xrRoomInfo4 = this.LJI;
                    if (xrRoomInfo4 != null && (serverRoom3 = xrRoomInfo4.LIZJ) != null) {
                        toImSecUid = serverRoom3.getToImSecUid();
                    } else {
                        toImSecUid = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("initAVView. toUid=");
                    sb.append(jLongValue);
                    sb.append(", toSecondUid=");
                    sb.append(toImSecUid);
                    C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallPanelContainer", StringBuilderCache.release(sb), 1);
                    if (jLongValue > 0) {
                        Context context = this.LIZ;
                        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                        final C1813540xBV c1813540xBV = new C1813540xBV((Activity) context);
                        final OvalClipImageView ovalClipImageView = this.LJIJ;
                        if (ovalClipImageView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("userAvatarLeftImageView");
                            ovalClipImageView = null;
                        }
                        final AppCompatTextView appCompatTextView = this.LJIJI;
                        if (appCompatTextView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("userNameLeftTextView");
                            appCompatTextView = null;
                        }
                        XrUserManager.LJI(jLongValue, null, new InterfaceC1818620xJh() { // from class: X.0xBT
                            @Override // X.InterfaceC1818620xJh
                            public final void onFail(String str) {
                            }

                            @Override // X.InterfaceC1818620xJh
                            public final void LIZ(C1824700xTV user) {
                                String strLIZ;
                                Intrinsics.checkNotNullParameter(user, "user");
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("bindInviteUser, user = ");
                                sb2.append(user.LIZJ());
                                sb2.append(", Url = ");
                                C20956082t c20956082tLIZ = user.LIZ();
                                String strLIZ2 = null;
                                if (c20956082tLIZ != null) {
                                    strLIZ2 = c20956082tLIZ.LIZ();
                                }
                                sb2.append(strLIZ2);
                                StringBuilderCache.release(sb2);
                                AppCompatTextView appCompatTextView2 = appCompatTextView;
                                if (appCompatTextView2 != null) {
                                    appCompatTextView2.setText(user.LIZJ());
                                } else {
                                    AppCompatTextView appCompatTextView3 = c1813540xBV.LIZLLL;
                                    if (appCompatTextView3 != null) {
                                        appCompatTextView3.setText(user.LIZJ());
                                    }
                                }
                                C20956082t c20956082tLIZ2 = user.LIZ();
                                if (c20956082tLIZ2 != null && (strLIZ = c20956082tLIZ2.LIZ()) != null) {
                                    OvalClipImageView ovalClipImageView2 = ovalClipImageView;
                                    if (ovalClipImageView2 != null) {
                                        ovalClipImageView2.LJI(Integer.valueOf(C1814110xCQ.LIZJ(52)), Integer.valueOf(C1814110xCQ.LIZJ(52)), strLIZ);
                                        return;
                                    }
                                    OvalClipImageView ovalClipImageView3 = c1813540xBV.LIZJ;
                                    if (ovalClipImageView3 == null) {
                                        return;
                                    }
                                    ovalClipImageView3.LJI(Integer.valueOf(C1814110xCQ.LIZJ(52)), Integer.valueOf(C1814110xCQ.LIZJ(52)), strLIZ);
                                }
                            }
                        });
                    }
                }
                XrRoomInfo xrRoomInfo5 = this.LJI;
                if (xrRoomInfo5 != null && !xrRoomInfo5.LJJIJL()) {
                    View view4 = this.LJIIZILJ;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoStatusLeftLayout");
                        view4 = null;
                    }
                    C1822360xPj.LJFF(view4);
                } else {
                    View view5 = this.LJIIZILJ;
                    if (view5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoStatusLeftLayout");
                        view5 = null;
                    }
                    C1822360xPj.LJI(view5);
                }
                OvalClipImageView ovalClipImageView2 = this.LJIJ;
                if (ovalClipImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("userAvatarLeftImageView");
                    ovalClipImageView2 = null;
                }
                C1822360xPj.LJI(ovalClipImageView2);
                AppCompatTextView appCompatTextView2 = this.LJIJI;
                if (appCompatTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("userNameLeftTextView");
                    appCompatTextView2 = null;
                }
                C1822360xPj.LJI(appCompatTextView2);
                ChatRoomInviteFriendView chatRoomInviteFriendView2 = this.LJIILL;
                if (chatRoomInviteFriendView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inviteFriendView");
                    chatRoomInviteFriendView2 = null;
                }
                boolean zStartLoop = chatRoomInviteFriendView2.startLoop();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onStateWaiting. hasAvatarLoop=");
                sb2.append(zStartLoop);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallPanelContainer", StringBuilderCache.release(sb2), 1);
                if (zStartLoop) {
                    TextView textView = this.LJIJJ;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoStatusLeftTextView");
                        textView = null;
                    }
                    textView.setVisibility(0);
                    TextView textView2 = this.LJIJJ;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoStatusLeftTextView");
                        textView2 = null;
                    }
                    textView2.setText(this.LIZ.getResources().getString(R.string.__res_0x7f11bb67));
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onStateWaiting. Invite=");
                    XrRoomInfo xrRoomInfo6 = this.LJI;
                    if (xrRoomInfo6 != null && (serverRoom2 = xrRoomInfo6.LIZJ) != null && (roomMetaData2 = serverRoom2.getRoomMetaData()) != null) {
                        boolValueOf = Boolean.valueOf(roomMetaData2.LIZ());
                    } else {
                        boolValueOf = null;
                    }
                    sb3.append(boolValueOf);
                    C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallPanelContainer", StringBuilderCache.release(sb3), 1);
                    XrRoomInfo xrRoomInfo7 = this.LJI;
                    if (xrRoomInfo7 != null && (serverRoom = xrRoomInfo7.LIZJ) != null && (roomMetaData = serverRoom.getRoomMetaData()) != null && roomMetaData.LIZ()) {
                        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallPanelContainer", "cancelPointChangeTimer. waitFriendTextView gone", 1);
                        TextView textView3 = this.LJIJJ;
                        if (textView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoStatusLeftTextView");
                            textView3 = null;
                        }
                        C1822360xPj.LJFF(textView3);
                    } else {
                        TextView textView4 = this.LJIJJ;
                        if (textView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoStatusLeftTextView");
                            textView4 = null;
                        }
                        C1822360xPj.LJI(textView4);
                        TextView textView5 = this.LJIJJ;
                        if (textView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoStatusLeftTextView");
                            textView5 = null;
                        }
                        textView5.setText(this.LIZ.getResources().getString(R.string.__res_0x7f11bb67));
                    }
                }
                View view6 = this.LJIILIIL;
                if (view6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("callDurationView");
                } else {
                    view = view6;
                }
                C1822360xPj.LJFF(view);
            }
        }
        ChatBottomBtnPanel chatBottomBtnPanel = this.LJJIII;
        if (chatBottomBtnPanel != null) {
            chatBottomBtnPanel.LIZIZ();
        }
        LJJIJLIJ(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v36, types: [com.bytedance.android.xr.widget.OvalClipImageView] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.bytedance.android.xr.fusion.AvCallPanelContainer$onStateRinging$1] */
    public final void LJJIIJZLJL() throws Resources.NotFoundException {
        RoomRole roomRole;
        int i;
        XrRoomInfo xrRoomInfo;
        View view;
        ServerRoom serverRoom;
        long jLongValue;
        ServerRoom serverRoom2;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStateRinging. isAutoAccept=");
        sb.append(this.LJJJZ);
        TextView textView = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallPanelContainer", StringBuilderCache.release(sb), 1);
        if (!((Boolean) SettingsAcceptButtonFix.LIZ.getValue()).booleanValue()) {
            if (!this.LJJJZ) {
                XrFeedShareSceneManager.a.getClass();
                if (XrFeedShareSceneManager.LJIILLIIL()) {
                    return;
                }
            } else {
                return;
            }
        }
        XrRoomInfo xrRoomInfo2 = this.LJI;
        if (xrRoomInfo2 != null) {
            roomRole = xrRoomInfo2.LIZ;
        } else {
            roomRole = null;
        }
        if (roomRole == RoomRole.CALLEE) {
            LJJIJL();
            XrRoomInfo xrRoomInfo3 = this.LJI;
            if (xrRoomInfo3 != null && xrRoomInfo3.LJJIJIL()) {
                XrRoomInfo xrRoomInfo4 = this.LJI;
                if (xrRoomInfo4 != null) {
                    serverRoom = xrRoomInfo4.LIZJ;
                } else {
                    serverRoom = null;
                }
                Long lLIZ = C1813570xBY.LIZ(serverRoom);
                if (lLIZ != null) {
                    jLongValue = lLIZ.longValue();
                } else {
                    jLongValue = 0;
                }
                XrRoomInfo xrRoomInfo5 = this.LJI;
                if (xrRoomInfo5 != null) {
                    serverRoom2 = xrRoomInfo5.LIZJ;
                } else {
                    serverRoom2 = null;
                }
                String strLIZIZ = C1813570xBY.LIZIZ(serverRoom2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("initAVView. toUid=");
                sb2.append(jLongValue);
                sb2.append(", toSecondUid=");
                sb2.append(strLIZIZ);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallPanelContainer", StringBuilderCache.release(sb2), 1);
                if (strLIZIZ != null) {
                    XrUserManager.LIZJ.put(Long.valueOf(jLongValue), strLIZIZ);
                }
                if (jLongValue > 0) {
                    Context context = this.LIZ;
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                    final C1813540xBV c1813540xBV = new C1813540xBV((Activity) context);
                    final OvalClipImageView ovalClipImageView = this.LJIL;
                    if (ovalClipImageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("userAvatarTopImageView");
                        ovalClipImageView = null;
                    }
                    final AppCompatTextView appCompatTextView = this.LJJ;
                    if (appCompatTextView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("userNameTopTextView");
                        appCompatTextView = null;
                    }
                    XrUserManager.LJI(jLongValue, null, new InterfaceC1818620xJh() { // from class: X.0xBU
                        @Override // X.InterfaceC1818620xJh
                        public final void onFail(String str) {
                        }

                        @Override // X.InterfaceC1818620xJh
                        public final void LIZ(C1824700xTV user) {
                            String strLIZ;
                            Intrinsics.checkNotNullParameter(user, "user");
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("bindUser, user = ");
                            sb3.append(user.LIZJ());
                            sb3.append(", Url = ");
                            C20956082t c20956082tLIZ = user.LIZ();
                            String strLIZ2 = null;
                            if (c20956082tLIZ != null) {
                                strLIZ2 = c20956082tLIZ.LIZ();
                            }
                            sb3.append(strLIZ2);
                            StringBuilderCache.release(sb3);
                            AppCompatTextView appCompatTextView2 = appCompatTextView;
                            if (appCompatTextView2 != null) {
                                appCompatTextView2.setText(user.LIZJ());
                            } else {
                                AppCompatTextView appCompatTextView3 = c1813540xBV.LIZIZ;
                                if (appCompatTextView3 != null) {
                                    appCompatTextView3.setText(user.LIZJ());
                                }
                            }
                            C20956082t c20956082tLIZ2 = user.LIZ();
                            if (c20956082tLIZ2 != null && (strLIZ = c20956082tLIZ2.LIZ()) != null) {
                                OvalClipImageView ovalClipImageView2 = ovalClipImageView;
                                if (ovalClipImageView2 != null) {
                                    ovalClipImageView2.LJI(Integer.valueOf(C1814110xCQ.LIZJ(52)), Integer.valueOf(C1814110xCQ.LIZJ(52)), strLIZ);
                                    return;
                                }
                                OvalClipImageView ovalClipImageView3 = c1813540xBV.LIZ;
                                if (ovalClipImageView3 == null) {
                                    return;
                                }
                                ovalClipImageView3.LJI(Integer.valueOf(C1814110xCQ.LIZJ(52)), Integer.valueOf(C1814110xCQ.LIZJ(52)), strLIZ);
                            }
                        }
                    });
                }
            }
        }
        C1822360xPj.LJI(LJIJI());
        XrRoomInfo xrRoomInfo6 = this.LJI;
        if (xrRoomInfo6 != null && !xrRoomInfo6.LJJIJIL()) {
            ?? r0 = this.LJIL;
            if (r0 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("userAvatarTopImageView");
            } else {
                textView = r0;
            }
            C1822360xPj.LJFF(textView);
            C1813490xBQ c1813490xBQ = this.LJJLIL;
            final ?? r2 = new Function1<String, Unit>() { // from class: com.bytedance.android.xr.fusion.AvCallPanelContainer$onStateRinging$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    String it = str;
                    Intrinsics.checkNotNullParameter(it, "it");
                    C1822620xQ9.LJ(new ALambdaS212S1100000_36(this.this$0, it, 6));
                    return Unit.INSTANCE;
                }
            };
            c1813490xBQ.getClass();
            if (c1813490xBQ.LIZ == null) {
                c1813490xBQ.LIZ = new PthreadTimer("PointTimerScheduler");
                TransmitTimerTask transmitTimerTask = new TransmitTimerTask() { // from class: X.0xNH
                    public CallbackRunnable _d_p;
                    public long b;
                    public final /* synthetic */ boolean c = true;

                    @Override // java.util.TimerTask, java.lang.Runnable
                    public final void run() {
                        try {
                            StackCarrier.replay(this);
                            LIZ();
                        } finally {
                            StackCarrier.restore(this);
                        }
                    }

                    public final void LIZ() {
                        String string;
                        String strRelease;
                        long j = this.b % 4;
                        if (this.c) {
                            string = XQContext.INSTANCE.getContextSecurity().getString(R.string.__res_0x7f11bafd);
                        } else {
                            string = XQContext.INSTANCE.getContextSecurity().getString(R.string.__res_0x7f11bb65);
                        }
                        Intrinsics.checkNotNull(string);
                        if (j == 0) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(string);
                            sb3.append("   ");
                            strRelease = StringBuilderCache.release(sb3);
                        } else if (j == 1) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(string);
                            sb4.append(".  ");
                            strRelease = StringBuilderCache.release(sb4);
                        } else if (j == 2) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(string);
                            sb5.append(".. ");
                            strRelease = StringBuilderCache.release(sb5);
                        } else {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append(string);
                            sb6.append("...");
                            strRelease = StringBuilderCache.release(sb6);
                        }
                        r2.invoke(strRelease);
                        this.b++;
                    }
                };
                c1813490xBQ.getClass();
                PthreadTimer pthreadTimer = c1813490xBQ.LIZ;
                if (pthreadTimer != null) {
                    pthreadTimer.schedule(transmitTimerTask, 0L, 300L);
                }
            }
        } else {
            if (C1814390xCs.LJ(this.LJI)) {
                i = R.string.__res_0x7f11b9ed;
            } else {
                i = R.string.__res_0x7f11bbb5;
            }
            TextView textView2 = this.LJJI;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoStatusTextView");
            } else {
                textView = textView2;
            }
            String string = this.LIZ.getResources().getString(R.string.__res_0x7f11bb64);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{this.LIZ.getResources().getString(i)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
        }
        ChatBottomBtnPanel chatBottomBtnPanel = this.LJJIII;
        if (chatBottomBtnPanel != null) {
            chatBottomBtnPanel.LIZLLL();
        }
        XrRoomInfo xrRoomInfo7 = this.LJI;
        if (xrRoomInfo7 != null && !xrRoomInfo7.LJJIJL()) {
            C1822360xPj.LJFF(LJIJI());
        } else {
            C1822360xPj.LJI(LJIJI());
        }
        if (XrCallLayoutOpt.LIZ() && this.LJFF != null && (xrRoomInfo = this.LJI) != null && xrRoomInfo.LJJIJIL()) {
            C1811890x8q c1811890x8qLJIJ = LJIJ();
            c1811890x8qLJIJ.getClass();
            InterfaceC1811970x8y interfaceC1811970x8y = c1811890x8qLJIJ.LJIIIIZZ;
            if (interfaceC1811970x8y != null && (view = interfaceC1811970x8y.getView()) != null) {
                C1822360xPj.LJFF(view);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x027b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL() {
        /*
            Method dump skipped, instructions count: 680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.AvCallPanelContainer.LJIL():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x01a1 A[PHI: r1
      0x01a1: PHI (r1v14 android.view.View) = (r1v12 android.view.View), (r1v15 android.view.View) binds: [B:52:0x01c6, B:39:0x019f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ() {
        /*
            Method dump skipped, instructions count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.AvCallPanelContainer.LJJ():void");
    }

    public static void LJJIL(TextView textView) {
        if (textView != null) {
            ViewExKt.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), textView);
            textView.setTextSize(14.0f);
            textView.setTypeface(Typeface.create("PingFangSC-Regular", 0));
        }
    }

    public final void LJJIJIIJIL(final int i) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateFeedLivingState. state=");
        sb.append(i);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallPanelContainer", StringBuilderCache.release(sb), 1);
        C1822620xQ9.LIZ(new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.AvCallPanelContainer$updateFeedLivingState$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                XrRoomInfo xrRoomInfo;
                ServerRoom serverRoom;
                C1816900xGv roomMetaData;
                EBizInfo eBizInfoLJFF;
                ServerRoom serverRoom2;
                C1816900xGv roomMetaData2;
                EBizInfo eBizInfoLJFF2;
                Drawable drawable;
                int i2 = i;
                if (i2 != 1) {
                    if (i2 == 2) {
                        ImageView imageView = this.LJJJJL;
                        if (imageView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("feedShareImageView");
                            imageView = null;
                        }
                        imageView.setVisibility(0);
                        this.LJIILL().cancelAnimation();
                        FrameLayout frameLayoutLJIILIIL = this.LJIILIIL();
                        AvCallPanelContainer avCallPanelContainer = this;
                        avCallPanelContainer.getClass();
                        if (XrCallLayoutOpt.LIZ()) {
                            XrRoomInfo xrRoomInfo2 = avCallPanelContainer.LJI;
                            if (xrRoomInfo2 != null && xrRoomInfo2.LJJIJL()) {
                                drawable = ContextCompat.getDrawable(avCallPanelContainer.LIZ, R.drawable.__res_0x7f087599);
                            } else {
                                drawable = ContextCompat.getDrawable(avCallPanelContainer.LIZ, R.drawable.__res_0x7f08759a);
                            }
                        } else {
                            drawable = ContextCompat.getDrawable(avCallPanelContainer.LIZ, R.drawable.__res_0x7f087599);
                        }
                        frameLayoutLJIILIIL.setBackground(drawable);
                        TextView textView = this.LJJJJJL;
                        if (textView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("feedShareTextView");
                            textView = null;
                        }
                        textView.setText(this.LIZ.getResources().getString(R.string.__res_0x7f11ba4d));
                        this.LJIILL().setVisibility(8);
                    }
                } else {
                    this.LJIILL().setVisibility(0);
                    this.LJIILL().setRepeatCount(-1);
                    this.LJIILL().playAnimation();
                    this.LJIILIIL().setBackground(ContextCompat.getDrawable(this.LIZ, R.drawable.__res_0x7f08754b));
                    TextView textView2 = this.LJJJJJL;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("feedShareTextView");
                        textView2 = null;
                    }
                    textView2.setText(this.LIZ.getResources().getString(R.string.__res_0x7f11ba5e));
                    ImageView imageView2 = this.LJJJJL;
                    if (imageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("feedShareImageView");
                        imageView2 = null;
                    }
                    imageView2.setVisibility(8);
                }
                AvCallPanelContainer avCallPanelContainer2 = this;
                int i3 = i;
                avCallPanelContainer2.getClass();
                C1812070x98.LIZ.getClass();
                XrRoomInfo xrRoomInfo3 = avCallPanelContainer2.LJI;
                if ((xrRoomInfo3 == null || (serverRoom2 = xrRoomInfo3.LIZJ) == null || (roomMetaData2 = serverRoom2.getRoomMetaData()) == null || (eBizInfoLJFF2 = roomMetaData2.LJFF()) == null || eBizInfoLJFF2.getEbiz_type() != XrtcCommonParamInterceptor.CallBusinessType.AV_CALL.getValue()) && (xrRoomInfo = avCallPanelContainer2.LJI) != null && (serverRoom = xrRoomInfo.LIZJ) != null && (roomMetaData = serverRoom.getRoomMetaData()) != null && (eBizInfoLJFF = roomMetaData.LJFF()) != null && Integer.valueOf(eBizInfoLJFF.getEbiz_type()) != null) {
                    if (i3 == 2) {
                        C1822360xPj.LJFF(avCallPanelContainer2.LJIILJJIL());
                    } else {
                        C1822360xPj.LJI(avCallPanelContainer2.LJIILJJIL());
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final void LJIJJ(boolean z) {
        FrameLayout frameLayout = this.LJJLIIIJLLLLLLLZ;
        if (frameLayout != null) {
            KeyboardUtils.dismissKeyboard(frameLayout);
        }
        if (z) {
            XQContext.INSTANCE.getMainHandler().postDelayed(new Runnable() { // from class: X.0x9b
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FrameLayout frameLayout2 = this.a.LJJLIIIJLLLLLLLZ;
                    if (frameLayout2 != null) {
                        frameLayout2.setVisibility(8);
                    }
                    FrameLayout frameLayout3 = this.a.LJJLIIIJLLLLLLLZ;
                    if (frameLayout3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout3, null);
                    }
                    Context context = this.a.LIZ;
                    if (context instanceof Activity) {
                        ((Activity) context).getWindow().setSoftInputMode(48);
                    }
                    InterfaceC1813140xAr mainProxy = XQContext.INSTANCE.getMainProxy();
                    if (mainProxy != null) {
                        mainProxy.LJ(null);
                    }
                }
            }, 500L);
            return;
        }
        FrameLayout frameLayout2 = this.LJJLIIIJLLLLLLLZ;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        FrameLayout frameLayout3 = this.LJJLIIIJLLLLLLLZ;
        if (frameLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout3, null);
        }
        Context context = this.LIZ;
        if (context instanceof Activity) {
            ((Activity) context).getWindow().setSoftInputMode(48);
        }
        InterfaceC1813140xAr mainProxy = XQContext.INSTANCE.getMainProxy();
        if (mainProxy == null) {
            return;
        }
        mainProxy.LJ(null);
    }

    public final void LJJIJIIJI(boolean z) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showDialPadView, show = ");
        sb.append(z);
        ViewGroup viewGroup = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallPanelContainer", StringBuilderCache.release(sb), 1);
        LJJIIZI();
        if (z) {
            FrameLayout frameLayout = this.LJJLIIIJJIZ;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            ImageView imageView = this.LJJLIIIJILLIZJL;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f087570);
            }
            ViewGroup viewGroup2 = this.LJJII;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightBarView");
            } else {
                viewGroup = viewGroup2;
            }
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout2 = this.LJJLIIIJJIZ;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        ImageView imageView2 = this.LJJLIIIJILLIZJL;
        if (imageView2 != null) {
            imageView2.setImageResource(R.drawable.__res_0x7f08757a);
        }
        ViewGroup viewGroup3 = this.LJJII;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightBarView");
        } else {
            viewGroup = viewGroup3;
        }
        viewGroup.setVisibility(0);
    }

    public final void LJJIJLIJ(boolean z) {
        RingToneInfoData ringToneInfoData;
        XrRingToneTipView xrRingToneTipView = this.LJJLIIIJJI;
        if (xrRingToneTipView == null) {
            return;
        }
        if (z) {
            xrRingToneTipView.LIZ(null);
            return;
        }
        try {
            XrRoomInfo xrRoomInfo = this.LJI;
            if (xrRoomInfo != null) {
                if (xrRoomInfo.LJIIIZ().LIZLLL()) {
                    if (xrRoomInfo.LJJII()) {
                        ServerRoom serverRoom = xrRoomInfo.LIZJ;
                        if (serverRoom != null) {
                            Integer callType = serverRoom.getCallType();
                            int value = CallType.Call_TYPE_MULT.getValue();
                            if (callType != null && callType.intValue() == value) {
                                throw new Exception();
                            }
                        }
                        XrRingToneInfo xrRingToneInfo = xrRoomInfo.LJII;
                        if (xrRingToneInfo != null && (ringToneInfoData = xrRingToneInfo.b) != null) {
                            xrRingToneTipView.LIZ(ringToneInfoData);
                            xrRoomInfo.LJII.LJI();
                            return;
                        }
                        throw new Exception();
                    }
                    throw new Exception();
                }
                throw new Exception();
            }
            throw new Exception();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.fus.avc", "updateRingToneTipsView", "java/lang/Exception", ProfileManager.VERSION);
            xrRingToneTipView.LIZ(null);
        }
    }

    public final void LJJIJIL(int i) {
        XrRoomInfo xrRoomInfo;
        XrRoomInfo xrRoomInfo2;
        XrRoomInfo xrRoomInfo3;
        XrRoomInfo xrRoomInfo4;
        AbstractC1814990xDq abstractC1814990xDq;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateGameState. state=");
        sb.append(i);
        TextView textView = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallPanelContainer", StringBuilderCache.release(sb), 1);
        if (i != 1) {
            if (i == 2) {
                ImageRequestBuilder imageRequestBuilderNewBuilderWithResourceId = ImageRequestBuilder.newBuilderWithResourceId(R.drawable.__res_0x7f08752b);
                imageRequestBuilderNewBuilderWithResourceId.setResizeOptions(new ResizeOptions(C1814120xCR.LIZ(56).intValue(), C1814120xCR.LIZ(56).intValue()));
                ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithResourceId.build();
                SimpleDraweeView simpleDraweeView = this.LJJJLIIL;
                if (simpleDraweeView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("gameIcImageView");
                    simpleDraweeView = null;
                }
                simpleDraweeView.setImageRequest(imageRequestBuild);
                TextView textView2 = this.LJJJJZI;
                if (textView2 != null) {
                    textView = textView2;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("gameTextView");
                }
                textView.setText(R.string.__res_0x7f11ba7c);
                if (!XrConfigFetchImpl.LJJJJI().LIZJ() || ((xrRoomInfo = this.LJI) != null && xrRoomInfo.LJJIFFI() && (((xrRoomInfo2 = this.LJI) != null && (abstractC1814990xDq = xrRoomInfo2.LJJIIZ) != null && abstractC1814990xDq.LJII()) || (((xrRoomInfo3 = this.LJI) != null && xrRoomInfo3.LJJII()) || ((xrRoomInfo4 = this.LJI) != null && xrRoomInfo4.LJJIJIIJI()))))) {
                    View viewLJIILLIIL = LJIILLIIL();
                    if (viewLJIILLIIL != null) {
                        C1822360xPj.LJFF(viewLJIILLIIL);
                    }
                } else {
                    View viewLJIILLIIL2 = LJIILLIIL();
                    if (viewLJIILLIIL2 != null) {
                        C1822360xPj.LJI(viewLJIILLIIL2);
                    }
                }
            }
        } else {
            ImageRequestBuilder imageRequestBuilderNewBuilderWithResourceId2 = ImageRequestBuilder.newBuilderWithResourceId(R.drawable.__res_0x7f08752d);
            imageRequestBuilderNewBuilderWithResourceId2.setResizeOptions(new ResizeOptions(C1814120xCR.LIZ(56).intValue(), C1814120xCR.LIZ(56).intValue()));
            ImageRequest imageRequestBuild2 = imageRequestBuilderNewBuilderWithResourceId2.build();
            SimpleDraweeView simpleDraweeView2 = this.LJJJLIIL;
            if (simpleDraweeView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gameIcImageView");
                simpleDraweeView2 = null;
            }
            simpleDraweeView2.setImageRequest(imageRequestBuild2);
            TextView textView3 = this.LJJJJZI;
            if (textView3 != null) {
                textView = textView3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("gameTextView");
            }
            textView.setText(R.string.__res_0x7f11ba7e);
            View viewLJIILLIIL3 = LJIILLIIL();
            if (viewLJIILLIIL3 != null) {
                C1822360xPj.LJI(viewLJIILLIIL3);
            }
        }
        LJ();
    }

    public static void LIZ(AvCallPanelContainer avCallPanelContainer, final View view) {
        final float f = 0.9f;
        final long j = 150;
        avCallPanelContainer.getClass();
        Intrinsics.checkNotNullParameter(view, "<this>");
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = 1.0f;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new View.OnTouchListener() { // from class: com.bytedance.android.xr.fusion.AvCallPanelContainer$addClickScale$1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action == 1 || action == 3) {
                        final View view3 = view;
                        final Ref.FloatRef floatRef2 = floatRef;
                        Function1<Throwable, Unit> function1 = new Function1<Throwable, Unit>() { // from class: com.bytedance.android.xr.fusion.AvCallPanelContainer$addClickScale$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                                Throwable it = th;
                                Intrinsics.checkNotNullParameter(it, "it");
                                view3.setScaleX(floatRef2.element);
                                view3.setScaleY(floatRef2.element);
                                return Unit.INSTANCE;
                            }
                        };
                        final View view4 = view;
                        final Ref.FloatRef floatRef3 = floatRef;
                        final long j2 = j;
                        C1822360xPj.LJIIIIZZ(new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.AvCallPanelContainer$addClickScale$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                view4.animate().scaleX(floatRef3.element).scaleY(floatRef3.element).setDuration(j2).start();
                                return Unit.INSTANCE;
                            }
                        }, function1);
                    }
                } else {
                    floatRef.element = view2.getScaleX();
                    view.animate().scaleX(floatRef.element * f).scaleY(floatRef.element * f).setDuration(j).start();
                }
                return view.onTouchEvent(motionEvent);
            }
        });
    }

    public final void LJJI(BulletContainerView bulletContainerView, String str) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bulletContainerView ");
        sb.append(bulletContainerView);
        sb.append(", urlStr = ");
        sb.append(str);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallPanelContainer", StringBuilderCache.release(sb), 1);
        if (str == null) {
            return;
        }
        Uri uri = Uri.parse(str);
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        IBulletLifeCycle.Base base = new IBulletLifeCycle.Base() { // from class: X.0mHi
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri2, Throwable e) {
                Intrinsics.checkNotNullParameter(uri2, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onLoadFail. e=");
                sb2.append(e.getMessage());
                C1822560xQ3.LIZLLL(xrRtcLogger2, null, "AvCallPanelContainer", StringBuilderCache.release(sb2), 1);
                super.onLoadFail(uri2, e);
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadStart(Uri uri2, IBulletContainer iBulletContainer) {
                Intrinsics.checkNotNullParameter(uri2, "uri");
                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onLoadStart. uri=");
                sb2.append(uri2);
                C1822560xQ3.LIZLLL(xrRtcLogger2, null, "AvCallPanelContainer", StringBuilderCache.release(sb2), 1);
                super.onLoadStart(uri2, iBulletContainer);
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri2, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri2, "uri");
                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onLoadUriSuccess. uri=");
                sb2.append(uri2);
                C1822560xQ3.LIZLLL(xrRtcLogger2, null, "AvCallPanelContainer", StringBuilderCache.release(sb2), 1);
                super.onLoadUriSuccess(uri2, iKitViewService);
            }
        };
        if (bulletContainerView != null) {
            Context context = bulletContainerView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            C1541590q6s c1541590q6s = new C1541590q6s((Activity) context);
            c1541590q6s.LJFF(this.LIZIZ);
            bulletContainerView.setActivityWrapper(c1541590q6s);
            bulletContainerView.setLoadingView(new BaseViewService() { // from class: X.0g2j
                @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
                public final IErrorView createErrorView(Context context2, String type) {
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(type, "type");
                    return null;
                }

                @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
                public final ILoadingView createLoadingView(Context context2, String type) {
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(type, "type");
                    return null;
                }

                @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
                public final FrameLayout.LayoutParams getErrorViewLayoutParams(String type) {
                    Intrinsics.checkNotNullParameter(type, "type");
                    return new FrameLayout.LayoutParams(-1, -1);
                }

                @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
                public final FrameLayout.LayoutParams getLoadingViewLayoutParams(String type) {
                    Intrinsics.checkNotNullParameter(type, "type");
                    return new FrameLayout.LayoutParams(-1, -1);
                }
            });
            Intrinsics.checkNotNull(uri);
            bulletContainerView.loadUri(uri, new Bundle(), contextProviderFactory, base);
            bulletContainerView.setAutoReleasableWhenDetached(true);
        }
    }

    public final void LJII(final boolean z, boolean z2) {
        C0OA2 c0oa2;
        C0OA2 c0oa22;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("componentVisibleControl. hide=");
        sb.append(z);
        String strRelease = StringBuilderCache.release(sb);
        View view = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallPanelContainer", strRelease, 1);
        if (XrBeautyTipsExp.LIZ()) {
            C1811890x8q c1811890x8qLJIJ = LJIJ();
            c1811890x8qLJIJ.getClass();
            InterfaceC1811970x8y interfaceC1811970x8y = c1811890x8qLJIJ.LJIILJJIL;
            if (interfaceC1811970x8y != null) {
                interfaceC1811970x8y.LJJIZ();
            }
        }
        Animator animator = this.LJJJLZIJ;
        if (animator != null) {
            animator.cancel();
        }
        if (z2) {
            final AnimatorSet animatorSet = new AnimatorSet();
            if (z) {
                Animator[] animatorArr = new Animator[1];
                ViewGroup viewGroup = this.LJJII;
                if (viewGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rightBarView");
                    viewGroup = null;
                }
                animatorArr[0] = ObjectAnimator.ofFloat(viewGroup, "alpha", 1.0f, 0.0f);
                animatorSet.playTogether(animatorArr);
                Animator[] animatorArr2 = new Animator[1];
                View view2 = this.LJIIJJI;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("floatWindowImageView");
                    view2 = null;
                }
                animatorArr2[0] = ObjectAnimator.ofFloat(view2, "alpha", 1.0f, 0.0f);
                animatorSet.playTogether(animatorArr2);
                View viewLJIIIIZZ = LJIIIIZZ();
                if (viewLJIIIIZZ != null) {
                    animatorSet.playTogether(ObjectAnimator.ofFloat(viewLJIIIIZZ, "alpha", 1.0f, 0.0f));
                }
                Animator[] animatorArr3 = new Animator[1];
                View view3 = this.LJIIL;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("middleContentView");
                    view3 = null;
                }
                animatorArr3[0] = ObjectAnimator.ofFloat(view3, "alpha", 1.0f, 0.0f);
                animatorSet.playTogether(animatorArr3);
                Animator[] animatorArr4 = new Animator[1];
                View view4 = this.LJIIIIZZ;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topGradientView");
                    view4 = null;
                }
                animatorArr4[0] = ObjectAnimator.ofFloat(view4, "alpha", 1.0f, 0.0f);
                animatorSet.playTogether(animatorArr4);
                Animator[] animatorArr5 = new Animator[1];
                View view5 = this.LJIIIZ;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomGradientView");
                    view5 = null;
                }
                animatorArr5[0] = ObjectAnimator.ofFloat(view5, "alpha", 1.0f, 0.0f);
                animatorSet.playTogether(animatorArr5);
                C0OA2 c0oa23 = this.LJJJLL;
                if (c0oa23 != null && c0oa23.isShowing() && (c0oa22 = this.LJJJLL) != null) {
                    c0oa22.LIZLLL();
                }
                View view6 = this.LJIIIIZZ;
                if (view6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topGradientView");
                    view6 = null;
                }
                view6.setVisibility(8);
                View view7 = this.LJIIIZ;
                if (view7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomGradientView");
                } else {
                    view = view7;
                }
                view.setVisibility(8);
            } else {
                ViewGroup viewGroup2 = this.LJJII;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rightBarView");
                    viewGroup2 = null;
                }
                viewGroup2.setVisibility(0);
                View view8 = this.LJIIJJI;
                if (view8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("floatWindowImageView");
                    view8 = null;
                }
                view8.setVisibility(0);
                View viewLJIIIIZZ2 = LJIIIIZZ();
                if (viewLJIIIIZZ2 != null) {
                    viewLJIIIIZZ2.setVisibility(0);
                }
                View view9 = this.LJIIL;
                if (view9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("middleContentView");
                    view9 = null;
                }
                view9.setVisibility(0);
                View view10 = this.LJIIIIZZ;
                if (view10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topGradientView");
                    view10 = null;
                }
                view10.setVisibility(0);
                View view11 = this.LJIIIZ;
                if (view11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomGradientView");
                    view11 = null;
                }
                view11.setVisibility(0);
                Animator[] animatorArr6 = new Animator[1];
                ViewGroup viewGroup3 = this.LJJII;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rightBarView");
                    viewGroup3 = null;
                }
                animatorArr6[0] = ObjectAnimator.ofFloat(viewGroup3, "alpha", 0.0f, 1.0f);
                animatorSet.playTogether(animatorArr6);
                Animator[] animatorArr7 = new Animator[1];
                View view12 = this.LJIIJJI;
                if (view12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("floatWindowImageView");
                    view12 = null;
                }
                animatorArr7[0] = ObjectAnimator.ofFloat(view12, "alpha", 0.0f, 1.0f);
                animatorSet.playTogether(animatorArr7);
                View viewLJIIIIZZ3 = LJIIIIZZ();
                if (viewLJIIIIZZ3 != null) {
                    animatorSet.playTogether(ObjectAnimator.ofFloat(viewLJIIIIZZ3, "alpha", 0.0f, 1.0f));
                }
                Animator[] animatorArr8 = new Animator[1];
                View view13 = this.LJIIL;
                if (view13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("middleContentView");
                    view13 = null;
                }
                animatorArr8[0] = ObjectAnimator.ofFloat(view13, "alpha", 0.0f, 1.0f);
                animatorSet.playTogether(animatorArr8);
                Animator[] animatorArr9 = new Animator[1];
                View view14 = this.LJIIIIZZ;
                if (view14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topGradientView");
                    view14 = null;
                }
                animatorArr9[0] = ObjectAnimator.ofFloat(view14, "alpha", 0.0f, 1.0f);
                animatorSet.playTogether(animatorArr9);
                Animator[] animatorArr10 = new Animator[1];
                View view15 = this.LJIIIZ;
                if (view15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomGradientView");
                } else {
                    view = view15;
                }
                animatorArr10[0] = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
                animatorSet.playTogether(animatorArr10);
            }
            animatorSet.setDuration(200L);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0xB1
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view16 = null;
                    if (Intrinsics.areEqual(this.a.LJJJLZIJ, animatorSet)) {
                        this.a.LJJJLZIJ = null;
                    }
                    if (z) {
                        ViewGroup viewGroup4 = this.a.LJJII;
                        if (viewGroup4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rightBarView");
                            viewGroup4 = null;
                        }
                        viewGroup4.setVisibility(8);
                        View view17 = this.a.LJIIJJI;
                        if (view17 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("floatWindowImageView");
                            view17 = null;
                        }
                        view17.setVisibility(8);
                        View viewLJIIIIZZ4 = this.a.LJIIIIZZ();
                        if (viewLJIIIIZZ4 != null) {
                            viewLJIIIIZZ4.setVisibility(8);
                        }
                        View view18 = this.a.LJIIL;
                        if (view18 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("middleContentView");
                            view18 = null;
                        }
                        view18.setVisibility(8);
                        View view19 = this.a.LJIIIIZZ;
                        if (view19 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("topGradientView");
                            view19 = null;
                        }
                        view19.setVisibility(8);
                        View view20 = this.a.LJIIIZ;
                        if (view20 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bottomGradientView");
                        } else {
                            view16 = view20;
                        }
                        view16.setVisibility(8);
                    }
                }
            });
            this.LJJJLZIJ = animatorSet;
            animatorSet.start();
            return;
        }
        if (z) {
            ViewGroup viewGroup4 = this.LJJII;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightBarView");
                viewGroup4 = null;
            }
            viewGroup4.setAlpha(0.0f);
            View view16 = this.LJIIJJI;
            if (view16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("floatWindowImageView");
                view16 = null;
            }
            view16.setAlpha(0.0f);
            View viewLJIIIIZZ4 = LJIIIIZZ();
            if (viewLJIIIIZZ4 != null) {
                viewLJIIIIZZ4.setAlpha(0.0f);
            }
            View view17 = this.LJIIL;
            if (view17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("middleContentView");
                view17 = null;
            }
            view17.setAlpha(0.0f);
            View view18 = this.LJIIIIZZ;
            if (view18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topGradientView");
                view18 = null;
            }
            view18.setAlpha(0.0f);
            View view19 = this.LJIIIZ;
            if (view19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomGradientView");
                view19 = null;
            }
            view19.setAlpha(0.0f);
            C0OA2 c0oa24 = this.LJJJLL;
            if (c0oa24 != null && c0oa24.isShowing() && (c0oa2 = this.LJJJLL) != null) {
                c0oa2.LIZLLL();
            }
            View view20 = this.LJIIIIZZ;
            if (view20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topGradientView");
                view20 = null;
            }
            view20.setVisibility(8);
            View view21 = this.LJIIIZ;
            if (view21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomGradientView");
            } else {
                view = view21;
            }
            view.setVisibility(8);
            return;
        }
        ViewGroup viewGroup5 = this.LJJII;
        if (viewGroup5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightBarView");
            viewGroup5 = null;
        }
        viewGroup5.setVisibility(0);
        View view22 = this.LJIIJJI;
        if (view22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("floatWindowImageView");
            view22 = null;
        }
        view22.setVisibility(0);
        View viewLJIIIIZZ5 = LJIIIIZZ();
        if (viewLJIIIIZZ5 != null) {
            viewLJIIIIZZ5.setVisibility(0);
            viewLJIIIIZZ5.setAlpha(0.0f);
        }
        View view23 = this.LJIIL;
        if (view23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("middleContentView");
            view23 = null;
        }
        view23.setVisibility(0);
        View view24 = this.LJIIIIZZ;
        if (view24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topGradientView");
            view24 = null;
        }
        view24.setVisibility(0);
        View view25 = this.LJIIIIZZ;
        if (view25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topGradientView");
            view25 = null;
        }
        view25.setVisibility(0);
        ViewGroup viewGroup6 = this.LJJII;
        if (viewGroup6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightBarView");
            viewGroup6 = null;
        }
        viewGroup6.setAlpha(0.0f);
        View view26 = this.LJIIJJI;
        if (view26 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("floatWindowImageView");
            view26 = null;
        }
        view26.setAlpha(0.0f);
        View view27 = this.LJIIL;
        if (view27 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("middleContentView");
            view27 = null;
        }
        view27.setAlpha(0.0f);
        View view28 = this.LJIIIIZZ;
        if (view28 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topGradientView");
            view28 = null;
        }
        view28.setAlpha(0.0f);
        View view29 = this.LJIIIZ;
        if (view29 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomGradientView");
        } else {
            view = view29;
        }
        view.setAlpha(0.0f);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [com.bytedance.android.xr.fusion.AvCallPanelContainer$stateCallback$1] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0x9h] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0x9f] */
    public AvCallPanelContainer(XrAvCallActivity context, Lifecycle lifecycle, XrAvCallActivity lifecycleOwner, String callId, XrRoomInfo xrRoomInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(callId, "callId");
        this.LIZ = context;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = callId;
        this.LIZLLL = xrRoomInfo;
        this.LJJIFFI = new LinkedHashMap();
        this.LJJLIIIIJ = true;
        this.LJJLIL = new C1813490xBQ();
        this.LJJLJ = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 145));
        this.LJJLJLI = new InterfaceC1816800xGl() { // from class: X.0x9f
            @Override // X.InterfaceC1816800xGl
            public final void LIZ(int i, String roomId) {
                Intrinsics.checkNotNullParameter(roomId, "roomId");
            }

            @Override // X.InterfaceC1816800xGl
            public final void LIZIZ(String str, Integer num, RoomUpdateReason roomUpdateReason) {
                XrEvnModel xrEvnModel;
                AwemeCallExtraParam.CustomerCallParams customerCallParams;
                String imSchema;
                ChatBottomBtnPanel chatBottomBtnPanel;
                AvCallPanelContainer avCallPanelContainer = this.a;
                avCallPanelContainer.getClass();
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMemberStageChanged. uid=");
                sb.append(str);
                sb.append(", stage=");
                sb.append(num);
                sb.append(", reason=");
                sb.append(roomUpdateReason);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallPanelContainer", StringBuilderCache.release(sb), 1);
                if (num != null && num.intValue() != 0 && num.intValue() == 1) {
                    avCallPanelContainer.LJJIJIIJI(false);
                    avCallPanelContainer.LJJIIZ();
                    XrRoomInfo xrRoomInfo2 = avCallPanelContainer.LJI;
                    if (xrRoomInfo2 != null && (xrEvnModel = xrRoomInfo2.LJI) != null && (customerCallParams = xrEvnModel.getCustomerCallParams()) != null && (imSchema = customerCallParams.getImSchema()) != null && imSchema.length() != 0 && (chatBottomBtnPanel = avCallPanelContainer.LJJIII) != null) {
                        ChatBottomBtnPanel.LJ(chatBottomBtnPanel, true, false, "addCustomerServiceEntrance", 2);
                    }
                    XrRoomInfo xrRoomInfo3 = avCallPanelContainer.LJI;
                    if (xrRoomInfo3 != null) {
                        C1812400x9f callback = avCallPanelContainer.LJJLJLI;
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        xrRoomInfo3.LJJJJ.remove(callback);
                    }
                }
            }
        };
        this.LJJLL = new InterfaceC1813980xCD() { // from class: com.bytedance.android.xr.fusion.AvCallPanelContainer$stateCallback$1
            @Override // X.InterfaceC1813980xCD
            public final void LJ(RoomState fromState, RoomState toState, Object obj) {
                Intrinsics.checkNotNullParameter(fromState, "fromState");
                Intrinsics.checkNotNullParameter(toState, "toState");
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStateChanged. fromState=");
                sb.append(fromState);
                sb.append(", toState=");
                sb.append(toState);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallPanelContainer", StringBuilderCache.release(sb), 1);
                int i = C1813610xBc.LIZ[toState.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i == 5) {
                                    final AvCallPanelContainer avCallPanelContainer = this.a;
                                    C1822620xQ9.LJ(new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.AvCallPanelContainer$stateCallback$1$onStateChanged$5
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ Unit invoke() {
                                            avCallPanelContainer.LJJII();
                                            return Unit.INSTANCE;
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            final AvCallPanelContainer avCallPanelContainer2 = this.a;
                            C1822620xQ9.LJ(new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.AvCallPanelContainer$stateCallback$1$onStateChanged$4
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    AvCallPanelContainer avCallPanelContainer3 = avCallPanelContainer2;
                                    TextView textView = avCallPanelContainer3.LJIJJ;
                                    if (textView == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("videoStatusLeftTextView");
                                        textView = null;
                                    }
                                    textView.setText(avCallPanelContainer3.LIZ.getResources().getString(R.string.__res_0x7f11bb72));
                                    return Unit.INSTANCE;
                                }
                            });
                            return;
                        }
                        final AvCallPanelContainer avCallPanelContainer3 = this.a;
                        C1822620xQ9.LJ(new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.AvCallPanelContainer$stateCallback$1$onStateChanged$3
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() throws Resources.NotFoundException {
                                avCallPanelContainer3.LJJIIJZLJL();
                                return Unit.INSTANCE;
                            }
                        });
                        return;
                    }
                    final AvCallPanelContainer avCallPanelContainer4 = this.a;
                    C1822620xQ9.LJ(new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.AvCallPanelContainer$stateCallback$1$onStateChanged$2
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            avCallPanelContainer4.LJJIII();
                            return Unit.INSTANCE;
                        }
                    });
                    return;
                }
                final AvCallPanelContainer avCallPanelContainer5 = this.a;
                C1822620xQ9.LJ(new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.AvCallPanelContainer$stateCallback$1$onStateChanged$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        avCallPanelContainer5.LJJIIJ();
                        return Unit.INSTANCE;
                    }
                });
            }

            @Override // X.InterfaceC1813980xCD
            public final void LJFF(XrRoomInfo xrRoomInfo2, RoomState roomState, RoomState roomState2, Object obj) {
                C1442905e4.LIZ(xrRoomInfo2, roomState, roomState2);
            }
        };
        this.LJJZ = new InterfaceC1823580xRh() { // from class: X.0x9h
            @Override // X.InterfaceC1823580xRh
            @Deprecated(message = "这一套还不成熟，不保证业务逻辑的正确性，慎用！")
            public final void LJIIIIZZ(String source) {
                Intrinsics.checkNotNullParameter(source, "source");
            }

            @Override // X.InterfaceC1823580xRh
            public final void LJIL(int i, Boolean bool, String source, boolean z) {
                Intrinsics.checkNotNullParameter(source, "source");
            }

            @Override // X.InterfaceC1823580xRh
            public final void LJIIZILJ(int i, Boolean bool, String source, boolean z) {
                Intrinsics.checkNotNullParameter(source, "source");
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("摄像头开关变化， isCameraOn = ");
                sb.append(z);
                sb.append(" scene = ");
                sb.append(i);
                sb.append(" source = ");
                sb.append(source);
                xrRtcLogger.LIZJ(StringBuilderCache.release(sb), null);
                ChatBottomBtnPanel chatBottomBtnPanel = this.a.LJJIII;
                if (chatBottomBtnPanel != null) {
                    chatBottomBtnPanel.a = z;
                    ChatBottomBtnPanel.LJ(chatBottomBtnPanel, false, false, "onCameraStateChanged", 3);
                }
                this.a.LJJIJLIJ(!z);
            }
        };
    }
}
