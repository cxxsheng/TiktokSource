package com.bytedance.android.xr.fusion;

import X.AbstractC1812260x9R;
import X.AbstractC1814990xDq;
import X.AbstractC1816050xFY;
import X.C02RQ;
import X.C08GT;
import X.C0IRL;
import X.C0OA2;
import X.C0UNF;
import X.C0XNL;
import X.C1043940dAD;
import X.C1362030lRG;
import X.C1390910mBq;
import X.C1442905e4;
import X.C1746180vQr;
import X.C1810950x7K;
import X.C1810960x7L;
import X.C1810990x7O;
import X.C1811000x7P;
import X.C1811010x7Q;
import X.C1811190x7i;
import X.C1811210x7k;
import X.C1811240x7n;
import X.C1811270x7q;
import X.C1811280x7r;
import X.C1811360x7z;
import X.C1811390x82;
import X.C1811430x86;
import X.C1811490x8C;
import X.C1811500x8D;
import X.C1811620x8P;
import X.C1811890x8q;
import X.C1811990x90;
import X.C1812010x92;
import X.C1812280x9T;
import X.C1812290x9U;
import X.C1812390x9e;
import X.C1812410x9g;
import X.C1812460x9l;
import X.C1812490x9o;
import X.C1812590x9y;
import X.C1812620xA1;
import X.C1812660xA5;
import X.C1812670xA6;
import X.C1812680xA7;
import X.C1813090xAm;
import X.C1813570xBY;
import X.C1813620xBd;
import X.C1813750xBq;
import X.C1814110xCQ;
import X.C1814120xCR;
import X.C1814170xCW;
import X.C1814390xCs;
import X.C1814420xCv;
import X.C1814480xD1;
import X.C1814770xDU;
import X.C1814820xDZ;
import X.C1814980xDp;
import X.C1816820xGn;
import X.C1816900xGv;
import X.C1816950xH0;
import X.C1817110xHG;
import X.C1817200xHP;
import X.C1817210xHQ;
import X.C1817220xHR;
import X.C1817500xHt;
import X.C1817510xHu;
import X.C1817760xIJ;
import X.C1817870xIU;
import X.C1819650xLM;
import X.C1820150xMA;
import X.C1820480xMh;
import X.C1822330xPg;
import X.C1822360xPj;
import X.C1822560xQ3;
import X.C1822620xQ9;
import X.C1824700xTV;
import X.C1825270xUQ;
import X.C1826506yq;
import X.C1828640xZr;
import X.C19590911e4;
import X.C21015085a;
import X.C2234501CQz;
import X.C455140HmH;
import X.C455150HmI;
import X.C490510J5i;
import X.C500830Jdm;
import X.C831880WdT;
import X.HandlerC1812800xAJ;
import X.InterfaceC1296920jkF;
import X.InterfaceC1394370mHQ;
import X.InterfaceC1811220x7l;
import X.InterfaceC1811290x7s;
import X.InterfaceC1811550x8I;
import X.InterfaceC1811570x8K;
import X.InterfaceC1811970x8y;
import X.InterfaceC1812000x91;
import X.InterfaceC1812150x9G;
import X.InterfaceC1812690xA8;
import X.InterfaceC1813100xAn;
import X.InterfaceC1813980xCD;
import X.InterfaceC1814260xCf;
import X.InterfaceC1814730xDQ;
import X.InterfaceC1815200xEB;
import X.InterfaceC1816770xGi;
import X.InterfaceC1817040xH9;
import X.InterfaceC1817170xHM;
import X.InterfaceC1818530xJY;
import X.InterfaceC1818620xJh;
import X.InterfaceC1819490xL6;
import X.InterfaceC1820700xN3;
import X.InterfaceC1821100xNh;
import X.InterfaceC1822590xQ6;
import X.InterfaceC1823580xRh;
import X.InterfaceC1828090xYy;
import X.RunnableC1810880x7D;
import X.RunnableC1812480x9n;
import X.ViewOnClickListenerC1812500x9p;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS66S0100000_29;
import Y.ACListenerS73S0100000_36;
import Y.AObserverS259S0100000_29;
import Y.AUListenerS211S0200000_4;
import Y.AUListenerS218S0200000_20;
import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xferrari.effect.impl.XQStickerHintHelper;
import com.bytedance.android.xferrari.toast.IXQToast;
import com.bytedance.android.xr.ab.XrFix3480CrashExp;
import com.bytedance.android.xr.business.ab.XrAudioOutputSwitch;
import com.bytedance.android.xr.business.ab.XrClearInnerPush;
import com.bytedance.android.xr.business.ab.XrEffectIconOpt;
import com.bytedance.android.xr.business.ab.XrSafeNotifyABExperiment;
import com.bytedance.android.xr.business.chat.MsgContent;
import com.bytedance.android.xr.business.chat.presenter.XrChatMsgPresenter;
import com.bytedance.android.xr.business.chat.view.XrBottomDialogFragment;
import com.bytedance.android.xr.business.chat.view.XrCoordinatorLayout;
import com.bytedance.android.xr.business.chat.view.XrEmojiRecyclerView;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.business.effect.panel.view.XrSwitchButton;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.event.interceptor.XrtcCommonParamInterceptor;
import com.bytedance.android.xr.business.floatwindow.FlowerFloatWidget;
import com.bytedance.android.xr.business.floatwindow.RoundKornerFrameLayout;
import com.bytedance.android.xr.business.floatwindow.XrtcFloatWindowDowngradeHelper;
import com.bytedance.android.xr.business.incoming.MultiRingManager;
import com.bytedance.android.xr.business.incoming.SingleRingManager;
import com.bytedance.android.xr.business.incoming.XrtcRingManagerProxy;
import com.bytedance.android.xr.business.manager.XrNotificationUtils;
import com.bytedance.android.xr.business.manager.xr.RoomInfoUtils;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.business.manager.xr.XrBaseManager;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.bytedance.android.xr.business.model.FlowerTaskModel;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.fusion.AvCallPanelContainer;
import com.bytedance.android.xr.fusion.AvCallViewDelegate;
import com.bytedance.android.xr.fusion.IXrPreviewUIEventCallback;
import com.bytedance.android.xr.fusion.business.XrGameSceneManager;
import com.bytedance.android.xr.fusion.feedshare.FeedShareRoomABInfo;
import com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareEndReason;
import com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo;
import com.bytedance.android.xr.fusion.presenter.AVCallPresenter;
import com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter;
import com.bytedance.android.xr.fusion.view.XrFusionTextureViewController;
import com.bytedance.android.xr.fusion.view.XrSafeNotifyBannerView;
import com.bytedance.android.xr.group.room.RoomRole;
import com.bytedance.android.xr.group.room.RoomUpdateReason;
import com.bytedance.android.xr.group.room.UpdateAction;
import com.bytedance.android.xr.group.room.VoipRoomInfoManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.env.XrAppEnvImpl;
import com.bytedance.android.xr.impl.preload.XrtcPreloadHelper;
import com.bytedance.android.xr.impl.settings.XrCallingTaskSettings;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.ringtone.XrRingToneInfo;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xr.utils.SafeNotifyHelper;
import com.bytedance.android.xr.utils.SystemInteractManager;
import com.bytedance.android.xr.utils.XrDebugUtils;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xr.widget.FeedShareLiveFloatWidget;
import com.bytedance.android.xr.widget.dialog.FeedShareMoreFunctionDialog;
import com.bytedance.android.xr.widget.dialog.XrParticipantListDialog;
import com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi;
import com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.android.xr.xrsdk_api.model.BizInfo;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import com.bytedance.android.xr.xrsdk_api.model.EBizInfo;
import com.bytedance.android.xr.xrsdk_api.model.InitState;
import com.bytedance.android.xr.xrsdk_api.model.ItemSharingParam;
import com.bytedance.android.xr.xrsdk_api.model.ParticipantType;
import com.bytedance.android.xr.xrsdk_api.model.RecordState;
import com.bytedance.android.xr.xrsdk_api.model.TraceInfo;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum;
import com.bytedance.android.xr.xrsdkapi.base.setting.XrStickerPanelAddFavoriteAndSearchTabExpr;
import com.bytedance.android.xr.xrsdkapi.base.setting.XrSuccessSetting;
import com.bytedance.android.xrsdk.api.host.IXrFeedShareService;
import com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam;
import com.bytedance.android.xrsdk.api.model.XrFlowerTaskParam;
import com.bytedance.android.xrsdk.api.model.XrTextContent;
import com.bytedance.android.xrtc.host.XrtcHostServiceImpl;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.rocket.android.rtc.ui.component.BaseComponentStateHelper$headOnChangeListener$1;
import com.rocket.android.rtc.ui.component.ComponentClickListenerHelper;
import com.rocket.android.rtc.ui.util.XrPrecompileViewUtil;
import com.rocket.android.rtc.ui.view.XrNetworkQualityRemindDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.dependence.beauty.data.BeautyComposerInfo;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.zoom.XrPageZoomLargeExp;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import com.ss.android.ugc.aweme.tools.beauty.impl.view.InternalBeautyPanel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.awemepushapi.settings.IMHuaweiVoipSetting;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS117S1200000_36;
import kotlin.jvm.internal.ALambdaS129S1000000_36;
import kotlin.jvm.internal.ALambdaS147S0110000_36;
import kotlin.jvm.internal.ALambdaS161S1100000_36;
import kotlin.jvm.internal.ALambdaS20S0120000_36;
import kotlin.jvm.internal.ALambdaS212S1100000_36;
import kotlin.jvm.internal.ALambdaS310S0300000_36;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS644S0200000_36;
import kotlin.jvm.internal.ALambdaS76S2100000_36;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS973S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import my.maya.sdk.xrtc.business.effect.XRBeautyPanel;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class AvCallViewDelegate implements InterfaceC1822590xQ6, InterfaceC1814730xDQ, InterfaceC1818530xJY, InterfaceC1296920jkF, InterfaceC1823580xRh, InterfaceC1813100xAn {
    public static boolean q4 = true;
    public AvCallPanelContainer A;
    public C1810960x7L B;
    public C1810950x7K C;
    public XrSafeNotifyBannerView C1;
    public boolean C2;
    public final AvCallViewDelegate$xrFeedShareEventCallback$1 C3;
    public FeedShareInterPanelContainer D;
    public C1812010x92 E;
    public final Lazy F;
    public XRBeautyPanel G;
    public XrParticipantListDialog G2;
    public Function0<Unit> G3;
    public C1812490x9o H;
    public FrameLayout H0;
    public Dialog H1;
    public final AvCallViewDelegate$roomActionCallback$1 H2;
    public final Lazy H3;
    public InterfaceC1811570x8K I;

    /* renamed from: J, reason: collision with root package name */
    public XQStickerHintHelper f7380J;
    public C0OA2 K;
    public Configuration L;
    public FrameLayout L0;
    public final Lazy L1;
    public C1812460x9l M;
    public C1812460x9l N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f7381O;
    public boolean P;
    public View P0;
    public final Lazy P1;
    public final Lazy P2;
    public final AvCallViewDelegate$stateCallback$1 P3;
    public boolean Q;
    public final Lazy R;
    public boolean S;
    public boolean T;
    public final Lazy T1;
    public C0UNF T2;
    public volatile boolean U;
    public boolean V;
    public FrameLayout V0;
    public final Lazy V1;
    public ValueAnimator V2;
    public final C1811490x8C V3;
    public View W;

    /* renamed from: X, reason: collision with root package name */
    public View f7382X;

    /* renamed from: Y, reason: collision with root package name */
    public View f7383Y;
    public View Z;
    public final XrAvCallActivity a;
    public final FrameLayout b;
    public FrameLayout b1;
    public final Lazy b2;
    public final RunnableC1810880x7D b4;
    public String c;
    public Long d;
    public XrRoomInfo e;
    public C1811500x8D f;
    public boolean g;
    public View g1;
    public final AObserverS259S0100000_29 g2;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public InterfaceC1811290x7s k4;
    public boolean l;
    public volatile boolean l4;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7384m;
    public final C1812660xA5 m4;
    public boolean n;
    public final Lazy n4;
    public boolean o;
    public final ViewOnClickListenerC1812500x9p o3;
    public final Lazy o4;
    public boolean p;
    public FrameLayout p1;
    public final Lazy p2;
    public boolean p4;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public volatile boolean f7385t;
    public volatile Boolean u;
    public TextView u1;
    public final Lazy u2;
    public boolean v;
    public FlowerFloatWidget v1;
    public final Lazy v2;
    public boolean w;
    public boolean x;
    public FeedShareLiveFloatWidget x1;
    public final Lazy x2;
    public boolean y;
    public FrameLayout y1;
    public boolean y2;
    public XrNetworkQualityRemindDialog z;

    @Override // X.InterfaceC1296920jkF
    public final boolean onPanelSlide(View panel, View leftContentView, float f) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(leftContentView, "leftContentView");
        return false;
    }

    @Override // X.InterfaceC1822590xQ6
    public final IXrFeedShareEventCallback LJJ() {
        return this.C3;
    }

    public final void LJJJJL(final Intent intent, final Bundle bundle) throws Throwable {
        ServerRoom serverRoom;
        Long fromImUid;
        ServerRoom serverRoom2;
        Long fromImUid2;
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        XrGameSceneManager xrGameSceneManagerLJIJJLI2;
        AbstractC1814990xDq abstractC1814990xDq;
        XrRoomInfo xrRoomInfo;
        C1816900xGv roomMetaData;
        BizInfo bizInfoLIZJ;
        ItemSharingParam item_sharing;
        Integer version;
        C1816900xGv roomMetaData2;
        BizInfo bizInfoLIZJ2;
        ItemSharingParam item_sharing2;
        Integer version2;
        XrEvnModel xrEvnModel;
        String str;
        boolean z;
        boolean zLJIL;
        XrEvnModel xrEvnModel2;
        XrGameSceneManager xrGameSceneManagerLJIJJLI3;
        XrRoomInfo xrRoomInfo2;
        XrEvnModel xrEvnModel3;
        XrEvnModel xrEvnModel4;
        XrRoomInfo xrRoomInfo3;
        XrGameSceneManager xrGameSceneManagerLJIJJLI4;
        XrRoomInfo xrRoomInfo4;
        XrRoomInfo xrRoomInfo5;
        XrRoomInfo xrRoomInfo6;
        XrRoomInfo xrRoomInfo7;
        AbstractC1814990xDq abstractC1814990xDq2;
        XrGameSceneManager xrGameSceneManagerLJIJJLI5;
        XrGameSceneManager xrGameSceneManagerLJIJJLI6;
        XrGameSceneManager xrGameSceneManagerLJIJJLI7;
        C1812280x9T c1812280x9TLIZJ;
        ServerRoom serverRoom3;
        C1812280x9T c1812280x9TLIZJ2;
        XrEvnModel xrEvnModel5;
        FlowerTaskModel flowerTaskModel;
        XrEvnModel xrEvnModel6;
        FlowerTaskModel flowerTaskModel2;
        View view;
        XrEvnModel xrEvnModel7;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        XrEvnModel xrEvnModel8;
        XrEvnModel xrEvnModel9;
        XrRoomInfo xrRoomInfo8;
        ServerRoom serverRoom4;
        InitState initState;
        XrRingToneInfo xrRingToneInfo;
        long longExtra = intent.getLongExtra("call_id", -1L);
        long jLongValue = 0;
        if (intent.getLongExtra("call_id", -1L) < 0 && 1 != 0) {
            XrToast xrToast = XrToast.a;
            ToastType toastType = ToastType.TYPE_NORMAL;
            xrToast.getClass();
            XrToast.LIZJ(null, "加房失败", toastType, null);
            this.a.finish();
            return;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initData, callId = ");
        sb.append(longExtra);
        xrRtcLogger.LJI("AvCallViewDelegate", StringBuilderCache.release(sb));
        String strValueOf = String.valueOf(longExtra);
        this.c = strValueOf;
        if (this.e == null) {
            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
            this.e = C1817110xHG.LIZJ(String.valueOf(strValueOf));
        }
        XrRoomInfo xrRoomInfo9 = this.e;
        if (xrRoomInfo9 != null && (xrRingToneInfo = xrRoomInfo9.LJII) != null) {
            XrRingToneInfo.LIZJ(xrRingToneInfo, this);
        }
        XrRoomInfo xrRoomInfo10 = this.e;
        if (xrRoomInfo10 != null) {
            xrRoomInfo10.LJJIZ(this.H2);
        }
        XrRoomInfo xrRoomInfo11 = this.e;
        if (xrRoomInfo11 != null) {
            xrRoomInfo11.LJJJI(this.P3);
        }
        XrRoomInfo xrRoomInfo12 = this.e;
        if (xrRoomInfo12 != null && (serverRoom4 = xrRoomInfo12.LIZJ) != null && (initState = serverRoom4.getInitState()) != null) {
            initState.getEntrance_type();
        }
        String stringExtra = intent.getStringExtra("con_id");
        if (stringExtra == null || stringExtra.length() == 0) {
            XrRoomInfo xrRoomInfo13 = this.e;
            long jLongValue2 = (xrRoomInfo13 == null || (serverRoom2 = xrRoomInfo13.LIZJ) == null || (fromImUid2 = serverRoom2.getFromImUid()) == null) ? 0L : fromImUid2.longValue();
            XrRoomInfo xrRoomInfo14 = this.e;
            if (xrRoomInfo14 != null && (serverRoom = xrRoomInfo14.LIZJ) != null && (fromImUid = serverRoom.getFromImUid()) != null) {
                jLongValue = fromImUid.longValue();
            }
            stringExtra = C02RQ.LIZ(jLongValue2, jLongValue);
        }
        if (this.l) {
            String stringExtra2 = intent.getStringExtra("room_id");
            long longExtra2 = intent.getLongExtra("create_time", -1L);
            String stringExtra3 = intent.getStringExtra("trace_id");
            String stringExtra4 = intent.getStringExtra("trace_path");
            long longExtra3 = intent.getLongExtra("click_push_duration", -1L);
            boolean booleanExtra = intent.getBooleanExtra("is_group_chat", false);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (longExtra3 != -1) {
                linkedHashMap.put("duration_outer_push_click", Long.valueOf(longExtra3));
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (stringExtra3 != null) {
                linkedHashMap2.put("trace_id", stringExtra3);
            }
            if (stringExtra4 != null) {
                linkedHashMap2.put("trace_path", stringExtra4);
            }
            XrRoomInfo xrRoomInfo15 = this.e;
            if (xrRoomInfo15 != null) {
                xrRoomInfo15.LIZLLL = new TraceInfo(Long.valueOf(longExtra2), linkedHashMap, linkedHashMap2, true);
            }
            if (longExtra3 != -1) {
                XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
                if (stringExtra2 == null && ((xrRoomInfo8 = this.e) == null || (stringExtra2 = xrRoomInfo8.LJIIZILJ()) == null)) {
                    stringExtra2 = "";
                }
                Long lValueOf = Long.valueOf(longExtra2);
                Long lValueOf2 = Long.valueOf(longExtra3);
                String str2 = booleanExtra ? "group" : "personal";
                JSONObject jSONObject = new JSONObject();
                if (lValueOf != null) {
                    jSONObject.put("create_time", lValueOf.longValue());
                }
                if (lValueOf2 != null) {
                    jSONObject.put("duration_outer_push_click", lValueOf2.longValue());
                }
                if (stringExtra3 != null) {
                    jSONObject.put("trace_id", stringExtra3);
                }
                if (stringExtra4 != null) {
                    jSONObject.put("trace_path", stringExtra4);
                }
                XrRtcMonitorHelper.LJIJI(stringExtra2, str2, null, null, null, "push", null, null, null, jSONObject, null, 3548);
            }
        }
        boolean booleanExtra2 = intent.getBooleanExtra("from_debug_page", false);
        long longExtra4 = intent.getLongExtra("start_call_millis", Long.MAX_VALUE);
        this.i = intent.getBooleanExtra("av_call_is_auto_accept", false);
        this.j = intent.getBooleanExtra("av_call_is_auto_refused", false);
        this.d = Long.valueOf(longExtra4);
        this.r = true;
        if (this.i) {
            C1814480xD1 c1814480xD1 = C1814480xD1.LIZ;
            XrRoomInfo xrRoomInfo16 = this.e;
            c1814480xD1.LIZ(xrRoomInfo16 != null ? xrRoomInfo16.LJIIZILJ() : null, "AvCallViewDelegate");
        }
        if (intent.getBooleanExtra("av_call_is_click_accept", false)) {
            C1814480xD1 c1814480xD12 = C1814480xD1.LIZ;
            XrRoomInfo xrRoomInfo17 = this.e;
            c1814480xD12.LIZIZ(xrRoomInfo17 != null ? xrRoomInfo17.LJIIZILJ() : null, "AvCallViewDelegate");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("initData, isAutoAccept = ");
        sb2.append(this.i);
        sb2.append(", isAutoRefused = ");
        sb2.append(this.j);
        sb2.append(" role=");
        XrRoomInfo xrRoomInfo18 = this.e;
        sb2.append(xrRoomInfo18 != null ? xrRoomInfo18.LIZ : null);
        xrRtcLogger.LJI("AvCallViewDelegate", StringBuilderCache.release(sb2));
        XrRoomInfo xrRoomInfo19 = this.e;
        String onlineStatus = (xrRoomInfo19 == null || (xrEvnModel9 = xrRoomInfo19.LJI) == null) ? null : xrEvnModel9.getOnlineStatus();
        XrRoomInfo xrRoomInfo20 = this.e;
        this.f = new C1811500x8D(Long.valueOf(longExtra), stringExtra, (xrRoomInfo20 == null || (xrEvnModel8 = xrRoomInfo20.LJI) == null) ? null : xrEvnModel8.getOnlineDot(), onlineStatus, booleanExtra2, this.d, this.i, 128);
        xrRtcLogger.LJI("AvCallViewDelegate", "initPanel");
        this.B = null;
        this.D = null;
        this.C = null;
        XrAvCallActivity xrAvCallActivity = this.a;
        Lifecycle lifecycle = xrAvCallActivity.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        XrAvCallActivity xrAvCallActivity2 = this.a;
        String str3 = this.c;
        if (str3 == null) {
            str3 = "";
        }
        this.A = new AvCallPanelContainer(xrAvCallActivity, lifecycle, xrAvCallActivity2, str3, this.e);
        FrameLayout frameLayout = this.V0;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fusionPanelContainer");
            frameLayout = null;
        }
        if (frameLayout.getChildCount() > 0) {
            FrameLayout frameLayout2 = this.V0;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fusionPanelContainer");
                frameLayout2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout2);
        }
        AvCallPanelContainer avCallPanelContainer = this.A;
        if (avCallPanelContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
            avCallPanelContainer = null;
        }
        FrameLayout frameLayout3 = this.V0;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fusionPanelContainer");
            frameLayout3 = null;
        }
        avCallPanelContainer.LIZLLL(frameLayout3, intent);
        if (!((Boolean) XrFix3480CrashExp.LIZ.getValue()).booleanValue() || this.E == null) {
            String str4 = this.c;
            if (str4 == null) {
                str4 = "";
            }
            this.E = new C1812010x92(str4, this.a, new AvCallViewDelegate$getComponentListener$1(this), this.e);
        }
        C1812010x92 c1812010x92 = this.E;
        if (c1812010x92 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("componentController");
            c1812010x92 = null;
        }
        AvCallPanelContainer avCallPanelContainer2 = this.A;
        if (avCallPanelContainer2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
            avCallPanelContainer2 = null;
        }
        c1812010x92.LIZ(avCallPanelContainer2.LJIJ());
        C1812010x92 c1812010x922 = this.E;
        if (c1812010x922 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("componentController");
            c1812010x922 = null;
        }
        c1812010x922.getClass();
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrComponentController", "start.", 1);
        ComponentClickListenerHelper componentClickListenerHelper = c1812010x922.LIZJ;
        componentClickListenerHelper.getClass();
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap2 = C1817110xHG.LIZ;
        componentClickListenerHelper.LIZLLL = C1817110xHG.LIZJ(componentClickListenerHelper.LIZIZ);
        componentClickListenerHelper.LJ = XQContext.INSTANCE.getContextSecurity();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("start. roomInfo:role=");
        XrRoomInfo xrRoomInfo21 = componentClickListenerHelper.LIZLLL;
        sb3.append(xrRoomInfo21 != null ? xrRoomInfo21.LIZ : null);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "ComponentClickListenerHelper", StringBuilderCache.release(sb3), 1);
        XrRoomInfo xrRoomInfo22 = componentClickListenerHelper.LIZLLL;
        if (xrRoomInfo22 != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo22.LJIIIZ()) != null) {
            xrCollectDeviceManagerLJIIIZ.LIZ(componentClickListenerHelper.LJFF, true);
        }
        C1811990x90 c1811990x90 = c1812010x922.LIZLLL;
        c1811990x90.getClass();
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "BaseComponentStateHelper", "start.", 1);
        XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(c1811990x90.LIZ);
        c1811990x90.LIZJ = xrRoomInfoLIZJ;
        if (xrRoomInfoLIZJ != null) {
            xrRoomInfoLIZJ.LJJJI(c1811990x90.LJ);
        }
        XrRoomInfo xrRoomInfo23 = c1811990x90.LIZJ;
        if (xrRoomInfo23 != null) {
            xrRoomInfo23.LJJJ(c1811990x90.LJFF);
        }
        if (!XrAudioOutputSwitch.LIZ()) {
            Lazy<SystemInteractManager> lazy = SystemInteractManager.LJIIIIZZ;
            if (C1812620xA1.LIZ().LIZLLL()) {
                c1811990x90.LIZIZ(true);
            }
            SystemInteractManager systemInteractManagerLIZ = C1812620xA1.LIZ();
            BaseComponentStateHelper$headOnChangeListener$1 headOnListener = c1811990x90.LIZLLL;
            systemInteractManagerLIZ.getClass();
            Intrinsics.checkNotNullParameter(headOnListener, "headOnListener");
            systemInteractManagerLIZ.LJII.add(headOnListener);
        }
        c1811990x90.LJIIIZ();
        C1813750xBq c1813750xBq = c1812010x922.LJ;
        if (c1813750xBq != null) {
            c1813750xBq.LIZIZ();
        }
        if (intent.getBooleanExtra("is_switch_to_av_call", false)) {
            AvCallPanelContainer avCallPanelContainer3 = this.A;
            if (avCallPanelContainer3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
                avCallPanelContainer3 = null;
            }
            avCallPanelContainer3.LJII(true, false);
            this.p = true;
            LJJLJLI(this, Boolean.TRUE, null, 2);
            AvCallPanelContainer avCallPanelContainer4 = this.A;
            if (avCallPanelContainer4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
                avCallPanelContainer4 = null;
            }
            avCallPanelContainer4.LJJIJIIJIL(1);
        }
        XrRoomInfo xrRoomInfo24 = this.e;
        if ((xrRoomInfo24 != null ? xrRoomInfo24.LIZ : null) == RoomRole.CALLER && !this.Q && xrRoomInfo24 != null && (xrEvnModel7 = xrRoomInfo24.LJI) != null && !xrEvnModel7.isInitGameCall()) {
            LJJLIIIJLLLLLLLZ();
        }
        if (intent.getBooleanExtra("need_back_to_float_window", false)) {
            AvCallPanelContainer avCallPanelContainer5 = this.A;
            if (avCallPanelContainer5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
                avCallPanelContainer5 = null;
            }
            C1811890x8q c1811890x8qLJIJ = avCallPanelContainer5.LJIJ();
            c1811890x8qLJIJ.getClass();
            InterfaceC1811970x8y interfaceC1811970x8y = c1811890x8qLJIJ.LJIJI;
            if (interfaceC1811970x8y != null && (view = interfaceC1811970x8y.getView()) != null) {
                C1822620xQ9.LJFF(2500L, new ALambdaS561S0200000_36(this, view, 38));
            }
        }
        XrRoomInfo xrRoomInfo25 = this.e;
        if (xrRoomInfo25 != null && xrRoomInfo25.LJJIIJZLJL()) {
            FlowerFloatWidget flowerFloatWidget = this.v1;
            if (flowerFloatWidget == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flowerFloatWidget");
                flowerFloatWidget = null;
            }
            flowerFloatWidget.LJ();
            FlowerFloatWidget flowerFloatWidget2 = this.v1;
            if (flowerFloatWidget2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flowerFloatWidget");
                flowerFloatWidget2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(flowerFloatWidget2, new View.OnClickListener() { // from class: com.bytedance.android.xr.fusion.AvCallViewDelegate$initPanel$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, AvCallViewDelegate$initPanel$2.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(AvCallViewDelegate$initPanel$2 avCallViewDelegate$initPanel$2, View view2) {
                    String taskEnterFrom;
                    String str5;
                    InterfaceC1811550x8I interfaceC1811550x8ILJJJ;
                    XrEvnModel xrEvnModel10;
                    FlowerTaskModel flowerTaskModel3;
                    XrEvnModel xrEvnModel11;
                    FlowerTaskModel flowerTaskModel4;
                    XrFlowerTaskParam xrFlowerTaskParam;
                    FlowerFloatWidget flowerFloatWidget3 = avCallViewDelegate$initPanel$2.a.v1;
                    String simpleName = null;
                    if (flowerFloatWidget3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("flowerFloatWidget");
                        flowerFloatWidget3 = null;
                    }
                    if (flowerFloatWidget3.u) {
                        XrRoomInfo xrRoomInfo26 = avCallViewDelegate$initPanel$2.a.e;
                        if (xrRoomInfo26 == null || (xrEvnModel11 = xrRoomInfo26.LJI) == null || (flowerTaskModel4 = xrEvnModel11.getFlowerTaskModel()) == null || (xrFlowerTaskParam = flowerTaskModel4.LIZIZ) == null || (taskEnterFrom = xrFlowerTaskParam.getTaskEnterFrom()) == null) {
                            taskEnterFrom = "flower";
                        }
                        XrRoomInfo xrRoomInfo27 = avCallViewDelegate$initPanel$2.a.e;
                        if (xrRoomInfo27 == null || (xrEvnModel10 = xrRoomInfo27.LJI) == null || (flowerTaskModel3 = xrEvnModel10.getFlowerTaskModel()) == null || (str5 = flowerTaskModel3.LJ) == null) {
                            str5 = UGCMonitor.TYPE_VIDEO;
                        }
                        if (C1822330xPg.LIZ(XQContextImpl.LJIIIIZZ().getCurrentActivity()) && (interfaceC1811550x8ILJJJ = avCallViewDelegate$initPanel$2.a.LJJJ()) != null) {
                            interfaceC1811550x8ILJJJ.LJIILL();
                        }
                        TimeUnit unit = TimeUnit.MILLISECONDS;
                        ALambdaS76S2100000_36 aLambdaS76S2100000_36 = new ALambdaS76S2100000_36(avCallViewDelegate$initPanel$2.a, taskEnterFrom, str5, 0);
                        Intrinsics.checkNotNullParameter(unit, "unit");
                        AndroidSchedulers.mainThread().scheduleDirect(new RunnableC1812480x9n(aLambdaS76S2100000_36), 500L, unit);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(System.currentTimeMillis());
                            sb4.append(",2,");
                            sb4.append(avCallViewDelegate$initPanel$2.toString());
                            sb4.append(',');
                            if (view2 != null) {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb4.append(simpleName);
                            sb4.append(',');
                            sb4.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb4.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.x.fus.AvCallViewDelegate$initPanel$2", "com_bytedance_android_xr_fusion_AvCallViewDelegate$initPanel$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            FlowerFloatWidget flowerFloatWidget3 = this.v1;
            if (flowerFloatWidget3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flowerFloatWidget");
                flowerFloatWidget3 = null;
            }
            C1822360xPj.LJI(flowerFloatWidget3);
            XrRoomInfo xrRoomInfo26 = this.e;
            if ((xrRoomInfo26 == null || (xrEvnModel6 = xrRoomInfo26.LJI) == null || (flowerTaskModel2 = xrEvnModel6.getFlowerTaskModel()) == null || !flowerTaskModel2.LJ()) ? false : true) {
                XrRoomInfo xrRoomInfo27 = this.e;
                if (xrRoomInfo27 != null && (xrEvnModel5 = xrRoomInfo27.LJI) != null && (flowerTaskModel = xrEvnModel5.getFlowerTaskModel()) != null && flowerTaskModel.LJI) {
                    FlowerFloatWidget flowerFloatWidget4 = this.v1;
                    if (flowerFloatWidget4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("flowerFloatWidget");
                        flowerFloatWidget4 = null;
                    }
                    flowerFloatWidget4.LJI();
                } else {
                    FlowerFloatWidget flowerFloatWidget5 = this.v1;
                    if (flowerFloatWidget5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("flowerFloatWidget");
                        flowerFloatWidget5 = null;
                    }
                    flowerFloatWidget5.getClass();
                    C1812290x9U c1812290x9ULJ = XrCallingTaskSettings.LJ();
                    String strLJIIIZ = (c1812290x9ULJ == null || (c1812280x9TLIZJ2 = c1812290x9ULJ.LIZJ()) == null || !c1812280x9TLIZJ2.LJIIJJI()) ? null : c1812280x9TLIZJ2.LJIIIZ();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("getCallWidgetStartText，ret=");
                    sb4.append(strLJIIIZ);
                    xrRtcLogger.LJI("XrCallingTaskSettings", StringBuilderCache.release(sb4));
                    if (strLJIIIZ != null && strLJIIIZ.length() != 0) {
                        TextView textView = flowerFloatWidget5.f7364t;
                        if (textView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tipView");
                            textView = null;
                        }
                        textView.setText(strLJIIIZ);
                    } else {
                        TextView textView2 = flowerFloatWidget5.f7364t;
                        if (textView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tipView");
                            textView2 = null;
                        }
                        textView2.setText(flowerFloatWidget5.getContext().getResources().getString(R.string.__res_0x7f11ba74));
                    }
                }
            } else {
                XrRoomInfo xrRoomInfo28 = this.e;
                if (xrRoomInfo28 != null && xrRoomInfo28.LJJIIZI()) {
                    FlowerFloatWidget flowerFloatWidget6 = this.v1;
                    if (flowerFloatWidget6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("flowerFloatWidget");
                        flowerFloatWidget6 = null;
                    }
                    XrRoomInfo xrRoomInfo29 = this.e;
                    flowerFloatWidget6.LJFF((xrRoomInfo29 == null || (serverRoom3 = xrRoomInfo29.LIZJ) == null) ? null : serverRoom3.getCallId());
                } else {
                    FlowerFloatWidget flowerFloatWidget7 = this.v1;
                    if (flowerFloatWidget7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("flowerFloatWidget");
                        flowerFloatWidget7 = null;
                    }
                    flowerFloatWidget7.getClass();
                    C1812290x9U c1812290x9ULJ2 = XrCallingTaskSettings.LJ();
                    String strLJ = (c1812290x9ULJ2 == null || (c1812280x9TLIZJ = c1812290x9ULJ2.LIZJ()) == null || !c1812280x9TLIZJ.LJIIJJI()) ? null : c1812280x9TLIZJ.LJ();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("getCallFeedWidgetStartText，ret=");
                    sb5.append(strLJ);
                    xrRtcLogger.LJI("XrCallingTaskSettings", StringBuilderCache.release(sb5));
                    if (strLJ == null || strLJ.length() == 0) {
                        strLJ = flowerFloatWidget7.getContext().getResources().getString(R.string.__res_0x7f11ba71);
                        Intrinsics.checkNotNull(strLJ);
                    }
                    TextView textView3 = flowerFloatWidget7.f7364t;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tipView");
                        textView3 = null;
                    }
                    textView3.setText(strLJ);
                }
            }
            Activity[] activityStack = ActivityStack.getActivityStack();
            Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
            for (Activity activity : ArraysKt___ArraysKt.reversed(activityStack)) {
                if (TextUtils.equals(activity.getClass().getName(), "com.ss.android.ugc.aweme.im.sdk.relations.RelationSelectActivity")) {
                    activity.finish();
                }
            }
        } else {
            FlowerFloatWidget flowerFloatWidget8 = this.v1;
            if (flowerFloatWidget8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flowerFloatWidget");
                flowerFloatWidget8 = null;
            }
            C1822360xPj.LJFF(flowerFloatWidget8);
        }
        LJJJJLI(AFLambdaS334S0000000_36.get$arr$(118));
        XrRoomInfo xrRoomInfo30 = this.e;
        if (xrRoomInfo30 != null && (xrGameSceneManagerLJIJJLI5 = xrRoomInfo30.LJIJJLI()) != null && xrGameSceneManagerLJIJJLI5.LJII() && intent.getBooleanExtra("each_other_call", false)) {
            this.C2 = false;
            XrRoomInfo xrRoomInfo31 = this.e;
            if (xrRoomInfo31 != null && (xrGameSceneManagerLJIJJLI7 = xrRoomInfo31.LJIJJLI()) != null) {
                xrGameSceneManagerLJIJJLI7.LIZ((InterfaceC1820700xN3) this.P2.getValue(), this.f7384m);
            }
            XrRoomInfo xrRoomInfo32 = this.e;
            if (xrRoomInfo32 != null && (xrGameSceneManagerLJIJJLI6 = xrRoomInfo32.LJIJJLI()) != null) {
                xrGameSceneManagerLJIJJLI6.LJIJJ(AFLambdaS394S0000000_36.get$arr$(17), true);
            }
        }
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("isCurrentFragmentExists = ");
        XrFeedShareSceneManager.a.getClass();
        sb6.append(XrFeedShareSceneManager.LJIILLIIL());
        sb6.append(", state =");
        XrRoomInfo xrRoomInfo33 = this.e;
        sb6.append(xrRoomInfo33 != null ? xrRoomInfo33.LJJIL : null);
        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "AvCallViewDelegate", StringBuilderCache.release(sb6), 1);
        boolean booleanExtra3 = intent.getBooleanExtra("av_call_from_feed_share", false);
        boolean z2 = this.l || ((xrRoomInfo5 = this.e) != null && xrRoomInfo5.LJJIJIIJI()) || (((xrRoomInfo6 = this.e) != null && xrRoomInfo6.LJJ()) || !((xrRoomInfo7 = this.e) == null || (abstractC1814990xDq2 = xrRoomInfo7.LJJIIZ) == null || !abstractC1814990xDq2.LJII()));
        this.g = intent.getBooleanExtra("is_switch_to_av_call", false);
        XrRoomInfo xrRoomInfo34 = this.e;
        final boolean z3 = (xrRoomInfo34 == null || (xrGameSceneManagerLJIJJLI4 = xrRoomInfo34.LJIJJLI()) == null || !xrGameSceneManagerLJIJJLI4.LJII() || !z2 || this.g || (xrRoomInfo4 = this.e) == null || !xrRoomInfo4.LJJIFFI()) ? false : true;
        XrRoomInfo xrRoomInfo35 = this.e;
        boolean z4 = (xrRoomInfo35 == null || (xrEvnModel4 = xrRoomInfo35.LJI) == null || !xrEvnModel4.isInitGameCall() || (xrRoomInfo3 = this.e) == null || !xrRoomInfo3.LJJIIZ() || this.f7384m) ? false : true;
        XrRoomInfo xrRoomInfo36 = this.e;
        boolean z5 = (xrRoomInfo36 == null || (xrGameSceneManagerLJIJJLI3 = xrRoomInfo36.LJIJJLI()) == null || !xrGameSceneManagerLJIJJLI3.LJII() || (xrRoomInfo2 = this.e) == null || (xrEvnModel3 = xrRoomInfo2.LJI) == null || !xrEvnModel3.getZoomInGameScene()) ? false : true;
        this.P = XrFeedShareSceneManager.LJIILLIIL() && z2 && !this.g && !LJJJJZI();
        boolean booleanExtra4 = intent.getBooleanExtra("is_auto_show_feed_share", false);
        Lazy lazy2 = SafeNotifyHelper.LIZ;
        boolean z6 = (SafeNotifyHelper.LIZ(this.e) || C1816950xH0.LJII(this.e) || (!booleanExtra3 && !this.P && !booleanExtra4)) ? false : true;
        this.Q = z6;
        if (z6) {
            XrRoomInfo xrRoomInfo37 = this.e;
            if (xrRoomInfo37 == null || (xrEvnModel2 = xrRoomInfo37.LJI) == null) {
                z = true;
            } else {
                z = true;
                xrEvnModel2.setFeedShareCall(true);
            }
            if (!this.g) {
                this.n = z;
            }
            boolean z7 = booleanExtra4 && XrFeedShareSceneManager.LJIILLIIL() && intent.getBooleanExtra("av_call_from_feed_share_window", false);
            if (!XrFeedShareSceneManager.LJIILLIIL()) {
                zLJIL = booleanExtra3 || booleanExtra4;
            } else {
                zLJIL = XrFeedShareSceneManager.LJIL();
            }
            LJJLJ(this, this.g, zLJIL, z7, 8);
        } else if (z3 || z4 || z5) {
            XrRoomInfo xrRoomInfo38 = this.e;
            if (xrRoomInfo38 != null && (xrGameSceneManagerLJIJJLI2 = xrRoomInfo38.LJIJJLI()) != null) {
                xrGameSceneManagerLJIJJLI2.LIZ((InterfaceC1820700xN3) this.P2.getValue(), this.f7384m);
            }
            XrRoomInfo xrRoomInfo39 = this.e;
            if (xrRoomInfo39 != null && (xrGameSceneManagerLJIJJLI = xrRoomInfo39.LJIJJLI()) != null) {
                xrGameSceneManagerLJIJJLI.LJIJJ(AFLambdaS394S0000000_36.get$arr$(17), false);
            }
        }
        int i = 0;
        final boolean booleanExtra5 = intent.getBooleanExtra("is_voip_push", false);
        final boolean zAreEqual = Intrinsics.areEqual(intent.getStringExtra("av_call_show_type"), "top_banner");
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("initData, setAutoAccept, fromBackgroundNotification=");
        sb7.append(zAreEqual);
        sb7.append(",isFromNewStyleBackgroundNotification=");
        sb7.append(zAreEqual);
        sb7.append(", isAutoAccept=");
        sb7.append(this.i);
        sb7.append(", isFromPush=");
        sb7.append(this.l);
        sb7.append(", isVoipPush=");
        sb7.append(booleanExtra5);
        xrRtcLogger2.LJI("AvCallViewDelegate", StringBuilderCache.release(sb7));
        if (booleanExtra5 || zAreEqual) {
            if (this.i) {
                XrRoomInfo xrRoomInfo40 = this.e;
                if (xrRoomInfo40 != null && (xrEvnModel = xrRoomInfo40.LJI) != null) {
                    xrEvnModel.setAutoAccept(true);
                }
            } else if (this.j) {
                C1814420xCv c1814420xCv = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.REFUSED.getValue()), "200", "req_permission_failed", 3);
                XrRoomInfo xrRoomInfo41 = this.e;
                if (xrRoomInfo41 != null && (abstractC1814990xDq = xrRoomInfo41.LJJIIZ) != null) {
                    abstractC1814990xDq.LIZIZ(c1814420xCv);
                }
                this.a.finish();
                return;
            }
            if (zAreEqual && (xrRoomInfo = this.e) != null) {
                XrEvnModel xrEvnModel10 = xrRoomInfo.LJI;
                if (xrEvnModel10 != null) {
                    xrEvnModel10.setAcceptShowType("top_banner");
                }
                if (this.i) {
                    XrRtcMonitorHelper xrRtcMonitorHelper2 = XrRtcMonitorHelper.LIZ;
                    ServerRoom serverRoom5 = xrRoomInfo.LIZJ;
                    String roomId = serverRoom5 != null ? serverRoom5.getRoomId() : null;
                    ServerRoom serverRoom6 = xrRoomInfo.LIZJ;
                    String strLJI = XrRtcMonitorHelper.LJI(serverRoom6 != null ? serverRoom6.getCallType() : null);
                    XrEvnModel xrEvnModel11 = xrRoomInfo.LJI;
                    String source = xrEvnModel11 != null ? xrEvnModel11.getSource() : null;
                    String strLJII = XrRtcMonitorHelper.LJII(xrRoomInfo.LIZJ);
                    ServerRoom serverRoom7 = xrRoomInfo.LIZJ;
                    if (serverRoom7 != null && (roomMetaData2 = serverRoom7.getRoomMetaData()) != null && (bizInfoLIZJ2 = roomMetaData2.LIZJ()) != null && (item_sharing2 = bizInfoLIZJ2.getItem_sharing()) != null && (version2 = item_sharing2.getVersion()) != null && version2.intValue() > 0) {
                        i = 1;
                    }
                    Integer numValueOf = Integer.valueOf(i);
                    RoomState roomState = xrRoomInfo.LJJIL;
                    XrRtcMonitorHelper.LJIJJLI(roomId, strLJI, source, strLJII, numValueOf, roomState != null ? roomState.getValue() : null, "top_banner", 1);
                } else {
                    XrRtcMonitorHelper xrRtcMonitorHelper3 = XrRtcMonitorHelper.LIZ;
                    ServerRoom serverRoom8 = xrRoomInfo.LIZJ;
                    String roomId2 = serverRoom8 != null ? serverRoom8.getRoomId() : null;
                    ServerRoom serverRoom9 = xrRoomInfo.LIZJ;
                    String strLJI2 = XrRtcMonitorHelper.LJI(serverRoom9 != null ? serverRoom9.getCallType() : null);
                    XrEvnModel xrEvnModel12 = xrRoomInfo.LJI;
                    String source2 = xrEvnModel12 != null ? xrEvnModel12.getSource() : null;
                    String strLJII2 = XrRtcMonitorHelper.LJII(xrRoomInfo.LIZJ);
                    ServerRoom serverRoom10 = xrRoomInfo.LIZJ;
                    if (serverRoom10 != null && (roomMetaData = serverRoom10.getRoomMetaData()) != null && (bizInfoLIZJ = roomMetaData.LIZJ()) != null && (item_sharing = bizInfoLIZJ.getItem_sharing()) != null && (version = item_sharing.getVersion()) != null && version.intValue() > 0) {
                        i = 1;
                    }
                    Integer numValueOf2 = Integer.valueOf(i);
                    RoomState roomState2 = xrRoomInfo.LJJIL;
                    XrRtcMonitorHelper.LJIJJLI(roomId2, strLJI2, source2, strLJII2, numValueOf2, roomState2 != null ? roomState2.getValue() : null, "top_banner", 3);
                }
            }
        }
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("initData.., info = ");
        XrRoomInfo xrRoomInfo42 = this.e;
        sb8.append(xrRoomInfo42 != null ? xrRoomInfo42.LIZJ : null);
        xrRtcLogger2.LJI("AvCallViewDelegate", StringBuilderCache.release(sb8));
        LJJJJLL(intent, new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.AvCallViewDelegate$initData$beforeInitRtcTask$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                XrRoomInfo xrRoomInfo43;
                String strLJIIZILJ;
                AbstractC1814990xDq abstractC1814990xDq3;
                C1817220xHR c1817220xHR;
                XrEvnModel xrEvnModel13;
                boolean booleanExtra6 = intent.getBooleanExtra("enter_av_call_from_inner_push", false);
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("xr/innerpush, fromInnerPush = ");
                sb9.append(booleanExtra6);
                IMLog.i(StringBuilderCache.release(sb9));
                Lazy lazy3 = SafeNotifyHelper.LIZ;
                if ((SafeNotifyHelper.LIZ(this.e) || C1816950xH0.LJII(this.e)) && !booleanExtra6) {
                    XrRtcLogger.LIZ.LJI("AvCallViewDelegate", "skip auto accept due to forbid");
                } else {
                    AvCallViewDelegate avCallViewDelegate = this;
                    if ((avCallViewDelegate.P || z3 || ((zAreEqual || booleanExtra5) && avCallViewDelegate.i)) && ((xrRoomInfo43 = avCallViewDelegate.e) == null || !xrRoomInfo43.LJJ())) {
                        XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append("initData, beforeInitRtcTask, isAutoAccept=");
                        sb10.append(this.i);
                        sb10.append(", isFromBackgroundNotification=");
                        sb10.append(zAreEqual);
                        xrRtcLogger3.LJI("AvCallViewDelegate", StringBuilderCache.release(sb10));
                        XrRoomInfo xrRoomInfo44 = this.e;
                        if (xrRoomInfo44 != null && (xrEvnModel13 = xrRoomInfo44.LJI) != null) {
                            xrEvnModel13.setHasClickAccept(true);
                        }
                        XrRoomInfo xrRoomInfo45 = this.e;
                        C1814480xD1 c1814480xD13 = C1814480xD1.LIZ;
                        if (xrRoomInfo45 != null) {
                            strLJIIZILJ = xrRoomInfo45.LJIIZILJ();
                        } else {
                            strLJIIZILJ = null;
                        }
                        c1814480xD13.LIZIZ(strLJIIZILJ, "beforeInitRtcTask");
                        XrRoomInfo xrRoomInfo46 = this.e;
                        if (xrRoomInfo46 != null && (c1817220xHR = xrRoomInfo46.LJJIIZI) != null) {
                            C1817220xHR.LJ(c1817220xHR, "click_accept", 0);
                        }
                        XrRoomInfo xrRoomInfo47 = this.e;
                        if (xrRoomInfo47 != null && (abstractC1814990xDq3 = xrRoomInfo47.LJJIIZ) != null) {
                            abstractC1814990xDq3.LJIILIIL(bundle, true, true, null);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }, AFLambdaS334S0000000_36.get$arr$(115));
        if (this.g) {
            str = null;
            C1814770xDU.f3758Y.LJJIZ(XrSceneEnum.INTERACT, null);
        } else {
            str = null;
        }
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append(" initData ");
        sb9.append(this.f);
        C1822560xQ3.LIZLLL(xrRtcLogger2, str, "AvCallViewDelegate", StringBuilderCache.release(sb9), 1);
        EventBus.getDefault().register(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v90, types: [com.bytedance.android.xr.fusion.ChatInterPanelContainer$initChatBottomView$1] */
    public final void LJJLL() throws Throwable {
        FeedShareRoomABInfo feedShareRoomABInfo;
        FeedShareInterPanelContainer feedShareInterPanelContainer;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        FeedShareRoomABInfo feedShareRoomABInfo2;
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryInitInteractivePanelchatPanelContainer: ");
        sb.append(this.B != null);
        sb.append(", feedShareInterPanelContainer: ");
        sb.append(this.D != null);
        ViewGroup viewGroup = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", StringBuilderCache.release(sb), 1);
        XrRoomInfo xrRoomInfo = this.e;
        if (((xrRoomInfo == null || (xrGameSceneManagerLJIJJLI = xrRoomInfo.LJIJJLI()) == null || !xrGameSceneManagerLJIJJLI.LJII()) ? false : true) && !C1820480xMh.LIZ(this.e)) {
            if (this.C == null) {
                XrAvCallActivity xrAvCallActivity = this.a;
                Lifecycle lifecycle = xrAvCallActivity.getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                XrAvCallActivity xrAvCallActivity2 = this.a;
                String str = this.c;
                if (str == null) {
                    str = "";
                }
                final C1810950x7K c1810950x7K = new C1810950x7K(xrAvCallActivity, lifecycle, xrAvCallActivity2, str);
                FrameLayout rootView = this.V0;
                if (rootView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fusionPanelContainer");
                    rootView = null;
                }
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "OriginInterPanelContainer", "attach.", 1);
                ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
                c1810950x7K.LJIJJLI = C1817110xHG.LIZJ(c1810950x7K.LIZJ);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c1810950x7K.LIZ), R.layout.__res_0x7f0d4557, rootView, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                c1810950x7K.LJIJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                rootView.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                View view = c1810950x7K.LJIJI;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layout");
                    view = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dwr);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                c1810950x7K.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View view2 = c1810950x7K.LJIJI;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layout");
                    view2 = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.dwu);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                c1810950x7K.LJ = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                View view3 = c1810950x7K.LJIJI;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layout");
                    view3 = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ri__res_0x7f0a740f);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                c1810950x7K.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                View view4 = c1810950x7K.LJIJI;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layout");
                    view4 = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.rja);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                c1810950x7K.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                View view5 = c1810950x7K.LJIJI;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layout");
                    view5 = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.top_layout);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
                c1810950x7K.LJIIJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                View view6 = c1810950x7K.LJIJI;
                if (view6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layout");
                    view6 = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.dmq);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
                c1810950x7K.LJIIJJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
                View view7 = c1810950x7K.LJIJI;
                if (view7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layout");
                    view7 = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.l7h);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
                c1810950x7K.LJIIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
                View view8 = c1810950x7K.LJIJI;
                if (view8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layout");
                    view8 = null;
                }
                Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id._1ld_res_0x7f0ab38a), "findViewById(...)");
                View view9 = c1810950x7K.LJIJI;
                if (view9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layout");
                    view9 = null;
                }
                Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.wlv), "findViewById(...)");
                View view10 = c1810950x7K.LJIJI;
                if (view10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layout");
                    view10 = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.l6x);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
                c1810950x7K.LJIILIIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
                View view11 = c1810950x7K.LJIJI;
                if (view11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layout");
                    view11 = null;
                }
                Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id.l6y), "findViewById(...)");
                View view12 = c1810950x7K.LJIJI;
                if (view12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layout");
                    view12 = null;
                }
                Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id.l6z), "findViewById(...)");
                View view13 = c1810950x7K.LJIJI;
                if (view13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layout");
                    view13 = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view13, R.id.v___res_0x7f0a9229);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
                c1810950x7K.LJIILJJIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
                View view14 = c1810950x7K.LJIJI;
                if (view14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layout");
                    view14 = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view14, R.id.b9p);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
                c1810950x7K.LJIILL = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
                View view15 = c1810950x7K.LJIJI;
                if (view15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layout");
                    view15 = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view15, R.id.b33);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
                c1810950x7K.LJIILLIIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
                View view16 = c1810950x7K.LJIJI;
                if (view16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layout");
                    view16 = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view16, R.id.ber);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
                c1810950x7K.LJIIZILJ = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
                View view17 = c1810950x7K.LJIJI;
                if (view17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layout");
                    view17 = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view17, R.id.b_r);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
                c1810950x7K.LJIJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
                FeedShareMoreFunctionDialog feedShareMoreFunctionDialog = new FeedShareMoreFunctionDialog(c1810950x7K.LIZ);
                c1810950x7K.LJIL = feedShareMoreFunctionDialog;
                Intrinsics.checkNotNull(feedShareMoreFunctionDialog);
                View view18 = (View) feedShareMoreFunctionDialog.LJIIJJI.getValue();
                Intrinsics.checkNotNullExpressionValue(view18, "<get-micView>(...)");
                c1810950x7K.LJII = view18;
                FeedShareMoreFunctionDialog feedShareMoreFunctionDialog2 = c1810950x7K.LJIL;
                Intrinsics.checkNotNull(feedShareMoreFunctionDialog2);
                View view19 = (View) feedShareMoreFunctionDialog2.LJIIIIZZ.getValue();
                Intrinsics.checkNotNullExpressionValue(view19, "<get-cameraView>(...)");
                c1810950x7K.LJIIIIZZ = view19;
                FeedShareMoreFunctionDialog feedShareMoreFunctionDialog3 = c1810950x7K.LJIL;
                Intrinsics.checkNotNull(feedShareMoreFunctionDialog3);
                View view20 = (View) feedShareMoreFunctionDialog3.LJIILJJIL.getValue();
                Intrinsics.checkNotNullExpressionValue(view20, "<get-volumeView>(...)");
                c1810950x7K.LJIIIZ = view20;
                XrFeedShareSceneManager.a.getClass();
                XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
                if (xrFeedShareLocalInfo != null && (feedShareRoomABInfo2 = xrFeedShareLocalInfo.LIZJ) != null) {
                    c1810950x7K.onInitRoomABAbility(feedShareRoomABInfo2);
                }
                c1810950x7K.LIZLLL();
                XrRoomInfo xrRoomInfo2 = c1810950x7K.LJIJJLI;
                int i = (xrRoomInfo2 == null || (xrCollectDeviceManagerLJIIIZ = xrRoomInfo2.LJIIIZ()) == null || !xrCollectDeviceManagerLJIIIZ.LJ()) ? R.drawable.__res_0x7f08759e : R.drawable.__res_0x7f08759f;
                ImageView imageView = c1810950x7K.LJIILL;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomMicView");
                    imageView = null;
                }
                imageView.setImageResource(i);
                View view21 = c1810950x7K.LJIIIZ;
                if (view21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("volumeView");
                    view21 = null;
                }
                view21.setVisibility(0);
                View view22 = c1810950x7K.LJIIJ;
                if (view22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topLayout");
                    view22 = null;
                }
                C1826506yq.LIZ(c1810950x7K.LIZ, view22);
                C1811890x8q c1811890x8q = new C1811890x8q();
                c1810950x7K.LJIJJ = c1811890x8q;
                View view23 = c1810950x7K.LJIJI;
                if (view23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layout");
                    view23 = null;
                }
                Intrinsics.checkNotNullParameter(view23, "view");
                c1811890x8q.LIZ = view23;
                c1811890x8q.LJJIIZ = "OriginInterPanelContainer";
                C1810990x7O visibleChanger = c1810950x7K.LJJIFFI;
                Intrinsics.checkNotNullParameter(visibleChanger, "visibleChanger");
                c1811890x8q.LIZIZ = visibleChanger;
                c1811890x8q.LJJI = new InterfaceC1811970x8y() { // from class: X.0x7d
                    @Override // X.InterfaceC1811970x8y
                    public final void LIZ(boolean z) {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final void LIZIZ(Integer num, String str2) {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final void LIZJ(Integer num) {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final void LJJIZ() {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final View getView() {
                        View view24 = c1810950x7K.LIZLLL;
                        if (view24 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("closeInteractView");
                            return null;
                        }
                        return view24;
                    }
                };
                c1811890x8q.LIZLLL = new InterfaceC1811970x8y() { // from class: X.0x7G
                    @Override // X.InterfaceC1811970x8y
                    public final void LIZIZ(Integer num, String str2) {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final void LIZJ(Integer num) {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final void LJJIZ() {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final View getView() {
                        View view24 = c1810950x7K.LJII;
                        if (view24 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("microphoneView");
                            return null;
                        }
                        return view24;
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final void LIZ(boolean z) {
                        int i2;
                        FeedShareMoreFunctionDialog feedShareMoreFunctionDialog4 = c1810950x7K.LJIL;
                        if (feedShareMoreFunctionDialog4 != null) {
                            feedShareMoreFunctionDialog4.LJI(z);
                        }
                        if (z) {
                            i2 = R.drawable.__res_0x7f08759f;
                        } else {
                            i2 = R.drawable.__res_0x7f08759e;
                        }
                        ImageView imageView2 = c1810950x7K.LJIILL;
                        if (imageView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bottomMicView");
                            imageView2 = null;
                        }
                        imageView2.setImageResource(i2);
                    }
                };
                c1811890x8q.LJ = new InterfaceC1811970x8y() { // from class: X.0x7H
                    @Override // X.InterfaceC1811970x8y
                    public final void LIZIZ(Integer num, String str2) {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final void LIZJ(Integer num) {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final void LJJIZ() {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final View getView() {
                        ImageView imageView2 = c1810950x7K.LJIILL;
                        if (imageView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bottomMicView");
                            return null;
                        }
                        return imageView2;
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final void LIZ(boolean z) {
                        int i2;
                        FeedShareMoreFunctionDialog feedShareMoreFunctionDialog4 = c1810950x7K.LJIL;
                        if (feedShareMoreFunctionDialog4 != null) {
                            feedShareMoreFunctionDialog4.LJI(z);
                        }
                        if (z) {
                            i2 = R.drawable.__res_0x7f08759f;
                        } else {
                            i2 = R.drawable.__res_0x7f08759e;
                        }
                        ImageView imageView2 = c1810950x7K.LJIILL;
                        if (imageView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bottomMicView");
                            imageView2 = null;
                        }
                        imageView2.setImageResource(i2);
                    }
                };
                c1811890x8q.LIZJ = new InterfaceC1811970x8y() { // from class: X.0x7J
                    @Override // X.InterfaceC1811970x8y
                    public final void LIZIZ(Integer num, String str2) {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final void LIZJ(Integer num) {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final void LJJIZ() {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final View getView() {
                        View view24 = c1810950x7K.LJIIIIZZ;
                        if (view24 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cameraView");
                            return null;
                        }
                        return view24;
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final void LIZ(boolean z) {
                        FeedShareMoreFunctionDialog feedShareMoreFunctionDialog4 = c1810950x7K.LJIL;
                        if (feedShareMoreFunctionDialog4 != null) {
                            feedShareMoreFunctionDialog4.LJ(z);
                        }
                    }
                };
                c1811890x8q.LJIIIIZZ = new InterfaceC1811970x8y() { // from class: X.0x7e
                    @Override // X.InterfaceC1811970x8y
                    public final void LIZ(boolean z) {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final void LIZIZ(Integer num, String str2) {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final void LIZJ(Integer num) {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final void LJJIZ() {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final View getView() {
                        View view24 = c1810950x7K.LJIILLIIL;
                        if (view24 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("inviteView");
                            return null;
                        }
                        return view24;
                    }
                };
                c1811890x8q.LJIIJ = new InterfaceC1811970x8y() { // from class: X.0x7f
                    @Override // X.InterfaceC1811970x8y
                    public final void LIZ(boolean z) {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final void LIZIZ(Integer num, String str2) {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final void LIZJ(Integer num) {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final void LJJIZ() {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final View getView() {
                        View view24 = c1810950x7K.LJIJ;
                        if (view24 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("screenView");
                            return null;
                        }
                        return view24;
                    }
                };
                c1811890x8q.LJIL = new InterfaceC1811970x8y() { // from class: X.0x7g
                    @Override // X.InterfaceC1811970x8y
                    public final void LIZ(boolean z) {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final void LIZIZ(Integer num, String str2) {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final void LIZJ(Integer num) {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final void LJJIZ() {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final View getView() {
                        View view24 = c1810950x7K.LJIIIZ;
                        if (view24 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("volumeView");
                            return null;
                        }
                        return view24;
                    }
                };
                c1811890x8q.LJJ = new InterfaceC1811970x8y() { // from class: X.0x7X
                    @Override // X.InterfaceC1811970x8y
                    public final void LIZ(boolean z) {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final void LIZIZ(Integer num, String str2) {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final void LIZJ(Integer num) {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final void LJJIZ() {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final View getView() {
                        View view24 = c1810950x7K.LJFF;
                        if (view24 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("moreFunctionView");
                            return null;
                        }
                        return view24;
                    }
                };
                c1811890x8q.LJIIIZ = new InterfaceC1811970x8y() { // from class: X.0x7S
                    @Override // X.InterfaceC1811970x8y
                    public final void LIZ(boolean z) {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final void LIZIZ(Integer num, String str2) {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final void LIZJ(Integer num) {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final void LJJIZ() {
                    }

                    @Override // X.InterfaceC1811970x8y
                    public final View getView() {
                        AvatarImageView avatarImageView = c1810950x7K.LJIIZILJ;
                        if (avatarImageView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("avatarInviteView");
                            return null;
                        }
                        return avatarImageView;
                    }
                };
                C1812410x9g c1812410x9g = C1812410x9g.LIZ;
                View view24 = c1810950x7K.LIZLLL;
                if (view24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("closeInteractView");
                    view24 = null;
                }
                C1812410x9g.LJFF(c1812410x9g, 4, view24, false, c1810950x7K.LIZ.getResources().getString(R.string.__res_0x7f11b9ce), c1810950x7K.LIZJ, false, 100);
                View view25 = c1810950x7K.LJIIIIZZ;
                if (view25 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cameraView");
                    view25 = null;
                }
                C1812410x9g.LJFF(c1812410x9g, 3, view25, false, c1810950x7K.LIZ.getResources().getString(R.string.__res_0x7f11ba08), c1810950x7K.LIZJ, false, 100);
                View view26 = c1810950x7K.LJII;
                if (view26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("microphoneView");
                    view26 = null;
                }
                C1812410x9g.LJFF(c1812410x9g, 2, view26, false, c1810950x7K.LIZ.getResources().getString(R.string.__res_0x7f11bae7), c1810950x7K.LIZJ, false, 100);
                View view27 = c1810950x7K.LJIIIZ;
                if (view27 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("volumeView");
                    view27 = null;
                }
                C1812410x9g.LJFF(c1812410x9g, 3, view27, false, c1810950x7K.LIZ.getResources().getString(R.string.__res_0x7f11baf7), c1810950x7K.LIZJ, false, 100);
                View view28 = c1810950x7K.LJIILLIIL;
                if (view28 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inviteView");
                    view28 = null;
                }
                C1812410x9g.LJFF(c1812410x9g, 3, view28, false, c1810950x7K.LIZ.getResources().getString(R.string.__res_0x7f11ba1d), c1810950x7K.LIZJ, false, 100);
                AvatarImageView avatarImageView = c1810950x7K.LJIIZILJ;
                if (avatarImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("avatarInviteView");
                    avatarImageView = null;
                }
                C1812410x9g.LJFF(c1812410x9g, 3, avatarImageView, false, c1810950x7K.LIZ.getResources().getString(R.string.__res_0x7f11ba1d), c1810950x7K.LIZJ, false, 100);
                View view29 = c1810950x7K.LJIJ;
                if (view29 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenView");
                    view29 = null;
                }
                C1812410x9g.LJFF(c1812410x9g, 3, view29, false, null, c1810950x7K.LIZJ, false, 108);
                LJJIZ().LIZ(c1810950x7K.LIZIZ());
                this.C = c1810950x7K;
                return;
            }
            return;
        }
        XrFeedShareSceneManager.a.getClass();
        if (XrFeedShareSceneManager.LJJIIJ()) {
            if (this.D == null) {
                if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
                    final XrAvCallActivity xrAvCallActivity3 = this.a;
                    final Lifecycle lifecycle2 = xrAvCallActivity3.getLifecycle();
                    Intrinsics.checkNotNullExpressionValue(lifecycle2, "<get-lifecycle>(...)");
                    final XrAvCallActivity xrAvCallActivity4 = this.a;
                    String str2 = this.c;
                    final String str3 = str2 != null ? str2 : "";
                    final AvCallViewDelegate$getComponentListener$1 avCallViewDelegate$getComponentListener$1 = new AvCallViewDelegate$getComponentListener$1(this);
                    feedShareInterPanelContainer = new FeedShareInterPanelContainer(xrAvCallActivity3, lifecycle2, xrAvCallActivity4, str3, avCallViewDelegate$getComponentListener$1) { // from class: X.0x8Y
                        @Override // com.bytedance.android.xr.fusion.FeedShareInterPanelContainer, X.InterfaceC1811550x8I
                        public final void LJIILL() {
                            super.LJIILL();
                            Context context = this.LIZ;
                            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation((Activity) context, 4);
                        }

                        @Override // com.bytedance.android.xr.fusion.FeedShareInterPanelContainer, X.InterfaceC1811550x8I
                        public final void LJFF() {
                            super.LJFF();
                            ViewGroup viewGroup2 = this.LJFF;
                            ViewGroup viewGroup3 = null;
                            if (viewGroup2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("landscapeLayout");
                                viewGroup2 = null;
                            }
                            viewGroup2.setVisibility(8);
                            ViewGroup viewGroup4 = this.LJ;
                            if (viewGroup4 != null) {
                                viewGroup3 = viewGroup4;
                            } else {
                                Intrinsics.throwUninitializedPropertyAccessException("portraitLayout");
                            }
                            viewGroup3.setVisibility(0);
                            Context context = this.LIZ;
                            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation((Activity) context, 4);
                        }

                        @Override // com.bytedance.android.xr.fusion.FeedShareInterPanelContainer
                        public final void LJIJ(ViewGroup rootView2) {
                            Intrinsics.checkNotNullParameter(rootView2, "rootView");
                            super.LJIJ(rootView2);
                            View view30 = this.LJIIJJI;
                            if (view30 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("bottomLayout");
                                view30 = null;
                            }
                            view30.setBackground(ContextCompat.getDrawable(this.LIZ, R.color.transparent));
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(xrAvCallActivity3, lifecycle2, xrAvCallActivity4, str3, avCallViewDelegate$getComponentListener$1);
                            Intrinsics.checkNotNullParameter(xrAvCallActivity3, "context");
                            Intrinsics.checkNotNullParameter(lifecycle2, "lifecycle");
                            Intrinsics.checkNotNullParameter(xrAvCallActivity4, "lifecycleOwner");
                            Intrinsics.checkNotNullParameter(str3, "callId");
                            Intrinsics.checkNotNullParameter(avCallViewDelegate$getComponentListener$1, "componentListener");
                        }
                    };
                } else {
                    XrAvCallActivity xrAvCallActivity5 = this.a;
                    Lifecycle lifecycle3 = xrAvCallActivity5.getLifecycle();
                    Intrinsics.checkNotNullExpressionValue(lifecycle3, "<get-lifecycle>(...)");
                    XrAvCallActivity xrAvCallActivity6 = this.a;
                    String str4 = this.c;
                    feedShareInterPanelContainer = new FeedShareInterPanelContainer(xrAvCallActivity5, lifecycle3, xrAvCallActivity6, str4 != null ? str4 : "", new AvCallViewDelegate$getComponentListener$1(this));
                }
                FrameLayout frameLayout = this.V0;
                if (frameLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fusionPanelContainer");
                } else {
                    viewGroup = frameLayout;
                }
                feedShareInterPanelContainer.LJIJ(viewGroup);
                LJJIZ().LIZ(feedShareInterPanelContainer.LIZIZ());
                this.D = feedShareInterPanelContainer;
                return;
            }
            return;
        }
        if (this.B == null) {
            XrAvCallActivity xrAvCallActivity7 = this.a;
            Lifecycle lifecycle4 = xrAvCallActivity7.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle4, "<get-lifecycle>(...)");
            XrAvCallActivity xrAvCallActivity8 = this.a;
            String str5 = this.c;
            if (str5 == null) {
                str5 = "";
            }
            final C1810960x7L c1810960x7L = new C1810960x7L(xrAvCallActivity7, lifecycle4, xrAvCallActivity8, str5);
            FrameLayout rootView2 = this.V0;
            if (rootView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fusionPanelContainer");
                rootView2 = null;
            }
            Intrinsics.checkNotNullParameter(rootView2, "rootView");
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "ChatInterPanelContainer", "attach.", 1);
            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap2 = C1817110xHG.LIZ;
            c1810960x7L.LJJIIZ = C1817110xHG.LIZJ(c1810960x7L.LIZJ);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c1810960x7L.LIZ), R.layout.__res_0x7f0d4558, rootView2, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            c1810960x7L.LJJIIJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
            rootView2.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            View view30 = c1810960x7L.LJJIIJ;
            if (view30 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                view30 = null;
            }
            final ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view30, R.id.bx1);
            Intrinsics.checkNotNull(viewGroup2);
            View view31 = c1810960x7L.LJJIIJ;
            if (view31 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                view31 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view31, R.id.uct);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
            c1810960x7L.LIZLLL = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
            View view32 = c1810960x7L.LJJIIJ;
            if (view32 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                view32 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view32, R.id.n8j);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
            c1810960x7L.LJ = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
            View view33 = c1810960x7L.LJJIIJ;
            if (view33 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                view33 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view33, R.id.dwr);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
            c1810960x7L.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
            View view34 = c1810960x7L.LJJIIJ;
            if (view34 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                view34 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view34, R.id.dwu);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "findViewById(...)");
            c1810960x7L.LJII = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
            View view35 = c1810960x7L.LJJIIJ;
            if (view35 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                view35 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view35, R.id.ri__res_0x7f0a740f);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "findViewById(...)");
            c1810960x7L.LJIIIIZZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18;
            View view36 = c1810960x7L.LJJIIJ;
            if (view36 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                view36 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view36, R.id.rja);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "findViewById(...)");
            c1810960x7L.LJIIIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19;
            View view37 = c1810960x7L.LJJIIJ;
            if (view37 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                view37 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view37, R.id.bks);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20, "findViewById(...)");
            c1810960x7L.LJJIFFI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20;
            View view38 = c1810960x7L.LJJIIJ;
            if (view38 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                view38 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view38, R.id.top_layout);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21, "findViewById(...)");
            c1810960x7L.LJIILJJIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21;
            View view39 = c1810960x7L.LJJIIJ;
            if (view39 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                view39 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view39, R.id.dmq);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22, "findViewById(...)");
            c1810960x7L.LJIILL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22;
            View view40 = c1810960x7L.LJJIIJ;
            if (view40 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                view40 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view40, R.id.l7h);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23, "findViewById(...)");
            c1810960x7L.LJIILLIIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23;
            View view41 = c1810960x7L.LJJIIJ;
            if (view41 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                view41 = null;
            }
            Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view41, R.id._1ld_res_0x7f0ab38a), "findViewById(...)");
            View view42 = c1810960x7L.LJJIIJ;
            if (view42 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                view42 = null;
            }
            Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view42, R.id.wlv), "findViewById(...)");
            View view43 = c1810960x7L.LJJIIJ;
            if (view43 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                view43 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view43, R.id.l6x);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24, "findViewById(...)");
            c1810960x7L.LJIIZILJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24;
            View view44 = c1810960x7L.LJJIIJ;
            if (view44 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                view44 = null;
            }
            Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view44, R.id.l6y), "findViewById(...)");
            View view45 = c1810960x7L.LJJIIJ;
            if (view45 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                view45 = null;
            }
            Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view45, R.id.l6z), "findViewById(...)");
            View view46 = c1810960x7L.LJJIIJ;
            if (view46 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                view46 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view46, R.id.v___res_0x7f0a9229);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25, "findViewById(...)");
            c1810960x7L.LJIJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25;
            View view47 = c1810960x7L.LJJIIJ;
            if (view47 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                view47 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view47, R.id.b33);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26, "findViewById(...)");
            c1810960x7L.LJIJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26;
            View view48 = c1810960x7L.LJJIIJ;
            if (view48 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                view48 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view48, R.id.ber);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27, "findViewById(...)");
            c1810960x7L.LJIJJ = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27;
            View view49 = c1810960x7L.LJJIIJ;
            if (view49 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                view49 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view49, R.id.b_r);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28, "findViewById(...)");
            c1810960x7L.LJIJJLI = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28;
            View view50 = c1810960x7L.LJJIIJ;
            if (view50 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                view50 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view50, R.id.lxd);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29, "findViewById(...)");
            c1810960x7L.LJIL = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29;
            View view51 = c1810960x7L.LJJIIJ;
            if (view51 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                view51 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view51, R.id.wna);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30, "findViewById(...)");
            c1810960x7L.LJJ = (XrEmojiRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30;
            View view52 = c1810960x7L.LJJIIJ;
            if (view52 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                view52 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view52, R.id.e7_);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31, "findViewById(...)");
            c1810960x7L.LJJI = (XrCoordinatorLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31;
            View view53 = c1810960x7L.LJJIIJ;
            if (view53 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                view53 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view53, R.id._1iy_res_0x7f0ab326);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32, "findViewById(...)");
            c1810960x7L.LJJII = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32;
            View view54 = c1810960x7L.LJJIIJ;
            if (view54 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                view54 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view54, R.id.n8s);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33, "findViewById(...)");
            c1810960x7L.LJIIJJI = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33;
            View view55 = c1810960x7L.LJJIIJ;
            if (view55 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                view55 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view55, R.id.bkn);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34, "findViewById(...)");
            c1810960x7L.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34, new ACListenerS66S0100000_29(c1810960x7L, 10));
            c1810960x7L.LJJIII = new ImageView(c1810960x7L.LIZ);
            int iDip2Px = (int) UIUtils.dip2Px(c1810960x7L.LIZ, 24.0f);
            ImageView imageView2 = c1810960x7L.LJJIII;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("microphoneViewExternal");
                imageView2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, new ViewGroup.LayoutParams(iDip2Px, iDip2Px));
            ImageView imageView3 = c1810960x7L.LJJIII;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("microphoneViewExternal");
                imageView3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS40S0100000_2(c1810960x7L, 1001));
            FeedShareMoreFunctionDialog feedShareMoreFunctionDialog4 = new FeedShareMoreFunctionDialog(c1810960x7L.LIZ);
            c1810960x7L.LJJIIZI = feedShareMoreFunctionDialog4;
            Intrinsics.checkNotNull(feedShareMoreFunctionDialog4);
            View view56 = (View) feedShareMoreFunctionDialog4.LJIIJJI.getValue();
            Intrinsics.checkNotNullExpressionValue(view56, "<get-micView>(...)");
            c1810960x7L.LJIIJ = view56;
            FeedShareMoreFunctionDialog feedShareMoreFunctionDialog5 = c1810960x7L.LJJIIZI;
            Intrinsics.checkNotNull(feedShareMoreFunctionDialog5);
            View view57 = (View) feedShareMoreFunctionDialog5.LJIIIIZZ.getValue();
            Intrinsics.checkNotNullExpressionValue(view57, "<get-cameraView>(...)");
            c1810960x7L.LJIIL = view57;
            FeedShareMoreFunctionDialog feedShareMoreFunctionDialog6 = c1810960x7L.LJJIIZI;
            Intrinsics.checkNotNull(feedShareMoreFunctionDialog6);
            View view58 = (View) feedShareMoreFunctionDialog6.LJIILJJIL.getValue();
            Intrinsics.checkNotNullExpressionValue(view58, "<get-volumeView>(...)");
            c1810960x7L.LJIILIIL = view58;
            XrFeedShareLocalInfo xrFeedShareLocalInfo2 = XrFeedShareSceneManager.g;
            if (xrFeedShareLocalInfo2 != null && (feedShareRoomABInfo = xrFeedShareLocalInfo2.LIZJ) != null) {
                c1810960x7L.onInitRoomABAbility(feedShareRoomABInfo);
            }
            View view59 = c1810960x7L.LJIIIIZZ;
            if (view59 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moreFunctionView");
                view59 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view59, new ACListenerS73S0100000_36(c1810960x7L, 6));
            c1810960x7L.LIZLLL();
            C1362030lRG c1362030lRG = new C1362030lRG(c1810960x7L.LIZ);
            XrEmojiRecyclerView xrEmojiRecyclerView = c1810960x7L.LJJ;
            XrEmojiRecyclerView xrEmojiRecyclerView2 = xrEmojiRecyclerView;
            if (xrEmojiRecyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("emojiRecyclerView");
                xrEmojiRecyclerView2 = 0;
            }
            xrEmojiRecyclerView2.LJIJJLI(c1810960x7L.LIZ, c1362030lRG, new InterfaceC1812150x9G() { // from class: com.bytedance.android.xr.fusion.ChatInterPanelContainer$initChatBottomView$1
                @Override // X.InterfaceC1812150x9G
                public final void LIZ(final int i2, final int i3, final long j, final String secUid, final Emoji emoji) {
                    Intrinsics.checkNotNullParameter(secUid, "secUid");
                    Intrinsics.checkNotNullParameter(emoji, "emoji");
                    XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onEmojiShow x1 = ");
                    sb2.append(i2);
                    sb2.append(", y1 = ");
                    sb2.append(i3);
                    sb2.append(", imUid = ");
                    sb2.append(j);
                    C1822560xQ3.LIZLLL(xrRtcLogger2, null, "ChatInterPanelContainer", StringBuilderCache.release(sb2), 1);
                    final C1810960x7L c1810960x7L2 = c1810960x7L;
                    final ViewGroup viewGroup3 = viewGroup2;
                    C1822620xQ9.LIZLLL(new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.ChatInterPanelContainer$initChatBottomView$1$onEmojiShow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
                        /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
                        /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            ?? EmptyList;
                            ViewGroup.LayoutParams layoutParams;
                            List<ServerRoomParticipant> listLJIILL;
                            C1746180vQr c1746180vQr = new C1746180vQr(c1810960x7L2.LIZ, viewGroup3);
                            c1746180vQr.LIZ(emoji);
                            XrRoomInfo xrRoomInfo3 = c1810960x7L2.LJJIIZ;
                            if (xrRoomInfo3 != null && (listLJIILL = xrRoomInfo3.LJIILL()) != null) {
                                EmptyList = new ArrayList();
                                for (Object obj : listLJIILL) {
                                    ServerRoomParticipant serverRoomParticipant = (ServerRoomParticipant) obj;
                                    if (serverRoomParticipant.isOnTheCall() || serverRoomParticipant.isAccepted()) {
                                        EmptyList.add(obj);
                                    }
                                }
                            } else {
                                EmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            if (EmptyList.size() > 2) {
                                long j2 = j;
                                String secUid2 = secUid;
                                Intrinsics.checkNotNullParameter(secUid2, "secUid");
                                XrUserManager.LJI(j2, secUid2, new C1812590x9y(c1746180vQr));
                            } else {
                                AvatarImageView avatarImageView2 = c1746180vQr.LJ;
                                if (avatarImageView2 != null) {
                                    C1822360xPj.LJFF(avatarImageView2);
                                }
                            }
                            View view60 = c1746180vQr.LIZJ;
                            if (view60 != null) {
                                layoutParams = view60.getLayoutParams();
                            } else {
                                layoutParams = null;
                            }
                            final View view61 = c1746180vQr.LIZJ;
                            if (view61 != null) {
                                int i4 = i2;
                                int i5 = i3;
                                final ViewGroup viewGroup4 = viewGroup3;
                                view61.setX(i4);
                                view61.setY(i5);
                                viewGroup4.addView(view61, layoutParams);
                                TimonTransmit.android_view_View_postDelayed(view61, new Runnable() { // from class: X.07lH
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup4, view61);
                                    }
                                }, PageSessionHandleDelay.DEFAULT);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
            });
            XrCoordinatorLayout xrCoordinatorLayout = c1810960x7L.LJJI;
            if (xrCoordinatorLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coordinatorlayout");
                xrCoordinatorLayout = null;
            }
            xrCoordinatorLayout.setScrollCallback(c1362030lRG);
            XrCoordinatorLayout xrCoordinatorLayout2 = c1810960x7L.LJJI;
            if (xrCoordinatorLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coordinatorlayout");
                xrCoordinatorLayout2 = null;
            }
            xrCoordinatorLayout2.setActionMoveCallBack(c1810960x7L.LJJIJL);
            Context context = c1810960x7L.LIZ;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation((Activity) context) == 0) {
                c1810960x7L.LJJIJIL = 0;
                ViewGroup viewGroup3 = c1810960x7L.LJ;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("landscapeLayout");
                    viewGroup3 = null;
                }
                viewGroup3.setVisibility(0);
                ViewGroup viewGroup4 = c1810960x7L.LIZLLL;
                if (viewGroup4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("portraitLayout");
                    viewGroup4 = null;
                }
                viewGroup4.setVisibility(8);
            }
            View view60 = c1810960x7L.LJIILJJIL;
            if (view60 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topLayout");
                view60 = null;
            }
            C1826506yq.LIZ(c1810960x7L.LIZ, view60);
            C1811890x8q c1811890x8q2 = new C1811890x8q();
            c1810960x7L.LJJIIJZLJL = c1811890x8q2;
            View view61 = c1810960x7L.LJJIIJ;
            if (view61 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                view61 = null;
            }
            Intrinsics.checkNotNullParameter(view61, "view");
            c1811890x8q2.LIZ = view61;
            c1811890x8q2.LJJIIZ = "ChatInterPanelContainer";
            C1811000x7P visibleChanger2 = c1810960x7L.LJJIJLIJ;
            Intrinsics.checkNotNullParameter(visibleChanger2, "visibleChanger");
            c1811890x8q2.LIZIZ = visibleChanger2;
            c1811890x8q2.LJJI = new InterfaceC1811970x8y() { // from class: X.0x7Z
                @Override // X.InterfaceC1811970x8y
                public final void LIZ(boolean z) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LIZIZ(Integer num, String str6) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LIZJ(Integer num) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LJJIZ() {
                }

                @Override // X.InterfaceC1811970x8y
                public final View getView() {
                    View view62 = c1810960x7L.LJI;
                    if (view62 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("closeFeedView");
                        return null;
                    }
                    return view62;
                }
            };
            c1811890x8q2.LIZLLL = new InterfaceC1811970x8y() { // from class: X.0x7E
                @Override // X.InterfaceC1811970x8y
                public final void LIZIZ(Integer num, String str6) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LIZJ(Integer num) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LJJIZ() {
                }

                @Override // X.InterfaceC1811970x8y
                public final View getView() {
                    View view62 = c1810960x7L.LJIIJ;
                    if (view62 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("microphoneView");
                        return null;
                    }
                    return view62;
                }

                @Override // X.InterfaceC1811970x8y
                public final void LIZ(boolean z) {
                    int i2;
                    FeedShareMoreFunctionDialog feedShareMoreFunctionDialog7 = c1810960x7L.LJJIIZI;
                    if (feedShareMoreFunctionDialog7 != null) {
                        feedShareMoreFunctionDialog7.LJI(z);
                    }
                    if (z) {
                        i2 = R.drawable.__res_0x7f081f0c;
                    } else {
                        i2 = R.drawable.__res_0x7f081f0a;
                    }
                    ImageView imageView4 = c1810960x7L.LJIIJJI;
                    ImageView imageView5 = null;
                    if (imageView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("landScapeMicStatus");
                        imageView4 = null;
                    }
                    imageView4.setImageResource(i2);
                    ImageView imageView6 = c1810960x7L.LJJIII;
                    if (imageView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("microphoneViewExternal");
                    } else {
                        imageView5 = imageView6;
                    }
                    imageView5.setImageResource(i2);
                }
            };
            c1811890x8q2.LJ = new InterfaceC1811970x8y() { // from class: X.0x7F
                @Override // X.InterfaceC1811970x8y
                public final void LIZIZ(Integer num, String str6) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LIZJ(Integer num) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LJJIZ() {
                }

                @Override // X.InterfaceC1811970x8y
                public final View getView() {
                    ImageView imageView4 = c1810960x7L.LJIIJJI;
                    if (imageView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("landScapeMicStatus");
                        return null;
                    }
                    return imageView4;
                }

                @Override // X.InterfaceC1811970x8y
                public final void LIZ(boolean z) {
                    int i2;
                    FeedShareMoreFunctionDialog feedShareMoreFunctionDialog7 = c1810960x7L.LJJIIZI;
                    if (feedShareMoreFunctionDialog7 != null) {
                        feedShareMoreFunctionDialog7.LJI(z);
                    }
                    if (z) {
                        i2 = R.drawable.__res_0x7f081f0c;
                    } else {
                        i2 = R.drawable.__res_0x7f081f0a;
                    }
                    ImageView imageView4 = c1810960x7L.LJIIJJI;
                    ImageView imageView5 = null;
                    if (imageView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("landScapeMicStatus");
                        imageView4 = null;
                    }
                    imageView4.setImageResource(i2);
                    ImageView imageView6 = c1810960x7L.LJJIII;
                    if (imageView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("microphoneViewExternal");
                    } else {
                        imageView5 = imageView6;
                    }
                    imageView5.setImageResource(i2);
                }
            };
            c1811890x8q2.LIZJ = new InterfaceC1811970x8y() { // from class: X.0x7I
                @Override // X.InterfaceC1811970x8y
                public final void LIZIZ(Integer num, String str6) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LIZJ(Integer num) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LJJIZ() {
                }

                @Override // X.InterfaceC1811970x8y
                public final View getView() {
                    View view62 = c1810960x7L.LJIIL;
                    if (view62 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cameraView");
                        return null;
                    }
                    return view62;
                }

                @Override // X.InterfaceC1811970x8y
                public final void LIZ(boolean z) {
                    FeedShareMoreFunctionDialog feedShareMoreFunctionDialog7 = c1810960x7L.LJJIIZI;
                    if (feedShareMoreFunctionDialog7 != null) {
                        feedShareMoreFunctionDialog7.LJ(z);
                    }
                }
            };
            c1811890x8q2.LJIIIIZZ = new InterfaceC1811970x8y() { // from class: X.0x7a
                @Override // X.InterfaceC1811970x8y
                public final void LIZ(boolean z) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LIZIZ(Integer num, String str6) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LIZJ(Integer num) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LJJIZ() {
                }

                @Override // X.InterfaceC1811970x8y
                public final View getView() {
                    View view62 = c1810960x7L.LJIJI;
                    if (view62 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("inviteView");
                        return null;
                    }
                    return view62;
                }
            };
            c1811890x8q2.LJIIJ = new InterfaceC1811970x8y() { // from class: X.0x7T
                @Override // X.InterfaceC1811970x8y
                public final void LIZ(boolean z) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LIZIZ(Integer num, String str6) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LIZJ(Integer num) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LJJIZ() {
                }

                @Override // X.InterfaceC1811970x8y
                public final View getView() {
                    ImageView imageView4 = c1810960x7L.LJIJJLI;
                    if (imageView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenView");
                        return null;
                    }
                    return imageView4;
                }
            };
            c1811890x8q2.LJIL = new InterfaceC1811970x8y() { // from class: X.0x7b
                @Override // X.InterfaceC1811970x8y
                public final void LIZ(boolean z) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LIZIZ(Integer num, String str6) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LIZJ(Integer num) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LJJIZ() {
                }

                @Override // X.InterfaceC1811970x8y
                public final View getView() {
                    View view62 = c1810960x7L.LJIILIIL;
                    if (view62 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("volumeView");
                        return null;
                    }
                    return view62;
                }
            };
            c1811890x8q2.LJJ = new InterfaceC1811970x8y() { // from class: X.0x7c
                @Override // X.InterfaceC1811970x8y
                public final void LIZ(boolean z) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LIZIZ(Integer num, String str6) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LIZJ(Integer num) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LJJIZ() {
                }

                @Override // X.InterfaceC1811970x8y
                public final View getView() {
                    View view62 = c1810960x7L.LJIIIIZZ;
                    if (view62 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("moreFunctionView");
                        return null;
                    }
                    return view62;
                }
            };
            c1811890x8q2.LJJII = new InterfaceC1811970x8y() { // from class: X.0x7U
                @Override // X.InterfaceC1811970x8y
                public final void LIZ(boolean z) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LIZIZ(Integer num, String str6) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LIZJ(Integer num) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LJJIZ() {
                }

                @Override // X.InterfaceC1811970x8y
                public final View getView() {
                    RelativeLayout relativeLayout = c1810960x7L.LJIL;
                    if (relativeLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("inputContentView");
                        return null;
                    }
                    return relativeLayout;
                }
            };
            c1811890x8q2.LJIIIZ = new InterfaceC1811970x8y() { // from class: X.0x7V
                @Override // X.InterfaceC1811970x8y
                public final void LIZ(boolean z) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LIZIZ(Integer num, String str6) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LIZJ(Integer num) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LJJIZ() {
                }

                @Override // X.InterfaceC1811970x8y
                public final View getView() {
                    AvatarImageView avatarImageView2 = c1810960x7L.LJIJJ;
                    if (avatarImageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("avatarInviteView");
                        return null;
                    }
                    return avatarImageView2;
                }
            };
            new InterfaceC1811970x8y() { // from class: X.0x7R
                @Override // X.InterfaceC1811970x8y
                public final void LIZ(boolean z) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LIZIZ(Integer num, String str6) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LIZJ(Integer num) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LJJIZ() {
                }

                @Override // X.InterfaceC1811970x8y
                public final View getView() {
                    TextView textView = c1810960x7L.LJJII;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("debugInfoTextView");
                        return null;
                    }
                    return textView;
                }
            };
            c1811890x8q2.LJJIII = new InterfaceC1811970x8y() { // from class: X.0x7Y
                @Override // X.InterfaceC1811970x8y
                public final void LIZ(boolean z) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LIZIZ(Integer num, String str6) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LIZJ(Integer num) {
                }

                @Override // X.InterfaceC1811970x8y
                public final void LJJIZ() {
                }

                @Override // X.InterfaceC1811970x8y
                public final View getView() {
                    View view62 = c1810960x7L.LJJIFFI;
                    if (view62 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("backRecommendFeedView");
                        return null;
                    }
                    return view62;
                }
            };
            C1812410x9g c1812410x9g2 = C1812410x9g.LIZ;
            View view62 = c1810960x7L.LJI;
            if (view62 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeFeedView");
                view62 = null;
            }
            C1812410x9g.LJFF(c1812410x9g2, 4, view62, false, c1810960x7L.LIZ.getResources().getString(R.string.__res_0x7f11b9ce), c1810960x7L.LIZJ, false, 100);
            View view63 = c1810960x7L.LJIIL;
            if (view63 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cameraView");
                view63 = null;
            }
            C1812410x9g.LJFF(c1812410x9g2, 3, view63, false, c1810960x7L.LIZ.getResources().getString(R.string.__res_0x7f11ba08), c1810960x7L.LIZJ, false, 100);
            View view64 = c1810960x7L.LJIIJ;
            if (view64 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("microphoneView");
                view64 = null;
            }
            C1812410x9g.LJFF(c1812410x9g2, 2, view64, false, c1810960x7L.LIZ.getResources().getString(R.string.__res_0x7f11bae7), c1810960x7L.LIZJ, false, 100);
            ImageView imageView4 = c1810960x7L.LJJIII;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("microphoneViewExternal");
                imageView4 = null;
            }
            C1812410x9g.LJFF(c1812410x9g2, 2, imageView4, false, c1810960x7L.LIZ.getResources().getString(R.string.__res_0x7f11bae7), c1810960x7L.LIZJ, false, 100);
            ImageView imageView5 = c1810960x7L.LJIIJJI;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("landScapeMicStatus");
                imageView5 = null;
            }
            C1812410x9g.LJFF(c1812410x9g2, 2, imageView5, false, c1810960x7L.LIZ.getResources().getString(R.string.__res_0x7f11bae7), c1810960x7L.LIZJ, false, 100);
            View view65 = c1810960x7L.LJIILIIL;
            if (view65 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("volumeView");
                view65 = null;
            }
            C1812410x9g.LJFF(c1812410x9g2, 4, view65, false, c1810960x7L.LIZ.getResources().getString(R.string.__res_0x7f11baf7), c1810960x7L.LIZJ, false, 100);
            View view66 = c1810960x7L.LJIIIIZZ;
            if (view66 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moreFunctionView");
                view66 = null;
            }
            C1812410x9g.LJFF(c1812410x9g2, 4, view66, false, c1810960x7L.LIZ.getResources().getString(R.string.__res_0x7f11b9d8), c1810960x7L.LIZJ, false, 100);
            View view67 = c1810960x7L.LJIJI;
            if (view67 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inviteView");
                view67 = null;
            }
            C1812410x9g.LJFF(c1812410x9g2, 4, view67, false, c1810960x7L.LIZ.getResources().getString(R.string.__res_0x7f11ba1d), c1810960x7L.LIZJ, false, 36);
            AvatarImageView avatarImageView2 = c1810960x7L.LJIJJ;
            if (avatarImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("avatarInviteView");
                avatarImageView2 = null;
            }
            C1812410x9g.LJFF(c1812410x9g2, 4, avatarImageView2, false, c1810960x7L.LIZ.getResources().getString(R.string.__res_0x7f11ba1d), c1810960x7L.LIZJ, false, 36);
            ImageView imageView6 = c1810960x7L.LJIJJLI;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenView");
                imageView6 = null;
            }
            C1812410x9g.LJFF(c1812410x9g2, 4, imageView6, false, c1810960x7L.LIZ.getResources().getString(R.string.__res_0x7f11b9c6), c1810960x7L.LIZJ, false, 36);
            RelativeLayout relativeLayout = c1810960x7L.LJIL;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputContentView");
                relativeLayout = null;
            }
            C1812410x9g.LJFF(c1812410x9g2, 4, relativeLayout, false, c1810960x7L.LIZ.getResources().getString(R.string.__res_0x7f11b9d5), c1810960x7L.LIZJ, false, 36);
            XrEmojiRecyclerView xrEmojiRecyclerView3 = c1810960x7L.LJJ;
            if (xrEmojiRecyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("emojiRecyclerView");
            } else {
                viewGroup = xrEmojiRecyclerView3;
            }
            C1812410x9g.LJFF(c1812410x9g2, 4, viewGroup, false, null, c1810960x7L.LIZJ, false, 108);
            LJJIZ().LIZ(c1810960x7L.LIZIZ());
            this.B = c1810960x7L;
        }
    }

    @Override // X.InterfaceC1814740xDR
    public final void LJIIIZ() {
        XrEvnModel xrEvnModel;
        XrRoomInfo xrRoomInfo = this.e;
        if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null) {
            xrEvnModel.cancelScheduleDurationTimer();
        }
    }

    @Override // X.InterfaceC1822590xQ6
    public final boolean LJIILJJIL() {
        XrRoomInfo xrRoomInfo = this.e;
        if (xrRoomInfo == null || !xrRoomInfo.LJJIJL()) {
            return false;
        }
        return true;
    }

    public final AVCallPresenter LJJIJLIJ() {
        return (AVCallPresenter) this.F.getValue();
    }

    public final C1812670xA6 LJJIL() {
        return (C1812670xA6) this.R.getValue();
    }

    public final GradientDrawable LJJJI() {
        return (GradientDrawable) this.u2.getValue();
    }

    public final int LJJJIL() {
        return ((Number) this.p2.getValue()).intValue();
    }

    public final FrameLayout LJJJJ() {
        return (FrameLayout) this.P1.getValue();
    }

    public final View LJJJJI() {
        return (View) this.v2.getValue();
    }

    public final HandlerC1812800xAJ LJJJJIZL() {
        return (HandlerC1812800xAJ) this.H3.getValue();
    }

    public final boolean LJJJJZI() {
        RoomRole roomRole;
        XrRoomInfo xrRoomInfo = this.e;
        if (xrRoomInfo != null) {
            roomRole = xrRoomInfo.LIZ;
        } else {
            roomRole = null;
        }
        if (roomRole == RoomRole.CALLER) {
            return true;
        }
        return false;
    }

    public final boolean LJJJLL() {
        XRBeautyPanel xRBeautyPanel = this.G;
        if (xRBeautyPanel == null || !xRBeautyPanel.LJI) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1814740xDR
    public final void LJI() {
        XrRoomInfo xrRoomInfo = this.e;
        if (xrRoomInfo != null && xrRoomInfo.LJJIIJZLJL()) {
            FlowerFloatWidget flowerFloatWidget = this.v1;
            if (flowerFloatWidget == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flowerFloatWidget");
                flowerFloatWidget = null;
            }
            C1822360xPj.LJFF(flowerFloatWidget);
        }
    }

    @Override // X.InterfaceC1822590xQ6
    public final void LJIILIIL() {
        View view = this.W;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("matchRootView");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bbi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        C1822360xPj.LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    @Override // X.InterfaceC1822590xQ6
    public final boolean LJIILL() {
        if (!this.a.getIntent().getBooleanExtra("is_auto_show_feed_share", false)) {
            return false;
        }
        XrFeedShareSceneManager.a.getClass();
        if (!XrFeedShareSceneManager.LJIILLIIL()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1822590xQ6
    public final void LJJIII() {
        View view = this.W;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("matchRootView");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bbi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        C1822360xPj.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    public final void LJJJJJ() {
        XrRtcLogger.LIZ.LJI("AvCallViewDelegate", "hideBeauty");
        XRBeautyPanel xRBeautyPanel = this.G;
        if (xRBeautyPanel != null && xRBeautyPanel.LJI) {
            InternalBeautyPanel internalBeautyPanel = xRBeautyPanel.LJIIIIZZ;
            if (internalBeautyPanel != null) {
                internalBeautyPanel.hide();
            }
            xRBeautyPanel.LJI = false;
        }
    }

    public final boolean LJJJLIIL() {
        AbstractC1814990xDq abstractC1814990xDq;
        XrRoomInfo xrRoomInfo = this.e;
        if (xrRoomInfo == null || (abstractC1814990xDq = xrRoomInfo.LJJIIZ) == null) {
            return false;
        }
        if (!abstractC1814990xDq.LJFF() && !abstractC1814990xDq.LIZLLL()) {
            return false;
        }
        return true;
    }

    public final boolean LJJJLZIJ() {
        C1825270xUQ c1825270xUQ;
        C1812490x9o c1812490x9o = this.H;
        if (c1812490x9o == null || (c1825270xUQ = c1812490x9o.i) == null || !c1825270xUQ.isShowing()) {
            return false;
        }
        return true;
    }

    public final void LJJLIL() {
        XrRtcLogger.LIZ.LJI("AvCallViewDelegate_avCallcost", "startConnection");
        AVCallPresenter aVCallPresenterLJJIJLIJ = LJJIJLIJ();
        if (aVCallPresenterLJJIJLIJ.d == 1 && !aVCallPresenterLJJIJLIJ.h) {
            C1814770xDU.f3758Y.LJJIIJ(true);
        }
    }

    @Override // X.InterfaceC1822590xQ6
    public final void onPause() {
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        XrRoomInfo xrRoomInfo;
        XrGameSceneManager xrGameSceneManagerLJIJJLI2;
        XrRoomInfo xrRoomInfo2 = this.e;
        if (xrRoomInfo2 != null && (xrGameSceneManagerLJIJJLI = xrRoomInfo2.LJIJJLI()) != null && xrGameSceneManagerLJIJJLI.LJIIJ() && (xrRoomInfo = this.e) != null && (xrGameSceneManagerLJIJJLI2 = xrRoomInfo.LJIJJLI()) != null) {
            xrGameSceneManagerLJIJJLI2.LJIILJJIL();
        }
    }

    @Override // X.InterfaceC1814740xDR
    public final void LIZJ() {
        C500830Jdm.LIZ.getClass();
        if (C500830Jdm.LIZ()) {
            LJJJJJL();
            LJJJJZ();
        }
        LJJJJLI(AFLambdaS334S0000000_36.get$arr$(117));
        C1812390x9e.LIZ.getClass();
        C1812390x9e.LIZJ.observe(this.a, this.g2);
    }

    @Override // X.InterfaceC1822590xQ6
    public final void LJIIJ() {
        if (!this.T) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.a.getWindow());
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
            ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS211S0200000_4(this, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 4));
            valueAnimatorOfFloat.setDuration(500L);
            valueAnimatorOfFloat.start();
            this.T = true;
        }
    }

    @Override // X.InterfaceC1814740xDR
    public final void LJIJJ() {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateEndCallUI, isFoloat = ");
        sb.append(this.u);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", StringBuilderCache.release(sb), 1);
        if (Intrinsics.areEqual(this.u, Boolean.TRUE)) {
            return;
        }
        this.a.finish();
    }

    public final C1812010x92 LJJIZ() {
        if (((Boolean) XrFix3480CrashExp.LIZ.getValue()).booleanValue() && this.E == null) {
            C1819650xLM.LIZ("Initialized_error", "componentController not init", true);
            String str = this.c;
            if (str == null) {
                str = "";
            }
            this.E = new C1812010x92(str, this.a, new AvCallViewDelegate$getComponentListener$1(this), this.e);
        }
        C1812010x92 c1812010x92 = this.E;
        if (c1812010x92 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("componentController");
            return null;
        }
        return c1812010x92;
    }

    public final InterfaceC1811550x8I LJJJ() {
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        XrRoomInfo xrRoomInfo = this.e;
        if (xrRoomInfo != null && (xrGameSceneManagerLJIJJLI = xrRoomInfo.LJIJJLI()) != null && xrGameSceneManagerLJIJJLI.LJII() && !C1820480xMh.LIZ(this.e)) {
            return this.C;
        }
        XrFeedShareSceneManager.a.getClass();
        if (XrFeedShareSceneManager.LJJIIJ()) {
            return this.D;
        }
        return this.B;
    }

    public final void LJJLIIIIJ() {
        if (LJJJLIIL()) {
            LJJIJLIJ().getClass();
            AbstractC1816050xFY.LJIILIIL();
        } else if (LJJJJZI()) {
            LJJIJLIJ().getClass();
            C1814770xDU.f3758Y.LJJIIJZLJL("200", "click_cancel", true);
        } else {
            LJJIJLIJ().getClass();
            C1814770xDU.f3758Y.LJJIIJZLJL("200", "click_refuse", true);
        }
    }

    public final void LJJLIIIJLJLI() {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", "showCameraGuidePanel.", 1);
        if (SettingsManager.getInstance().getIntValue("rtv_feedshare_remove_camera_guide", 1) == 1) {
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", "showCameraGuidePanel. in remove exp", 1);
        } else {
            C1822620xQ9.LJFF(500L, new ALambdaS867S0100000_36(this, 100));
        }
    }

    @Override // X.InterfaceC1296920jkF
    public final boolean onSwipePreCancelConfirm() {
        XrFeedShareSceneManager.a.getClass();
        if (XrFeedShareSceneManager.LJJIIJ() && XrFeedShareSceneManager.LJJI() && XrFeedShareSceneManager.LJJIII() && !this.V && !C1822330xPg.LIZ(this.a) && this.y) {
            return true;
        }
        return false;
    }

    public final boolean LJJII() {
        XrRoomInfo xrRoomInfo;
        ServerRoom serverRoom;
        XrRoomInfo xrRoomInfo2;
        ServerRoom serverRoom2;
        XrRoomInfo xrRoomInfo3;
        AbstractC1814990xDq abstractC1814990xDq;
        ServerRoom serverRoom3;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        C1812390x9e.LIZ.getClass();
        InterfaceC1815200xEB interfaceC1815200xEB = C1812390x9e.LIZIZ;
        if ((interfaceC1815200xEB != null && interfaceC1815200xEB.getBoolean("key_xr_show_spring_effect", false)) || !this.r || (xrRoomInfo = this.e) == null || (((serverRoom = xrRoomInfo.LIZJ) != null && serverRoom.isGroup().booleanValue()) || (((xrRoomInfo2 = this.e) != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo2.LJIIIZ()) != null && !xrCollectDeviceManagerLJIIIZ.LIZLLL()) || this.K != null))) {
            return false;
        }
        XrRoomInfo xrRoomInfo4 = this.e;
        if (xrRoomInfo4 != null && (serverRoom3 = xrRoomInfo4.LIZJ) != null && C1813570xBY.LIZJ(serverRoom3)) {
            return true;
        }
        XrRoomInfo xrRoomInfo5 = this.e;
        if (xrRoomInfo5 != null && (serverRoom2 = xrRoomInfo5.LIZJ) != null) {
            Long toImUid = serverRoom2.getToImUid();
            long jLIZJ = XrUserManager.LIZJ();
            if (toImUid != null && toImUid.longValue() == jLIZJ && (xrRoomInfo3 = this.e) != null && (abstractC1814990xDq = xrRoomInfo3.LJJIIZ) != null && abstractC1814990xDq.LJFF()) {
                return true;
            }
        }
        return false;
    }

    public final void LJJIIZ() {
        XrEvnModel xrEvnModel;
        Integer backToPageType;
        String initAwemeId;
        XrEvnModel xrEvnModel2;
        XrRoomInfo xrRoomInfo = this.e;
        if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null && (backToPageType = xrEvnModel.getBackToPageType()) != null && backToPageType.intValue() == 1) {
            XrRoomInfo xrRoomInfo2 = this.e;
            if (xrRoomInfo2 != null && (xrEvnModel2 = xrRoomInfo2.LJI) != null) {
                initAwemeId = xrEvnModel2.getInitAwemeId();
            } else {
                initAwemeId = null;
            }
            String string = Uri.parse("aweme://aweme/related_video_detail").buildUpon().appendQueryParameter("enter_from", "share_feed").appendQueryParameter("from_page", "xr").appendQueryParameter("aweme_id", initAwemeId).appendQueryParameter("related_video_source", ProfileManager.VERSION).appendQueryParameter(Scene.SCENE_SERVICE, "long_video").build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C1822620xQ9.LJFF(300L, new ALambdaS129S1000000_36(string, 3));
        }
    }

    public final boolean LJJIJIL() {
        XrRoomInfo xrRoomInfo;
        List<ServerRoomParticipant> listLJIILL;
        XrFeedShareSceneManager.a.getClass();
        if (XrFeedShareSceneManager.LJIILLIIL() || (xrRoomInfo = this.e) == null) {
            return false;
        }
        XrEvnModel xrEvnModel = xrRoomInfo.LJI;
        if (!xrEvnModel.getEnableZoom() || xrEvnModel.isFloatWindow() || xrRoomInfo.LJIJJLI().LJII() || xrEvnModel.isInvitePanelOpen() || C1814390xCs.LJ(xrRoomInfo) || (listLJIILL = xrRoomInfo.LJIILL()) == null) {
            return false;
        }
        if (!(listLJIILL instanceof Collection) || !listLJIILL.isEmpty()) {
            Iterator<T> it = listLJIILL.iterator();
            while (it.hasNext()) {
                if (!((ServerRoomParticipant) it.next()).isCameraOff()) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void LJJJJJL() {
        int i;
        XRBeautyPanel xRBeautyPanel;
        XRBeautyPanel xRBeautyPanel2 = this.G;
        if (xRBeautyPanel2 != null) {
            Intrinsics.checkNotNull(xRBeautyPanel2);
            if (!xRBeautyPanel2.LJII && (xRBeautyPanel = this.G) != null) {
                xRBeautyPanel.LJI();
                return;
            }
            return;
        }
        XrAvCallActivity xrAvCallActivity = this.a;
        FrameLayout frameLayout = this.p1;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelRoot");
            frameLayout = null;
        }
        C1812390x9e.LIZ.getClass();
        InterfaceC1815200xEB interfaceC1815200xEB = C1812390x9e.LIZIZ;
        boolean z = true;
        if (interfaceC1815200xEB != null) {
            i = interfaceC1815200xEB.getInt("key_xr_user_detect_gender", 1);
        } else {
            i = 1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XQBaseEffectSaveManager # getLastDetectGender, keva not null = ");
        if (interfaceC1815200xEB == null) {
            z = false;
        }
        sb.append(z);
        sb.append(", res = ");
        sb.append(i);
        StringBuilderCache.release(sb);
        C21015085a<Integer> c21015085a = C1812390x9e.LIZJ;
        Integer numValueOf = Integer.valueOf(i);
        Intrinsics.checkNotNullParameter(c21015085a, "<this>");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            c21015085a.setValue(numValueOf);
        } else {
            c21015085a.postValue(numValueOf);
        }
        XRBeautyPanel xRBeautyPanel3 = new XRBeautyPanel(xrAvCallActivity, frameLayout, i);
        xRBeautyPanel3.LJFF = new InterfaceC1394370mHQ() { // from class: X.0x9F
            @Override // X.InterfaceC1394370mHQ
            public final void LIZ(BeautyCategory beautyCategory) {
                Intrinsics.checkNotNullParameter(beautyCategory, "beautyCategory");
            }

            @Override // X.InterfaceC1394370mHQ
            public final void LJI(ComposerBeauty composerBeauty) {
                Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
            }

            @Override // X.InterfaceC1394370mHQ
            public final void LIZJ(boolean z2) {
                this.LIZ.LJJIIZI(z2, true);
                AvCallViewDelegate avCallViewDelegate = this.LIZ;
                avCallViewDelegate.LJJZ(avCallViewDelegate.LJJJLZIJ(), z2);
            }

            @Override // X.InterfaceC1394370mHQ
            public final void LJFF(List paths) {
                Intrinsics.checkNotNullParameter(paths, "paths");
                AVCallPresenter aVCallPresenterLJJIJLIJ = this.LIZ.LJJIJLIJ();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(paths, 10));
                Iterator it = paths.iterator();
                while (it.hasNext()) {
                    arrayList.add(((BeautyComposerInfo) it.next()).a);
                }
                aVCallPresenterLJJIJLIJ.LIZIZ(arrayList);
            }

            @Override // X.InterfaceC1394370mHQ
            public final void LJ(int i2, List paths) {
                Intrinsics.checkNotNullParameter(paths, "paths");
                this.LIZ.LJJIJLIJ().getClass();
                C1814820xDZ c1814820xDZ = C1814770xDU.f3758Y.h;
                if (c1814820xDZ != null) {
                    c1814820xDZ.LIZJ(i2, (String[]) paths.toArray(new String[0]));
                }
            }

            @Override // X.InterfaceC1394370mHQ
            public final void LIZIZ(List oldPaths, List newPaths) {
                Intrinsics.checkNotNullParameter(oldPaths, "oldPaths");
                Intrinsics.checkNotNullParameter(newPaths, "newPaths");
                AVCallPresenter aVCallPresenterLJJIJLIJ = this.LIZ.LJJIJLIJ();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(oldPaths, 10));
                Iterator it = oldPaths.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C1394390mHS) it.next()).LIZLLL);
                }
                aVCallPresenterLJJIJLIJ.LJII(arrayList);
                AVCallPresenter aVCallPresenterLJJIJLIJ2 = this.LIZ.LJJIJLIJ();
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(newPaths, 10));
                Iterator it2 = newPaths.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((C1394390mHS) it2.next()).LIZLLL);
                }
                aVCallPresenterLJJIJLIJ2.LIZIZ(arrayList2);
            }

            @Override // X.InterfaceC1394370mHQ
            public final void LIZLLL(List oldPaths, List newPaths) {
                Intrinsics.checkNotNullParameter(oldPaths, "oldPaths");
                Intrinsics.checkNotNullParameter(newPaths, "newPaths");
                AVCallPresenter aVCallPresenterLJJIJLIJ = this.LIZ.LJJIJLIJ();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(oldPaths, 10));
                Iterator it = oldPaths.iterator();
                while (it.hasNext()) {
                    arrayList.add(((BeautyComposerInfo) it.next()).a);
                }
                aVCallPresenterLJJIJLIJ.LJII(arrayList);
                AVCallPresenter aVCallPresenterLJJIJLIJ2 = this.LIZ.LJJIJLIJ();
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(newPaths, 10));
                Iterator it2 = newPaths.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((BeautyComposerInfo) it2.next()).a);
                }
                aVCallPresenterLJJIJLIJ2.LIZIZ(arrayList2);
            }

            @Override // X.InterfaceC1394370mHQ
            public final void updateComposerNode(String path, String nodeTag, float f) {
                Intrinsics.checkNotNullParameter(path, "path");
                Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
                this.LIZ.LJJIJLIJ().getClass();
                C1814820xDZ c1814820xDZ = C1814770xDU.f3758Y.h;
                if (c1814820xDZ != null) {
                    c1814820xDZ.LJFF(path, nodeTag, f);
                }
            }
        };
        xRBeautyPanel3.LJI();
        this.G = xRBeautyPanel3;
    }

    public final boolean LJJJZ() {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        XrEvnModel xrEvnModel;
        XrEvnModel xrEvnModel2;
        AwemeCallExtraParam.XrFeedShareLiveParams liveParam;
        XrEvnModel xrEvnModel3;
        XrEvnModel xrEvnModel4;
        AwemeCallExtraParam.XrFeedShareLiveParams liveParam2;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSmoothEnter. 1=");
        XrRoomInfo xrRoomInfo = this.e;
        if (xrRoomInfo != null && (xrEvnModel4 = xrRoomInfo.LJI) != null && (liveParam2 = xrEvnModel4.getLiveParam()) != null) {
            boolValueOf = Boolean.valueOf(liveParam2.getSmoothEnter());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", 2=");
        XrRoomInfo xrRoomInfo2 = this.e;
        if (xrRoomInfo2 != null && (xrEvnModel3 = xrRoomInfo2.LJI) != null) {
            boolValueOf2 = Boolean.valueOf(xrEvnModel3.isSmoothEnterFeed());
        } else {
            boolValueOf2 = null;
        }
        sb.append(boolValueOf2);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", StringBuilderCache.release(sb), 1);
        XrRoomInfo xrRoomInfo3 = this.e;
        if (xrRoomInfo3 != null && (xrEvnModel2 = xrRoomInfo3.LJI) != null && (liveParam = xrEvnModel2.getLiveParam()) != null && liveParam.getSmoothEnter()) {
            return true;
        }
        XrRoomInfo xrRoomInfo4 = this.e;
        if (xrRoomInfo4 != null && (xrEvnModel = xrRoomInfo4.LJI) != null && xrEvnModel.isSmoothEnterFeed()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1814740xDR
    public final void LIZIZ() {
        RoomRole roomRole;
        Boolean boolValueOf;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        XrRoomInfo xrRoomInfo;
        ServerRoom serverRoom;
        InitState initState;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateCallingUI, role=");
        XrRoomInfo xrRoomInfo2 = this.e;
        if (xrRoomInfo2 != null) {
            roomRole = xrRoomInfo2.LIZ;
        } else {
            roomRole = null;
        }
        sb.append(roomRole);
        sb.append(", isUseSingleMode: ");
        XrRoomInfo xrRoomInfo3 = this.e;
        if (xrRoomInfo3 != null) {
            boolValueOf = Boolean.valueOf(xrRoomInfo3.LJJIJIL());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", StringBuilderCache.release(sb), 1);
        XrRoomInfo xrRoomInfo4 = this.e;
        if (xrRoomInfo4 != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo4.LJIIIZ()) != null && xrCollectDeviceManagerLJIIIZ.LIZLLL() && (xrRoomInfo = this.e) != null && (serverRoom = xrRoomInfo.LIZJ) != null && (initState = serverRoom.getInitState()) != null && initState.getOpen_sticker_panel() == 1) {
            C1812490x9o c1812490x9o = this.H;
            if (c1812490x9o != null) {
                c1812490x9o.LJFF();
            } else {
                this.f7385t = true;
            }
        }
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ = LJJJ();
        if (interfaceC1811550x8ILJJJ instanceof FeedShareInterPanelContainer) {
            ((FeedShareInterPanelContainer) interfaceC1811550x8ILJJJ).LJIJJ(new AvCallViewDelegate$updateCallingUI$1(new AvCallViewDelegate$getComponentListener$1(this)), new AvCallViewDelegate$updateCallingUI$2(new AvCallViewDelegate$getComponentListener$1(this)));
        }
    }

    public final void LJJIJL() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.d1o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f7382X = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.d1q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f7383Y = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.d1p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.Z = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.jpm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.H0 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.jpn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.L0 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.vnn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.P0 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.jps);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.V0 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.b1 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id._5dt_res_0x7f0acb93);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.g1 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.s1l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.p1 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.y2i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.u1 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id._5dw_res_0x7f0acb96);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.v1 = (FlowerFloatWidget) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id._5dv_res_0x7f0acb95);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.x1 = (FeedShareLiveFloatWidget) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        this.y1 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.y36);
        XrSafeNotifyBannerView xrSafeNotifyBannerView = (XrSafeNotifyBannerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.pc6);
        this.C1 = xrSafeNotifyBannerView;
        if (xrSafeNotifyBannerView != null) {
            ACListenerS73S0100000_36 aCListenerS73S0100000_36 = new ACListenerS73S0100000_36(this, 2);
            View view = xrSafeNotifyBannerView.b;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, aCListenerS73S0100000_36);
            }
        }
    }

    public final void LJJLIIIJLLLLLLLZ() {
        XrEvnModel xrEvnModel;
        if (!C19590911e4.LJFF(this.a) && C1814390xCs.LJ(this.e)) {
            C1812010x92 c1812010x92 = this.E;
            View view = null;
            if (c1812010x92 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("componentController");
                c1812010x92 = null;
            }
            InterfaceC1812000x91 interfaceC1812000x91LIZIZ = c1812010x92.LIZIZ();
            if (interfaceC1812000x91LIZIZ != null) {
                AvCallPanelContainer avCallPanelContainer = this.A;
                if (avCallPanelContainer == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
                    avCallPanelContainer = null;
                }
                if (Intrinsics.areEqual(interfaceC1812000x91LIZIZ, avCallPanelContainer.LJIJ())) {
                    final AvCallPanelContainer avCallPanelContainer2 = this.A;
                    if (avCallPanelContainer2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
                        avCallPanelContainer2 = null;
                    }
                    if ((avCallPanelContainer2 instanceof AvCallPanelContainer) && avCallPanelContainer2 != null) {
                        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("tryShowFloatWindowGuideBubble, floatWindowView.visibility=");
                        View view2 = avCallPanelContainer2.LJIIJ;
                        if (view2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("floatWindowView");
                            view2 = null;
                        }
                        sb.append(view2.getVisibility());
                        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallPanelContainer", StringBuilderCache.release(sb), 1);
                        View view3 = avCallPanelContainer2.LJIIJ;
                        if (view3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("floatWindowView");
                            view3 = null;
                        }
                        if (view3.getVisibility() == 0) {
                            Lazy lazy = RoomInfoUtils.LIZ;
                            XrRoomInfo xrRoomInfoLIZ = RoomInfoUtils.LIZ();
                            if (xrRoomInfoLIZ != null && (xrEvnModel = xrRoomInfoLIZ.LJI) != null && xrEvnModel.getEnableZoom()) {
                                View view4 = avCallPanelContainer2.LJIIJ;
                                if (view4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("floatWindowView");
                                } else {
                                    view = view4;
                                }
                                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0x7M
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        View view5;
                                        C1811890x8q c1811890x8qLJIJ = avCallPanelContainer2.LJIJ();
                                        if (c1811890x8qLJIJ != null && (view5 = c1811890x8qLJIJ.LIZ) != null && view5.getVisibility() == 0) {
                                            AvCallPanelContainer avCallPanelContainer3 = avCallPanelContainer2;
                                            if (avCallPanelContainer3.LJJJLL != null) {
                                                return;
                                            }
                                            Context context = avCallPanelContainer3.LIZ;
                                            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                                            C0OA4 c0oa4 = new C0OA4((Activity) context);
                                            c0oa4.LJIIJJI = R.string.__res_0x7f11ba68;
                                            c0oa4.LIZLLL = false;
                                            c0oa4.LJ = true;
                                            c0oa4.LJIJ = false;
                                            c0oa4.LJII = 4000L;
                                            c0oa4.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((ContextThemeWrapper) avCallPanelContainer2.LIZ).getResources(), R.color.__res_0x7f062538);
                                            c0oa4.LJIILIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((ContextThemeWrapper) avCallPanelContainer2.LIZ).getResources(), R.color.ConstTextInverse);
                                            avCallPanelContainer3.LJJJLL = new C0OA2(c0oa4);
                                            int[] iArr = new int[2];
                                            View view6 = avCallPanelContainer2.LJIIJ;
                                            View view7 = null;
                                            if (view6 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("floatWindowView");
                                                view6 = null;
                                            }
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view6, iArr);
                                            AvCallPanelContainer avCallPanelContainer4 = avCallPanelContainer2;
                                            C0OA2 c0oa2 = avCallPanelContainer4.LJJJLL;
                                            if (c0oa2 != null) {
                                                View view8 = avCallPanelContainer4.LJIIJ;
                                                if (view8 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("floatWindowView");
                                                } else {
                                                    view7 = view8;
                                                }
                                                c0oa2.LJI(view7, 80, false);
                                            }
                                        }
                                    }
                                }, 2000L);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1822590xQ6
    public final void finish() {
        XrRoomInfo xrRoomInfo;
        AbstractC1814990xDq abstractC1814990xDq;
        String strLIZ;
        String roomId;
        ServerRoom serverRoom;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", "finish activity", 1);
        QmiHandler.removeCallbacksAndMessages2(LJJJJIZL(), null);
        XrFeedShareSceneManager xrFeedShareSceneManager = XrFeedShareSceneManager.a;
        xrFeedShareSceneManager.getClass();
        if (XrFeedShareSceneManager.LJIILLIIL() && (xrRoomInfo = this.e) != null && (abstractC1814990xDq = xrRoomInfo.LJJIIZ) != null && (strLIZ = abstractC1814990xDq.LIZ()) != null && !Intrinsics.areEqual(strLIZ, RoomState.END.getValue())) {
            InterfaceC1811550x8I interfaceC1811550x8ILJJJ = LJJJ();
            if (interfaceC1811550x8ILJJJ != null) {
                interfaceC1811550x8ILJJJ.LJI();
            }
            XrRoomInfo xrRoomInfo2 = this.e;
            if (xrRoomInfo2 != null && (serverRoom = xrRoomInfo2.LIZJ) != null) {
                roomId = serverRoom.getRoomId();
            } else {
                roomId = null;
            }
            xrFeedShareSceneManager.LJIIJ(roomId, XrFeedShareEndReason.ACTIVITY_DESTROY, null);
        }
        C1811010x7Q.LIZ = null;
        C1811010x7Q.LIZIZ = 0;
        if (this.l) {
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", "turn to chat", 1);
            Intent intent = new Intent();
            intent.setClassName(this.a, "com.ss.android.ugc.aweme.splash.SplashActivity");
            intent.setFlags(335544320);
            intent.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", "NOTIFICATION");
            intent.putExtra("push", true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.a, intent);
        }
        C1812010x92 c1812010x92 = this.E;
        if (c1812010x92 != null) {
            c1812010x92.LIZJ();
        }
    }

    @Override // X.InterfaceC1822590xQ6
    public final void onBackPressed() throws JSONException {
        String roomId;
        XrEvnModel xrEvnModel;
        ServerRoom serverRoom;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBackPressed, isShowEffect=");
        sb.append(LJJJLZIJ());
        sb.append(",isShowBeauty=");
        sb.append(LJJJLL());
        String strRelease = StringBuilderCache.release(sb);
        Integer numValueOf = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", strRelease, 1);
        CommentService.LIZ.getClass();
        if (CommentServiceImpl.LLLL().LJJLJ(this.a)) {
            return;
        }
        if (LJJJLZIJ()) {
            xrRtcLogger.LJI("AvCallViewDelegate", "hideEffect");
            C1812490x9o c1812490x9o = this.H;
            if (c1812490x9o != null) {
                c1812490x9o.LIZJ();
                return;
            }
            return;
        }
        if (LJJJLL()) {
            LJJJJJ();
            return;
        }
        XrFeedShareSceneManager.a.getClass();
        if (XrFeedShareSceneManager.LJJIIJ() && XrFeedShareSceneManager.LJJI() && XrFeedShareSceneManager.LJJIII() && !this.V && !C1822330xPg.LIZ(this.a) && this.y) {
            LJJLIIIJL(this, null, true, null, 28);
            String str = C1817500xHt.LIZ;
            XrRoomInfo xrRoomInfo = this.e;
            if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
                roomId = serverRoom.getRoomId();
            } else {
                roomId = null;
            }
            XrRoomInfo xrRoomInfo2 = this.e;
            if (xrRoomInfo2 != null && (xrEvnModel = xrRoomInfo2.LJI) != null) {
                xrEvnModel.getEnterFrom();
            }
            XrRoomInfo xrRoomInfo3 = this.e;
            if (xrRoomInfo3 != null) {
                numValueOf = Integer.valueOf(xrRoomInfo3.LJIILJJIL());
            }
            C1817500xHt.LJFF(roomId, String.valueOf(numValueOf), "right_slide", "co_play_watch", 32);
        }
    }

    @Override // X.InterfaceC1822590xQ6
    public final void onResume() throws JSONException {
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        XrRoomInfo xrRoomInfo;
        XrGameSceneManager xrGameSceneManagerLJIJJLI2;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        Integer numValueOf = null;
        if (this.w) {
            LJJIJLIJ().getClass();
            C1814770xDU c1814770xDU = C1814770xDU.f3758Y;
            c1814770xDU.getClass();
            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, XrBaseManager.f7369J, "resumePreview", 1);
            XrRoomInfo xrRoomInfo2 = c1814770xDU.c;
            if (xrRoomInfo2 != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo2.LJIIIZ()) != null && xrCollectDeviceManagerLJIIIZ.LIZLLL()) {
                XQContext.INSTANCE.getMainHandler().postDelayed(c1814770xDU.H, 300L);
            }
            this.w = false;
        }
        XrRoomInfo xrRoomInfo3 = this.e;
        if (xrRoomInfo3 != null && (xrGameSceneManagerLJIJJLI = xrRoomInfo3.LJIJJLI()) != null && xrGameSceneManagerLJIJJLI.LJIIJ() && (xrRoomInfo = this.e) != null && (xrGameSceneManagerLJIJJLI2 = xrRoomInfo.LJIJJLI()) != null) {
            xrGameSceneManagerLJIJJLI2.LJIILL();
        }
        XrFeedShareSceneManager.a.getClass();
        if (XrFeedShareSceneManager.LJJI()) {
            XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
            if (xrFeedShareLocalInfo != null) {
                numValueOf = Integer.valueOf(xrFeedShareLocalInfo.LJIIL);
            }
            XrFeedShareSceneManager.LJJJJZ(numValueOf, false);
        }
        XrRoomInfo xrRoomInfo4 = this.e;
        if (xrRoomInfo4 != null) {
            XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
            XrRtcMonitorHelper.LJJIJLIJ(xrRoomInfo4, Long.valueOf(SystemClock.elapsedRealtime()));
        }
        LJJJJIZL().post(new Runnable() { // from class: X.0x8F
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AvCallViewDelegate avCallViewDelegate = this.a;
                XrRoomInfo xrRoomInfo5 = avCallViewDelegate.e;
                AvCallPanelContainer avCallPanelContainer = avCallViewDelegate.A;
                if (avCallPanelContainer == null) {
                    avCallPanelContainer = null;
                }
                if (!avCallViewDelegate.p4 && avCallViewDelegate.a.getIntent().getBooleanExtra("av_call_need_risk_dialog", false) && avCallPanelContainer != null) {
                    avCallViewDelegate.p4 = true;
                    Lazy lazy = SafeNotifyHelper.LIZ;
                    SafeNotifyHelper.LJ(xrRoomInfo5, C1816950xH0.LIZ(xrRoomInfo5), C1816950xH0.LIZLLL(xrRoomInfo5), new ALambdaS561S0200000_36(avCallPanelContainer, avCallViewDelegate, 40), new ALambdaS561S0200000_36(avCallPanelContainer, avCallViewDelegate, 41));
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC1822590xQ6
    public final void onStop() {
        boolean zIsFloatWindow;
        boolean z;
        Boolean boolValueOf;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        IXRLiveCore iXRLiveCore;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ2;
        XrEvnModel xrEvnModel;
        XrRoomInfo xrRoomInfo = this.e;
        if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null) {
            zIsFloatWindow = xrEvnModel.isFloatWindow();
        } else {
            zIsFloatWindow = false;
        }
        if (XrtcFloatWindowDowngradeHelper.LIZIZ() && zIsFloatWindow) {
            z = true;
        } else {
            z = false;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStop, enableFloatWindowCameraCapture=");
        sb.append(XrtcFloatWindowDowngradeHelper.LIZIZ());
        sb.append(", isFloatWindow=");
        sb.append(zIsFloatWindow);
        sb.append(", hasReleasePreviewOnLeave=");
        sb.append(this.w);
        sb.append(",res=");
        sb.append(z);
        xrRtcLogger.LJI("AvCallViewDelegate", StringBuilderCache.release(sb));
        if (!this.w && !z) {
            LJJIJLIJ().getClass();
            C1814770xDU c1814770xDU = C1814770xDU.f3758Y;
            c1814770xDU.getClass();
            String str = XrBaseManager.f7369J;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("pausePreview, localCameraON=");
            XrRoomInfo xrRoomInfo2 = c1814770xDU.c;
            if (xrRoomInfo2 != null && (xrCollectDeviceManagerLJIIIZ2 = xrRoomInfo2.LJIIIZ()) != null) {
                boolValueOf = Boolean.valueOf(xrCollectDeviceManagerLJIIIZ2.LIZLLL());
            } else {
                boolValueOf = null;
            }
            sb2.append(boolValueOf);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, str, StringBuilderCache.release(sb2), 1);
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                QmiHandler.removeCallbacks2(XQContext.INSTANCE.getMainHandler(), c1814770xDU.H);
                XrRoomInfo xrRoomInfo3 = c1814770xDU.c;
                if (xrRoomInfo3 != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo3.LJIIIZ()) != null && xrCollectDeviceManagerLJIIIZ.LIZLLL() && (iXRLiveCore = c1814770xDU.e) != null) {
                    iXRLiveCore.changeLiveCorePreview(true);
                }
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            this.w = true;
        }
        C0OA2 c0oa2 = this.K;
        if (c0oa2 != null && c0oa2.isShowing()) {
            c0oa2.LIZLLL();
        }
    }

    @Override // X.InterfaceC1814740xDR
    public final void LJII() {
        RoomState roomState;
        String strLIZ;
        AbstractC1814990xDq abstractC1814990xDq;
        AbstractC1814990xDq abstractC1814990xDq2;
        RoomState roomState2;
        ServerRoom serverRoom;
        C1816900xGv roomMetaData;
        EBizInfo eBizInfoLJFF;
        XrRoomInfo xrRoomInfo;
        List<ServerRoomParticipant> listLJIILL;
        Object next;
        Integer externalUserStage;
        final AvCallPanelContainer avCallPanelContainer = this.A;
        RoomState roomState3 = null;
        if (avCallPanelContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
            avCallPanelContainer = null;
        }
        avCallPanelContainer.getClass();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recovery. currentStatus=");
        XrRoomInfo xrRoomInfo2 = avCallPanelContainer.LJI;
        if (xrRoomInfo2 != null) {
            roomState = xrRoomInfo2.LJJIL;
        } else {
            roomState = null;
        }
        sb.append(roomState);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallPanelContainer", StringBuilderCache.release(sb), 1);
        XrRoomInfo xrRoomInfo3 = avCallPanelContainer.LJI;
        if (xrRoomInfo3 != null && (serverRoom = xrRoomInfo3.LIZJ) != null && (roomMetaData = serverRoom.getRoomMetaData()) != null && (eBizInfoLJFF = roomMetaData.LJFF()) != null && eBizInfoLJFF.getEbiz_type() == XrtcCommonParamInterceptor.CallBusinessType.CUSTOMER_SERVICE_CALL.getValue() && (xrRoomInfo = avCallPanelContainer.LJI) != null && (listLJIILL = xrRoomInfo.LJIILL()) != null) {
            Iterator<T> it = listLJIILL.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    Integer pType = ((ServerRoomParticipant) next).getPType();
                    int value = ParticipantType.SYSTEM.getValue();
                    if (pType != null && pType.intValue() == value) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ServerRoomParticipant serverRoomParticipant = (ServerRoomParticipant) next;
            if (serverRoomParticipant != null && (externalUserStage = serverRoomParticipant.getExternalUserStage()) != null) {
                if (externalUserStage.intValue() == 0) {
                    XrRoomInfo xrRoomInfo4 = avCallPanelContainer.LJI;
                    if (xrRoomInfo4 != null && xrRoomInfo4.LJJIIZI()) {
                        avCallPanelContainer.LJJIIZI();
                    }
                } else if (externalUserStage.intValue() == 1) {
                    C1812410x9g c1812410x9g = C1812410x9g.LIZ;
                    View viewLJIIJ = avCallPanelContainer.LJIIJ();
                    c1812410x9g.getClass();
                    C1812410x9g.LIZLLL(0, viewLJIIJ);
                    avCallPanelContainer.LJJIIZ();
                }
            }
        }
        XrRoomInfo xrRoomInfo5 = avCallPanelContainer.LJI;
        if (xrRoomInfo5 != null && (roomState2 = xrRoomInfo5.LJJIL) != null) {
            int i = C1813620xBd.LIZ[roomState2.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                C1822620xQ9.LJ(new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.AvCallPanelContainer$recovery$5
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                        avCallPanelContainer.LJJII();
                                        avCallPanelContainer.LJJIIJ();
                                        AvCallPanelContainer avCallPanelContainer2 = avCallPanelContainer;
                                        TextView textView = avCallPanelContainer2.LJIJJ;
                                        if (textView == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("videoStatusLeftTextView");
                                            textView = null;
                                        }
                                        textView.setText(avCallPanelContainer2.LIZ.getResources().getString(R.string.__res_0x7f11bb72));
                                        return Unit.INSTANCE;
                                    }
                                });
                            }
                        } else {
                            C1822620xQ9.LJ(new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.AvCallPanelContainer$recovery$4
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    avCallPanelContainer.LJJII();
                                    avCallPanelContainer.LJJIIJ();
                                    return Unit.INSTANCE;
                                }
                            });
                        }
                    } else {
                        C1822620xQ9.LJ(new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.AvCallPanelContainer$recovery$3
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                avCallPanelContainer.LJJII();
                                return Unit.INSTANCE;
                            }
                        });
                    }
                } else {
                    C1822620xQ9.LJ(new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.AvCallPanelContainer$recovery$2
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() throws Resources.NotFoundException {
                            avCallPanelContainer.LJJIIJZLJL();
                            return Unit.INSTANCE;
                        }
                    });
                }
            } else {
                C1822620xQ9.LJ(new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.AvCallPanelContainer$recovery$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        avCallPanelContainer.LJJIII();
                        return Unit.INSTANCE;
                    }
                });
            }
        }
        C1812010x92 c1812010x92 = this.E;
        if (c1812010x92 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("componentController");
            c1812010x92 = null;
        }
        c1812010x92.getClass();
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "XrComponentController", "recovery.", 1);
        final C1811990x90 c1811990x90 = c1812010x92.LIZLLL;
        c1811990x90.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onRecovery. curState=");
        XrRoomInfo xrRoomInfo6 = c1811990x90.LIZJ;
        if (xrRoomInfo6 != null && (abstractC1814990xDq2 = xrRoomInfo6.LJJIIZ) != null) {
            strLIZ = abstractC1814990xDq2.LIZ();
        } else {
            strLIZ = null;
        }
        sb2.append(strLIZ);
        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "AvCallComponentStateHelper", StringBuilderCache.release(sb2), 1);
        XrRoomInfo xrRoomInfo7 = c1811990x90.LIZJ;
        if (xrRoomInfo7 != null && (abstractC1814990xDq = xrRoomInfo7.LJJIIZ) != null) {
            if (abstractC1814990xDq.LJ()) {
                C1822620xQ9.LJ(new Function0<Unit>() { // from class: com.rocket.android.rtc.ui.component.AvCallComponentStateHelper$onRecovery$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        c1811990x90.LJ();
                        return Unit.INSTANCE;
                    }
                });
            } else if (abstractC1814990xDq.LJI()) {
                C1822620xQ9.LJ(new Function0<Unit>() { // from class: com.rocket.android.rtc.ui.component.AvCallComponentStateHelper$onRecovery$2
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        c1811990x90.LJI();
                        return Unit.INSTANCE;
                    }
                });
            } else if (abstractC1814990xDq.LIZLLL()) {
                C1822620xQ9.LJ(new Function0<Unit>() { // from class: com.rocket.android.rtc.ui.component.AvCallComponentStateHelper$onRecovery$3
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        c1811990x90.LJI();
                        c1811990x90.LIZLLL();
                        c1811990x90.LJFF();
                        return Unit.INSTANCE;
                    }
                });
            } else if (abstractC1814990xDq.LJFF()) {
                C1822620xQ9.LJ(new Function0<Unit>() { // from class: com.rocket.android.rtc.ui.component.AvCallComponentStateHelper$onRecovery$4
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        c1811990x90.LJI();
                        c1811990x90.LIZLLL();
                        c1811990x90.LJFF();
                        return Unit.INSTANCE;
                    }
                });
            } else if (abstractC1814990xDq.LJIIIZ()) {
                C1822620xQ9.LJ(new Function0<Unit>() { // from class: com.rocket.android.rtc.ui.component.AvCallComponentStateHelper$onRecovery$5
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        c1811990x90.LJI();
                        c1811990x90.LJII();
                        return Unit.INSTANCE;
                    }
                });
            }
        }
        this.p = false;
        XrRoomInfo xrRoomInfo8 = this.e;
        if (xrRoomInfo8 != null) {
            roomState3 = xrRoomInfo8.LJJIL;
        }
        if (roomState3 == RoomState.ONTHECALL) {
            LJJLIIJ(xrRoomInfo8, "recoveryUI");
        }
    }

    public final void LJJJJZ() {
        String str;
        String selfApplyEffect;
        XrRoomInfo xrRoomInfo;
        XrEvnModel xrEvnModel;
        FlowerTaskModel flowerTaskModel;
        C1811280x7r c1811280x7rLIZ;
        XrEvnModel xrEvnModel2;
        AwemeCallExtraParam.ApplyEffectParams autoApplyEffectParams;
        final String selfApplyEffect2;
        XrEvnModel xrEvnModel3;
        AwemeCallExtraParam.ApplyEffectParams autoApplyEffectParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String currentSticker;
        if (this.H != null) {
            AVCallPresenter aVCallPresenterLJJIJLIJ = LJJIJLIJ();
            LJJIJLIJ().getClass();
            C1814820xDZ c1814820xDZ = C1814770xDU.f3758Y.h;
            if (c1814820xDZ == null || (currentSticker = c1814820xDZ.LIZ.getCurrentSticker()) == null) {
                currentSticker = "";
            }
            C1814820xDZ c1814820xDZLJIIIZ = aVCallPresenterLJJIJLIJ.LJIIIZ();
            if (c1814820xDZLJIIIZ != null) {
                c1814820xDZLJIIIZ.LIZLLL(currentSticker);
                return;
            }
            return;
        }
        C1813090xAm c1813090xAm = new C1813090xAm(this.r, 23);
        XrAvCallActivity xrAvCallActivity = this.a;
        FrameLayout frameLayout = this.p1;
        String strLIZ = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelRoot");
            frameLayout = null;
        }
        if (XrStickerPanelAddFavoriteAndSearchTabExpr.LIZ()) {
            str = "default";
        } else {
            str = "dxlens";
        }
        final C1812490x9o c1812490x9o = new C1812490x9o(xrAvCallActivity, frameLayout, str, c1813090xAm, this.e);
        InterfaceC1814260xCf interfaceC1814260xCf = new InterfaceC1814260xCf() { // from class: X.0x9H
            @Override // X.InterfaceC1814260xCf
            public final void LJI() {
                C1814820xDZ c1814820xDZLJIIIZ2 = this.LIZ.LJJIJLIJ().LJIIIZ();
                if (c1814820xDZLJIIIZ2 != null) {
                    c1814820xDZLJIIIZ2.LIZLLL(null);
                }
                XQStickerHintHelper xQStickerHintHelper = this.LIZ.f7380J;
                if (xQStickerHintHelper != null) {
                    xQStickerHintHelper.LIZ(false);
                }
                this.LIZ.q = false;
            }

            @Override // X.InterfaceC1814260xCf
            public final void LIZ() {
                ServerRoom serverRoom;
                InitState initState;
                AvCallViewDelegate avCallViewDelegate = this.LIZ;
                XrRoomInfo xrRoomInfo2 = avCallViewDelegate.e;
                if (xrRoomInfo2 != null && (serverRoom = xrRoomInfo2.LIZJ) != null && (initState = serverRoom.getInitState()) != null && initState.getOpen_sticker_panel() == 1) {
                    synchronized (avCallViewDelegate) {
                        if (avCallViewDelegate.LJJII()) {
                            C1822620xQ9.LJFF(500L, new ALambdaS867S0100000_36(avCallViewDelegate, 101));
                        }
                    }
                }
            }

            @Override // X.InterfaceC1814260xCf
            public final void LIZIZ(View stickerView) {
                Intrinsics.checkNotNullParameter(stickerView, "stickerView");
            }

            @Override // X.InterfaceC1814260xCf
            public final void LJ(Effect effect) {
                Intrinsics.checkNotNullParameter(effect, "effect");
            }

            @Override // X.InterfaceC1814260xCf
            public final void LJFF(Effect effect) {
                Intrinsics.checkNotNullParameter(effect, "effect");
            }

            @Override // X.InterfaceC1814260xCf
            public final void LIZJ(Effect effect, String tabName) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                Intrinsics.checkNotNullParameter(tabName, "tabName");
                AVCallPresenter aVCallPresenterLJJIJLIJ2 = this.LIZ.LJJIJLIJ();
                String unzipPath = effect.getUnzipPath();
                C1814820xDZ c1814820xDZLJIIIZ2 = aVCallPresenterLJJIJLIJ2.LJIIIZ();
                if (c1814820xDZLJIIIZ2 != null) {
                    c1814820xDZLJIIIZ2.LIZLLL(unzipPath);
                }
                if (!StringsKt__StringsKt.isBlank(effect.getHint())) {
                    final XQStickerHintHelper xQStickerHintHelper = this.LIZ.f7380J;
                    if (xQStickerHintHelper != null) {
                        String hint = effect.getHint();
                        Intrinsics.checkNotNullParameter(hint, "hint");
                        xQStickerHintHelper.a.setText(hint);
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = xQStickerHintHelper.a.animate();
                        viewPropertyAnimatorAnimate.cancel();
                        viewPropertyAnimatorAnimate.alpha(1.0f);
                        viewPropertyAnimatorAnimate.setDuration(xQStickerHintHelper.b);
                        viewPropertyAnimatorAnimate.withStartAction(new Runnable() { // from class: X.0x9I
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                xQStickerHintHelper.a.setVisibility(0);
                                xQStickerHintHelper.a.setAlpha(0.0f);
                                QmiHandler.removeCallbacks2((Handler) xQStickerHintHelper.c.getValue(), xQStickerHintHelper.d);
                            }
                        });
                        viewPropertyAnimatorAnimate.withEndAction(new Runnable() { // from class: X.0x9J
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ((Handler) xQStickerHintHelper.c.getValue()).postDelayed(xQStickerHintHelper.d, 5000L);
                            }
                        });
                        viewPropertyAnimatorAnimate.start();
                    }
                } else {
                    XQStickerHintHelper xQStickerHintHelper2 = this.LIZ.f7380J;
                    if (xQStickerHintHelper2 != null) {
                        xQStickerHintHelper2.LIZ(false);
                    }
                }
                this.LIZ.q = true;
            }

            @Override // X.InterfaceC1814260xCf
            public final void LIZLLL(boolean z, StickerViewStateListener.AnimateState state) throws JSONException {
                XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
                C0OA2 c0oa2;
                Intrinsics.checkNotNullParameter(state, "state");
                this.LIZ.LJJIIZI(z, true);
                AvCallViewDelegate avCallViewDelegate = this.LIZ;
                avCallViewDelegate.LJJZ(z, avCallViewDelegate.LJJJLL());
                if (!z && (c0oa2 = this.LIZ.K) != null && c0oa2.isShowing()) {
                    c0oa2.LIZLLL();
                }
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStickerViewVisible call show = ");
                sb.append(z);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", StringBuilderCache.release(sb), 1);
                if (XrEffectIconOpt.LIZ()) {
                    FrameLayout frameLayout2 = this.LIZ.p1;
                    if (frameLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("panelRoot");
                        frameLayout2 = null;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout2, R.id.y3p);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        AvCallViewDelegate avCallViewDelegate2 = this.LIZ;
                        if (z) {
                            if (state == StickerViewStateListener.AnimateState.BEFORE_ANIMATE) {
                                XrRoomInfo xrRoomInfo2 = avCallViewDelegate2.e;
                                if (xrRoomInfo2 != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo2.LJIIIZ()) != null && xrCollectDeviceManagerLJIIIZ.LIZLLL()) {
                                    C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", "onStickerViewVisible call1", 1);
                                    avCallViewDelegate2.LJJJJI().setVisibility(8);
                                    FrameLayout frameLayout3 = avCallViewDelegate2.y1;
                                    if (frameLayout3 != null) {
                                        frameLayout3.setVisibility(8);
                                        return;
                                    }
                                    return;
                                }
                                FrameLayout frameLayout4 = avCallViewDelegate2.p1;
                                if (frameLayout4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("panelRoot");
                                    frameLayout4 = null;
                                }
                                View viewLJJJJI = avCallViewDelegate2.LJJJJI();
                                Intrinsics.checkNotNullExpressionValue(viewLJJJJI, "access$getEffectGuideLayout(...)");
                                if (frameLayout4.indexOfChild(viewLJJJJI) == -1) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(avCallViewDelegate2.LJJJJI(), new FrameLayout.LayoutParams(-1, -1));
                                    FrameLayout frameLayout5 = avCallViewDelegate2.p1;
                                    if (frameLayout5 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("panelRoot");
                                        frameLayout5 = null;
                                    }
                                    frameLayout5.addView(avCallViewDelegate2.LJJJJI());
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(avCallViewDelegate2.LJJJJI(), R.id.c_9_res_0x7f0a1967);
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("onStickerViewVisible call2 ");
                                sb2.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getMeasuredHeight());
                                sb2.append(", ");
                                sb2.append(ScreenUtils.getScreenHeight(avCallViewDelegate2.LJJJJI().getContext()));
                                sb2.append(", panelHeight = ");
                                sb2.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight());
                                C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", StringBuilderCache.release(sb2), 1);
                                float screenHeight = ((ScreenUtils.getScreenHeight(avCallViewDelegate2.LJJJJI().getContext()) - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getMeasuredHeight()) / 2) - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
                                XQContext xQContext = XQContext.INSTANCE;
                                float f = 32;
                                if (screenHeight < (xQContext.getContextSecurity().getResources().getDisplayMetrics().density * f) + 0.5f) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, 0, 0, (int) (((xQContext.getContextSecurity().getResources().getDisplayMetrics().density * f) + 0.5f) - screenHeight));
                                } else {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, 0, 0, 0);
                                }
                                View view = (View) avCallViewDelegate2.x2.getValue();
                                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                                layoutParams.height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(avCallViewDelegate2, 55));
                                avCallViewDelegate2.LJJJJI().setVisibility(0);
                                FrameLayout frameLayout6 = avCallViewDelegate2.y1;
                                if (frameLayout6 != null) {
                                    frameLayout6.setVisibility(0);
                                }
                                String str2 = C1817500xHt.LIZ;
                                XrRoomInfo xrRoomInfo3 = avCallViewDelegate2.e;
                                try {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("media_type", C1816950xH0.LIZLLL(xrRoomInfo3));
                                    jSONObject.put("enter_method", "effect_page_camera");
                                    jSONObject.put("chat_type", C1816950xH0.LIZ(xrRoomInfo3));
                                    if (xrRoomInfo3 != null && xrRoomInfo3.LJIIZILJ() != null) {
                                        jSONObject.put("room_id", xrRoomInfo3.LJIIZILJ());
                                    }
                                    C1817500xHt.LJJIIZI("video_effect_open_camera_show", jSONObject);
                                    return;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lefgus", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    return;
                                }
                            }
                            return;
                        }
                        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", "onStickerViewVisible call3", 1);
                        avCallViewDelegate2.LJJJJI().setVisibility(8);
                        FrameLayout frameLayout7 = avCallViewDelegate2.y1;
                        if (frameLayout7 == null) {
                            return;
                        }
                        frameLayout7.setVisibility(8);
                    }
                }
            }
        };
        if (!((ArrayList) c1812490x9o.g).contains(interfaceC1814260xCf)) {
            ((ArrayList) c1812490x9o.g).add(interfaceC1814260xCf);
        }
        c1812490x9o.LIZLLL();
        this.H = c1812490x9o;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xrStickerPanel: ");
        sb.append(this.H);
        xrRtcLogger.LJI("[xr_sticker]", StringBuilderCache.release(sb));
        int screenHeight = UIUtils.getScreenHeight(this.a);
        TextView textView = this.u1;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerHint");
            textView = null;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = screenHeight / 4;
        }
        TextView textView2 = this.u1;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerHint");
            textView2 = null;
        }
        XQStickerHintHelper xQStickerHintHelper = new XQStickerHintHelper(textView2);
        this.f7380J = xQStickerHintHelper;
        this.a.getLifecycle().addObserver(xQStickerHintHelper);
        if (this.f7385t) {
            C1812490x9o c1812490x9o2 = this.H;
            if (c1812490x9o2 != null) {
                c1812490x9o2.LJFF();
            }
            this.f7385t = false;
        }
        XrRoomInfo xrRoomInfo2 = this.e;
        if (xrRoomInfo2 != null && (xrEvnModel3 = xrRoomInfo2.LJI) != null && (autoApplyEffectParams2 = xrEvnModel3.getAutoApplyEffectParams()) != null) {
            selfApplyEffect = autoApplyEffectParams2.getSelfApplyEffect();
        } else {
            selfApplyEffect = null;
        }
        if (selfApplyEffect != null && selfApplyEffect.length() != 0) {
            XrRoomInfo xrRoomInfo3 = this.e;
            if (xrRoomInfo3 != null && (xrEvnModel2 = xrRoomInfo3.LJI) != null && (autoApplyEffectParams = xrEvnModel2.getAutoApplyEffectParams()) != null && (selfApplyEffect2 = autoApplyEffectParams.getSelfApplyEffect()) != null) {
                Runnable runnable = new Runnable() { // from class: com.bytedance.android.xr.fusion.AvCallViewDelegate$initStickerPanel$3$runnable$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AvCallViewDelegate avCallViewDelegate = this.a;
                        if (avCallViewDelegate.H1 == null) {
                            avCallViewDelegate.H1 = XrtcHostServiceImpl.LJIJJLI().LJIIJ(this.a.a, new ALambdaS212S1100000_36(c1812490x9o, selfApplyEffect2, 7));
                        }
                        Dialog dialog = this.a.H1;
                        if (dialog != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
                        }
                    }
                };
                c1812490x9o.LJ(selfApplyEffect2, new ALambdaS117S1200000_36(this, runnable, selfApplyEffect2, 0));
                LJJJJIZL().postDelayed(runnable, 800L);
                return;
            }
            return;
        }
        XrRoomInfo xrRoomInfo4 = this.e;
        if (xrRoomInfo4 == null || !xrRoomInfo4.LJJIIJZLJL() || (xrRoomInfo = this.e) == null || (xrEvnModel = xrRoomInfo.LJI) == null || (flowerTaskModel = xrEvnModel.getFlowerTaskModel()) == null || !flowerTaskModel.LJ()) {
            return;
        }
        C1812290x9U c1812290x9ULJ = XrCallingTaskSettings.LJ();
        if (c1812290x9ULJ != null && (c1811280x7rLIZ = c1812290x9ULJ.LIZ()) != null) {
            strLIZ = c1811280x7rLIZ.LIZ();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getCallStickerId，ret=");
        sb2.append(strLIZ);
        xrRtcLogger.LJI("XrCallingTaskSettings", StringBuilderCache.release(sb2));
        if (strLIZ == null || strLIZ.length() == 0) {
            return;
        }
        c1812490x9o.LJ(strLIZ, new ALambdaS161S1100000_36(this, strLIZ, 0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a2, code lost:
    
        if ((com.bytedance.android.xr.xrsdk_api.model.FeatureMask.EnableOpenCloseCameraDuringChat.getValue() & r3) != 0) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLI() {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.AvCallViewDelegate.LJJLI():void");
    }

    @Override // X.InterfaceC1822590xQ6
    public final void onDestroy() {
        XrEvnModel xrEvnModel;
        XrEvnModel xrEvnModel2;
        FlowerTaskModel flowerTaskModel;
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        XrRingToneInfo xrRingToneInfo;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        try {
            ValueAnimator valueAnimator = this.V2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.V2 = null;
            }
            XrRoomInfo xrRoomInfo = this.e;
            if (xrRoomInfo != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo.LJIIIZ()) != null) {
                xrCollectDeviceManagerLJIIIZ.LJI(this);
            }
            XrRoomInfo xrRoomInfo2 = this.e;
            if (xrRoomInfo2 != null && (xrRingToneInfo = xrRoomInfo2.LJII) != null) {
                xrRingToneInfo.d.remove(this);
            }
            XrRoomInfo xrRoomInfo3 = this.e;
            if (xrRoomInfo3 != null) {
                xrRoomInfo3.LJJJJIZL(this.H2);
            }
            XrRoomInfo xrRoomInfo4 = this.e;
            if (xrRoomInfo4 != null) {
                xrRoomInfo4.LJJJJJ(this.P3);
            }
            QmiHandler.removeCallbacks2(LJJJJIZL(), this.b4);
            this.k4 = null;
            XrRoomInfo xrRoomInfo5 = this.e;
            if (xrRoomInfo5 != null && (xrGameSceneManagerLJIJJLI = xrRoomInfo5.LJIJJLI()) != null) {
                xrGameSceneManagerLJIJJLI.LIZ(null, false);
            }
            XrFeedShareSceneManager xrFeedShareSceneManager = XrFeedShareSceneManager.a;
            synchronized (xrFeedShareSceneManager) {
                XrFeedShareSceneManager.i = null;
            }
            xrFeedShareSceneManager.LJJIIJZLJL(XrFeedShareEndReason.ACTIVITY_DESTROY, null);
            LJIIIZ();
            XrNetworkQualityRemindDialog xrNetworkQualityRemindDialog = this.z;
            if (xrNetworkQualityRemindDialog != null) {
                xrNetworkQualityRemindDialog.dismiss();
            }
            this.z = null;
            InterfaceC1811570x8K interfaceC1811570x8K = this.I;
            if (interfaceC1811570x8K != null) {
                interfaceC1811570x8K.release();
            }
            this.I = null;
            LJJIJLIJ().LJIIJJI(null, false, true);
            InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
            InterfaceC1817040xH9 interfaceC1817040xH9LJ = XrHostUtils.LJ();
            if (interfaceC1817040xH9LJ != null) {
                interfaceC1817040xH9LJ.LJJIIJ();
            }
            C1812490x9o c1812490x9o = this.H;
            if (c1812490x9o != null) {
                c1812490x9o.release();
            }
            XRBeautyPanel xRBeautyPanel = this.G;
            if (xRBeautyPanel != null) {
                xRBeautyPanel.LJIIIZ();
            }
            AvCallPanelContainer avCallPanelContainer = this.A;
            if (avCallPanelContainer != null) {
                avCallPanelContainer.LJJIJ();
            }
            C1810950x7K c1810950x7K = this.C;
            if (c1810950x7K != null) {
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "OriginInterPanelContainer", "release. ", 1);
                c1810950x7K.LJIJJLI = null;
            }
            C1810960x7L c1810960x7L = this.B;
            if (c1810960x7L != null) {
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "ChatInterPanelContainer", "release. ", 1);
                c1810960x7L.LJJIIZ = null;
            }
            FeedShareInterPanelContainer feedShareInterPanelContainer = this.D;
            if (feedShareInterPanelContainer != null) {
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "FeedShareInterPanelContainer", "release. ", 1);
                feedShareInterPanelContainer.LJJIJL = null;
            }
            C1812010x92 c1812010x92 = this.E;
            if (c1812010x92 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("componentController");
                c1812010x92 = null;
            }
            c1812010x92.LIZJ();
            XrRoomInfo xrRoomInfo6 = this.e;
            if (xrRoomInfo6 != null && (xrEvnModel2 = xrRoomInfo6.LJI) != null && (flowerTaskModel = xrEvnModel2.getFlowerTaskModel()) != null) {
                flowerTaskModel.LJII = null;
            }
            XrUserManager.LIZ.clear();
            ((LinkedHashMap) XrUserManager.LIZJ).clear();
            XrPrecompileViewUtil.LIZ.getClass();
            C2234501CQz.LIZ = null;
            XrAvCallActivity activity = this.a;
            XrRoomInfo xrRoomInfo7 = this.e;
            if (xrRoomInfo7 != null && (xrEvnModel = xrRoomInfo7.LJI) != null) {
                xrEvnModel.isFloatWindow();
            }
            Intrinsics.checkNotNullParameter(activity, "activity");
            InterfaceC1811220x7l interfaceC1811220x7l = (InterfaceC1811220x7l) XrHostUtils.LIZLLL.getValue();
            if (interfaceC1811220x7l != null) {
                interfaceC1811220x7l.LIZJ();
            }
            XrHostUtils.LJI = true;
            XrHostUtils.LJII();
            this.a.getLifecycle().removeObserver(XrtcPreloadHelper.a);
            EventBus.getDefault().unregister(this);
            this.N = null;
            XrRoomInfo xrRoomInfo8 = this.e;
            if (xrRoomInfo8 != null) {
                String str = LJJIL().LIZIZ;
                if (str == null) {
                    str = "";
                }
                xrRoomInfo8.LJFF = str;
            }
            if (XrSafeNotifyABExperiment.LIZ()) {
                ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
                C1811490x8C callback = this.V3;
                Intrinsics.checkNotNullParameter(callback, "callback");
                VoipRoomInfoManager voipRoomInfoManager = C1817110xHG.LIZIZ;
                voipRoomInfoManager.getClass();
                voipRoomInfoManager.LIZLLL.remove(callback);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.fus.avc1", "odes", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:222:0x032d  */
    @Override // X.InterfaceC1814740xDR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 851
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.AvCallViewDelegate.LJIIL():void");
    }

    @Override // X.InterfaceC1823580xRh
    @Deprecated(message = "这一套还不成熟，不保证业务逻辑的正确性，慎用！")
    public final void LJIIIIZZ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // X.InterfaceC1814740xDR
    public final void LIZ(int i) {
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ = LJJJ();
        if (interfaceC1811550x8ILJJJ != null) {
            interfaceC1811550x8ILJJJ.LIZ(i);
        }
    }

    @Override // X.InterfaceC1813100xAn
    public final void LJIJI(boolean z) {
        AvCallPanelContainer avCallPanelContainer = this.A;
        if (avCallPanelContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
            avCallPanelContainer = null;
        }
        avCallPanelContainer.LJJIJLIJ(false);
    }

    @Subscribe
    public final void onCommentDialogEvent(C1043940dAD event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        if (i == 1) {
            this.V = true;
        } else {
            if (i != 0) {
                return;
            }
            this.V = false;
        }
    }

    public static void LJJIIJZLJL(Function0 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            C1822620xQ9.LJ(new ALambdaS867S0100000_36(callback, (Function0<Unit>) 87));
        } else {
            callback.invoke();
        }
    }

    public static void LJJL(View view) {
        if (XQContextImpl.LJIIIIZZ().isNetworkAvailable()) {
            view.setEnabled(false);
            C1814770xDU.f3758Y.LJIIIIZZ("avCallViewDelegate");
        } else {
            XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11bb4b, ToastType.TYPE_NORMAL, null, 9);
        }
    }

    @Override // X.InterfaceC1814730xDQ
    public final void LIZLLL(boolean z) {
        if (C1822330xPg.LIZ(this.a)) {
            if (z) {
                LJJIII();
                return;
            }
            LJIILIIL();
        } else if (z) {
            return;
        }
        XrFeedShareSceneManager.a.getClass();
        XrFeedShareSceneManager.LJIIIIZZ();
        XrFusionTextureViewController xrFusionTextureViewController = C1814770xDU.f3758Y.f7370m;
        if (xrFusionTextureViewController == null) {
            return;
        }
        XrAvCallActivity context = this.a;
        Intrinsics.checkNotNullParameter(context, "context");
        XrFusionTexturePresenter xrFusionTexturePresenter = xrFusionTextureViewController.LIZJ;
        if (xrFusionTexturePresenter == null) {
            return;
        }
        xrFusionTexturePresenter.LJIIL(context);
    }

    @Override // X.InterfaceC1814730xDQ
    public final void LJ(boolean z) {
        View view = null;
        if (z) {
            View view2 = this.P0;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recordIndicateViewOther");
                view2 = null;
            }
            view2.setVisibility(0);
            View view3 = this.P0;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recordIndicateViewOther");
            } else {
                view = view3;
            }
            view.setY(C1811390x82.LIZJ);
            return;
        }
        View view4 = this.P0;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordIndicateViewOther");
        } else {
            view = view4;
        }
        view.setVisibility(8);
    }

    @Override // X.InterfaceC1822590xQ6
    public final void LJIJJLI(String endReason) {
        Intrinsics.checkNotNullParameter(endReason, "endReason");
        XrRoomInfo xrRoomInfo = this.e;
        if (xrRoomInfo != null) {
            C1814420xCv c1814420xCv = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.RTCERROR.getValue()), endReason, "terminate_before_rtc_init", 3);
            AbstractC1814990xDq abstractC1814990xDq = xrRoomInfo.LJJIIZ;
            if (abstractC1814990xDq != null) {
                abstractC1814990xDq.LIZIZ(c1814420xCv);
            }
        }
        this.a.finish();
    }

    @Override // X.InterfaceC1822590xQ6
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 1 && !C1814390xCs.LJ(this.e) && !LJJJLZIJ() && QmiHandler.hasMessages2(LJJJJIZL(), 10001)) {
            QmiHandler.removeMessages2(LJJJJIZL(), 10001);
            LJJJJIZL().sendMessageDelayed(Message.obtain(LJJJJIZL(), 10001), 5000L);
        }
    }

    public final ViewGroup.LayoutParams LJJIFFI(boolean z) {
        View view = this.f7383Y;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coPlayView");
            view = null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int iLIZJ = C1814110xCQ.LIZJ(100);
        if (!z) {
            layoutParams.width = iLIZJ;
            layoutParams.height = iLIZJ;
            View view3 = this.f7383Y;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coPlayView");
            } else {
                view2 = view3;
            }
            view2.setAlpha(0.0f);
        } else {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
            View view4 = this.f7383Y;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coPlayView");
            } else {
                view2 = view4;
            }
            view2.setAlpha(1.0f);
        }
        Intrinsics.checkNotNull(layoutParams);
        return layoutParams;
    }

    public final void LJJJJLI(Function0<Unit> initCallback) {
        Intrinsics.checkNotNullParameter(initCallback, "initCallback");
        C500830Jdm.LIZ.getClass();
        if (!C500830Jdm.LIZ()) {
            return;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initEffectGamePanel, gamePanelInited = ");
        sb.append(this.l4);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", StringBuilderCache.release(sb), 1);
        if (this.l4) {
            initCallback.invoke();
        } else {
            this.l4 = true;
            C1822620xQ9.LJ(new ALambdaS310S0300000_36(this.e, (XrRoomInfo) initCallback, (Function0<Unit>) this, (AvCallViewDelegate) 8));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMultiVoipLeave(final C1811210x7k event) {
        AbstractC1814990xDq abstractC1814990xDq;
        AbstractC1814990xDq abstractC1814990xDq2;
        Intrinsics.checkNotNullParameter(event, "event");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMultiVoipLeave imUid: ");
        sb.append(event.LIZ);
        sb.append(", secUid: ");
        sb.append(event.LIZIZ);
        sb.append(", voipStatus: ");
        sb.append(event.LIZJ);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", StringBuilderCache.release(sb), 1);
        final XrRoomInfo xrRoomInfo = this.e;
        if (xrRoomInfo != null && xrRoomInfo.LJI.getHasSwitchGroupCall()) {
            if (xrRoomInfo.LIZ == RoomRole.CALLER || (((abstractC1814990xDq = xrRoomInfo.LJJIIZ) != null && abstractC1814990xDq.LJFF()) || ((abstractC1814990xDq2 = xrRoomInfo.LJJIIZ) != null && abstractC1814990xDq2.LIZLLL()))) {
                XrUserManager.LJI(event.LIZ, event.LIZIZ, new InterfaceC1818620xJh() { // from class: X.0x83
                    @Override // X.InterfaceC1818620xJh
                    public final void onFail(String str) {
                        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onMultiVoipLeave onFail message: ");
                        sb2.append(str);
                        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "AvCallViewDelegate", StringBuilderCache.release(sb2), 1);
                    }

                    @Override // X.InterfaceC1818620xJh
                    public final void LIZ(C1824700xTV user) {
                        int i;
                        Intrinsics.checkNotNullParameter(user, "user");
                        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onMultiVoipLeave:onSuccessname: ");
                        sb2.append(user.LIZJ());
                        sb2.append(", status: ");
                        sb2.append(VoipStatus.fromValue(event.LIZJ));
                        String roomId = null;
                        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "AvCallViewDelegate", StringBuilderCache.release(sb2), 1);
                        VoipStatus voipStatusFromValue = VoipStatus.fromValue(event.LIZJ);
                        if (voipStatusFromValue != null) {
                            int i2 = C1812700xA9.LIZ[voipStatusFromValue.ordinal()];
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    if (i2 == 3) {
                                        i = R.string.__res_0x7f11ba44;
                                    } else {
                                        return;
                                    }
                                } else {
                                    i = R.string.__res_0x7f11ba46;
                                }
                            } else {
                                i = R.string.__res_0x7f11ba45;
                            }
                            XrToast xrToast = XrToast.a;
                            ServerRoom serverRoom = xrRoomInfo.LIZJ;
                            if (serverRoom != null) {
                                roomId = serverRoom.getRoomId();
                            }
                            String string = this.a.getString(i, user.LIZJ());
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            ToastType toastType = ToastType.TYPE_NORMAL;
                            xrToast.getClass();
                            XrToast.LIZJ(roomId, string, toastType, null);
                        }
                    }
                });
            }
        }
    }

    @Override // X.InterfaceC1822590xQ6
    public final void onWindowFocusChanged(boolean z) throws JSONException {
        int iElapsedRealtime;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWindowFocusChanged. hasFocus=");
        sb.append(z);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", StringBuilderCache.release(sb), 1);
        if (z && this.v) {
            Long l = this.d;
            C1811500x8D c1811500x8D = this.f;
            if (l != null && c1811500x8D != null && l.longValue() > 0 && l.longValue() != Long.MAX_VALUE) {
                XrRoomInfo xrRoomInfo = this.e;
                if (xrRoomInfo != null && !xrRoomInfo.LJI.isFromWindow() && (iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - l.longValue())) > 0) {
                    XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
                    XrRtcMonitorHelper.LJJII(xrRoomInfo, Integer.valueOf(iElapsedRealtime), "click_to_activity_first_frame", Boolean.valueOf(q4));
                }
                if (q4) {
                    q4 = false;
                }
            }
            this.v = false;
        }
    }

    public final void LJJI(Intent intent) {
        String str;
        XrRoomInfo xrRoomInfo;
        XrEvnModel xrEvnModel;
        Intrinsics.checkNotNullParameter(intent, "intent");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", "baseCreate.", 1);
        this.f7384m = intent.getBooleanExtra("av_call_from_window", false);
        String strValueOf = String.valueOf(intent.getLongExtra("call_id", -1L));
        this.c = strValueOf;
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(String.valueOf(strValueOf));
        if (xrRoomInfoLIZJ != null) {
            String stringExtra = intent.getStringExtra("av_call_xr_av_enter_from");
            String str2 = "";
            if (stringExtra == null) {
                stringExtra = "";
            }
            String stringExtra2 = intent.getStringExtra("av_call_xr_av_enter_method");
            if (stringExtra2 != null) {
                str2 = stringExtra2;
            }
            if (IMExtensionsKt.isNonNullOrEmpty(stringExtra) && IMExtensionsKt.isNonNullOrEmpty(str2)) {
                xrRoomInfoLIZJ.LJI.setMobParams(new XrMobParams(stringExtra, str2, null, null));
            }
        } else {
            xrRoomInfoLIZJ = null;
        }
        this.e = xrRoomInfoLIZJ;
        if (XrSafeNotifyABExperiment.LIZ()) {
            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap2 = C1817110xHG.LIZ;
            C1811490x8C callback = this.V3;
            Intrinsics.checkNotNullParameter(callback, "callback");
            VoipRoomInfoManager voipRoomInfoManager = C1817110xHG.LIZIZ;
            voipRoomInfoManager.getClass();
            voipRoomInfoManager.LIZLLL.add(callback);
        }
        C1812670xA6 c1812670xA6LJJIL = LJJIL();
        XrRoomInfo xrRoomInfo2 = this.e;
        if (xrRoomInfo2 != null) {
            str = xrRoomInfo2.LJFF;
        } else {
            str = null;
        }
        c1812670xA6LJJIL.LIZIZ = str;
        this.L = new Configuration(this.a.getResources().getConfiguration());
        if (this.f7384m && (xrRoomInfo = this.e) != null && (xrEvnModel = xrRoomInfo.LJI) != null) {
            xrEvnModel.setFromWindow(true);
        }
        C1828640xZr c1828640xZr = XrPageZoomLargeExp.LIZ;
        View viewInflate = LayoutInflater.from(XrPageZoomLargeExp.LIZIZ(this.a)).inflate(R.layout.__res_0x7f0d4519, this.b);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.W = viewInflate;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", "baseCreate. passCheck", 1);
        this.l = intent.getBooleanExtra("push", false);
        Lazy<XrtcRingManagerProxy> lazy = XrtcRingManagerProxy.LIZJ;
        XrtcRingManagerProxy xrtcRingManagerProxyLIZ = C1811240x7n.LIZ();
        String str3 = this.c;
        MultiRingManager multiRingManager = xrtcRingManagerProxyLIZ.LIZIZ.get(str3);
        if (multiRingManager != null) {
            multiRingManager.LIZJ(str3);
        }
        SingleRingManager singleRingManager = xrtcRingManagerProxyLIZ.LIZ.get(str3);
        if (singleRingManager != null) {
            singleRingManager.LIZJ(str3);
        }
    }

    public final void LJJIIJ(Intent intent) {
        boolean z;
        XrEvnModel xrEvnModel;
        XrEvnModel xrEvnModel2;
        XrEvnModel xrEvnModel3;
        XrEvnModel xrEvnModel4;
        XrEvnModel xrEvnModel5;
        XrEvnModel xrEvnModel6;
        XrRoomInfo xrRoomInfo = this.e;
        if (xrRoomInfo != null && !xrRoomInfo.LJJIJIL()) {
            z = true;
        } else {
            z = false;
        }
        FrameLayout frameLayout = null;
        if (z) {
            boolean booleanExtra = intent.getBooleanExtra("av_call_from_window", false);
            this.f7384m = booleanExtra;
            if (booleanExtra) {
                TimonTransmit.android_view_View_post(this.b, new Runnable() { // from class: com.bytedance.android.xr.fusion.AvCallViewDelegate$checkFloatWindow$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        XrGameSceneManager xrGameSceneManagerLJIJJLI;
                        XrRoomInfo xrRoomInfo2;
                        XrEvnModel xrEvnModel7;
                        XrRoomInfo xrRoomInfo3 = this.a.e;
                        boolean z2 = false;
                        if ((xrRoomInfo3 != null && (xrGameSceneManagerLJIJJLI = xrRoomInfo3.LJIJJLI()) != null && xrGameSceneManagerLJIJJLI.LJII() && (xrRoomInfo2 = this.a.e) != null && (xrEvnModel7 = xrRoomInfo2.LJI) != null && xrEvnModel7.getZoomInGameScene()) || this.a.LJIILL()) {
                            z2 = true;
                        }
                        AVCallPresenter aVCallPresenterLJJIJLIJ = this.a.LJJIJLIJ();
                        AvCallViewDelegate avCallViewDelegate = this.a;
                        XrAvCallActivity xrAvCallActivity = avCallViewDelegate.a;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(avCallViewDelegate.b, R.id.root_view);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        aVCallPresenterLJJIJLIJ.LJIILJJIL(xrAvCallActivity, false, (RoundKornerFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, !z2, false, false, new ALambdaS147S0110000_36(z2, this.a, 7));
                        AvCallPanelContainer avCallPanelContainer = this.a.A;
                        if (avCallPanelContainer == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
                            avCallPanelContainer = null;
                        }
                        avCallPanelContainer.LJJIFFI();
                    }
                });
            } else {
                FrameLayout frameLayout2 = this.b1;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                } else {
                    frameLayout = frameLayout2;
                }
                frameLayout.setAlpha(1.0f);
                C490510J5i.LIZ(this.a);
                XrRoomInfo xrRoomInfo2 = this.e;
                if (xrRoomInfo2 != null && (xrEvnModel4 = xrRoomInfo2.LJI) != null && xrEvnModel4.isFloatWindow()) {
                    AVCallPresenter aVCallPresenterLJJIJLIJ = LJJIJLIJ();
                    XrAvCallActivity xrAvCallActivity = this.a;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.root_view);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    aVCallPresenterLJJIJLIJ.LJIILJJIL(xrAvCallActivity, false, (RoundKornerFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, false, false, false, AFLambdaS334S0000000_36.get$arr$(170));
                }
            }
            XrRoomInfo xrRoomInfo3 = this.e;
            if (xrRoomInfo3 != null && (xrEvnModel6 = xrRoomInfo3.LJI) != null) {
                xrEvnModel6.setFloatWindow(false);
            }
            XrRoomInfo xrRoomInfo4 = this.e;
            if (xrRoomInfo4 != null && (xrEvnModel5 = xrRoomInfo4.LJI) != null) {
                xrEvnModel5.setFeedShareFloatWindow(false);
                return;
            }
            return;
        }
        boolean booleanExtra2 = intent.getBooleanExtra("av_call_from_window", false);
        this.f7384m = booleanExtra2;
        if (booleanExtra2) {
            FrameLayout frameLayout3 = this.b1;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            } else {
                frameLayout = frameLayout3;
            }
            TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: com.bytedance.android.xr.fusion.AvCallViewDelegate$checkFloatWindow$2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z2;
                    XrGameSceneManager xrGameSceneManagerLJIJJLI;
                    XrRoomInfo xrRoomInfo5;
                    XrEvnModel xrEvnModel7;
                    XrRoomInfo xrRoomInfo6 = this.a.e;
                    boolean z3 = false;
                    if (xrRoomInfo6 != null && (xrGameSceneManagerLJIJJLI = xrRoomInfo6.LJIJJLI()) != null && xrGameSceneManagerLJIJJLI.LJII() && (xrRoomInfo5 = this.a.e) != null && (xrEvnModel7 = xrRoomInfo5.LJI) != null && xrEvnModel7.getZoomInGameScene()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (this.a.LJIILL() || z2) {
                        z3 = true;
                    }
                    AVCallPresenter aVCallPresenterLJJIJLIJ2 = this.a.LJJIJLIJ();
                    AvCallViewDelegate avCallViewDelegate = this.a;
                    XrAvCallActivity xrAvCallActivity2 = avCallViewDelegate.a;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(avCallViewDelegate.b, R.id.root_view);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                    aVCallPresenterLJJIJLIJ2.LJIILJJIL(xrAvCallActivity2, false, (RoundKornerFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, !z3, false, false, new ALambdaS147S0110000_36(z3, this.a, 8));
                    AvCallPanelContainer avCallPanelContainer = this.a.A;
                    if (avCallPanelContainer == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
                        avCallPanelContainer = null;
                    }
                    avCallPanelContainer.LJJIFFI();
                }
            });
        } else {
            FrameLayout frameLayout4 = this.b1;
            if (frameLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            } else {
                frameLayout = frameLayout4;
            }
            frameLayout.setAlpha(1.0f);
            XrRoomInfo xrRoomInfo5 = this.e;
            if (xrRoomInfo5 != null && (xrEvnModel = xrRoomInfo5.LJI) != null && xrEvnModel.isFloatWindow()) {
                AVCallPresenter aVCallPresenterLJJIJLIJ2 = LJJIJLIJ();
                XrAvCallActivity xrAvCallActivity2 = this.a;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.root_view);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                aVCallPresenterLJJIJLIJ2.LJIILJJIL(xrAvCallActivity2, false, (RoundKornerFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, false, false, false, AFLambdaS334S0000000_36.get$arr$(170));
            }
            C490510J5i.LIZ(this.a);
        }
        XrRoomInfo xrRoomInfo6 = this.e;
        if (xrRoomInfo6 != null && (xrEvnModel3 = xrRoomInfo6.LJI) != null) {
            xrEvnModel3.setFloatWindow(false);
        }
        XrRoomInfo xrRoomInfo7 = this.e;
        if (xrRoomInfo7 == null || (xrEvnModel2 = xrRoomInfo7.LJI) == null) {
            return;
        }
        xrEvnModel2.setFeedShareFloatWindow(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJ(boolean r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.AvCallViewDelegate.LJJLIIIJ(boolean):void");
    }

    @Override // X.InterfaceC1822590xQ6
    public final void onNewIntent(Intent intent) throws Throwable {
        AbstractC1814990xDq abstractC1814990xDq;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "FusionAvCallActivity", "onNewIntent", 1);
        if (intent != null) {
            boolean booleanExtra = intent.getBooleanExtra("av_call_reconnect", false);
            String stringExtra = intent.getStringExtra("con_id");
            if (stringExtra == null) {
                stringExtra = "";
            }
            if (booleanExtra) {
                final ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(this, 98);
                XrUserManager.LJI(C02RQ.LIZIZ(stringExtra), null, new AbstractC1812260x9R() { // from class: X.0x9Q
                    @Override // X.AbstractC1812260x9R, X.InterfaceC1818620xJh
                    public final void onFail(String str) {
                        super.onFail(str);
                    }

                    @Override // X.AbstractC1812260x9R, X.InterfaceC1818620xJh
                    public final void LIZ(C1824700xTV user) {
                        Intrinsics.checkNotNullParameter(user, "user");
                        super.LIZ(user);
                        if (user.LJIIIZ()) {
                            Function0<Unit> function0 = aLambdaS867S0100000_36;
                            if (function0 != null) {
                                function0.invoke();
                                return;
                            }
                            return;
                        }
                        this.a.finish();
                    }
                });
                return;
            }
            if (intent.getBooleanExtra("new_call", false)) {
                LJJJJL(intent, null);
                return;
            }
            if (intent.getBooleanExtra("each_other_call", false)) {
                ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
                this.e = C1817110xHG.LIZJ(String.valueOf(intent.getLongExtra("call_id", -1L)));
                LJJJJL(intent, null);
                return;
            }
            if (intent.getBooleanExtra("is_switch_to_av_call", false)) {
                this.x = true;
                ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap2 = C1817110xHG.LIZ;
                this.e = C1817110xHG.LIZJ(String.valueOf(intent.getLongExtra("call_id", -1L)));
                LJJJJL(intent, null);
                return;
            }
            boolean booleanExtra2 = intent.getBooleanExtra("is_auto_show_feed_share", false);
            boolean booleanExtra3 = intent.getBooleanExtra("av_call_from_window", false);
            boolean booleanExtra4 = intent.getBooleanExtra("av_call_from_feed_share_window", false);
            if (booleanExtra3 && !booleanExtra4 && booleanExtra2) {
                XrFeedShareSceneManager.a.getClass();
                if (!XrFeedShareSceneManager.LJIILLIIL()) {
                    LJJLJ(this, false, true, false, 13);
                }
            }
            long longExtra = intent.getLongExtra("call_id", -1L);
            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap3 = C1817110xHG.LIZ;
            this.e = C1817110xHG.LIZJ(String.valueOf(longExtra));
            C1817510xHu c1817510xHu = C1817510xHu.LIZ;
            XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ != null && xrRoomInfoLIZJ.LJJI() && !Intrinsics.areEqual(C1817510xHu.LIZJ(), this.e)) {
                C1814420xCv c1814420xCv = new C1814420xCv(false, null, null, GeckoXAdapter.INVALID_BUCKET_ID, "on_new_intent", 7);
                XrRoomInfo xrRoomInfo = this.e;
                if (xrRoomInfo != null && (abstractC1814990xDq = xrRoomInfo.LJJIIZ) != null) {
                    abstractC1814990xDq.LIZIZ(c1814420xCv);
                }
            }
        }
    }

    @Override // X.InterfaceC1822590xQ6
    public final void onConfigurationChanged(Configuration newConfig) {
        Integer numValueOf;
        Integer numValueOf2;
        XrRoomInfo xrRoomInfo;
        XrRoomInfo xrRoomInfo2;
        XrEvnModel xrEvnModel;
        XrEvnModel xrEvnModel2;
        boolean z;
        float fFloatValue;
        XrFusionTexturePresenter xrFusionTexturePresenter;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        Configuration configuration = this.L;
        FeedShareLiveFloatWidget feedShareLiveFloatWidget = null;
        if (configuration != null) {
            numValueOf = Integer.valueOf(configuration.screenHeightDp);
        } else {
            numValueOf = null;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConfigurationChanged, oldConfig=");
        sb.append(this.L);
        sb.append(" newConfig=");
        sb.append(newConfig);
        sb.append(", oldConfigScreenHeight=");
        sb.append(numValueOf);
        sb.append(", newConfigScreenHeight = ");
        sb.append(newConfig.screenHeightDp);
        xrRtcLogger.LJI("AvCallViewDelegate", StringBuilderCache.release(sb));
        Configuration configuration2 = this.L;
        if (configuration2 != null) {
            numValueOf2 = Integer.valueOf(configuration2.updateFrom(newConfig));
        } else {
            numValueOf2 = null;
        }
        int i = newConfig.uiMode & 48;
        if ((i == 16 || i == 32) && (((xrRoomInfo = this.e) == null || (xrEvnModel2 = xrRoomInfo.LJI) == null || !xrEvnModel2.isFloatWindow()) && (xrRoomInfo2 = this.e) != null && (xrEvnModel = xrRoomInfo2.LJI) != null)) {
            xrEvnModel.setChangeUiModeNight(true);
        }
        XrAvCallActivity context = this.a;
        Intrinsics.checkNotNullParameter(context, "context");
        C831880WdT.LIZJ(context).setValue(newConfig);
        if (numValueOf2 != null) {
            numValueOf2.intValue();
            if ((numValueOf2.intValue() & 1024) != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onConfigurationChanged, screenLayoutChanged, feedLiveShare.hasEnteringFeedShareScene = ");
                XrFeedShareSceneManager.a.getClass();
                sb2.append(XrFeedShareSceneManager.LJIILLIIL());
                xrRtcLogger.LJI("AvCallViewDelegate", StringBuilderCache.release(sb2));
                if (XrFeedShareSceneManager.LJIILLIIL()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("isFeedSharePageShow() = ");
                    sb3.append(XrFeedShareSceneManager.LJJI());
                    C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_feed] XrFeedShareManager", StringBuilderCache.release(sb3), 1);
                    if (XrFeedShareSceneManager.LJJI()) {
                        IXrFeedShareService iXrFeedShareService = XrFeedShareSceneManager.f7389m;
                        if (iXrFeedShareService != null) {
                            iXrFeedShareService.LJII(XrFeedShareSceneManager.x);
                        }
                        XrFeedShareSceneManager.x = false;
                    }
                    View view = this.f7383Y;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("coPlayView");
                        view = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, LJJIFFI(true));
                    InterfaceC1811550x8I interfaceC1811550x8ILJJJ = LJJJ();
                    if (interfaceC1811550x8ILJJJ != null) {
                        interfaceC1811550x8ILJJJ.LJIIL();
                    }
                    InterfaceC1811550x8I interfaceC1811550x8ILJJJ2 = LJJJ();
                    if (interfaceC1811550x8ILJJJ2 != null) {
                        interfaceC1811550x8ILJJJ2.LJIIJ();
                    }
                    if (!C1822330xPg.LIZ(this.a)) {
                        Function0<Unit> function0 = this.G3;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        this.G3 = null;
                    }
                }
                C1811190x7i c1811190x7i = new C1811190x7i(0);
                if ((newConfig.screenLayout & 15) == 3) {
                    z = true;
                } else {
                    z = false;
                }
                c1811190x7i.LIZ = Boolean.valueOf(z);
                if (numValueOf != null) {
                    fFloatValue = C1814120xCR.LIZ(Float.valueOf(numValueOf.intValue())).floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                c1811190x7i.LIZJ = fFloatValue;
                c1811190x7i.LIZIZ = C1814120xCR.LIZ(Float.valueOf(newConfig.screenHeightDp)).floatValue();
                LJJIJLIJ().getClass();
                XrFusionTextureViewController xrFusionTextureViewController = C1814770xDU.f3758Y.f7370m;
                if (xrFusionTextureViewController != null && (xrFusionTexturePresenter = xrFusionTextureViewController.LIZJ) != null) {
                    xrFusionTexturePresenter.LJIILLIIL(c1811190x7i);
                }
                if (C1822330xPg.LIZ(this.a)) {
                    FeedShareLiveFloatWidget feedShareLiveFloatWidget2 = this.x1;
                    if (feedShareLiveFloatWidget2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("backToLiveFloatWidget");
                    } else {
                        feedShareLiveFloatWidget = feedShareLiveFloatWidget2;
                    }
                    feedShareLiveFloatWidget.LJ(false);
                } else {
                    FeedShareLiveFloatWidget feedShareLiveFloatWidget3 = this.x1;
                    if (feedShareLiveFloatWidget3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("backToLiveFloatWidget");
                    } else {
                        feedShareLiveFloatWidget = feedShareLiveFloatWidget3;
                    }
                    feedShareLiveFloatWidget.LJ(true);
                }
            }
        }
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            if (newConfig.orientation == 2) {
                InterfaceC1811550x8I interfaceC1811550x8ILJJJ3 = LJJJ();
                if (interfaceC1811550x8ILJJJ3 != null) {
                    interfaceC1811550x8ILJJJ3.LJFF();
                    return;
                }
                return;
            }
            InterfaceC1811550x8I interfaceC1811550x8ILJJJ4 = LJJJ();
            if (interfaceC1811550x8ILJJJ4 == null) {
                return;
            }
            interfaceC1811550x8ILJJJ4.LJIILL();
        }
    }

    public final void LJJZ(boolean z, boolean z2) {
        boolean z3;
        XrEvnModel xrEvnModel;
        if (!C1814390xCs.LJ(this.e)) {
            if (!z && !z2) {
                z3 = false;
            } else {
                z3 = true;
            }
            XrRoomInfo xrRoomInfo = this.e;
            if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null) {
                xrEvnModel.setToolPanelOpen(z3);
            }
        }
    }

    public final void LJJIIZI(boolean z, boolean z2) {
        XrEvnModel xrEvnModel;
        ServerRoom serverRoom;
        C1816900xGv roomMetaData;
        XrRoomInfo xrRoomInfo = this.e;
        AvCallPanelContainer avCallPanelContainer = null;
        if ((xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null && (roomMetaData = serverRoom.getRoomMetaData()) != null && roomMetaData.LJFF() != null) || this.p == z) {
            return;
        }
        AvCallPanelContainer avCallPanelContainer2 = this.A;
        if (avCallPanelContainer2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
        } else {
            avCallPanelContainer = avCallPanelContainer2;
        }
        avCallPanelContainer.LJII(z, z2);
        this.p = z;
        XrRoomInfo xrRoomInfo2 = this.e;
        if (xrRoomInfo2 != null && (xrEvnModel = xrRoomInfo2.LJI) != null) {
            xrEvnModel.setCleanAllScreen(z);
        }
    }

    @Override // X.InterfaceC1822590xQ6
    public final void onKeyDown(int i, KeyEvent event) {
        InterfaceC1811970x8y interfaceC1811970x8y;
        C1811890x8q c1811890x8qLIZIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (i != 24 && i != 25) {
            return;
        }
        C1811620x8P c1811620x8P = (C1811620x8P) this.f7381O.getValue();
        XrAvCallActivity xrAvCallActivity = this.a;
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ = LJJJ();
        if (interfaceC1811550x8ILJJJ != null && (c1811890x8qLIZIZ = interfaceC1811550x8ILJJJ.LIZIZ()) != null) {
            interfaceC1811970x8y = c1811890x8qLIZIZ.LJJ;
        } else {
            interfaceC1811970x8y = null;
        }
        c1811620x8P.LIZ(xrAvCallActivity, interfaceC1811970x8y, this.e);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0068 A[PHI: r0
      0x0068: PHI (r0v9 android.widget.FrameLayout) = (r0v7 android.widget.FrameLayout), (r0v14 android.widget.FrameLayout) binds: [B:19:0x0060, B:13:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC1818530xJY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(android.view.ViewGroup r7, com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum r8) {
        /*
            r6 = this;
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.bytedance.android.xr.fusion.XrAvCallActivity r0 = r6.a
            boolean r0 = r0.isDestroyed()
            r5 = 1
            if (r0 != 0) goto L6a
            com.bytedance.android.xr.fusion.XrAvCallActivity r0 = r6.a
            boolean r0 = r0.isFinishing()
            if (r0 != 0) goto L6a
            r4 = 1
        L17:
            com.bytedance.android.xr.log.XrRtcLogger r3 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "attachVoipPreviewLayout displayView = "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = ", currentActivityAlive = "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = 0
            java.lang.String r0 = "AvCallViewDelegate"
            X.C1822560xQ3.LIZLLL(r3, r1, r0, r2, r5)
            if (r4 == 0) goto L7c
            if (r7 == 0) goto L7c
            com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum r0 = com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum.CALLING
            if (r8 != r0) goto L5e
            android.widget.FrameLayout r0 = r6.H0
            if (r0 != 0) goto L68
            java.lang.String r0 = "fusionContainerBg"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L48:
            android.view.ViewParent r0 = r7.getParent()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L7c
            X.C1822360xPj.LIZ(r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r1)
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            goto L6c
        L5e:
            android.widget.FrameLayout r0 = r6.L0
            if (r0 != 0) goto L68
            java.lang.String r0 = "fusionContainerPreview"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            goto L48
        L68:
            r1 = r0
            goto L48
        L6a:
            r4 = 0
            goto L17
        L6c:
            r1.addView(r7)     // Catch: java.lang.Exception -> L70
            return
        L70:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.xf.ut.vie30"
            java.lang.String r0 = "safeAddView"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L7c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.AvCallViewDelegate.LJIIJJI(android.view.ViewGroup, com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum):void");
    }

    @Override // X.InterfaceC1814730xDQ
    public final void LJIJ(boolean z, boolean z2) {
        int i;
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        if (!this.a.isFinishing() && !this.a.isDestroyed()) {
            if (this.z == null) {
                this.z = new XrNetworkQualityRemindDialog(this.a);
            }
            if (z2) {
                XrNetworkQualityRemindDialog xrNetworkQualityRemindDialog = this.z;
                if (xrNetworkQualityRemindDialog != null) {
                    xrNetworkQualityRemindDialog.dismiss();
                    return;
                }
                return;
            }
            XrFeedShareSceneManager.a.getClass();
            if (XrFeedShareSceneManager.LJIILLIIL()) {
                XrNetworkQualityRemindDialog xrNetworkQualityRemindDialog2 = this.z;
                if (xrNetworkQualityRemindDialog2 != null) {
                    xrNetworkQualityRemindDialog2.dismiss();
                    return;
                }
                return;
            }
            XrRoomInfo xrRoomInfo = this.e;
            if (xrRoomInfo != null && (xrGameSceneManagerLJIJJLI = xrRoomInfo.LJIJJLI()) != null && xrGameSceneManagerLJIJJLI.LJIIJ()) {
                XrNetworkQualityRemindDialog xrNetworkQualityRemindDialog3 = this.z;
                if (xrNetworkQualityRemindDialog3 != null) {
                    xrNetworkQualityRemindDialog3.dismiss();
                    return;
                }
                return;
            }
            XrRoomInfo xrRoomInfo2 = this.e;
            if (xrRoomInfo2 != null && !xrRoomInfo2.LJJIIZI() && !z) {
                return;
            }
            XrNetworkQualityRemindDialog xrNetworkQualityRemindDialog4 = this.z;
            if (xrNetworkQualityRemindDialog4 != null) {
                if (z) {
                    i = R.string.__res_0x7f11bbb0;
                } else {
                    i = R.string.__res_0x7f11bbb1;
                }
                xrNetworkQualityRemindDialog4.setContentText(i);
            }
            XrNetworkQualityRemindDialog xrNetworkQualityRemindDialog5 = this.z;
            if (xrNetworkQualityRemindDialog5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(xrNetworkQualityRemindDialog5);
            }
        }
    }

    public final void LJJLIIIJILLIZJL(final View view, final boolean z) {
        final String str;
        XrEvnModel xrEvnModel;
        C1816820xGn chatInfo;
        if (C1822330xPg.LIZ(this.a) && !IPadCommonServiceDelegate.INSTANCE.isPad()) {
            return;
        }
        XrRoomInfo xrRoomInfo = this.e;
        final String uidFromConversationId = null;
        if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null && (chatInfo = xrEvnModel.getChatInfo()) != null) {
            str = chatInfo.LIZIZ;
        } else {
            str = null;
        }
        XrRoomInfo xrRoomInfo2 = this.e;
        if (xrRoomInfo2 != null && xrRoomInfo2.LJIILJJIL() == 2) {
            InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
            InterfaceC1817040xH9 interfaceC1817040xH9LJ = XrHostUtils.LJ();
            if (interfaceC1817040xH9LJ != null) {
                uidFromConversationId = interfaceC1817040xH9LJ.getUidFromConversationId(str);
            }
        }
        InterfaceC1819490xL6 interfaceC1819490xL62 = XrHostUtils.LIZ;
        XrAvCallActivity context = this.a;
        String.valueOf(XrUserManager.LIZJ());
        Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.bytedance.android.xr.fusion.AvCallViewDelegate$onInputTextViewClick$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                Long longOrNull;
                String strLJIIZILJ;
                boolean zBooleanValue = bool.booleanValue();
                XrRoomInfo xrRoomInfo3 = this.this$0.e;
                if (xrRoomInfo3 != null && xrRoomInfo3.LJJJJZ()) {
                    this.this$0.LJJIL().LJFF(new C1811360x7z(this.this$0.a.getResources().getString(R.string.__res_0x7f11ba0f)));
                    this.this$0.LJJIL().LIZJ(this.this$0.m4);
                    C1814980xDp c1814980xDp = C1814980xDp.LIZ;
                    XrRoomInfo xrRoomInfo4 = this.this$0.e;
                    c1814980xDp.getClass();
                    C1814980xDp.LIZJ(xrRoomInfo4);
                } else {
                    if (zBooleanValue) {
                        if (uidFromConversationId == null) {
                            InterfaceC1819490xL6 interfaceC1819490xL63 = XrHostUtils.LIZ;
                            if (XrHostUtils.LIZJ(this.this$0.a, str, null, true ^ z) != null) {
                            }
                        }
                        this.this$0.LJJIL().LJFF(new C1811360x7z(this.this$0.a.getResources().getString(R.string.__res_0x7f11ba0f)));
                        this.this$0.LJJIL().LIZJ(this.this$0.m4);
                        C1814980xDp c1814980xDp2 = C1814980xDp.LIZ;
                        XrRoomInfo xrRoomInfo42 = this.this$0.e;
                        c1814980xDp2.getClass();
                        C1814980xDp.LIZJ(xrRoomInfo42);
                    }
                    if (z) {
                        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
                        XrRoomInfo xrRoomInfo5 = this.this$0.e;
                        if (xrRoomInfo5 != null && (strLJIIZILJ = xrRoomInfo5.LJIIZILJ()) != null) {
                            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLJIIZILJ);
                        } else {
                            longOrNull = null;
                        }
                        C1817110xHG.LIZIZ.LJIIL(longOrNull, null, "room_update", new ALambdaS644S0200000_36(this.this$0, view, 0));
                    }
                }
                return Unit.INSTANCE;
            }
        };
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC1817040xH9 interfaceC1817040xH9LJ2 = XrHostUtils.LJ();
        if (interfaceC1817040xH9LJ2 != null) {
            interfaceC1817040xH9LJ2.LJIILJJIL(context, str, function1);
        }
    }

    @Override // X.InterfaceC1296920jkF
    public final void onSwipeStateChange(int i, View view) throws JSONException {
        XrEvnModel xrEvnModel;
        XrEvnModel xrEvnModel2;
        String roomId;
        XrEvnModel xrEvnModel3;
        ServerRoom serverRoom;
        Intrinsics.checkNotNullParameter(view, "view");
        XrFeedShareSceneManager.a.getClass();
        if (XrFeedShareSceneManager.LJJIII() && XrFeedShareSceneManager.LJIILLIIL()) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSwipeStateChange swipeState = ");
            sb.append(i);
            xrRtcLogger.LJI("AvCallViewDelegate", StringBuilderCache.release(sb));
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        Integer numValueOf = null;
                        LJJLIIIJL(this, null, true, null, 28);
                        String str = C1817500xHt.LIZ;
                        XrRoomInfo xrRoomInfo = this.e;
                        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
                            roomId = serverRoom.getRoomId();
                        } else {
                            roomId = null;
                        }
                        XrRoomInfo xrRoomInfo2 = this.e;
                        if (xrRoomInfo2 != null && (xrEvnModel3 = xrRoomInfo2.LJI) != null) {
                            xrEvnModel3.getEnterFrom();
                        }
                        XrRoomInfo xrRoomInfo3 = this.e;
                        if (xrRoomInfo3 != null) {
                            numValueOf = Integer.valueOf(xrRoomInfo3.LJIILJJIL());
                        }
                        C1817500xHt.LJFF(roomId, String.valueOf(numValueOf), "right_slide", "co_play_watch", 32);
                        return;
                    }
                    return;
                }
                XrRoomInfo xrRoomInfo4 = this.e;
                if (xrRoomInfo4 == null || (xrEvnModel2 = xrRoomInfo4.LJI) == null) {
                    return;
                }
                xrEvnModel2.setFloatWindow(false);
                return;
            }
            XrRoomInfo xrRoomInfo5 = this.e;
            if (xrRoomInfo5 == null || (xrEvnModel = xrRoomInfo5.LJI) == null) {
                return;
            }
            xrEvnModel.setFloatWindow(true);
        }
    }

    /* JADX WARN: Type inference failed for: r0v32, types: [com.bytedance.android.xr.fusion.AvCallViewDelegate$roomActionCallback$1] */
    /* JADX WARN: Type inference failed for: r0v41, types: [com.bytedance.android.xr.fusion.AvCallViewDelegate$stateCallback$1] */
    /* JADX WARN: Type inference failed for: r0v42, types: [X.0x8C] */
    /* JADX WARN: Type inference failed for: r0v43, types: [X.0x7D] */
    /* JADX WARN: Type inference failed for: r0v44, types: [X.0xA5] */
    public AvCallViewDelegate(XrAvCallActivity activity, FrameLayout activityRootView) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(activityRootView, "activityRootView");
        this.a = activity;
        this.b = activityRootView;
        this.h = true;
        this.u = Boolean.FALSE;
        this.v = true;
        this.y = true;
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 82));
        this.f7381O = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(116));
        this.R = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 85));
        this.L1 = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 94));
        this.P1 = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 92));
        this.T1 = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 84));
        this.V1 = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 88));
        this.b2 = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(119));
        this.g2 = new AObserverS259S0100000_29(this, 4);
        this.p2 = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 49));
        this.u2 = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 90));
        this.v2 = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 50));
        this.x2 = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 91));
        this.H2 = new InterfaceC1816770xGi() { // from class: com.bytedance.android.xr.fusion.AvCallViewDelegate$roomActionCallback$1
            @Override // X.InterfaceC1816770xGi
            public final void LJI(boolean z) {
            }

            @Override // X.InterfaceC1816770xGi
            public final void LJII(long j, String str, boolean z) {
            }

            @Override // X.InterfaceC1816770xGi
            public final void LJIIIZ(BizInfo bizInfo) {
            }

            @Override // X.InterfaceC1816770xGi
            public final void LIZJ(String str, long j, CameraState status) {
                Intrinsics.checkNotNullParameter(status, "status");
            }

            @Override // X.InterfaceC1816770xGi
            public final void LIZLLL(String str, long j, RecordState status) {
                Intrinsics.checkNotNullParameter(status, "status");
            }

            @Override // X.InterfaceC1816770xGi
            public final void LJIILJJIL(String str, UpdateAction updateAction, long j, int i, Integer num) {
                Intrinsics.checkNotNullParameter(updateAction, "updateAction");
                InterfaceC1811550x8I interfaceC1811550x8ILJJJ = this.a.LJJJ();
                if (interfaceC1811550x8ILJJJ instanceof FeedShareInterPanelContainer) {
                    AvCallViewDelegate avCallViewDelegate = this.a;
                    avCallViewDelegate.getClass();
                    AvCallViewDelegate$roomActionCallback$1$onCallerStatusChange$1 avCallViewDelegate$roomActionCallback$1$onCallerStatusChange$1 = new AvCallViewDelegate$roomActionCallback$1$onCallerStatusChange$1(new AvCallViewDelegate$getComponentListener$1(avCallViewDelegate));
                    AvCallViewDelegate avCallViewDelegate2 = this.a;
                    avCallViewDelegate2.getClass();
                    ((FeedShareInterPanelContainer) interfaceC1811550x8ILJJJ).LJIJJ(avCallViewDelegate$roomActionCallback$1$onCallerStatusChange$1, new AvCallViewDelegate$roomActionCallback$1$onCallerStatusChange$2(new AvCallViewDelegate$getComponentListener$1(avCallViewDelegate2)));
                }
            }
        };
        this.P2 = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 110));
        this.o3 = new ViewOnClickListenerC1812500x9p(250L, 500L, new ALambdaS973S0100000_36(this, 0));
        this.C3 = new AvCallViewDelegate$xrFeedShareEventCallback$1(this, new WeakReference(this.a));
        this.H3 = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 96));
        this.P3 = new InterfaceC1813980xCD() { // from class: com.bytedance.android.xr.fusion.AvCallViewDelegate$stateCallback$1
            @Override // X.InterfaceC1813980xCD
            public final void LJ(RoomState fromState, RoomState toState, Object obj) {
                Intrinsics.checkNotNullParameter(fromState, "fromState");
                Intrinsics.checkNotNullParameter(toState, "toState");
                if (toState == RoomState.ONTHECALL) {
                    C1822620xQ9.LJ(new ALambdaS867S0100000_36(this.a, 102));
                    C1822620xQ9.LJ(new ALambdaS867S0100000_36(this.a, 103));
                }
            }

            @Override // X.InterfaceC1813980xCD
            public final void LJFF(XrRoomInfo xrRoomInfo, RoomState roomState, RoomState roomState2, Object obj) {
                C1442905e4.LIZ(xrRoomInfo, roomState, roomState2);
            }
        };
        this.V3 = new InterfaceC1817170xHM() { // from class: X.0x8C
            @Override // X.InterfaceC1817170xHM
            public final void LIZ(XrRoomInfo roomInfo, RoomUpdateReason reason) {
                Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
                Intrinsics.checkNotNullParameter(reason, "reason");
            }

            @Override // X.InterfaceC1817170xHM
            public final void LIZIZ(XrRoomInfo roomInfo, RoomUpdateReason reason) {
                Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.LIZ.LJJLIIJ(roomInfo, "room_update");
            }
        };
        this.b4 = new Runnable() { // from class: X.0x7D
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view;
                if (this.a.A != null) {
                    XrFeedShareSceneManager.a.getClass();
                    if (XrFeedShareSceneManager.LJIILLIIL()) {
                        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallViewDelegate", "checkEnterFeedShareFloatWindow 1.", 1);
                        AvCallPanelContainer avCallPanelContainer = this.a.A;
                        if (avCallPanelContainer == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
                            avCallPanelContainer = null;
                        }
                        C1811890x8q c1811890x8qLJIJ = avCallPanelContainer.LJIJ();
                        c1811890x8qLJIJ.getClass();
                        InterfaceC1811970x8y interfaceC1811970x8y = c1811890x8qLJIJ.LJIJI;
                        if (interfaceC1811970x8y != null && (view = interfaceC1811970x8y.getView()) != null) {
                            AvCallViewDelegate.LJJLIIIJL(this.a, view, true, null, 20);
                        }
                    }
                }
            }
        };
        this.m4 = new InterfaceC1812690xA8() { // from class: X.0xA5
            @Override // X.InterfaceC1812690xA8
            public final void LIZ(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
            }

            /* JADX WARN: Removed duplicated region for block: B:52:0x00fc  */
            @Override // X.InterfaceC1812690xA8
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZIZ(java.lang.String r19) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 342
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1812660xA5.LIZIZ(java.lang.String):boolean");
            }
        };
        this.n4 = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 83));
        this.o4 = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 93));
    }

    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0161  */
    @Override // X.InterfaceC1814740xDR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.bytedance.android.xr.group.room.UpdateAction r15, long r16) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.AvCallViewDelegate.LJFF(com.bytedance.android.xr.group.room.UpdateAction, long):void");
    }

    public final void LJJLIIJ(XrRoomInfo xrRoomInfo, String str) {
        Integer numValueOf;
        Map<String, C1811270x7q> mapLIZ;
        C1811270x7q c1811270x7q;
        String strLIZ;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showSafeNotifyBannerIfNeed from = ");
        sb.append(str);
        Context context = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "SafeGuard/ui", StringBuilderCache.release(sb), 1);
        if (XrSafeNotifyABExperiment.LIZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("showSafeNotifyBannerIfNeed2 from = ");
            sb2.append(str);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "SafeGuard/ui", StringBuilderCache.release(sb2), 1);
            Lazy lazy = SafeNotifyHelper.LIZ;
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "SafeGuard/getBannerContent", "getBannerContent1", 1);
            if (xrRoomInfo == null) {
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "SafeGuard/getBannerContent", "getBannerContent2", 1);
                return;
            }
            AbstractC1814990xDq abstractC1814990xDq = xrRoomInfo.LJJIIZ;
            if (abstractC1814990xDq != null && abstractC1814990xDq.LJFF()) {
                if (!xrRoomInfo.LJJJJIZL) {
                    C1822560xQ3.LIZLLL(xrRtcLogger, null, "SafeGuard/getBannerContent", "getBannerContent4", 1);
                    return;
                }
                Pair pairLIZJ = SafeNotifyHelper.LIZJ(xrRoomInfo);
                if (pairLIZJ != null) {
                    C1820150xMA c1820150xMA = (C1820150xMA) pairLIZJ.getSecond();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("getSafeWarningStrategy = ");
                    Map<String, C1811270x7q> mapLIZ2 = c1820150xMA.LIZ();
                    if (mapLIZ2 != null) {
                        numValueOf = Integer.valueOf(mapLIZ2.size());
                    } else {
                        numValueOf = null;
                    }
                    sb3.append(numValueOf);
                    C1822560xQ3.LIZLLL(xrRtcLogger, null, "SafeGuard/getBannerContent", StringBuilderCache.release(sb3), 1);
                    RoomRole roomRole = xrRoomInfo.LIZ;
                    Map<String, C1811270x7q> mapLIZ3 = c1820150xMA.LIZ();
                    if (((mapLIZ3 == null || (c1811270x7q = mapLIZ3.get(SafeNotifyHelper.LIZLLL(roomRole))) == null) && ((mapLIZ = c1820150xMA.LIZ()) == null || (c1811270x7q = mapLIZ.get("default")) == null)) || (strLIZ = c1811270x7q.LIZ()) == null) {
                        return;
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("showSafeNotifyBannerIfNeed real from = ");
                    sb4.append(str);
                    sb4.append(", content = ");
                    sb4.append(strLIZ);
                    C1822560xQ3.LIZLLL(xrRtcLogger, null, "SafeGuard/ui", StringBuilderCache.release(sb4), 1);
                    if (xrRoomInfo != null && !xrRoomInfo.LJJJJJ) {
                        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
                        XrRtcMonitorHelper.LJJIL("show", C1816950xH0.LIZ(xrRoomInfo), C1816950xH0.LIZLLL(xrRoomInfo), C1816950xH0.LJ(xrRoomInfo), null, false);
                        xrRoomInfo.LJJJJJ = true;
                    }
                    XrSafeNotifyBannerView xrSafeNotifyBannerView = this.C1;
                    if (xrSafeNotifyBannerView != null) {
                        TextView textView = xrSafeNotifyBannerView.a;
                        if (textView != null) {
                            textView.setText(strLIZ);
                        }
                        View view = xrSafeNotifyBannerView.c;
                        if (view != null) {
                            view.setVisibility(0);
                        }
                    }
                    XrSafeNotifyBannerView xrSafeNotifyBannerView2 = this.C1;
                    if (xrSafeNotifyBannerView2 != null) {
                        int i = (int) ((XQContext.INSTANCE.getContextSecurity().getResources().getDisplayMetrics().density * 52) + 0.5f);
                        AhaUtil.Companion.getClass();
                        XrSafeNotifyBannerView xrSafeNotifyBannerView3 = this.C1;
                        if (xrSafeNotifyBannerView3 != null) {
                            context = xrSafeNotifyBannerView3.getContext();
                        }
                        C08GT.LIZ(xrSafeNotifyBannerView2, i + UIUtils.getStatusBarHeight(context));
                    }
                    XrSafeNotifyBannerView xrSafeNotifyBannerView4 = this.C1;
                    if (xrSafeNotifyBannerView4 == null) {
                        return;
                    }
                    xrSafeNotifyBannerView4.setVisibility(0);
                    return;
                }
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "SafeGuard/getBannerContent", "getBannerContent5", 1);
                return;
            }
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "SafeGuard/getBannerContent", "getBannerContent3", 1);
        }
    }

    @Override // X.InterfaceC1818530xJY
    public void onPreviewUIEvent(int i, Object obj) throws JSONException {
        XrParticipantListDialog xrParticipantListDialog;
        final C1814170xCW mParticipantListAdapter;
        String strLJI;
        String roomId;
        ServerRoom serverRoom;
        ServerRoom serverRoom2;
        XrRoomInfo xrRoomInfo;
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        String str;
        Long lValueOf;
        ServerRoomParticipant serverRoomParticipantLJFF;
        XrEvnModel xrEvnModel;
        C1816820xGn chatInfo;
        View view;
        String roomId2 = null;
        if (i == IXrPreviewUIEventCallback.XrPreviewUIEvent.SCREEN_CLICK.getValue()) {
            if ((obj instanceof View) && (view = (View) obj) != null) {
                this.o3.onClick(view);
                return;
            }
            return;
        }
        if (i == IXrPreviewUIEventCallback.XrPreviewUIEvent.INVITE.getValue()) {
            LJJLIIIJJI("plus_icon", Boolean.FALSE, true);
            return;
        }
        int iLJIILJJIL = 0;
        if (i == IXrPreviewUIEventCallback.XrPreviewUIEvent.CHAT_BUBBLE_CLICK.getValue()) {
            if (obj == null || !(obj instanceof View)) {
                return;
            }
            View view2 = (View) obj;
            if (C1822330xPg.LIZ(XQContextImpl.LJIIIIZZ().getCurrentActivity())) {
                return;
            }
            XrRoomInfo xrRoomInfo2 = this.e;
            if (xrRoomInfo2 != null && xrRoomInfo2.LJJJJZ()) {
                return;
            }
            XrFeedShareSceneManager.a.getClass();
            if ((XrFeedShareSceneManager.LJIILLIIL() && XrFeedShareSceneManager.LJJIIJ()) || ((xrRoomInfo = this.e) != null && (xrGameSceneManagerLJIJJLI = xrRoomInfo.LJIJJLI()) != null && xrGameSceneManagerLJIJJLI.LJII())) {
                XrRoomInfo xrRoomInfo3 = this.e;
                if (xrRoomInfo3 != null && (xrEvnModel = xrRoomInfo3.LJI) != null && (chatInfo = xrEvnModel.getChatInfo()) != null) {
                    str = chatInfo.LIZIZ;
                } else {
                    str = null;
                }
                XrRoomInfo xrRoomInfo4 = this.e;
                if (xrRoomInfo4 != null && (serverRoomParticipantLJFF = xrRoomInfo4.LJFF()) != null) {
                    lValueOf = Long.valueOf(serverRoomParticipantLJFF.getUserImUid());
                } else {
                    lValueOf = null;
                }
                InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
                XrAvCallActivity xrAvCallActivity = this.a;
                if (lValueOf != null) {
                    roomId2 = lValueOf.toString();
                }
                XrHostUtils.LJIIJ(xrAvCallActivity, str, roomId2, false, new ALambdaS509S0200000_36(this, view2, 4), 8);
                return;
            }
            LJJIL().LJFF(new C1811360x7z(this.a.getResources().getString(R.string.__res_0x7f11ba0f)));
            LJJIL().LIZJ(this.m4);
            C1814980xDp c1814980xDp = C1814980xDp.LIZ;
            XrRoomInfo xrRoomInfo5 = this.e;
            c1814980xDp.getClass();
            C1814980xDp.LIZJ(xrRoomInfo5);
            return;
        }
        if (i == IXrPreviewUIEventCallback.XrPreviewUIEvent.PARTICIPANT_LIST.getValue()) {
            XrAvCallActivity xrAvCallActivity2 = this.a;
            XrRoomInfo xrRoomInfo6 = this.e;
            if (xrRoomInfo6 != null && (serverRoom2 = xrRoomInfo6.LIZJ) != null) {
                roomId = serverRoom2.getRoomId();
            } else {
                roomId = null;
            }
            XrParticipantListDialog xrParticipantListDialog2 = new XrParticipantListDialog(xrAvCallActivity2, roomId, this.e);
            this.G2 = xrParticipantListDialog2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(xrParticipantListDialog2);
            XrFusionTextureViewController xrFusionTextureViewController = C1814770xDU.f3758Y.f7370m;
            if (xrFusionTextureViewController != null) {
                xrFusionTextureViewController.LJIIIZ(false);
            }
            XrParticipantListDialog xrParticipantListDialog3 = this.G2;
            if (xrParticipantListDialog3 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(xrParticipantListDialog3, new DialogInterface.OnDismissListener() { // from class: X.0x7W
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        XrFusionTextureViewController xrFusionTextureViewController2 = C1814770xDU.f3758Y.f7370m;
                        if (xrFusionTextureViewController2 != null) {
                            xrFusionTextureViewController2.LJIIIZ(true);
                        }
                    }
                });
            }
            String str2 = C1817500xHt.LIZ;
            XrRoomInfo xrRoomInfo7 = this.e;
            if (xrRoomInfo7 != null && (serverRoom = xrRoomInfo7.LIZJ) != null) {
                roomId2 = serverRoom.getRoomId();
            }
            String strValueOf = String.valueOf(XrUserManager.LIZJ());
            XrRoomInfo xrRoomInfo8 = this.e;
            if (xrRoomInfo8 != null) {
                iLJIILJJIL = xrRoomInfo8.LJIILJJIL();
            }
            Integer numValueOf = Integer.valueOf(iLJIILJJIL);
            JSONObject jSONObject = new JSONObject();
            if (roomId2 != null) {
                jSONObject.put("room_id", roomId2);
            }
            if (strValueOf != null) {
                jSONObject.put("anchor_id", strValueOf);
            }
            if (numValueOf != null) {
                jSONObject.put("member_cnt", numValueOf.intValue());
            }
            C1817500xHt.LJJIIZI("livesdk_co_play_show_roomer_list", jSONObject);
            return;
        }
        if (i != IXrPreviewUIEventCallback.XrPreviewUIEvent.VOLUME_CHANGE.getValue() || !(obj instanceof Pair) || (xrParticipantListDialog = this.G2) == null || (mParticipantListAdapter = xrParticipantListDialog.getMParticipantListAdapter()) == null) {
            return;
        }
        Pair pair = (Pair) obj;
        Object first = pair.getFirst();
        Intrinsics.checkNotNull(first, "null cannot be cast to non-null type kotlin.Long");
        long jLongValue = ((Long) first).longValue();
        Object second = pair.getSecond();
        Intrinsics.checkNotNull(second, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) second).intValue();
        synchronized (mParticipantListAdapter) {
            Iterator<C1811430x86> it = mParticipantListAdapter.c.iterator();
            while (it.hasNext()) {
                C1811430x86 next = it.next();
                C1824700xTV c1824700xTV = next.LIZIZ;
                if (c1824700xTV != null) {
                    strLJI = c1824700xTV.LJI();
                } else {
                    strLJI = null;
                }
                if (Intrinsics.areEqual(strLJI, String.valueOf(jLongValue))) {
                    next.LIZJ = iIntValue;
                }
            }
            XQContext.INSTANCE.getMainHandler().post(new Runnable() { // from class: X.0x7j
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    mParticipantListAdapter.notifyDataSetChanged();
                }
            });
        }
    }

    @Override // X.InterfaceC1822590xQ6
    public final void LJIILLIIL(Intent intent, Bundle bundle) throws JSONException {
        boolean booleanExtra;
        XrEvnModel xrEvnModel;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        boolean z;
        XrEvnModel xrEvnModel2;
        AwemeCallExtraParam.XrFeedShareLiveParams liveParam;
        ServerRoom serverRoom;
        C1816900xGv roomMetaData;
        EBizInfo eBizInfoLJFF;
        XrEvnModel xrEvnModel3;
        C1817210xHQ c1817210xHQ;
        Intrinsics.checkNotNullParameter(intent, "intent");
        C1817760xIJ.LIZ();
        try {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", "onCreate. start", 1);
            LJJI(intent);
            this.a.getLifecycle().addObserver(XrtcPreloadHelper.a);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCreate, invalidLaunch = ");
            sb.append(false);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", StringBuilderCache.release(sb), 1);
            XrRoomInfo xrRoomInfo = this.e;
            if (xrRoomInfo != null && (c1817210xHQ = xrRoomInfo.LJIIJJI) != null) {
                C1817210xHQ.LIZ(c1817210xHQ, "start_load_view", null, null, 6);
            }
            this.i = intent.getBooleanExtra("av_call_is_auto_accept", false);
            this.j = intent.getBooleanExtra("av_call_is_auto_refused", false);
            boolean booleanExtra2 = intent.getBooleanExtra("is_voip_push", false);
            this.k = booleanExtra2;
            if (booleanExtra2 && IMHuaweiVoipSetting.getEnable()) {
                C455150HmI.LIZ.getClass();
                if (C455140HmH.LIZJ()) {
                    XrNotificationUtils.LIZ(XrNotificationUtils.LIZ, 0L, String.valueOf(this.c), 5);
                }
            }
            intent.getBooleanExtra("need_auto_enter_feed_share_float_window", false);
            LJJIJL();
            XrRoomInfo xrRoomInfo2 = this.e;
            if (xrRoomInfo2 != null && xrRoomInfo2.LIZJ != null) {
                LJJIIJ(intent);
                LJJJJL(intent, intent.getExtras());
            } else {
                if (XrSuccessSetting.LIZ().LIZJ() == 1) {
                    booleanExtra = intent.getBooleanExtra("push", false);
                } else {
                    booleanExtra = true;
                }
                this.l = booleanExtra;
                C1817510xHu c1817510xHu = C1817510xHu.LIZ;
                C1817510xHu.LIZ(intent, new ALambdaS509S0200000_36(intent, this, 5));
                if (intent.getBooleanExtra("av_call_is_click_accept", false)) {
                    C1814480xD1.LIZ.LIZIZ(this.c, "XrAvCallActivity-outerPush");
                }
            }
            XrRoomInfo xrRoomInfo3 = this.e;
            if (xrRoomInfo3 != null && xrRoomInfo3.LJJIJIL()) {
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", "onCreate. over", 1);
                XrRoomInfo xrRoomInfo4 = this.e;
                if (xrRoomInfo4 != null && (xrEvnModel3 = xrRoomInfo4.LJI) != null) {
                    xrEvnModel3.setAutoAccept(this.i);
                }
                final XrRoomInfo xrRoomInfo5 = this.e;
                if (xrRoomInfo5 != null) {
                    C1817210xHQ c1817210xHQ2 = xrRoomInfo5.LJIIJJI;
                    if (c1817210xHQ2 != null) {
                        C1817210xHQ.LIZ(c1817210xHQ2, "end_load_view", null, null, 6);
                    }
                    final View view = this.g1;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("emptyView");
                    } else {
                        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                        if (viewTreeObserver != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0x8B
                                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                                public final boolean onPreDraw() {
                                    C1817210xHQ c1817210xHQ3 = xrRoomInfo5.LJIIJJI;
                                    if (c1817210xHQ3 != null) {
                                        C1817210xHQ.LIZ(c1817210xHQ3, "view_did_appear", null, null, 6);
                                    }
                                    ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                                    if (viewTreeObserver2 != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver2, this);
                                    }
                                    C1822360xPj.LIZ(view);
                                    OnPreDrawLancet.cancelCount = 0;
                                    return true;
                                }
                            });
                        }
                    }
                }
            }
            XrRoomInfo xrRoomInfo6 = this.e;
            if (xrRoomInfo6 == null || (serverRoom = xrRoomInfo6.LIZJ) == null || (roomMetaData = serverRoom.getRoomMetaData()) == null || (eBizInfoLJFF = roomMetaData.LJFF()) == null || eBizInfoLJFF.getEbiz_type() != XrtcCommonParamInterceptor.CallBusinessType.CUSTOMER_SERVICE_CALL.getValue()) {
                this.a.getWindow().setSoftInputMode(48);
            }
            InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
            Intrinsics.checkNotNullParameter(this.a, "activity");
            InterfaceC1811220x7l interfaceC1811220x7l = (InterfaceC1811220x7l) XrHostUtils.LIZLLL.getValue();
            if (interfaceC1811220x7l != null) {
                interfaceC1811220x7l.LIZIZ();
            }
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", "handleSmoothEnter.", 1);
            if (LJJJZ()) {
                boolean booleanExtra3 = this.a.getIntent().getBooleanExtra("is_auto_show_feed_share", false);
                if (!this.f7384m || booleanExtra3) {
                    XrRoomInfo xrRoomInfo7 = this.e;
                    if (xrRoomInfo7 != null && (xrEvnModel2 = xrRoomInfo7.LJI) != null && (liveParam = xrEvnModel2.getLiveParam()) != null && liveParam.getSmoothEnter()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.a.overridePendingTransition(0, 0);
                    XrAvCallActivity activity = this.a;
                    boolean z2 = !z;
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    activity.getWindow().setBackgroundDrawableResource(R.color.transparent);
                    if (z2) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).setAlpha(0.0f);
                    }
                    C490510J5i.LIZIZ(activity, null);
                    C1822620xQ9.LJFF(5000L, new ALambdaS147S0110000_36(this, z, 9));
                }
            }
            XrRoomInfo xrRoomInfo8 = this.e;
            if (xrRoomInfo8 != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo8.LJIIIZ()) != null) {
                xrCollectDeviceManagerLJIIIZ.LIZ(this, true);
            }
            XrRoomInfo xrRoomInfo9 = this.e;
            if (xrRoomInfo9 != null && (xrEvnModel = xrRoomInfo9.LJI) != null) {
                xrEvnModel.setHasEnterFullScreen(true);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.x.fus.avc1", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("terminateBeforeRtcInit, ex = ");
            sb2.append(th);
            C1822560xQ3.LIZLLL(xrRtcLogger2, null, null, StringBuilderCache.release(sb2), 3);
            XrDebugUtils.LIZIZ(new RuntimeException("[Fatal] onCreate failed", th));
            EnsureManager.ensureNotReachHere(th, "FusionAvCallActivity onCreate exception");
            XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
            XrRtcMonitorHelper.LJIL(th.getMessage());
            LJIJJLI("372");
        }
    }

    @Override // X.InterfaceC1822590xQ6
    public final void onActivityResult(int i, int i2, Intent intent) {
        XrFusionTextureViewController xrFusionTextureViewController;
        if (i == 231 && (xrFusionTextureViewController = C1814770xDU.f3758Y.f7370m) != null) {
            XrAvCallActivity context = this.a;
            Intrinsics.checkNotNullParameter(context, "context");
            XrFusionTexturePresenter xrFusionTexturePresenter = xrFusionTextureViewController.LIZJ;
            if (xrFusionTexturePresenter != null) {
                xrFusionTexturePresenter.LJIIL(context);
            }
        }
    }

    public final void LJJIJIIJIL(final View view, final List<Pair<Integer, Integer>> list, final Function0<Unit> function0) {
        Pair pair = (Pair) CollectionsKt__MutableCollectionsKt.removeFirstOrNull(list);
        if (pair == null) {
            return;
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), pair.getFirst(), pair.getSecond());
        valueAnimatorOfObject.setDuration(300L);
        valueAnimatorOfObject.setInterpolator(new C1390910mBq());
        valueAnimatorOfObject.addUpdateListener(new AUListenerS218S0200000_20(this, view, 7));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfObject, new Animator.AnimatorListener() { // from class: X.08N8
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
                if (list.isEmpty()) {
                    function0.invoke();
                } else {
                    this.LJJIJIIJIL(view, list, function0);
                }
            }
        });
        valueAnimatorOfObject.start();
    }

    public final void LJJLIIIJJI(String str, Boolean bool, boolean z) {
        ServerRoom serverRoom;
        XrRoomInfo xrRoomInfo;
        int iIntValue;
        ServerRoom serverRoom2;
        C1816900xGv roomMetaData;
        Integer numLIZLLL;
        String str2 = str;
        XrRoomInfo xrRoomInfo2 = this.e;
        if (xrRoomInfo2 != null && (serverRoom = xrRoomInfo2.LIZJ) != null && serverRoom.isParticipantsEnough() && (xrRoomInfo = this.e) != null && !xrRoomInfo.LJJJJ()) {
            XrRoomInfo xrRoomInfo3 = this.e;
            if (xrRoomInfo3 != null && (serverRoom2 = xrRoomInfo3.LIZJ) != null && (roomMetaData = serverRoom2.getRoomMetaData()) != null && (numLIZLLL = roomMetaData.LIZLLL()) != null) {
                iIntValue = numLIZLLL.intValue();
            } else {
                iIntValue = 6;
            }
            String string = XQContext.INSTANCE.getContextSecurity().getString(R.string.__res_0x7f11ba90, String.valueOf(iIntValue));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            XrToast xrToast = XrToast.a;
            String str3 = this.c;
            ToastType toastType = ToastType.TYPE_INSTANT;
            xrToast.getClass();
            XrToast.LIZJ(str3, string, toastType, null);
            return;
        }
        AVCallPresenter aVCallPresenterLJJIJLIJ = LJJIJLIJ();
        XrAvCallActivity xrAvCallActivity = this.a;
        if (str2 == null) {
            str2 = "";
        }
        aVCallPresenterLJJIJLIJ.LJIILLIIL(xrAvCallActivity, str2, z, null, bool);
    }

    public final void LJJJJLL(Intent intent, final Function0<Unit> function0, final Function0<Unit> function02) throws Resources.NotFoundException {
        boolean z;
        String[] strArr;
        String[] strArr2;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        XrRoomInfo xrRoomInfo = this.e;
        boolean z2 = false;
        if (xrRoomInfo != null && !xrRoomInfo.LJJIJIL()) {
            z = true;
        } else {
            z = false;
        }
        int i = R.string.__res_0x7f11bb51;
        if (z) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", "initRTC. multi", 1);
            intent.getIntExtra("online_dot", -1);
            intent.getStringExtra("online_status");
            String stringExtra = intent.getStringExtra("av_call_show_type");
            final Runnable runnable = new Runnable() { // from class: X.0x7v
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC1814990xDq abstractC1814990xDq;
                    AbstractC1814990xDq abstractC1814990xDq2;
                    C1817510xHu c1817510xHu = C1817510xHu.LIZ;
                    if (C1817510xHu.LIZJ() == null) {
                        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallViewDelegate", "roomInfo == null", 1);
                        this.a.a.finish();
                        return;
                    }
                    function0.invoke();
                    AVCallPresenter aVCallPresenterLJJIJLIJ = this.a.LJJIJLIJ();
                    C1811500x8D c1811500x8D = this.a.f;
                    Intrinsics.checkNotNull(c1811500x8D);
                    if (!aVCallPresenterLJJIJLIJ.LJIILL(c1811500x8D, this.a)) {
                        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallViewDelegate", "initRTC error ", 1);
                        AvCallViewDelegate avCallViewDelegate = this.a;
                        if (avCallViewDelegate.e != null) {
                            if (avCallViewDelegate.LJJJJZI()) {
                                C1814420xCv c1814420xCv = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.CANCELLED.getValue()), "305", "init_failed", 3);
                                XrRoomInfo xrRoomInfo2 = this.a.e;
                                if (xrRoomInfo2 != null && (abstractC1814990xDq2 = xrRoomInfo2.LJJIIZ) != null) {
                                    abstractC1814990xDq2.LIZIZ(c1814420xCv);
                                }
                            } else {
                                C1814420xCv c1814420xCv2 = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.REFUSED.getValue()), "305", "init_failed", 3);
                                XrRoomInfo xrRoomInfo3 = this.a.e;
                                if (xrRoomInfo3 != null && (abstractC1814990xDq = xrRoomInfo3.LJJIIZ) != null) {
                                    abstractC1814990xDq.LIZIZ(c1814420xCv2);
                                }
                            }
                        }
                        this.a.a.finish();
                        return;
                    }
                    this.a.LJJLIL();
                    function02.invoke();
                }
            };
            if (!this.l && !Intrinsics.areEqual(stringExtra, "top_banner")) {
                runnable.run();
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("multi call, enterFrom=");
            sb.append(stringExtra);
            sb.append(", mIsFromPush=");
            sb.append(this.l);
            sb.append(", checkAVCallPermission");
            xrRtcLogger.LJI("AvCallViewDelegate", StringBuilderCache.release(sb));
            boolean zLJ = C1814390xCs.LJ(this.e);
            XrFeedShareSceneManager.a.getClass();
            boolean zLJIILLIIL = XrFeedShareSceneManager.LJIILLIIL();
            if (!zLJ && !zLJIILLIIL) {
                strArr2 = RtcConfig.LJFF;
            } else {
                strArr2 = RtcConfig.LJI;
            }
            PermissionRequestCallback permissionRequestCallback = new PermissionRequestCallback() { // from class: com.bytedance.android.xr.fusion.AvCallViewDelegate$initRTC$permissionRequestCallback$1
                @Override // com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback
                public void onGranted() {
                    runnable.run();
                }

                @Override // com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback
                public void onDenied() {
                    AbstractC1814990xDq abstractC1814990xDq;
                    AbstractC1814990xDq abstractC1814990xDq2;
                    AvCallViewDelegate avCallViewDelegate = this.this$0;
                    if (avCallViewDelegate.e != null) {
                        if (avCallViewDelegate.LJJJJZI()) {
                            C1814420xCv c1814420xCv = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.CANCELLED.getValue()), GeckoXAdapter.INVALID_BUCKET_ID, "permission_denied", 3);
                            XrRoomInfo xrRoomInfo2 = this.this$0.e;
                            if (xrRoomInfo2 != null && (abstractC1814990xDq2 = xrRoomInfo2.LJJIIZ) != null) {
                                abstractC1814990xDq2.LIZIZ(c1814420xCv);
                            }
                        } else {
                            C1814420xCv c1814420xCv2 = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.REFUSED.getValue()), GeckoXAdapter.INVALID_BUCKET_ID, "permission_denied", 3);
                            XrRoomInfo xrRoomInfo3 = this.this$0.e;
                            if (xrRoomInfo3 != null && (abstractC1814990xDq = xrRoomInfo3.LJJIIZ) != null) {
                                abstractC1814990xDq.LIZIZ(c1814420xCv2);
                            }
                        }
                        AvCallViewDelegate avCallViewDelegate2 = this.this$0;
                        if (avCallViewDelegate2.l) {
                            C1817200xHP.LIZ(avCallViewDelegate2.e, Boolean.FALSE, "push", XrRtcMonitorHelper.AbandonShowOccupyReason.DENY_VOIP_PERMISSION.getValue(), null, 16);
                        }
                    }
                    this.this$0.a.finish();
                }
            };
            if (zLJIILLIIL) {
                if (!XrAppEnvImpl.LIZ().LJIILIIL(XQContextImpl.LJIIIIZZ().getCurrentActivity(), strArr2)) {
                    XrRoomInfo xrRoomInfo2 = this.e;
                    if (xrRoomInfo2 != null) {
                        xrRoomInfo2.LJJJJL(false);
                    }
                    XrRoomInfo xrRoomInfo3 = this.e;
                    if (xrRoomInfo3 != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo3.LJIIIZ()) != null) {
                        xrCollectDeviceManagerLJIIIZ.LJIIJ(0, "initRTC 一起看 无麦克风权限", false);
                    }
                }
                permissionRequestCallback.onGranted();
                return;
            }
            IXrAppEnvApi iXrAppEnvApiLIZ = XrAppEnvImpl.LIZ();
            XrAvCallActivity xrAvCallActivity = this.a;
            Resources resources = xrAvCallActivity.getResources();
            if (zLJ) {
                i = R.string.__res_0x7f11bb42;
            }
            String string = resources.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            iXrAppEnvApiLIZ.LJIIJJI(xrAvCallActivity, strArr2, permissionRequestCallback, string);
            return;
        }
        final ALambdaS310S0300000_36 aLambdaS310S0300000_36 = new ALambdaS310S0300000_36(this, (AvCallViewDelegate) function0, function02, (Function0<Unit>) 9);
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "AvCallViewDelegate", "personal call, checkPermission", 1);
        boolean zAreEqual = Intrinsics.areEqual(intent.getStringExtra("av_call_show_type"), "app_top_banner");
        if (LJJJJZI() || ((this.i && zAreEqual) || this.j || this.f7384m)) {
            z2 = true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("initRTC, personal call, skipPermissionCheck, isCaller=");
        sb2.append(LJJJJZI());
        sb2.append(", isAutoAccept=");
        sb2.append(this.i);
        sb2.append(", fromInAppPush=");
        sb2.append(zAreEqual);
        sb2.append(",isAutoRefused=");
        sb2.append(this.j);
        sb2.append(", isFromWindow=");
        sb2.append(this.f7384m);
        sb2.append(", res=");
        sb2.append(z2);
        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "AvCallViewDelegate", StringBuilderCache.release(sb2), 1);
        if (z2) {
            aLambdaS310S0300000_36.invoke();
            return;
        }
        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "AvCallViewDelegate", "checkPermission.", 1);
        boolean zLJ2 = C1814390xCs.LJ(this.e);
        XrFeedShareSceneManager.a.getClass();
        boolean zLJIILLIIL2 = XrFeedShareSceneManager.LJIILLIIL();
        if (!zLJ2 && !zLJIILLIIL2) {
            strArr = RtcConfig.LJFF;
        } else {
            strArr = RtcConfig.LJI;
        }
        final ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(this, 86);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("size=");
        sb3.append(strArr.length);
        sb3.append(",  cameraOff = ");
        sb3.append(zLJ2);
        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "AvCallViewDelegate", StringBuilderCache.release(sb3), 1);
        IXrAppEnvApi iXrAppEnvApiLIZ2 = XrAppEnvImpl.LIZ();
        XrAvCallActivity xrAvCallActivity2 = this.a;
        PermissionRequestCallback permissionRequestCallback2 = new PermissionRequestCallback() { // from class: com.bytedance.android.xr.fusion.AvCallViewDelegate$checkAvCallPermission$1
            @Override // com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback
            public void onDenied() {
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallViewDelegate", "checkAvCallPermission, onDenied", 1);
                super.onDenied();
                aLambdaS867S0100000_36.invoke();
            }

            @Override // com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback
            public void onGranted() {
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallViewDelegate", "checkAvCallPermission, onGranted", 1);
                aLambdaS310S0300000_36.invoke();
            }

            @Override // com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback
            public void onJumpToSettings() {
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallViewDelegate", "checkAvCallPermission, onJumpToSettings", 1);
                super.onJumpToSettings();
                aLambdaS867S0100000_36.invoke();
            }
        };
        Resources resources2 = this.a.getResources();
        if (XrFeedShareSceneManager.LJIILLIIL() || zLJ2) {
            i = R.string.__res_0x7f11bb42;
        }
        String string2 = resources2.getString(i);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        iXrAppEnvApiLIZ2.LJIIJJI(xrAvCallActivity2, strArr, permissionRequestCallback2, string2);
    }

    @Override // X.InterfaceC1823580xRh
    public final void LJIL(int i, Boolean bool, String source, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ = LJJJ();
        if (interfaceC1811550x8ILJJJ != null) {
            interfaceC1811550x8ILJJJ.LJIIL();
        }
    }

    public final void LJJIJ(final View view, final Function0 function0, final boolean z, final boolean z2) {
        XrEvnModel xrEvnModel;
        XrToast.a.getClass();
        boolean z3 = true;
        if (XrToast.e) {
            IXQToast iXQToast = XrToast.f;
            if (iXQToast != null) {
                iXQToast.LIZJ();
            }
            XrToast.f = null;
            XrToast.g = true;
        } else {
            XrToast.d.clear();
        }
        XrRoomInfo xrRoomInfo = this.e;
        if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null) {
            XrGameSceneManager xrGameSceneManagerLJIJJLI = xrRoomInfo.LJIJJLI();
            if (xrGameSceneManagerLJIJJLI == null || !xrGameSceneManagerLJIJJLI.LJIIJ()) {
                z3 = false;
            }
            xrEvnModel.setZoomInGameScene(z3);
        }
        C490510J5i.LIZIZ(this.a, new C0IRL() { // from class: X.0x7x
            @Override // X.C0IRL
            public final void LIZ() throws JSONException {
                C1814570xDA.LIZJ("AvCallViewDelegate", "AvCallViewDelegate doZoomClose invoke success");
                this.LIZ.LJJIJIIJI(view, z, z2, true);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                C1817500xHt.LJJI(true);
            }

            @Override // X.C0IRL
            public final void LIZIZ() throws JSONException {
                C1814570xDA.LIZJ("AvCallViewDelegate", "AvCallViewDelegate doZoomClose invoke false");
                this.LIZ.LJJIJIIJI(view, z, z2, false);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                C1817500xHt.LJJI(false);
            }
        });
    }

    public final void LJJIJIIJI(View view, boolean z, boolean z2, boolean z3) {
        boolean z4;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        this.u = Boolean.TRUE;
        LJJIIZI(true, false);
        AVCallPresenter aVCallPresenterLJJIJLIJ = LJJIJLIJ();
        XrAvCallActivity xrAvCallActivity = this.a;
        if (!z2 && z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        View viewFindViewById = xrAvCallActivity.findViewById(R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        aVCallPresenterLJJIJLIJ.LJIILJJIL(xrAvCallActivity, true, (RoundKornerFrameLayout) viewFindViewById, z4, z, z2, new ALambdaS867S0100000_36(this, 89));
        if (view != null) {
            view.setEnabled(false);
        }
        if (XrClearInnerPush.LIZJ) {
            XrRoomInfo xrRoomInfo = this.e;
            if (xrRoomInfo == null || !xrRoomInfo.LJJIJIIJI()) {
                XrRoomInfo xrRoomInfo2 = this.e;
                if (xrRoomInfo2 == null || !xrRoomInfo2.LJJII()) {
                    return;
                }
                XrRoomInfo xrRoomInfo3 = this.e;
                Intrinsics.checkNotNull(xrRoomInfo3);
                if (xrRoomInfo3.LJIILJJIL() <= 2) {
                    return;
                }
            }
            XrRoomInfo xrRoomInfo4 = this.e;
            if (xrRoomInfo4 != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo4.LJIIIZ()) != null) {
                xrCollectDeviceManagerLJIIIZ.LJIIIZ(1, "doZoomCloseReal", false);
            }
        }
    }

    @Override // X.InterfaceC1823580xRh
    public final void LJIIZILJ(int i, Boolean bool, String source, boolean z) {
        boolean zIsFrontCamera;
        String str;
        XrSwitchButton xrSwitchButton;
        String str2;
        Intrinsics.checkNotNullParameter(source, "source");
        LJJIJLIJ().getClass();
        C1814820xDZ c1814820xDZ = C1814770xDU.f3758Y.h;
        if (c1814820xDZ != null) {
            zIsFrontCamera = c1814820xDZ.LIZ.isFrontCamera();
        } else {
            zIsFrontCamera = true;
        }
        LJJIIJZLJL(new ALambdaS20S0120000_36(this, z, zIsFrontCamera, 1));
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ = LJJJ();
        if (interfaceC1811550x8ILJJJ != null) {
            interfaceC1811550x8ILJJJ.LJIIL();
        }
        if (!z) {
            XRBeautyPanel xRBeautyPanel = this.G;
            if (xRBeautyPanel != null) {
                xRBeautyPanel.LJIIIZ();
            }
            this.G = null;
            return;
        }
        if (XrEffectIconOpt.LIZ()) {
            LJJJJI().setVisibility(8);
            FrameLayout frameLayout = this.y1;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
        }
        if (((Number) XrEffectIconOpt.LIZ.getValue()).intValue() != 2 || !Intrinsics.areEqual(source, "effect_btn_guide")) {
            return;
        }
        C1812490x9o c1812490x9o = this.H;
        if (c1812490x9o != null && (str2 = c1812490x9o.o) != null && !StringsKt__StringsKt.isBlank(str2)) {
            return;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current tag = ");
        C1812490x9o c1812490x9o2 = this.H;
        if (c1812490x9o2 != null) {
            str = c1812490x9o2.o;
        } else {
            str = null;
        }
        sb.append(str);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "effectTag", StringBuilderCache.release(sb), 1);
        ALambdaS851S0100000_20 aLambdaS851S0100000_20 = new ALambdaS851S0100000_20(this, 51);
        C1812490x9o c1812490x9o3 = this.H;
        if (c1812490x9o3 != null && (xrSwitchButton = c1812490x9o3.y) != null) {
            xrSwitchButton.LIZIZ(new ALambdaS866S0100000_35(aLambdaS851S0100000_20, (Function0<Boolean>) 83));
        } else {
            aLambdaS851S0100000_20.invoke();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x008e, code lost:
    
        if (r8 != false) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJLJLI(com.bytedance.android.xr.fusion.AvCallViewDelegate r9, java.lang.Boolean r10, java.lang.Boolean r11, int r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.AvCallViewDelegate.LJJLJLI(com.bytedance.android.xr.fusion.AvCallViewDelegate, java.lang.Boolean, java.lang.Boolean, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.0xF1, X.0xNh] */
    public static void LJJLJ(final AvCallViewDelegate avCallViewDelegate, boolean z, boolean z2, boolean z3, int i) {
        C1817870xIU c1817870xIU;
        XrChatMsgPresenter xrChatMsgPresenterLJIIL;
        XrChatMsgPresenter xrChatMsgPresenterLJIIL2;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z3 = false;
        }
        avCallViewDelegate.getClass();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startFeedShare isSwitchAvCall = ");
        sb.append(z);
        sb.append(", isSharing = ");
        sb.append(z2);
        sb.append(", isSwitch = ");
        sb.append(z3);
        xrRtcLogger.LJI("AvCallViewDelegate", StringBuilderCache.release(sb));
        if (!z) {
            XrFeedShareSceneManager xrFeedShareSceneManager = XrFeedShareSceneManager.a;
            xrFeedShareSceneManager.getClass();
            if (!XrFeedShareSceneManager.LJIILLIIL()) {
                XrFeedShareSceneManager.LJJIIZ(xrFeedShareSceneManager, z2, null, false, 6);
            }
            xrFeedShareSceneManager.LJJJI(z3, true);
        } else {
            XrFeedShareSceneManager xrFeedShareSceneManager2 = XrFeedShareSceneManager.a;
            xrFeedShareSceneManager2.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("changeRoomType roomType = ");
            sb2.append((Object) 9);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_feed] XrFeedShareManager", StringBuilderCache.release(sb2), 1);
            XrFeedShareSceneManager.LJJJJJL(xrFeedShareSceneManager2, null, null, false, false, null, NitaOptAB.OPEN_ALL);
            XrRoomInfo xrRoomInfo = avCallViewDelegate.e;
            if (xrRoomInfo != null && (c1817870xIU = xrRoomInfo.LJIJJ) != null && !c1817870xIU.p) {
                c1817870xIU.p = true;
                c1817870xIU.LJIIIIZZ();
            }
            C1814980xDp c1814980xDp = C1814980xDp.LIZ;
            XrRoomInfo xrRoomInfo2 = avCallViewDelegate.e;
            c1814980xDp.getClass();
            C1814980xDp.LJ(xrRoomInfo2);
        }
        if (!z3) {
            XRLiveCoreController.a.getClass();
            IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
            if (iXRLiveCore != null) {
                iXRLiveCore.switchFeedShare(true, null);
            }
        }
        if (avCallViewDelegate.LJJIL().LJ == null) {
            XrFeedShareSceneManager.a.getClass();
            if (!XrFeedShareSceneManager.LJJIIJ()) {
                avCallViewDelegate.LJJIL().LJ = new InterfaceC1828090xYy() { // from class: X.0x7C
                    @Override // X.InterfaceC1828090xYy
                    public final void LIZ() {
                        XrFusionTexturePresenter xrFusionTexturePresenter;
                        C1811890x8q c1811890x8qLIZIZ;
                        InterfaceC1811970x8y interfaceC1811970x8y;
                        View view;
                        C1811890x8q c1811890x8qLIZIZ2;
                        InterfaceC1811970x8y interfaceC1811970x8y2;
                        View view2;
                        InterfaceC1811550x8I interfaceC1811550x8ILJJJ = this.LIZ.LJJJ();
                        if (interfaceC1811550x8ILJJJ != null && (c1811890x8qLIZIZ2 = interfaceC1811550x8ILJJJ.LIZIZ()) != null && (interfaceC1811970x8y2 = c1811890x8qLIZIZ2.LJJ) != null && (view2 = interfaceC1811970x8y2.getView()) != null) {
                            C1822360xPj.LJFF(view2);
                        }
                        InterfaceC1811550x8I interfaceC1811550x8ILJJJ2 = this.LIZ.LJJJ();
                        if (interfaceC1811550x8ILJJJ2 != null && (c1811890x8qLIZIZ = interfaceC1811550x8ILJJJ2.LIZIZ()) != null && (interfaceC1811970x8y = c1811890x8qLIZIZ.LJJI) != null && (view = interfaceC1811970x8y.getView()) != null) {
                            C1822360xPj.LJFF(view);
                        }
                        this.LIZ.LJJIJLIJ().getClass();
                        XrFusionTextureViewController xrFusionTextureViewController = C1814770xDU.f3758Y.f7370m;
                        if (xrFusionTextureViewController != null && (xrFusionTexturePresenter = xrFusionTextureViewController.LIZJ) != null) {
                            xrFusionTexturePresenter.LJIILL(true);
                        }
                    }

                    @Override // X.InterfaceC1828090xYy
                    public final void LIZIZ() {
                        XrFusionTexturePresenter xrFusionTexturePresenter;
                        C1811890x8q c1811890x8qLIZIZ;
                        InterfaceC1811970x8y interfaceC1811970x8y;
                        View view;
                        C1811890x8q c1811890x8qLIZIZ2;
                        InterfaceC1811970x8y interfaceC1811970x8y2;
                        View view2;
                        InterfaceC1811550x8I interfaceC1811550x8ILJJJ = this.LIZ.LJJJ();
                        if (interfaceC1811550x8ILJJJ != null && (c1811890x8qLIZIZ2 = interfaceC1811550x8ILJJJ.LIZIZ()) != null && (interfaceC1811970x8y2 = c1811890x8qLIZIZ2.LJJ) != null && (view2 = interfaceC1811970x8y2.getView()) != null) {
                            C1822360xPj.LJI(view2);
                        }
                        InterfaceC1811550x8I interfaceC1811550x8ILJJJ2 = this.LIZ.LJJJ();
                        if (interfaceC1811550x8ILJJJ2 != null && (c1811890x8qLIZIZ = interfaceC1811550x8ILJJJ2.LIZIZ()) != null && (interfaceC1811970x8y = c1811890x8qLIZIZ.LJJI) != null && (view = interfaceC1811970x8y.getView()) != null) {
                            C1822360xPj.LJI(view);
                        }
                        this.LIZ.LJJIJLIJ().getClass();
                        XrFusionTextureViewController xrFusionTextureViewController = C1814770xDU.f3758Y.f7370m;
                        if (xrFusionTextureViewController != null && (xrFusionTexturePresenter = xrFusionTextureViewController.LIZJ) != null) {
                            xrFusionTexturePresenter.LJIILL(false);
                        }
                    }
                };
                C1812670xA6 c1812670xA6LJJIL = avCallViewDelegate.LJJIL();
                XrRoomInfo xrRoomInfo3 = avCallViewDelegate.e;
                c1812670xA6LJJIL.getClass();
                if (C1812680xA7.LIZLLL != null && xrRoomInfo3 != null && (xrChatMsgPresenterLJIIL2 = xrRoomInfo3.LJIIL()) != null && xrChatMsgPresenterLJIIL2.LIZIZ.containsKey("XrChatMsgListManager")) {
                    return;
                }
                ?? r1 = new InterfaceC1821100xNh() { // from class: X.0xF1
                    @Override // X.InterfaceC1821100xNh
                    public final void LJII(long j, boolean z4) {
                    }

                    @Override // X.InterfaceC1821100xNh
                    public final void LJIIJJI(C1821260xNx chatMsgModel, Function0<Unit> function0) {
                        MsgContent msgContent;
                        XrBottomDialogFragment xrBottomDialogFragment;
                        XrBottomDialogFragment xrBottomDialogFragment2;
                        int i2;
                        Intrinsics.checkNotNullParameter(chatMsgModel, "chatMsgModel");
                        Object obj = chatMsgModel.LJFF;
                        if ((obj instanceof XrTextContent) && chatMsgModel.LJIIIIZZ) {
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.xrsdk.api.model.XrTextContent");
                            String text = ((XrTextContent) obj).getText();
                            if (text != null) {
                                Long l = chatMsgModel.LIZ;
                                if (l != null) {
                                    long jLongValue = l.longValue();
                                    String str = chatMsgModel.LIZIZ;
                                    Long l2 = chatMsgModel.LIZ;
                                    long jLIZJ = XrUserManager.LIZJ();
                                    if (l2 != null && l2.longValue() == jLIZJ) {
                                        i2 = 1;
                                    } else {
                                        i2 = 0;
                                    }
                                    msgContent = new MsgContent(jLongValue, str, text, i2);
                                } else {
                                    msgContent = null;
                                }
                                if (text.length() > 0) {
                                    if (msgContent != null) {
                                        C1812680xA7.LIZ.add(msgContent);
                                        WeakReference<XrBottomDialogFragment> weakReference = C1812680xA7.LIZIZ;
                                        if (weakReference != null && (xrBottomDialogFragment2 = weakReference.get()) != null) {
                                            xrBottomDialogFragment2.insertLastMsg();
                                        }
                                    }
                                    ArrayList<MsgContent> arrayList = C1812680xA7.LIZ;
                                    if (arrayList.size() > C1812680xA7.LIZJ) {
                                        MsgContent msgContent2 = arrayList.get(0);
                                        Intrinsics.checkNotNullExpressionValue(msgContent2, "get(...)");
                                        arrayList.remove(msgContent2);
                                        WeakReference<XrBottomDialogFragment> weakReference2 = C1812680xA7.LIZIZ;
                                        if (weakReference2 != null && (xrBottomDialogFragment = weakReference2.get()) != null) {
                                            xrBottomDialogFragment.removeFirstMsg();
                                        }
                                    }
                                }
                            }
                        }
                    }
                };
                C1812680xA7.LIZLLL = r1;
                if (xrRoomInfo3 == null || (xrChatMsgPresenterLJIIL = xrRoomInfo3.LJIIL()) == 0) {
                    return;
                }
                xrChatMsgPresenterLJIIL.LIZJ("XrChatMsgListManager", r1);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJLIIIJL(com.bytedance.android.xr.fusion.AvCallViewDelegate r20, android.view.View r21, boolean r22, kotlin.jvm.functions.Function0 r23, int r24) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.AvCallViewDelegate.LJJLIIIJL(com.bytedance.android.xr.fusion.AvCallViewDelegate, android.view.View, boolean, kotlin.jvm.functions.Function0, int):void");
    }
}
