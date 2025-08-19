package com.ss.android.ugc.aweme.feed.widget;

import X.AbstractC921960ZzT;
import X.C06OY;
import X.C07VP;
import X.C0ZVG;
import X.C0ZVK;
import X.C1014403r9;
import X.C1014603rB;
import X.C1014803rD;
import X.C142S;
import X.C193I;
import X.C1BRK;
import X.C620150ODy;
import X.C788130Up6;
import X.C904290ZSu;
import X.C909390ZfC;
import X.C916910ZrK;
import X.C920120ZwV;
import X.C920130ZwW;
import X.C921810ZzE;
import X.C921830ZzG;
import X.C921840ZzH;
import X.C921850ZzI;
import X.C921860ZzJ;
import X.C921870ZzK;
import X.C921910ZzO;
import X.C921920ZzP;
import X.C921930ZzQ;
import X.C921940ZzR;
import X.C922050Zzc;
import X.C922100Zzh;
import X.C922180Zzp;
import X.C923160a1P;
import X.InterfaceC1015103rG;
import X.InterfaceC1162304Zu;
import X.InterfaceC1312030k8c;
import X.InterfaceC787010UnI;
import X.InterfaceC925600a5L;
import X.InterfaceC927240a7z;
import X.InterpolatorC836940Wld;
import Y.ACListenerS42S0100000_4;
import Y.AConsumerS109S0100000_22;
import android.animation.Animator;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.LivePreviewInteractConfig;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.browse.LiveSubscriberJsEvent;
import com.bytedance.android.livesdkapi.depend.model.live.LiveStatusInfo;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewGuide;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.livesdk.experiment.LivePreviewSurfaceviewHeightOpt;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.enter.EnterRoomManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewGestureWidget;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewGestureWidget$getOnContainerClickListener$1;
import com.ss.android.ugc.aweme.feed.widget.interactwidget.PreviewInteractGroupWidget;
import com.ss.android.ugc.aweme.follow.service.FollowFeedServiceImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.IAdSupportService;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.InteractFeedViewManager;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.XRtcUtils;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateApi;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.live.ui.ClickOptimizeLongPressLayout;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.live.vs.VSLogHelper;
import com.ss.android.ugc.aweme.model.FollowGroup;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.aweme.service.IFollowFeedService;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS72S0201000_22;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class LivePreviewGestureWidget extends VHWidget {
    public static final List<String> I = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_xlive", "homepage_tablive"});
    public float G;
    public LongPressLayout o;
    public Room p;
    public Aweme q;
    public C0ZVG r;
    public C904290ZSu s;

    /* renamed from: t, reason: collision with root package name */
    public C0ZVK f10159t;
    public C909390ZfC u;
    public C920120ZwV v;
    public Disposable w;
    public boolean x;
    public MotionEvent y;
    public Disposable z;
    public final IAdSupportService A = LiveAdSupportService.LJIJ();
    public final Lazy B = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(620));
    public final Lazy C = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(850));
    public final Lazy D = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(848));
    public final Lazy E = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(849));
    public final C921810ZzE F = new Animator.AnimatorListener() { // from class: X.0ZzE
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
            this.a.Ni();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            LivePlayerView livePlayerView;
            Intrinsics.checkNotNullParameter(animation, "animation");
            LivePreviewGestureWidget livePreviewGestureWidget = this.a;
            ViewGroup viewGroup = livePreviewGestureWidget.containerView;
            if (viewGroup != null) {
                viewGroup.setClipChildren(true);
                if (C921830ZzG.LIZ.LIZ()) {
                    C0ZVG c0zvg = livePreviewGestureWidget.r;
                    if (c0zvg != null) {
                        livePlayerView = c0zvg.b;
                    } else {
                        livePlayerView = null;
                    }
                    livePreviewGestureWidget.Oi(livePlayerView, true);
                }
                float translationZ = viewGroup.getTranslationZ();
                float f = livePreviewGestureWidget.G;
                if (translationZ == 1 + f) {
                    viewGroup.setTranslationZ(f);
                }
            }
            VHPreviewContext vHPreviewContextEh = this.a.Eh();
            ((InterfaceC1616790s4A) vHPreviewContextEh.g1.LIZ(vHPreviewContextEh, VHPreviewContext.H1[6])).LIZ(Boolean.TRUE);
        }
    };
    public final C921840ZzH H = new Animator.AnimatorListener() { // from class: X.0ZzH
        public DelegateAnimatorListener _d_p;

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            LivePlayerView livePlayerView;
            Intrinsics.checkNotNullParameter(animation, "animation");
            LivePreviewGestureWidget livePreviewGestureWidget = this.a;
            ViewGroup viewGroup = livePreviewGestureWidget.containerView;
            if (viewGroup != null) {
                livePreviewGestureWidget.G = viewGroup.getTranslationZ();
                viewGroup.setClipChildren(false);
                C921930ZzQ c921930ZzQ = C921830ZzG.LIZ;
                if (C921830ZzG.LIZ.LIZ()) {
                    C0ZVG c0zvg = livePreviewGestureWidget.r;
                    if (c0zvg != null) {
                        livePlayerView = c0zvg.b;
                    } else {
                        livePlayerView = null;
                    }
                    livePreviewGestureWidget.Oi(livePlayerView, false);
                }
                viewGroup.setTranslationZ(livePreviewGestureWidget.G + 1);
            }
        }
    };

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public String getMergeTag() {
        return "LiveTouchWidgetGroup";
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.root_view;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onStop() {
        super.onStop();
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0731  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0766  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x076a  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x076d  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0773  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0779  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x0792  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0824  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0827  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x082a  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x082d  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x0893  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x089f  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x08a9  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x08c4  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x08d3  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x08e1  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x0907  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x091c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0937  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x0985  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x099b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:526:0x09a6  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x09a8  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x09ab  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x09ae  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x09b1  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x09b6  */
    /* JADX WARN: Removed duplicated region for block: B:532:0x09b9  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x09bc  */
    /* JADX WARN: Removed duplicated region for block: B:534:0x09c2  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void yi(final com.ss.android.ugc.aweme.feed.widget.LivePreviewGestureWidget r27, java.lang.String r28, boolean r29, boolean r30, boolean r31, boolean r32, boolean r33, java.lang.String r34, boolean r35, java.lang.String r36, android.os.Bundle r37, int r38) {
        /*
            Method dump skipped, instructions count: 2502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LivePreviewGestureWidget.yi(com.ss.android.ugc.aweme.feed.widget.LivePreviewGestureWidget, java.lang.String, boolean, boolean, boolean, boolean, boolean, java.lang.String, boolean, java.lang.String, android.os.Bundle, int):void");
    }

    public final boolean Gi() {
        return ((Boolean) this.E.getValue()).booleanValue();
    }

    public final ArrayList<String> Hi() {
        return (ArrayList) this.C.getValue();
    }

    public final boolean Ii() {
        return ((Boolean) this.D.getValue()).booleanValue();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.x = false;
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        this.x = false;
        EventBusWrapper.unregister(this);
    }

    public static FollowGroup Di() {
        InterfaceC927240a7z interfaceC927240a7zLJJJJLL;
        IFollowFeedService iFollowFeedServiceLJ = FollowFeedServiceImpl.LJ();
        if (iFollowFeedServiceLJ != null && (interfaceC927240a7zLJJJJLL = iFollowFeedServiceLJ.LJJJJLL()) != null) {
            return interfaceC927240a7zLJJJJLL.LIZ();
        }
        return null;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Zh() {
        super.Zh();
        Eh().R = false;
        ALogger.i("LivePluginEnterGuideHandler_", "previewContext.isClickWhenPluginInstall  set  false}");
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public void hi() {
        super.hi();
        Disposable disposable = this.z;
        if (disposable != null) {
            disposable.dispose();
        }
        if (C920130ZwW.LIZ) {
            Disposable disposable2 = this.w;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.w = null;
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        this.q = null;
        this.p = null;
        this.x = false;
        this.y = null;
        Disposable disposable = this.z;
        if (disposable != null) {
            disposable.dispose();
        }
        EventBusWrapper.unregister(this);
    }

    public final boolean Mi() {
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ2;
        Aweme aweme2 = this.q;
        if (aweme2 == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) == null || !awemeRawAdLIZIZ.isEcpLive() || (aweme = this.q) == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ2.getOpenUrl() == null) {
            return false;
        }
        return AdOpenUtilsService.LIZ().LIZIZ(this.context, this.q);
    }

    public final void Ni() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup = this.containerView;
        Float fValueOf = null;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.i1b);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                fValueOf = Float.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getAlpha());
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (!Intrinsics.areEqual(fValueOf, 1.0f) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(1.0f);
        }
    }

    public final void Pi() {
        LivePreviewInteractConfig livePreviewInteractConfig = PreviewInteractGroupWidget.p;
        if (PreviewInteractGroupWidget.p.getEnable()) {
            LongPressLayout longPressLayout = this.o;
            if (longPressLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(longPressLayout, new ACListenerS42S0100000_4(this, 290));
                return;
            }
            return;
        }
        LongPressLayout longPressLayout2 = this.o;
        if (longPressLayout2 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(longPressLayout2, new DebounceOnClickListener() { // from class: X.09E4
            {
                super(600L);
            }

            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                LivePreviewGestureWidget livePreviewGestureWidget = this.a;
                livePreviewGestureWidget.getClass();
                new LivePreviewGestureWidget$getOnContainerClickListener$1(livePreviewGestureWidget).onClick(view);
            }
        });
    }

    public final boolean vi() {
        String str;
        InteractFeedViewManager interactFeedViewManager;
        if (C921920ZzP.LIZ() > 0) {
            C904290ZSu c904290ZSu = (C904290ZSu) Nh(C904290ZSu.class);
            if (c904290ZSu == null || (interactFeedViewManager = c904290ZSu.b) == null || interactFeedViewManager.D == 0) {
                C921930ZzQ c921930ZzQ = C921830ZzG.LIZ;
                C920120ZwV c920120ZwV = this.v;
                ILivePlayerClient iLivePlayerClient = null;
                if (c920120ZwV != null) {
                    str = c920120ZwV.j;
                } else {
                    str = null;
                }
                C0ZVG c0zvg = this.r;
                if (c0zvg != null) {
                    iLivePlayerClient = c0zvg.c;
                }
                if (C921830ZzG.LIZ(iLivePlayerClient, str)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void Ki() {
        Room room = this.p;
        if (room != null && room.getLiveRoomMode() == 5) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", Eh().j);
        eventMapBuilderNewBuilder.appendParam("notice_type", C142S.LIZ);
        eventMapBuilderNewBuilder.appendParam("show_cnt", String.valueOf(C142S.LIZJ));
        eventMapBuilderNewBuilder.appendParam("yellow_dot_logid", C142S.LJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("live_play_page_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.LivePreviewGestureWidget", "com.ss.android.ugc.aweme.feed.widget.LivePreviewGestureWidget", "logLivePlayFollowNotice", "()V", "0");
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public void gi() {
        Disposable disposableSubscribe;
        Observable<LiveSubscriberJsEvent> observableRegisterJsEventSubscriber;
        Observable<LiveSubscriberJsEvent> observableObserveOn;
        super.gi();
        if (C920130ZwW.LIZ) {
            Disposable disposable = this.w;
            if (disposable != null) {
                disposable.dispose();
            }
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null && (observableRegisterJsEventSubscriber = iLiveOuterServiceLLLLLLIL.registerJsEventSubscriber("LIVE_PREVIEW_INTERACT_ENTER_METHOD")) != null && (observableObserveOn = observableRegisterJsEventSubscriber.observeOn(AndroidSchedulers.mainThread())) != null) {
                disposableSubscribe = observableObserveOn.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 420), 158), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(180), 158));
            } else {
                disposableSubscribe = null;
            }
            this.w = disposableSubscribe;
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public void onResume() {
        Fragment fragment;
        C904290ZSu c904290ZSu;
        InteractFeedViewManager interactFeedViewManager;
        String str;
        super.onResume();
        if (C921920ZzP.LIZ() > 0) {
            C920120ZwV c920120ZwV = this.v;
            if (c920120ZwV != null && (fragment = c920120ZwV.z) != null && (c904290ZSu = (C904290ZSu) Nh(C904290ZSu.class)) != null && (interactFeedViewManager = c904290ZSu.b) != null && interactFeedViewManager.D != 0) {
                C921930ZzQ c921930ZzQ = C921830ZzG.LIZ;
                C920120ZwV c920120ZwV2 = this.v;
                ILivePlayerClient iLivePlayerClient = null;
                if (c920120ZwV2 != null) {
                    str = c920120ZwV2.j;
                } else {
                    str = null;
                }
                C0ZVG c0zvg = this.r;
                if (c0zvg != null) {
                    iLivePlayerClient = c0zvg.c;
                }
                if (C921830ZzG.LIZ(iLivePlayerClient, str)) {
                    C788130Up6.LIZ.getClass();
                    InterfaceC1015103rG interfaceC1015103rG = (InterfaceC1015103rG) C788130Up6.LJFF(InterfaceC1015103rG.class, fragment);
                    if (interfaceC1015103rG != null) {
                        interfaceC1015103rG.LR0("live_preview");
                    }
                    Ni();
                }
            }
            Ni();
        }
        if (this.x) {
            Eh().Zk1().LIZ(Boolean.TRUE);
        }
        this.x = false;
    }

    public final UrlModel Ci() {
        Room room;
        User owner;
        ImageModel avatarLarge;
        ImageModel imageModel;
        Room roomLIZ;
        EpisodeExtraInfo episodeExtraInfo;
        IImageModel iImageModel;
        Room room2 = this.p;
        boolean z = false;
        if (room2 != null && room2.isMergeVSRoom()) {
            z = true;
        }
        if (z) {
            Aweme aweme = this.q;
            if (aweme == null || (roomLIZ = AwemeUtilsKt.LIZ(aweme)) == null || (episodeExtraInfo = roomLIZ.episodeExtra) == null || (iImageModel = episodeExtraInfo.background) == null || !iImageModel.isValid()) {
                return null;
            }
            UrlModel urlModel = new UrlModel();
            urlModel.setUrlList(iImageModel.getUrls());
            urlModel.setUri(iImageModel.getUri());
            return urlModel;
        }
        Room room3 = this.p;
        if (room3 != null && (imageModel = room3.background) != null) {
            UrlModel urlModel2 = new UrlModel();
            urlModel2.setUrlList(imageModel.mUrls);
            urlModel2.setUri(imageModel.getUri());
            return urlModel2;
        }
        Room room4 = this.p;
        if ((room4 == null || (avatarLarge = room4.getCover()) == null) && ((room = this.p) == null || (owner = room.getOwner()) == null || (avatarLarge = owner.getAvatarLarge()) == null)) {
            return null;
        }
        UrlModel urlModel3 = new UrlModel();
        urlModel3.setUrlList(avatarLarge.mUrls);
        urlModel3.setUri(avatarLarge.getUri());
        return urlModel3;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public void Wh() {
        LongPressLayout longPressLayout;
        super.Wh();
        this.r = (C0ZVG) Nh(C0ZVG.class);
        this.s = (C904290ZSu) Nh(C904290ZSu.class);
        this.f10159t = (C0ZVK) Nh(C0ZVK.class);
        this.u = (C909390ZfC) Nh(C909390ZfC.class);
        Nh(C06OY.class);
        this.v = (C920120ZwV) Nh(C920120ZwV.class);
        ViewGroup viewGroup = this.containerView;
        InterfaceC1312030k8c interfaceC1312030k8c = null;
        if (viewGroup != null) {
            longPressLayout = (LongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.p23);
        } else {
            longPressLayout = null;
        }
        if (!(longPressLayout instanceof LongPressLayout)) {
            longPressLayout = null;
        }
        this.o = longPressLayout;
        if (longPressLayout != null) {
            final Context context = this.context;
            if (context != null) {
                Lazy lazy = ServiceCache.LIZ;
                InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
                if (interfaceC925600a5L != null && (((Number) interfaceC925600a5L.getLiveSettingValue("live_dislike_type", 0)).intValue() & 4) != 0) {
                    interfaceC1312030k8c = new InterfaceC1312030k8c() { // from class: X.0a7g
                        @Override // X.InterfaceC1312030k8c
                        public final void LIZ(float f, float f2) {
                            ILivePlayerClient iLivePlayerClient;
                            String requestId;
                            ILivePlayerClient iLivePlayerClient2;
                            String requestId2;
                            ILivePlayerClient iLivePlayerClient3;
                            String requestId3;
                            if (!C10W6.LJIIIZ() && !ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                                CrashlyticsWrapper.log(4, "DislikeAwemeEvent", "BaseFeedRecommendLiveViewHolder post Event");
                                Context context2 = context;
                                String str = "";
                                if (context2 instanceof AnonymousClass1463) {
                                    C1351460lAD c1351460lAD = new C1351460lAD(2, f, context2.hashCode(), f2, 3, true);
                                    LivePreviewGestureWidget livePreviewGestureWidget = this;
                                    C0ZVG c0zvg = livePreviewGestureWidget.r;
                                    if (c0zvg != null) {
                                        iLivePlayerClient3 = c0zvg.c;
                                    } else {
                                        iLivePlayerClient3 = null;
                                    }
                                    c1351460lAD.LJIILL = new WeakReference<>(iLivePlayerClient3);
                                    Pair[] pairArr = new Pair[4];
                                    pairArr[0] = TuplesKt.to("action_type", "click");
                                    pairArr[1] = TuplesKt.to("enter_from_merge", livePreviewGestureWidget.Eh().j);
                                    pairArr[2] = TuplesKt.to("enter_method", "live_cell");
                                    Aweme aweme = livePreviewGestureWidget.q;
                                    if (aweme != null && (requestId3 = aweme.getRequestId()) != null) {
                                        str = requestId3;
                                    }
                                    pairArr[3] = TuplesKt.to("request_id", str);
                                    c1351460lAD.LJIILLIIL = MapsKt__MapsKt.mapOf(pairArr);
                                    EventBusWrapper.post(c1351460lAD);
                                    return;
                                }
                                if (context2 instanceof InterfaceC1969107gk) {
                                    C1351460lAD c1351460lAD2 = new C1351460lAD(3, f, context2.hashCode(), f2, 3, true);
                                    LivePreviewGestureWidget livePreviewGestureWidget2 = this;
                                    c1351460lAD2.LJIIIZ = BtmSDK.INSTANCE.getPageId(PageFinder.via((View) livePreviewGestureWidget2.containerView));
                                    C0ZVG c0zvg2 = livePreviewGestureWidget2.r;
                                    if (c0zvg2 != null) {
                                        iLivePlayerClient2 = c0zvg2.c;
                                    } else {
                                        iLivePlayerClient2 = null;
                                    }
                                    c1351460lAD2.LJIILL = new WeakReference<>(iLivePlayerClient2);
                                    Pair[] pairArr2 = new Pair[4];
                                    pairArr2[0] = TuplesKt.to("action_type", "click");
                                    pairArr2[1] = TuplesKt.to("enter_from_merge", livePreviewGestureWidget2.Eh().j);
                                    pairArr2[2] = TuplesKt.to("enter_method", "live_cell");
                                    Aweme aweme2 = livePreviewGestureWidget2.q;
                                    if (aweme2 != null && (requestId2 = aweme2.getRequestId()) != null) {
                                        str = requestId2;
                                    }
                                    pairArr2[3] = TuplesKt.to("request_id", str);
                                    c1351460lAD2.LJIILLIIL = MapsKt__MapsKt.mapOf(pairArr2);
                                    EventBusWrapper.post(c1351460lAD2);
                                    return;
                                }
                                C1351460lAD c1351460lAD3 = new C1351460lAD(1, f, context2.hashCode(), f2, 3, true);
                                LivePreviewGestureWidget livePreviewGestureWidget3 = this;
                                c1351460lAD3.LJIIIZ = BtmSDK.INSTANCE.getPageId(PageFinder.via((View) livePreviewGestureWidget3.containerView));
                                C0ZVG c0zvg3 = livePreviewGestureWidget3.r;
                                if (c0zvg3 != null) {
                                    iLivePlayerClient = c0zvg3.c;
                                } else {
                                    iLivePlayerClient = null;
                                }
                                c1351460lAD3.LJIILL = new WeakReference<>(iLivePlayerClient);
                                Pair[] pairArr3 = new Pair[4];
                                pairArr3[0] = TuplesKt.to("action_type", "click");
                                pairArr3[1] = TuplesKt.to("enter_from_merge", livePreviewGestureWidget3.Eh().j);
                                pairArr3[2] = TuplesKt.to("enter_method", "live_cell");
                                Aweme aweme3 = livePreviewGestureWidget3.q;
                                if (aweme3 != null && (requestId = aweme3.getRequestId()) != null) {
                                    str = requestId;
                                }
                                pairArr3[3] = TuplesKt.to("request_id", str);
                                c1351460lAD3.LJIILLIIL = MapsKt__MapsKt.mapOf(pairArr3);
                                EventBusWrapper.post(c1351460lAD3);
                            }
                        }
                    };
                }
            }
            longPressLayout.setListener(interfaceC1312030k8c);
        }
        LongPressLayout longPressLayout2 = this.o;
        if (longPressLayout2 != null) {
            ABManager aBManager = ABManager.getInstance();
            int i = LivePhotoEditExperiments.DEFAULT;
            int intValue = aBManager.getIntValue(true, "long_press_trigger_duration_for_live", 31744, LivePhotoEditExperiments.DEFAULT);
            if (intValue > 0) {
                i = intValue;
            }
            longPressLayout2.setTimeInterval(i);
        }
        EnterRoomManager enterRoomManager = Eh().q;
        final Bundle bundle = new Bundle();
        AbstractC921960ZzT abstractC921960ZzT = new AbstractC921960ZzT(bundle) { // from class: X.0ZzF
            @Override // X.AbstractC921960ZzT
            public final void LIZ() {
                LiveStatusInfo liveStatusInfo;
                long id;
                if (this.LIZIZ.Mi() || XRtcUtils.LIZIZ()) {
                    return;
                }
                if (ABManager.getInstance().getBooleanValue(true, "live_preview_enter_check_linking", 31744, true)) {
                    Lazy lazy2 = ServiceCache.LIZ;
                    ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
                    if (liveService != null) {
                        Room room = this.LIZIZ.p;
                        if (room != null) {
                            id = room.getId();
                        } else {
                            id = 0;
                        }
                        boolean zIsEnteringLinkmicFloatWindowSameRoom = liveService.isEnteringLinkmicFloatWindowSameRoom(id);
                        boolean zIsLiveTalkRoomFloatWindowShowing = liveService.isLiveTalkRoomFloatWindowShowing();
                        if (!zIsEnteringLinkmicFloatWindowSameRoom && zIsLiveTalkRoomFloatWindowShowing) {
                            return;
                        }
                    }
                }
                Room room2 = this.LIZIZ.p;
                if (room2 != null && (liveStatusInfo = room2.liveStatusInfo) != null && liveStatusInfo.getLiveStatus() == 2) {
                    this.LIZIZ.wi();
                    return;
                }
                Bundle bundle2 = this.LIZ;
                LivePreviewGestureWidget.yi(this.LIZIZ, null, false, this.LIZ.getBoolean("isFromAdCardClick", false), bundle2.getBoolean("firstFromOperateArea", false), this.LIZ.getBoolean("enter_room_from_button", false), false, null, false, null, bundle2, 483);
            }
        };
        enterRoomManager.getClass();
        enterRoomManager.LIZIZ = abstractC921960ZzT;
        Eh().W = new ALambdaS835S0100000_4(this, 297);
    }

    public final void wi() {
        LiveStatusInfo liveStatusInfo;
        User liveUser;
        String requestId;
        Room room = this.p;
        if (room != null && (liveStatusInfo = room.liveStatusInfo) != null && (liveUser = liveStatusInfo.getLiveUser()) != null) {
            LiveStateApi liveStateApiLJI = ((InterfaceC787010UnI) this.B.getValue()).LJI();
            String idStr = liveUser.getIdStr();
            String strValueOf = String.valueOf(1);
            String strValueOf2 = String.valueOf(this.A.LJIIIIZZ(this.q));
            String strValueOf3 = String.valueOf(this.A.LJIIL(this.q));
            Aweme aweme = this.q;
            if (aweme == null || (requestId = aweme.getRequestId()) == null) {
                requestId = null;
            }
            liveStateApiLJI.checkUserLiveStatus(idStr, strValueOf, strValueOf2, strValueOf3, requestId, ProfileManager.VERSION, (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.feed.widget.LivePreviewGestureWidget$enterLinkMicRoom$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            }).second, "", "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS72S0201000_22(this, 1, liveUser, 3), 158), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 419), 158));
        }
    }

    public final void Ai() {
        AwemeRawAd awemeRawAdLIZIZ;
        Map<String, CardStruct> cardInfos;
        CardStruct cardStruct;
        String gameCardData;
        AwemeRawAd awemeRawAdLIZIZ2;
        String str;
        Long l;
        String aid;
        String logExtra;
        AwemeRawAd awemeRawAdLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ4;
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ5;
        Aweme aweme = this.q;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (cardInfos = awemeRawAdLIZIZ.getCardInfos()) != null && (cardStruct = cardInfos.get("3")) != null && (gameCardData = cardStruct.getGameCardData()) != null && StringUtilsKt.isNonNullOrEmpty(gameCardData)) {
            try {
                JSONObject jSONObject = new JSONObject(gameCardData);
                int iLJIIIZ = CommonAdDataBaseUtils.LJIIIZ(this.q);
                Aweme aweme2 = this.q;
                Long adId = null;
                if (aweme2 != null) {
                    awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
                } else {
                    awemeRawAdLIZIZ2 = null;
                }
                if (C193I.LJI(awemeRawAdLIZIZ2)) {
                    str = "dou_plus";
                } else if (C193I.LJFF(this.q)) {
                    str = "effective_ad";
                } else {
                    str = "natural";
                }
                ILiveService liveService = TTLiveService.getLiveService();
                if (liveService != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String strOptString = jSONObject.optString("game_id");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    linkedHashMap.put("game_id", strOptString);
                    Aweme aweme3 = this.q;
                    if (aweme3 != null) {
                        l = aweme3.authorUserId;
                    } else {
                        l = null;
                    }
                    linkedHashMap.put("promote_id", String.valueOf(l));
                    linkedHashMap.put("btn_type", "livecell_card");
                    Aweme aweme4 = this.q;
                    String str2 = "";
                    if (aweme4 == null || (aid = aweme4.getAid()) == null) {
                        aid = "";
                    }
                    linkedHashMap.put("room_id", aid);
                    linkedHashMap.put("enter_from_merge", Eh().j);
                    linkedHashMap.put("is_other_channel", str);
                    Aweme aweme5 = this.q;
                    if (aweme5 == null || (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme5)) == null || (logExtra = awemeRawAdLIZIZ5.getLogExtra()) == null) {
                        logExtra = "";
                    }
                    linkedHashMap.put("log_extra", logExtra);
                    Aweme aweme6 = this.q;
                    if (aweme6 != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme6)) != null && (creativeIdStr = awemeRawAdLIZIZ4.getCreativeIdStr()) != null) {
                        str2 = creativeIdStr;
                    }
                    linkedHashMap.put("value", str2);
                    Aweme aweme7 = this.q;
                    if (aweme7 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme7)) != null) {
                        adId = awemeRawAdLIZIZ3.getAdId();
                    }
                    linkedHashMap.put("ad_plan_id", String.valueOf(adId));
                    linkedHashMap.put("is_from_ad", String.valueOf(iLJIIIZ));
                    linkedHashMap.put("is_ads", ProfileManager.VERSION);
                    liveService.gamePromoteMonitorLink(0, "livesdk_game_promote_user_btn_click", linkedHashMap);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.liv150", "gapro6cartra", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void ui() {
        Fragment fragment;
        FragmentActivity activity;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        long j;
        C0ZVG c0zvg;
        LivePlayerView livePlayerView;
        IRenderView renderView;
        if (LivePreviewSurfaceviewHeightOpt.LIZ() && (c0zvg = this.r) != null && (livePlayerView = c0zvg.b) != null && (renderView = livePlayerView.getRenderView()) != null && (renderView instanceof SurfaceRenderView)) {
            ((SurfaceRenderView) renderView).setWindowCrop(new Rect());
        }
        C920120ZwV c920120ZwV = this.v;
        if (c920120ZwV != null && (fragment = c920120ZwV.z) != null && (activity = fragment.getActivity()) != null) {
            C788130Up6.LIZ.getClass();
            C1BRK c1brk = (C1BRK) C788130Up6.LJFF(C1BRK.class, activity);
            if (c1brk != null) {
                C921860ZzJ c921860ZzJ = new C921860ZzJ("live_preview");
                c921860ZzJ.LIZIZ = Boolean.TRUE;
                C921910ZzO c921910ZzO = new C921910ZzO();
                C921870ZzK c921870ZzK = new C921870ZzK(2);
                long j2 = 0;
                if (C921920ZzP.LIZ() == 1) {
                    j = 200;
                } else {
                    if (C921920ZzP.LIZ() != 2) {
                        C921920ZzP.LIZ();
                    }
                    j = 0;
                }
                c921870ZzK.LIZIZ(j);
                c921910ZzO.LIZ = c921870ZzK.LIZ();
                C921870ZzK c921870ZzK2 = new C921870ZzK(2);
                if (C921920ZzP.LIZ() == 1) {
                    j2 = 200;
                } else if (C921920ZzP.LIZ() != 2) {
                    C921920ZzP.LIZ();
                }
                c921870ZzK2.LIZIZ(j2);
                c921860ZzJ.LIZJ = new C1014603rB(c921910ZzO.LIZ, c921870ZzK2.LIZ());
                C921910ZzO c921910ZzO2 = new C921910ZzO();
                C921870ZzK c921870ZzK3 = new C921870ZzK(1);
                c921870ZzK3.LIZIZ(C921920ZzP.LIZIZ(false));
                c921870ZzK3.LIZLLL = new InterpolatorC836940Wld(0.3f, 0.0f, 0.9f, 0.6f);
                c921910ZzO2.LIZ = c921870ZzK3.LIZ();
                C921870ZzK c921870ZzK4 = new C921870ZzK(1);
                c921870ZzK4.LIZIZ(C921920ZzP.LIZIZ(true));
                c921870ZzK4.LIZLLL = new InterpolatorC836940Wld(0.0f, 0.4f, 0.2f, 1.0f);
                c921860ZzJ.LIZLLL = new C1014603rB(c921910ZzO2.LIZ, c921870ZzK4.LIZ());
                C920120ZwV c920120ZwV2 = this.v;
                Intrinsics.checkNotNull(c920120ZwV2);
                Fragment fragment2 = c920120ZwV2.z;
                Intrinsics.checkNotNull(fragment2);
                C1014803rD c1014803rD = new C1014803rD(new C921940ZzR(fragment2).LIZ);
                C921810ZzE c921810ZzE = this.F;
                c921860ZzJ.LJFF = c921810ZzE;
                C921840ZzH c921840ZzH = this.H;
                c921860ZzJ.LJ = c921840ZzH;
                c1brk.Cn(new C1014403r9(c921860ZzJ.LIZ, c921860ZzJ.LIZIZ, c921860ZzJ.LIZJ, c921860ZzJ.LIZLLL, c1014803rD, c921840ZzH, c921810ZzE));
            }
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.i1b)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.0f);
            }
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public void Uh(int i) {
        C922050Zzc unRecyclableData;
        super.Uh(i);
        if (Eh().b1 && (unRecyclableData = getUnRecyclableData()) != null) {
            unRecyclableData.LJIIIZ = Boolean.TRUE;
        }
    }

    @Subscribe
    public final void onFeedAdCardClickToEnterRoom(C921850ZzI event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Room room = this.p;
        if (room != null && room.getId() == event.LIZ) {
            xi(this, event.LIZIZ, event.LIZJ, true, event.LIZLLL, false, event.LJ, event.LJFF, 600);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00f1  */
    @Override // com.bytedance.livesdk.preview.base.VHWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Qh(com.bytedance.android.livesdkapi.depend.model.live.Room r5) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LivePreviewGestureWidget.Qh(com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }

    public final void Li(View view) {
        C922100Zzh c922100Zzh;
        C922180Zzp c922180Zzp;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InteractFeedViewManager interactFeedViewManager;
        String idStr;
        String requestId;
        String liveReaSon;
        Integer numValueOf;
        boolean z;
        PreviewGuide previewGuide;
        String authorUid;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        VSLogHelper vSLogHelper;
        HashMap<String, String> map;
        Set<Map.Entry<String, String>> setEntrySet;
        Room roomLIZ;
        LivePreviewInteractConfig livePreviewInteractConfig = PreviewInteractGroupWidget.p;
        if (livePreviewInteractConfig.getEnable() && livePreviewInteractConfig.LIZ()) {
            return;
        }
        Room room = this.p;
        boolean zAreEqual = false;
        Object tag = null;
        if (room != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("scene_id", "1001");
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", CommonAdDataBaseUtils.LJJIII(this.q, Eh().j));
            eventMapBuilderNewBuilder.appendParam("action_type", "click");
            Set<Long> set = C07VP.LIZ;
            eventMapBuilderNewBuilder.appendParam(C07VP.LIZIZ(room.paidLiveData, Boolean.FALSE));
            User owner = room.getOwner();
            if (owner == null || (idStr = owner.getIdStr()) == null) {
                idStr = "0";
            }
            eventMapBuilderNewBuilder.appendParam("anchor_id", idStr);
            eventMapBuilderNewBuilder.appendParam("room_id", room.getId());
            Aweme aweme = this.q;
            if (aweme == null || (requestId = aweme.getRequestId()) == null) {
                requestId = "";
            }
            eventMapBuilderNewBuilder.appendParam("request_id", requestId);
            eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
            Aweme aweme2 = this.q;
            if (aweme2 == null || (liveReaSon = aweme2.getLiveReaSon()) == null) {
                liveReaSon = "";
            }
            eventMapBuilderNewBuilder.appendParam("live_reason", liveReaSon);
            Aweme aweme3 = this.q;
            if (aweme3 != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme3)) != null) {
                numValueOf = Integer.valueOf(roomLIZ.getVRType());
            } else {
                numValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("vr_type", numValueOf);
            C909390ZfC c909390ZfC = (C909390ZfC) Nh(C909390ZfC.class);
            if (c909390ZfC != null && (vSLogHelper = c909390ZfC.c) != null && (map = vSLogHelper.LIZJ) != null && (setEntrySet = map.entrySet()) != null) {
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
                }
            }
            Room room2 = this.p;
            if (room2 != null && (roomSpecificSceneTypeInfo = room2.sceneTypeInfo) != null && roomSpecificSceneTypeInfo.isUnionLiveRoom()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Aweme aweme4 = this.q;
                if (aweme4 == null || (authorUid = aweme4.getAuthorUid()) == null) {
                    authorUid = "";
                }
                eventMapBuilderNewBuilder.appendParam("joint_anchor_id", authorUid);
                eventMapBuilderNewBuilder.appendParam("is_joint_room", ProfileManager.VERSION);
            }
            if (this.A.LIZ(this.q)) {
                if (CommonAdDataBaseUtils.LJJJJL(this.q) && !CommonAdDataBaseUtils.LJJJJLI(this.q)) {
                    eventMapBuilderNewBuilder.appendParam("is_other_channel", "dou_plus");
                } else {
                    eventMapBuilderNewBuilder.appendParam("is_other_channel", "effective_ad");
                }
                eventMapBuilderNewBuilder.appendParam("IESLiveEffectAdTrackExtraServiceKey", CommonAdDataBaseUtils.LJIL(this.q));
            }
            PreviewExposeData previewExposeData = room.exposeData;
            if (previewExposeData != null && (previewGuide = previewExposeData.getPreviewGuide()) != null && previewGuide.getExtra().length() > 0) {
                try {
                    JSONObject jSONObject = new JSONObject(JSONObjectProtectorUtils.getString(new JSONObject(previewGuide.getExtra()), "point_info"));
                    Iterator<String> itKeys = jSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        eventMapBuilderNewBuilder.appendParam(next, jSONObject.get(next));
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.w.liv150", "lcl", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            LiveLogParamUtilKt.LIZLLL(eventMapBuilderNewBuilder, this.p);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_window_cover_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.LivePreviewGestureWidget", "com.ss.android.ugc.aweme.feed.widget.LivePreviewGestureWidget", "logClick", "()V", "0");
        }
        C904290ZSu c904290ZSu = this.s;
        if (c904290ZSu != null && (interactFeedViewManager = c904290ZSu.b) != null) {
            interactFeedViewManager.LJIJI(true);
        }
        C0ZVK c0zvk = this.f10159t;
        if (c0zvk != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c0zvk.d.LIZ(c0zvk, C0ZVK.e[0])) != null) {
            interfaceC1162304Zu.setValue(Boolean.TRUE);
        }
        C916910ZrK c916910ZrK = (C916910ZrK) Nh(C916910ZrK.class);
        if (c916910ZrK != null && (c922100Zzh = c916910ZrK.c) != null && (c922180Zzp = c922100Zzh.LIZIZ) != null) {
            c922180Zzp.LIZLLL();
        }
        if (AppContextManager.INSTANCE.isDouyinLite()) {
            if (view != null) {
                tag = view.getTag();
            }
            zAreEqual = Intrinsics.areEqual(tag, "toplive_splash");
            if (zAreEqual) {
                view.setTag("");
            }
        }
        xi(this, null, false, false, false, zAreEqual, null, null, 959);
    }

    public void zi(Bundle bundle, C923160a1P c923160a1P) {
        LiveOuterService.LLLLLLIL().LJJLIL();
        C620150ODy.LIZ.LIZJ(c923160a1P);
    }

    public final void Oi(View view, boolean z) {
        ViewParent parent;
        do {
            if (view != null) {
                parent = view.getParent();
            } else {
                parent = null;
            }
            if (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                view = viewGroup;
                if (viewGroup != null) {
                    viewGroup.setClipChildren(z);
                    viewGroup.setClipToPadding(z);
                    view = viewGroup;
                }
            } else {
                view = null;
            }
            if (Intrinsics.areEqual(view, this.containerView)) {
                return;
            }
        } while (view != null);
    }

    public static void xi(LivePreviewGestureWidget livePreviewGestureWidget, String str, boolean z, boolean z2, boolean z3, boolean z4, String str2, String str3, int i) {
        Bundle bundle;
        boolean z5;
        ClickOptimizeLongPressLayout clickOptimizeLongPressLayout;
        LiveStatusInfo liveStatusInfo;
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        long roomId;
        boolean z6 = z4;
        boolean z7 = z3;
        boolean z8 = z2;
        boolean z9 = z;
        String str4 = str2;
        String str5 = str;
        if ((i & 1) != 0) {
            str5 = null;
        }
        if ((i & 2) != 0) {
            z9 = false;
        }
        if ((i & 4) != 0) {
            z8 = false;
        }
        if ((i & 32) != 0) {
            z7 = false;
        }
        if ((i & 64) != 0) {
            z6 = false;
        }
        String str6 = "";
        if ((i & 128) != 0) {
            str4 = "";
        }
        if ((i & 256) == 0) {
            str6 = str3;
        }
        if ((i & 512) != 0) {
            bundle = new Bundle();
        } else {
            bundle = null;
        }
        if (!livePreviewGestureWidget.Mi() && !XRtcUtils.LIZIZ()) {
            ILiveOuterService iLiveOuterServiceLLLLLLIL2 = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL2 != null && iLiveOuterServiceLLLLLLIL2.LJIIJ()) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5 && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null) {
                Room room = livePreviewGestureWidget.p;
                if (room != null) {
                    roomId = room.getRoomId();
                } else {
                    roomId = 0;
                }
                if (!iLiveOuterServiceLLLLLLIL.LJIIL(roomId)) {
                    return;
                }
            }
            Room room2 = livePreviewGestureWidget.p;
            if (room2 != null && (liveStatusInfo = room2.liveStatusInfo) != null && liveStatusInfo.getLiveStatus() == 2) {
                livePreviewGestureWidget.wi();
                return;
            }
            LongPressLayout longPressLayout = livePreviewGestureWidget.o;
            if ((longPressLayout instanceof ClickOptimizeLongPressLayout) && (clickOptimizeLongPressLayout = (ClickOptimizeLongPressLayout) longPressLayout) != null) {
                Long lValueOf = Long.valueOf(clickOptimizeLongPressLayout.getLastClickPostTime());
                if (lValueOf.longValue() > 0) {
                    bundle.putLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TOUCH_UP_START_TIME", lValueOf.longValue());
                }
            }
            yi(livePreviewGestureWidget, str5, z9, z8, false, false, z7, str4, z6, str6, bundle, 1024);
        }
    }
}
