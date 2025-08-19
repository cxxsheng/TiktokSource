package com.ss.android.ugc.aweme.teen.fallback.feed.ui;

import X.C05HK;
import X.C1300400jpr;
import X.C1308390k2k;
import X.C1311580k7t;
import X.C1311620k7x;
import X.C1318760kJT;
import X.C1669240tQl;
import X.C20055213Sh;
import X.C20073313Zg;
import X.C835200Wip;
import X.InterfaceC835190Wio;
import Y.ATListenerS0S0433002_20;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.fallback.feed.TeenFallbackPlayerImpl;
import com.ss.android.ugc.aweme.teen.fallback.feed.ui.TeenFallbackFeedViewHolder;
import com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class TeenFallbackFeedViewHolder implements ViewModelStoreOwner, WeakHandler.IHandler {
    public final View a;
    public final Fragment b;
    public final C1308390k2k c;
    public final FrameLayout d;
    public final SmartImageView e;
    public final View f;
    public final DmtTextView g;
    public final DmtTextView h;
    public final SmartImageView i;
    public final ImageView j;
    public final DmtTextView k;
    public final ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final DmtTextView f12974m;
    public final ImageView n;
    public final DmtTextView o;
    public final Lazy p;
    public final C1311620k7x q;
    public Aweme r;
    public C1318760kJT s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12975t;
    public final String u;
    public FallbackFakeLoadingDialog v;
    public final C1311580k7t w;

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        return new ViewModelStore();
    }

    public final void LIZ() {
        FallbackFakeLoadingDialog fallbackFakeLoadingDialog;
        if (this.v == null) {
            C05HK c05hk = FallbackFakeLoadingDialog.Companion;
            Context context = this.b.getContext();
            Intrinsics.checkNotNull(context);
            c05hk.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            this.v = new FallbackFakeLoadingDialog(context, R.style.__res_0x7f120328);
        }
        FallbackFakeLoadingDialog fallbackFakeLoadingDialog2 = this.v;
        if (fallbackFakeLoadingDialog2 != null && !fallbackFakeLoadingDialog2.isShowing() && (fallbackFakeLoadingDialog = this.v) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(fallbackFakeLoadingDialog);
        }
    }

    public final void LIZJ() {
        C1311620k7x c1311620k7x = this.q;
        TeenFallbackPlayerImpl teenFallbackPlayerImpl = c1311620k7x.a;
        if (teenFallbackPlayerImpl.d.contains(c1311620k7x)) {
            teenFallbackPlayerImpl.d.remove(c1311620k7x);
        } else {
            if (Intrinsics.areEqual(c1311620k7x, (Object) null) || !Intrinsics.areEqual(c1311620k7x, teenFallbackPlayerImpl.c)) {
                return;
            }
            teenFallbackPlayerImpl.c = null;
        }
    }

    public final void LIZLLL() {
        if (this.q.b == 2) {
            final View view = this.f;
            view.animate().alpha(0.0f).setDuration(100L).withEndAction(new Runnable() { // from class: X.0k2i
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    view.setVisibility(8);
                }
            }).start();
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f, "scaleX", 2.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(300L);
        objectAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.34f, 0.69f, 0.1f, 1.0f));
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f, "scaleY", 2.0f, 1.0f);
        objectAnimatorOfFloat3.setDuration(300L);
        objectAnimatorOfFloat3.setInterpolator(PathInterpolatorCompat.create(0.34f, 0.69f, 0.1f, 1.0f));
        AnimatorSet animatorSet = new AnimatorSet();
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.07xd
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.f.setVisibility(0);
            }
        });
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
        animatorSet.start();
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        TeenBaseFallbackFragment teenBaseFallbackFragment;
        boolean z;
        Fragment fragment = this.b;
        if (fragment instanceof TeenBaseFallbackFragment) {
            teenBaseFallbackFragment = (TeenBaseFallbackFragment) fragment;
        } else {
            teenBaseFallbackFragment = null;
        }
        if (teenBaseFallbackFragment != null) {
            z = teenBaseFallbackFragment.f;
        } else {
            z = false;
        }
        if (message != null && message.what == 0 && z) {
            C1311620k7x c1311620k7x = this.q;
            int i = c1311620k7x.b;
            if (i == 3) {
                c1311620k7x.a.b.resume();
                ISimPlayer.IVideoInfoProvider videoInfoProvider = c1311620k7x.a.b.getVideoInfoProvider();
                if (videoInfoProvider != null) {
                    videoInfoProvider.LIZIZ(300);
                }
                c1311620k7x.b = 2;
            } else if (i == 2) {
                c1311620k7x.a.b.pause();
                ISimPlayer.IVideoInfoProvider videoInfoProvider2 = c1311620k7x.a.b.getVideoInfoProvider();
                if (videoInfoProvider2 != null) {
                    videoInfoProvider2.stopSamplePlayProgress();
                }
                c1311620k7x.b = 3;
            }
            LIZLLL();
        }
    }

    public static void LIZIZ(TeenFallbackFeedViewHolder teenFallbackFeedViewHolder, String str) {
        String string;
        OnUIPlayListener onUIPlayListener;
        Aweme aweme = teenFallbackFeedViewHolder.r;
        if (aweme != null) {
            C1311620k7x c1311620k7x = teenFallbackFeedViewHolder.q;
            C1311580k7t c1311580k7t = teenFallbackFeedViewHolder.w;
            if (c1311580k7t != null) {
                if (!c1311620k7x.d.contains(c1311580k7t)) {
                    c1311620k7x.d.add(c1311580k7t);
                }
            } else {
                c1311620k7x.getClass();
            }
            C1311620k7x c1311620k7x2 = teenFallbackFeedViewHolder.q;
            c1311620k7x2.getClass();
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            Context applicationContext = appContextManager.getApplicationContext();
            if (aweme.getTakeDownReason() != 6 && aweme.getVideo() != null) {
                if (!NetworkUtils.isNetworkAvailable(applicationContext)) {
                    DmtToast.makeNeutralToast(applicationContext, applicationContext.getString(R.string.__res_0x7f11880f)).show();
                }
                c1311620k7x2.e = aweme;
                c1311620k7x2.f = true;
                c1311620k7x2.g = false;
                c1311620k7x2.h = -1.0f;
                c1311620k7x2.a.c = c1311620k7x2;
                Surface surface = c1311620k7x2.c.getSurface();
                TeenFallbackPlayerImpl teenFallbackPlayerImpl = c1311620k7x2.a;
                teenFallbackPlayerImpl.b.setSurface(surface, false);
                ISimPlayer.IVideoInfoProvider videoInfoProvider = teenFallbackPlayerImpl.b.getVideoInfoProvider();
                OnUIPlayListener onUIPlayListener2 = null;
                if (videoInfoProvider != null) {
                    onUIPlayListener = videoInfoProvider.getOnUIPlayListener();
                } else {
                    onUIPlayListener = null;
                }
                if (!Intrinsics.areEqual(onUIPlayListener, teenFallbackPlayerImpl)) {
                    teenFallbackPlayerImpl.b.setOnUIPlayListener(teenFallbackPlayerImpl);
                }
                TeenFallbackPlayerImpl teenFallbackPlayerImpl2 = c1311620k7x2.a;
                C20073313Zg c20073313Zg = new C20073313Zg();
                SimVideo simVideoLJIIIZ = C20055213Sh.LJIIIZ(aweme.getVideo());
                PlayRequest playRequest = c20073313Zg.LIZ;
                playRequest.LIZJ = simVideoLJIIIZ;
                playRequest.setInitialStartTimeMs((int) 0);
                c20073313Zg.LIZ.setLoop(true);
                c20073313Zg.LIZ.LJIIIZ = true;
                c20073313Zg.LJFF("teen");
                if (!LoaderUtil.INSTANCE.isNotNullOrEmpty(str)) {
                    str = null;
                }
                c20073313Zg.LJ(str);
                PlayRequest playRequest2 = c20073313Zg.LIZ();
                teenFallbackPlayerImpl2.getClass();
                Intrinsics.checkNotNullParameter(playRequest2, "playRequest");
                teenFallbackPlayerImpl2.b.prepare(playRequest2);
                ISimPlayer.IVideoInfoProvider videoInfoProvider2 = teenFallbackPlayerImpl2.b.getVideoInfoProvider();
                if (videoInfoProvider2 != null) {
                    onUIPlayListener2 = videoInfoProvider2.getOnUIPlayListener();
                }
                if (!Intrinsics.areEqual(onUIPlayListener2, teenFallbackPlayerImpl2)) {
                    teenFallbackPlayerImpl2.b.setOnUIPlayListener(teenFallbackPlayerImpl2);
                }
            } else {
                if (!TextUtils.isEmpty(aweme.getTakeDownDesc()) && aweme.getTakeDownReason() == 6) {
                    string = aweme.getTakeDownDesc();
                } else {
                    string = appContextManager.getApplicationContext().getString(R.string.__res_0x7f11b77c);
                }
                DmtToast.makeNeutralToast(applicationContext, string).show();
            }
            teenFallbackFeedViewHolder.d.setKeepScreenOn(true);
            teenFallbackFeedViewHolder.f12975t = true;
        }
    }

    /* JADX WARN: Type inference failed for: r0v50, types: [X.0k7t] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0Wip] */
    public TeenFallbackFeedViewHolder(View itemView, Fragment fragment, C1308390k2k feedAdaptationHelper) {
        TeenFallbackPlayerImpl teenFallbackPlayerImpl;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(feedAdaptationHelper, "feedAdaptationHelper");
        this.a = itemView;
        this.b = fragment;
        this.c = feedAdaptationHelper;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.z74);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.z71);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.z73);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.z72);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        LongPressLayout longPressLayout = (LongPressLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ihh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.g = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ihl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.h = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.z78);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.i = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lk4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.j = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2ks_res_0x7f0ab9be);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.k = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kq__res_0x7f0a4920);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.l = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        this.f12974m = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1yo_res_0x7f0ab5a3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ihg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.n = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ihf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.o = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 800));
        this.p = lazy;
        C1300400jpr c1300400jpr = (C1300400jpr) lazy.getValue();
        this.q = new C1311620k7x(frameLayout, (c1300400jpr == null || (teenFallbackPlayerImpl = c1300400jpr.a) == null) ? new TeenFallbackPlayerImpl() : teenFallbackPlayerImpl);
        this.u = "homepage_recommend";
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new View.OnClickListener() { // from class: X.04iN
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1214804iN.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1214804iN viewOnClickListenerC1214804iN, View view) {
                String simpleName;
                viewOnClickListenerC1214804iN.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1214804iN.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.fal.f.ui.TeenFallbackFeedViewHolder$initView$1", "com_ss_android_ugc_aweme_teen_fallback_feed_ui_TeenFallbackFeedViewHolder$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.s = C1318760kJT.Yk1(C1669240tQl.LIZ(fragment, this), fragment);
        ?? r4 = new InterfaceC835190Wio() { // from class: X.0Wip
            @Override // X.InterfaceC835190Wio
            public final void LIZ() {
            }

            @Override // X.InterfaceC835190Wio
            public final void LIZLLL() {
                this.LIZ.getClass();
            }
        };
        Context context = itemView.getContext();
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "TeenFallbackFeedViewHolder_initView");
        longPressLayout.setTapListener(new ATListenerS0S0433002_20(context, weakHandler, (C835200Wip) r4, 1));
        longPressLayout.setClickable(false);
        this.w = new OnUIPlayListener() { // from class: X.0k7t
            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str, int i) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPause(String str) {
                OnUIPlayListener.CC.$default$onPlayPause(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepared(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(float f) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayRelease(String str) {
                OnUIPlayListener.CC.$default$onPlayRelease(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, boolean z) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreRenderSessionMissed(String str) {
                OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str, float f) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPausePlay(String str) {
                C1318760kJT c1318760kJT = this.a.s;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(null, "on_video_pause");
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str) {
                C1318760kJT c1318760kJT = this.a.s;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(str, "on_play_completed");
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlaying(String str) {
                C1318760kJT c1318760kJT = this.a.s;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(null, "on_playing");
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayPrepare(String str) {
                this.a.e.setVisibility(0);
                C1318760kJT c1318760kJT = this.a.s;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(null, "on_play_prepare");
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onResumePlay(String str) {
                final TeenFallbackFeedViewHolder teenFallbackFeedViewHolder = this.a;
                TimonTransmit.android_view_View_postDelayed(teenFallbackFeedViewHolder.e, new Runnable() { // from class: X.0jzI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        teenFallbackFeedViewHolder.e.setVisibility(8);
                    }
                }, 5L);
                this.a.getClass();
                this.a.LIZLLL();
                C1318760kJT c1318760kJT = this.a.s;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(null, "on_video_resume");
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBuffering(String str, boolean z) {
                C1318760kJT c1318760kJT = this.a.s;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(Boolean.valueOf(z), "on_buffering");
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayFailed(String str, MediaError mediaError) {
                C1318760kJT c1318760kJT = this.a.s;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(mediaError, "on_play_failed");
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onSeekEnd(String str, boolean z) {
                C1318760kJT c1318760kJT = this.a.s;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(Boolean.valueOf(z), "on_seek_end");
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                this.a.e.setVisibility(8);
                this.a.LIZLLL();
                C1318760kJT c1318760kJT = this.a.s;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(null, "on_first_frame_render");
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBufferedPercent(String str, long j, int i) {
                C1318760kJT c1318760kJT = this.a.s;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(Long.valueOf(j), "on_buffer_progress");
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                C1318760kJT c1318760kJT = this.a.s;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(Boolean.valueOf(z), "on_buffering");
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayProgressChange(String str, long j, long j2) {
                C1318760kJT c1318760kJT = this.a.s;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(Long.valueOf(j), "on_play_progress_change");
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onSeekStart(String str, int i, float f) {
                C1318760kJT c1318760kJT = this.a.s;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(Float.valueOf(f), "on_seek_start");
                }
            }
        };
    }
}
