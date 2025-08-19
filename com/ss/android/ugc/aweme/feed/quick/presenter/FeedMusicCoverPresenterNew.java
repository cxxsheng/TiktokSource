package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.AbstractC1321470kNq;
import X.C0LTH;
import X.C0SHH;
import X.C1025120cfr;
import X.C1229440hzP;
import X.C1277010jE8;
import X.C1335550kkY;
import X.C1336870kmg;
import X.C1338700kpd;
import X.C1338770kpk;
import X.C1347480l3n;
import X.C1347550l3u;
import X.C1347590l3y;
import X.C1347600l3z;
import X.C1347610l40;
import X.C1347620l41;
import X.C1347790l4I;
import X.C1347830l4M;
import X.C1347950l4Y;
import X.C1348200l4x;
import X.C1649906Ri;
import X.C1653010t0a;
import X.C1683800toF;
import X.C1690660tzJ;
import X.C1ISK;
import X.C20037113Li;
import X.C21615119bm;
import X.C21621719cq;
import X.C2227308hI;
import X.C2231971CHg;
import X.C793202wZ;
import X.C818850VxY;
import X.C861203Hz;
import X.InterfaceC1077600e2V;
import X.InterfaceC1336370kls;
import X.InterfaceC1347720l4B;
import X.InterfaceC1658650t9g;
import X.InterfaceC1659530tB6;
import X.InterfaceC861003Hx;
import X.InterfaceC861103Hy;
import X.RunnableC780560Uct;
import X.ViewOnLongClickListenerC1649806Rh;
import Y.ACListenerS65S0100000_28;
import Y.AObjectS110S1100000_28;
import Y.AObjectS165S0100000_28;
import Y.AObserverS258S0100000_28;
import Y.AUListenerS212S0100000_28;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.animator.typeannotation.RenderProperty;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.sysoptimizer.anr.AnrListener;
import com.bytedance.sysoptimizer.anr.AnrManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.model.ExtraInfoModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.param.FollowShotDetailParam;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.event.MusicEditStatus;
import com.ss.android.ugc.aweme.experiment.FeedAnimDelayHelper;
import com.ss.android.ugc.aweme.experiment.MusicAnimationResumeFix;
import com.ss.android.ugc.aweme.experiment.RefreshGPUOpt;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeExecutor;
import com.ss.android.ugc.aweme.feed.experiment.MusicCoverAnrDegradeExperiment;
import com.ss.android.ugc.aweme.feed.experiment.MusicCoverRenderNodeAnimationExp;
import com.ss.android.ugc.aweme.feed.experiment.RenderNodeAnimationWhitelist;
import com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MainArchCommon;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedMusicCoverPresenterNew;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.musiccover.MusicCoverGuideClickBubbleHelper;
import com.ss.android.ugc.aweme.feed.ui.musiccover.MusicCoverView;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.serviceimpl.FamiliarToolsToolsServiceImpl;
import com.ss.android.ugc.aweme.services.IMainService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.trends.ab.ShootPlayInteractionUIStyle;
import com.ss.android.ugc.aweme.util.MusicCoverUnavailableReason;
import com.ss.android.ugc.aweme.util.MusicCoverUnavailableType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.ugc.aweme.TrendsMusicInfo;
import defpackage.v2;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS204S1100000_28;
import kotlin.jvm.internal.ALambdaS209S1100000_33;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS965S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public class FeedMusicCoverPresenterNew extends IExtendBusinessFeedAsyncPresenter implements InterfaceC1077600e2V, ByteXGenericLifecycleObserver {
    public static boolean u1;
    public boolean A;
    public boolean B;
    public Fragment D;
    public C21615119bm E;
    public ViewGroup F;
    public boolean H;
    public MusicCoverView I;

    /* renamed from: J, reason: collision with root package name */
    public View f10039J;
    public Aweme K;
    public FeedItemFragmentVM L;

    /* renamed from: O, reason: collision with root package name */
    public boolean f10040O;
    public Music P;
    public C1347950l4Y P0;
    public MusicCoverGuideClickBubbleHelper Q;
    public boolean R;
    public long T;
    public boolean U;
    public C1347620l41 y;
    public long z;
    public final C1347590l3y x = new C1347590l3y(this);
    public boolean C = true;
    public final int G = R.drawable.__res_0x7f081473;
    public final long M = 8000;
    public final int N = 64;
    public final String S = "";
    public final C1338770kpk V = new DummyImageLoadListener() { // from class: X.0kpk
        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
        public final void onFailed(Throwable th) {
        }

        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
        public final void onCompleted(Bitmap bitmap) {
            if (bitmap == null) {
                return;
            }
            AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getStoryPublishService().getClass();
            FamiliarToolsToolsServiceImpl.LJIIIZ().LJFF();
            int iLJI = C2255171D8m.LIZ.LJI(bitmap);
            ViewGroup viewGroup = this.a.F;
            if (viewGroup != null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setGradientType(0);
                gradientDrawable.setColor(iLJI);
                gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
                gradientDrawable.setShape(1);
                float f = 44;
                gradientDrawable.setSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                viewGroup.setBackground(gradientDrawable);
            }
            MusicCoverView musicCoverView = this.a.I;
            if (musicCoverView != null) {
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iRoundToInt, iRoundToInt, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, iRoundToInt2, iRoundToInt2, true);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iRoundToInt2, iRoundToInt2, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, tileMode, tileMode));
                float f2 = iRoundToInt2 / 2.0f;
                canvas.drawCircle(f2, f2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), paint);
                Canvas canvas2 = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                Paint paint2 = new Paint();
                paint2.setAntiAlias(true);
                float f3 = 10;
                canvas2.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), paint2);
                musicCoverView.setImageDrawable(C2293861Ejl.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
            }
            this.a.getQuery().LJIIJ(R.id.sqk).LJJIJLIJ(8);
        }
    };
    public final C1347600l3z W = new AbstractC1321470kNq<String>() { // from class: X.0l3z
        @Override // X.AbstractC1321470kNq
        public final void LIZ(String str) {
            C1347950l4Y c1347950l4Y;
            C1347950l4Y c1347950l4Y2;
            String data = str;
            Intrinsics.checkNotNullParameter(data, "data");
            int iHashCode = data.hashCode();
            if (iHashCode != -2058685350) {
                if (iHashCode != -1661876786) {
                    if (iHashCode == 307897710 && data.equals("startPlayAnimation")) {
                        this.a.LJJLIIIJILLIZJL("observer animation play");
                        return;
                    }
                    return;
                }
                if (!data.equals("stopPlayAnimation")) {
                    return;
                }
                if (PlayerSettingCenter.isRunPlateAnimationDirectly() && (c1347950l4Y2 = this.a.P0) != null && c1347950l4Y2.LJFF()) {
                    return;
                }
                this.a.LJJLIIIJJI();
                return;
            }
            if (!data.equals("pausePlayAnimation")) {
                return;
            }
            if (PlayerSettingCenter.isRunPlateAnimationDirectly() && (c1347950l4Y = this.a.P0) != null && c1347950l4Y.LJFF()) {
                return;
            }
            final FeedMusicCoverPresenterNew feedMusicCoverPresenterNew = this.a;
            if (!feedMusicCoverPresenterNew.A) {
                return;
            }
            feedMusicCoverPresenterNew.A = false;
            C1653010t0a.LIZ.LIZIZ(new RunnableC780560Uct(new Runnable() { // from class: X.0l42
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (MusicAnimationResumeFix.LIZ()) {
                        FeedMusicCoverPresenterNew feedMusicCoverPresenterNew2 = feedMusicCoverPresenterNew;
                        FeedAnimDelayHelper feedAnimDelayHelper = feedMusicCoverPresenterNew2.b1;
                        feedAnimDelayHelper.getClass();
                        feedAnimDelayHelper.LJ("MusicAnimation", "MusicAnimation");
                        if (feedMusicCoverPresenterNew2.F != null) {
                            C1347620l41 c1347620l41 = feedMusicCoverPresenterNew2.y;
                            if (c1347620l41 != null) {
                                c1347620l41.LIZLLL();
                            }
                            ThreadUtilsKt.runOnMainThread(new ALambdaS859S0100000_28(feedMusicCoverPresenterNew2, 244));
                            return;
                        }
                        return;
                    }
                    feedMusicCoverPresenterNew.LJJJLIIL();
                }
            }, false));
        }
    };

    /* renamed from: X, reason: collision with root package name */
    public final C1347830l4M f10041X = new AbstractC1321470kNq<String>() { // from class: X.0l4M
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0053  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00d0  */
        @Override // X.AbstractC1321470kNq
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ(java.lang.String r13) {
            /*
                Method dump skipped, instructions count: 518
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1347830l4M.LIZ(java.lang.Object):void");
        }
    };

    /* renamed from: Y, reason: collision with root package name */
    public final C1347610l40 f10042Y = new AnimatorListenerAdapter() { // from class: X.0l40
        public DelegateAnimatorListener _d_p;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            QLiveData<Boolean> qLiveData;
            Boolean value;
            C1347620l41 c1347620l41;
            Animator animator;
            Intrinsics.checkNotNullParameter(animation, "animation");
            FeedItemFragmentVM feedItemFragmentVM = this.a.L;
            if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null && (value = qLiveData.getValue()) != null && value.booleanValue() && (c1347620l41 = this.a.y) != null) {
                boolean z = c1347620l41.LJI;
                Object obj = c1347620l41.LIZ;
                if (obj instanceof Animator) {
                    TimonTransmit.android_animation_Animator_removeListener((Animator) obj, this);
                } else if ((obj instanceof C2231971CHg) && (animator = ((C2231971CHg) obj).LIZ) != null) {
                    TimonTransmit.android_animation_Animator_removeListener(animator, this);
                }
                if (z) {
                    FeedMusicCoverPresenterNew feedMusicCoverPresenterNew = this.a;
                    feedMusicCoverPresenterNew.y = feedMusicCoverPresenterNew.LJJJJLL();
                    C1347620l41 c1347620l412 = this.a.y;
                    if (c1347620l412 != null) {
                        c1347620l412.LJFF("onAnimationEnd");
                    }
                    this.a.B = true;
                }
            }
        }
    };
    public final AObjectS165S0100000_28 Z = new AObjectS165S0100000_28(this, 49);
    public final AObjectS165S0100000_28 H0 = new AObjectS165S0100000_28(this, 51);
    public final C1347790l4I L0 = new AnrListener() { // from class: X.0l4I
        @Override // com.bytedance.sysoptimizer.anr.AnrListener
        public final void onAnrChange(boolean z, int i, AnrManager.AnrReason anrReason) {
            if (z) {
                this.a.LJJLIIIJJI();
            } else {
                this.a.LJJLIIIJILLIZJL("anr_resume");
            }
        }
    };
    public final AUListenerS212S0100000_28 V0 = new AUListenerS212S0100000_28(this, 12);
    public final FeedAnimDelayHelper b1 = new FeedAnimDelayHelper();
    public final ACListenerS65S0100000_28 g1 = new ACListenerS65S0100000_28(this, 39);
    public final ViewOnLongClickListenerC1649806Rh p1 = new View.OnLongClickListener() { // from class: X.06Rh
        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                return LIZ(this, view);
            }
            OperateMonitor.onLongClick(view, ViewOnLongClickListenerC1649806Rh.class.getName());
            return LIZ(this, view);
        }

        public static boolean LIZ(ViewOnLongClickListenerC1649806Rh viewOnLongClickListenerC1649806Rh, View view) {
            String simpleName;
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",3,");
                    sb.append(viewOnLongClickListenerC1649806Rh.toString());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.FeedMusicCoverPresenterNew$musicTitleLongClick$1", "com_ss_android_ugc_aweme_feed_quick_presenter_FeedMusicCoverPresenterNew$musicTitleLongClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
            }
            Boolean boolValueOf = Boolean.valueOf(viewOnLongClickListenerC1649806Rh.a.x.interceptLongClick(view));
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }
    };

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onStart();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
    public final Class<InterfaceC861003Hx> LJJJJ() {
        return InterfaceC861003Hx.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
    public final Class<InterfaceC1347720l4B> LJJJJI() {
        return InterfaceC1347720l4B.class;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(118:6|(2:89|(1:98)(2:425|95))|12|(1:14)(1:88)|(1:16)(1:87)|17|(1:19)(1:86)|20|(1:85)(1:24)|25|(1:27)(1:84)|28|(1:32)|33|(1:37)|38|(1:40)(1:83)|41|(1:43)(1:82)|44|(1:81)(1:50)|51|(1:53)(1:80)|54|(1:56)(1:79)|57|(1:59)(1:78)|60|(1:64)|65|(1:69)|70|(1:72)|73|(2:421|105)|108|(1:110)|111|(3:113|(1:364)(1:119)|120)|121|(1:123)(1:(1:362)(1:363))|124|(2:126|(2:327|(3:356|(1:358)(1:360)|359)(9:331|(1:333)(2:350|(1:352)(1:353))|334|(2:338|(1:340))|341|(1:343)|344|(1:348)|349)))(0)|128|(1:130)|131|(2:133|(1:135)(1:326))|136|(1:325)(1:140)|141|(1:324)(1:145)|146|(1:148)(1:321)|149|(1:151)(1:320)|152|(1:319)(2:156|(1:158)(1:318))|159|(1:317)(2:163|(1:165)(1:316))|166|(1:170)|171|(1:173)(1:315)|174|(1:176)(1:314)|177|(1:179)|180|(1:182)(1:313)|183|(1:185)|186|(1:312)(1:190)|191|(1:311)(1:195)|196|(1:310)(1:200)|201|(1:203)(1:309)|204|(1:206)(1:308)|207|(1:209)(1:307)|210|(1:216)|217|(1:305)(32:221|(1:223)|224|(1:304)|(1:229)(1:303)|230|(1:232)|233|(2:235|(1:237)(1:302))|(1:239)(1:301)|240|(2:289|(1:300))(2:242|(1:244)(4:278|(1:288)(1:284)|285|(1:287)(0)))|245|(1:247)(1:277)|248|(2:250|(2:263|(1:275)(1:276))(1:254))|255|(3:259|(2:262|260)|427)|365|(1:367)|368|(1:374)|375|(2:377|(3:389|(1:404)(1:397)|398))|399|(1:403)|423|405|(1:415)|416|419|420)|306|224|(2:226|304)(0)|(0)(0)|230|(0)|233|(0)|(0)(0)|240|(0)(0)|245|(0)(0)|248|(0)|255|(4:257|259|(1:260)|427)|365|(0)|368|(3:370|372|374)|375|(0)|399|(2:401|403)|423|405|(5:407|409|411|413|415)|416|419|420) */
    /* JADX WARN: Code restructure failed: missing block: B:417:0x08f6, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:418:0x08f7, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.aw.f.q.pre.fee27", "senmenmudet", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        kotlin.Result.m1866constructorimpl(kotlin.ResultKt.createFailure(r4));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0562  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x05c5 A[LOOP:0: B:260:0x05bf->B:262:0x05c5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x05f9  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x063d  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x080c  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0856  */
    /* JADX WARN: Type inference failed for: r0v143 */
    /* JADX WARN: Type inference failed for: r0v144, types: [int] */
    /* JADX WARN: Type inference failed for: r0v399 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJLIIIJJIZ(com.ss.android.ugc.aweme.feed.quick.presenter.FeedMusicCoverPresenterNew r22, android.view.View r23, com.ss.android.ugc.aweme.music.model.Music r24, long r25) {
        /*
            Method dump skipped, instructions count: 2320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.FeedMusicCoverPresenterNew.LJJLIIIJJIZ(com.ss.android.ugc.aweme.feed.quick.presenter.FeedMusicCoverPresenterNew, android.view.View, com.ss.android.ugc.aweme.music.model.Music, long):void");
    }

    @Override // X.InterfaceC1077600e2V
    public final List<InterfaceC1347720l4B> LJIJJLI() {
        return LJJJJIZL();
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
    public final InterfaceC861103Hy LJJJIL() {
        return new InterfaceC861003Hx() { // from class: X.0l4D
            @Override // X.InterfaceC861003Hx
            public final boolean LLILZLL() {
                MusicCoverView musicCoverView;
                FeedMusicCoverPresenterNew feedMusicCoverPresenterNew = this.a;
                if (!feedMusicCoverPresenterNew.B || (musicCoverView = feedMusicCoverPresenterNew.I) == null || musicCoverView.getVisibility() != 0) {
                    return false;
                }
                return true;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter, X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        super.mustUnbind();
        EventBusWrapper.unregister(this);
    }

    public final Context getContext() {
        return getQContext().context();
    }

    @Override // X.InterfaceC1077600e2V
    public final AsyncQuery query() {
        if (this.b != null) {
            return getQuery();
        }
        return null;
    }

    public final void LJJJLIIL() {
        FeedAnimDelayHelper feedAnimDelayHelper = this.b1;
        feedAnimDelayHelper.getClass();
        feedAnimDelayHelper.LJ("MusicAnimation", "MusicAnimation");
        if (this.F != null) {
            C1347620l41 c1347620l41 = this.y;
            if (c1347620l41 != null) {
                c1347620l41.LIZLLL();
            }
            ThreadUtilsKt.runOnMainThread(new ALambdaS859S0100000_28(this, ReportExperiment.MASK_REPORT));
        }
    }

    public final void LJJLIIIJJI() {
        if (!this.A) {
            return;
        }
        this.A = false;
        C1653010t0a.LIZ.LIZIZ(new RunnableC780560Uct(new Runnable() { // from class: X.0l4F
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJJLIIL();
            }
        }, false));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private final void onStart() {
        if (this.T != 0 && Intrinsics.areEqual(this.i, "homepage_hot") && System.currentTimeMillis() - this.T < PageSessionHandleDelay.DEFAULT) {
            C1229440hzP.LIZ(this.K, "single_song");
        }
    }

    public final String LJJJLL() {
        Aweme aweme;
        InterfaceC1336370kls interfaceC1336370kls;
        String rhapRetrieverNames;
        VideoItemParams videoItemParams = this.g;
        if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null) {
            return null;
        }
        Object objLJJ = videoItemParams.LJJ();
        if (!(objLJJ instanceof InterfaceC1336370kls) || (interfaceC1336370kls = (InterfaceC1336370kls) objLJJ) == null || (rhapRetrieverNames = interfaceC1336370kls.getRhapRetrieverNames()) == null || StringsKt__StringsKt.isBlank(rhapRetrieverNames)) {
            ExtraInfoModel extraInfoModel = aweme.getExtraInfoModel();
            if (extraInfoModel == null) {
                return null;
            }
            return extraInfoModel.getRhapRetrieverNames();
        }
        return rhapRetrieverNames;
    }

    public final String LJJJZ() {
        MainArchCommon mainArchCommon;
        String str;
        C1347550l3u c1347550l3u = C1347550l3u.LIZ;
        VideoItemParams videoItemParams = this.g;
        c1347550l3u.getClass();
        MusicCoverUnavailableReason musicCoverUnavailableReasonLIZJ = C1347550l3u.LIZJ(videoItemParams);
        if (C1347550l3u.LJI(musicCoverUnavailableReasonLIZJ)) {
            Aweme aweme = this.K;
            if (aweme == null || (mainArchCommon = aweme.mainArchCommon) == null || (str = mainArchCommon.musicDetailFailReason) == null) {
                return "";
            }
            return str;
        }
        return musicCoverUnavailableReasonLIZJ.getReason();
    }

    public final void LJJL() {
        FragmentActivity activity;
        boolean z = !Intrinsics.areEqual("replace_music", this.g.LJJ().getEnterFrom());
        IMainService iMainServiceCreateIMainServicebyMonsterPlugin = MainServiceImpl.createIMainServicebyMonsterPlugin(false);
        Aweme aweme = this.h;
        Fragment fragment = this.D;
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        iMainServiceCreateIMainServicebyMonsterPlugin.changeBanMusic(aweme, activity, z, "click_disc");
    }

    public final void LJJLIIIIJ() {
        MusicCoverView musicCoverView = this.I;
        int i = this.G;
        if (musicCoverView != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(i);
            lightenImageRequestBuilderLoad.into(musicCoverView);
            lightenImageRequestBuilderLoad.display();
        }
        getQuery().LJIIJ(R.id.sqk).LJJIJLIJ(8);
        this.f10040O = true;
    }

    public final void LJJLIIIJ() {
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(getContext());
        duxAlertDialogBuilder.title(R.string.__res_0x7f112184);
        duxAlertDialogBuilder.message(R.string.__res_0x7f112181);
        duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f112182, new ALambdaS965S0100000_28(this, 10));
        duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f112183, new ALambdaS965S0100000_28(this, 11));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.build());
        String awemeId = String.valueOf(this.h.getAid());
        String mEventType = this.i;
        Intrinsics.checkNotNullExpressionValue(mEventType, "mEventType");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", mEventType);
        eventMapBuilder.appendParam("group_id", awemeId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("music_copyright_popup_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.helper.MusicCoverUtils", "com.ss.android.ugc.aweme.feed.quick.helper.MusicCoverUtils", "mobMusicCopyrightPopupShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // X.C1348700l5l
    public final void LJJIZ() {
        MusicCoverGuideClickBubbleHelper musicCoverGuideClickBubbleHelper;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on music cover async unbind and presenter is ");
        sb.append(hashCode());
        ALog.i("mute_open_douyin", StringBuilderCache.release(sb));
        MuteModeService muteModeService = MuteModeService.LIZIZ;
        if (muteModeService.LIZLLL()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("music cover visible when async unbind aweme is ");
            sb2.append(this.h.getAid());
            muteModeService.LIZ(StringBuilderCache.release(sb2), new String[]{"a_log"});
            getQuery().LJIIJ(R.id.rqq).LJJIJLIJ(0);
            getQuery().LJIIJ(R.id.sqk).LJJIJLIJ(0);
            getQuery().LJIIJ(R.id.rqq).LIZJ(1.0f);
            getQuery().LJIIJ(R.id.sqk).LIZJ(1.0f);
        }
        LJJLIIIJJI();
        this.b1.LIZLLL();
        C1347620l41 c1347620l41 = this.y;
        if (c1347620l41 != null) {
            getQuery().LJJ(new ALambdaS859S0100000_28(c1347620l41, 245));
        }
        if (ViewLeakFixV3.LIZ() && (musicCoverGuideClickBubbleHelper = this.Q) != null) {
            musicCoverGuideClickBubbleHelper.LIZ = null;
            musicCoverGuideClickBubbleHelper.LIZIZ = null;
        }
        this.Q = null;
        if (((Boolean) MusicCoverAnrDegradeExperiment.LIZ.getValue()).booleanValue()) {
            AnrManager.getInstance().unRegisterListener(this.L0);
        }
        final C1347950l4Y c1347950l4Y = this.P0;
        if (c1347950l4Y != null) {
            c1347950l4Y.LJIJ = null;
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0l06
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object parent;
                    View view;
                    MusicCoverView musicCoverView = c1347950l4Y.LIZ;
                    if (musicCoverView != null) {
                        parent = musicCoverView.getParent();
                    } else {
                        parent = null;
                    }
                    if ((parent instanceof View) && (view = (View) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, null);
                    }
                }
            });
            c1347950l4Y.LJFF = null;
        }
    }

    public final boolean LJJJJLI() {
        boolean z;
        Aweme aweme;
        View viewLJJIJL = getQuery().LJIIJ(R.id.rqq).LJJIJL();
        ViewGroup viewGroup = this.F;
        if (viewGroup == null || viewLJJIJL == null || !ViewExtensionsKt.isVisibile(viewGroup) || (!ViewExtensionsKt.isVisibile(viewLJJIJL)) || MuteModeService.LIZIZ.LIZLLL()) {
            return false;
        }
        C1347550l3u c1347550l3u = C1347550l3u.LIZ;
        VideoItemParams videoItemParams = this.g;
        c1347550l3u.getClass();
        if (!C1347550l3u.LJFF(C1347550l3u.LIZJ(videoItemParams)) || C1347480l3n.LJFF(this.h)) {
            return false;
        }
        if (ShootPlayInteractionUIStyle.LIZ().LIZ() && ShootPlayInteractionUIStyle.LIZ().LJI()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (!C1336870kmg.LIZ()) {
                Aweme aweme2 = this.K;
                if ((aweme2 != null && aweme2.getMusic() != null && this.E != null) || C1347550l3u.LIZ(this.K)) {
                    return true;
                }
            } else {
                return true;
            }
        } else if ((C1336870kmg.LIZ() || ((aweme = this.K) != null && aweme.getMusic() != null && this.E != null)) && C1347550l3u.LIZ(this.K)) {
            return true;
        }
        return false;
    }

    public final C1347620l41 LJJJJLL() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        Animator animator;
        ViewGroup viewGroup = this.F;
        Lazy lazy = MusicCoverRenderNodeAnimationExp.LIZ;
        String eventType = this.g.getEventType();
        if (((Boolean) MusicCoverRenderNodeAnimationExp.LIZ.getValue()).booleanValue() && CollectionsKt___CollectionsKt.contains((Set) RenderNodeAnimationWhitelist.LIZIZ.getValue(), eventType)) {
            z = true;
        } else {
            z = false;
        }
        if (z && viewGroup != null) {
            RenderProperty.VIEW_PROPERTY[5].set(viewGroup, Float.valueOf(0.0f));
            C2231971CHg c2231971CHgLIZ = C2231971CHg.LIZ(36000.0f, 5, viewGroup);
            Intrinsics.checkNotNullExpressionValue(c2231971CHgLIZ, "createAnimator(view, property, targetValue, true)");
            C1347620l41 c1347620l41 = new C1347620l41(c2231971CHgLIZ);
            c1347620l41.LIZJ = viewGroup;
            c1347620l41.LIZLLL = 0.0f;
            c1347620l41.LJ = 36000.0f;
            c1347620l41.LJFF = 5;
            Object obj = c1347620l41.LIZ;
            if (obj instanceof ValueAnimator) {
                ((ValueAnimator) obj).setRepeatMode(1);
            } else if (obj instanceof Animation) {
                ((Animation) obj).setRepeatMode(1);
            }
            Object obj2 = c1347620l41.LIZ;
            if (obj2 instanceof ValueAnimator) {
                ((ValueAnimator) obj2).setRepeatCount(-1);
            } else if (obj2 instanceof Animation) {
                ((Animation) obj2).setRepeatCount(-1);
            }
            long j = this.M * 100;
            Object obj3 = c1347620l41.LIZ;
            if (obj3 instanceof ValueAnimator) {
                ((ValueAnimator) obj3).setDuration(j);
            } else if (obj3 instanceof Animation) {
                ((Animation) obj3).setDuration(j);
            } else if (obj3 instanceof C2231971CHg) {
                ((C2231971CHg) obj3).LIZIZ(j);
            }
            C1347610l40 listener = this.f10042Y;
            Intrinsics.checkNotNullParameter(listener, "listener");
            Object obj4 = c1347620l41.LIZ;
            if (obj4 instanceof Animator) {
                TimonTransmit.android_animation_Animator_addListener((Animator) obj4, listener);
            } else if ((obj4 instanceof C2231971CHg) && (animator = ((C2231971CHg) obj4).LIZ) != null) {
                TimonTransmit.android_animation_Animator_addListener(animator, listener);
            }
            LinearInterpolator linearInterpolator = new LinearInterpolator();
            Object obj5 = c1347620l41.LIZ;
            if (obj5 instanceof Animator) {
                ((Animator) obj5).setInterpolator(linearInterpolator);
            } else if (obj5 instanceof Animation) {
                ((Animation) obj5).setInterpolator(linearInterpolator);
            } else if (obj5 instanceof C2231971CHg) {
                ((C2231971CHg) obj5).LIZJ(linearInterpolator);
            }
            c1347620l41.LJII = false;
            if (!c1347620l41.LJIIIIZZ && !u1) {
                u1 = true;
                Task.callInBackground(new Callable() { // from class: X.02NK
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        EnsureManager.ensureNotReachHere("RenderNodeAnimationFailed");
                        return Unit.INSTANCE;
                    }
                });
            }
            return c1347620l41;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setDuration(this.M);
        return new C1347620l41(valueAnimatorOfFloat);
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
    public boolean LJJJJJL(QModel qModel) {
        return !C21621719cq.LJIJ(qModel);
    }

    public final void LJJJJL(C1338700kpd c1338700kpd) {
        String strLJIIIIZZ = C21621719cq.LJIIIIZZ(this.g);
        if (strLJIIIIZZ != null) {
            c1338700kpd.LIZ.putSerializable("follow_shot_detail_param", new FollowShotDetailParam(strLJIIIIZZ));
        }
        String strLJJJLL = LJJJLL();
        c1338700kpd.getClass();
        if (strLJJJLL != null && !StringsKt__StringsKt.isBlank(strLJJJLL)) {
            c1338700kpd.LIZ.putString("rhap_retriever_names", strLJJJLL);
        }
    }

    public final void LJJJJZ(final String str) {
        VideoItemParams videoItemParams;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedViewPagerContext feedViewPagerContext;
        Aweme aweme;
        String aid;
        QModel qModel = this.e;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedViewPagerContext = interfaceC1659530tB6.feedViewPagerContext()) != null && feedViewPagerContext.LJIIIIZZ() == videoItemParams.selectPosition) {
            FeedAnimDelayHelper feedAnimDelayHelper = this.b1;
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (aid = aweme.getAid()) != null) {
                feedAnimDelayHelper.LIZLLL = aid;
            } else {
                feedAnimDelayHelper.getClass();
            }
        }
        FeedAnimDelayHelper feedAnimDelayHelper2 = this.b1;
        Aweme aweme2 = this.h;
        Runnable runnable = new Runnable() { // from class: X.0l3x
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Aweme aweme3;
                Integer num;
                Integer num2;
                Aweme aweme4;
                final FeedMusicCoverPresenterNew feedMusicCoverPresenterNew = this.a;
                final String str2 = str;
                if (feedMusicCoverPresenterNew.F != null && !feedMusicCoverPresenterNew.x.LJIIZILJ(feedMusicCoverPresenterNew.K) && !FamiliarFeedService.INSTANCE.momentPhotoWithoutMusic(feedMusicCoverPresenterNew.K)) {
                    int i = C170700eM.LIZ;
                    if (i != 0) {
                        if ((i & 1) > 0 && feedMusicCoverPresenterNew.K != null && feedMusicCoverPresenterNew.f10040O) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("default cover:");
                            sb.append(feedMusicCoverPresenterNew.f10040O);
                            sb.append(", pause music animation");
                            ALog.i("POWER_FeedMusicCover", StringBuilderCache.release(sb));
                            return;
                        }
                        if ((i & 2) > 0 && (aweme4 = feedMusicCoverPresenterNew.K) != null) {
                            Intrinsics.checkNotNull(aweme4);
                            if (aweme4.isAd()) {
                                ALog.i("POWER_FeedMusicCover", "ad video, pause music animation");
                                return;
                            }
                            Aweme aweme5 = feedMusicCoverPresenterNew.K;
                            Intrinsics.checkNotNull(aweme5);
                            if (aweme5.isEcomVideo().booleanValue()) {
                                ALog.i("POWER_FeedMusicCover", "ecmo_cart_video, pause music animation");
                                return;
                            }
                        }
                    }
                    int i2 = C170800eN.LIZ;
                    if (i2 > 0 && (aweme3 = feedMusicCoverPresenterNew.K) != null && (num = aweme3.duration) != null) {
                        Intrinsics.checkNotNull(num);
                        if (num.intValue() > i2) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("video duration ");
                            Aweme aweme6 = feedMusicCoverPresenterNew.K;
                            if (aweme6 != null) {
                                num2 = aweme6.duration;
                            } else {
                                num2 = null;
                            }
                            sb2.append(num2);
                            sb2.append(" more than ab, pause music animation");
                            ALog.i("POWER_FeedMusicCover", StringBuilderCache.release(sb2));
                            return;
                        }
                    }
                    if (feedMusicCoverPresenterNew.U) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append((Object) C1667410tNo.LIZ(feedMusicCoverPresenterNew.K));
                        sb3.append(" the phone is mute, pause music animation");
                        ALog.i("VideoMusicCoverView", StringBuilderCache.release(sb3));
                        return;
                    }
                    View view = feedMusicCoverPresenterNew.getView();
                    if (view == null) {
                        return;
                    }
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: com.ss.android.ugc.aweme.feed.quick.presenter.FeedMusicCoverPresenterNew$startMusicAnimation$1
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
                        /* JADX WARN: Removed duplicated region for block: B:46:0x00d3  */
                        /* JADX WARN: Removed duplicated region for block: B:54:0x0113  */
                        /* JADX WARN: Type inference failed for: r1v2, types: [T, android.os.Handler, com.ss.android.ugc.bytex.async.stack.TransmitHandler] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void run() {
                            /*
                                Method dump skipped, instructions count: 331
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.FeedMusicCoverPresenterNew$startMusicAnimation$1.run():void");
                        }
                    });
                }
            }
        };
        feedAnimDelayHelper2.getClass();
        feedAnimDelayHelper2.LIZ(aweme2, "MusicAnimation", runnable, "MusicAnimation");
    }

    public final void LJJLIIIJILLIZJL(final String str) {
        if (NunkiOptAB.LIZ()) {
            ALambdaS204S1100000_28 aLambdaS204S1100000_28 = new ALambdaS204S1100000_28(this, str, 4);
            Nunki nunki = C818850VxY.LIZ;
            if (nunki.LJIIIIZZ && nunki.LJII) {
                C1277010jE8.LIZLLL(aLambdaS204S1100000_28, new ALambdaS209S1100000_33("enable_music_widget_anim_degrade", aLambdaS204S1100000_28, 13));
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("nunki is not working!!!hasInit:");
            sb.append(nunki.LJII);
            NunkiLog.LIZIZ(StringBuilderCache.release(sb));
            aLambdaS204S1100000_28.invoke();
            return;
        }
        if (BizDegradeStrategy.LIZ("enable_music_widget_anim_degrade") || this.A || C20037113Li.LIZIZ().LJIIIIZZ) {
            return;
        }
        this.A = true;
        C1653010t0a.LIZ.LIZIZ(new RunnableC780560Uct(new Runnable() { // from class: X.0l4E
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJJJZ(str);
            }
        }, false));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMusicCollectEvent(C1335550kkY event) {
        MusicModel musicModel;
        Aweme aweme;
        Music music;
        Music music2;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feed-music-cover-");
        sb.append(hashCode());
        if (Intrinsics.areEqual(StringBuilderCache.release(sb), event.LIZJ)) {
            return;
        }
        Aweme aweme2 = this.K;
        String mid = null;
        if (aweme2 != null && aweme2.getMusic() != null && (musicModel = event.LIZIZ) != null && musicModel.getMusicId() != null) {
            String musicId = musicModel.getMusicId();
            Aweme aweme3 = this.K;
            if (aweme3 != null && (music2 = aweme3.getMusic()) != null) {
                mid = music2.getMid();
            }
            if (Intrinsics.areEqual(musicId, mid) && (aweme = this.K) != null && (music = aweme.getMusic()) != null) {
                music.setCollectStatus(event.LIZ);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMusicEditStatusChangeEvent(C0LTH event) {
        String aid;
        MusicCoverGuideClickBubbleHelper musicCoverGuideClickBubbleHelper;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = this.K;
        Music keyClipOrMusic = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid, event.LIZ)) {
            return;
        }
        if (event.LIZIZ == MusicEditStatus.REFRESH.getValue()) {
            Aweme aweme2 = this.K;
            if (aweme2 != null) {
                keyClipOrMusic = aweme2.getKeyClipOrMusic();
            }
            LJJLI(aweme2, keyClipOrMusic);
            return;
        }
        if (event.LIZIZ != MusicEditStatus.EDITING.getValue() || (musicCoverGuideClickBubbleHelper = this.Q) == null) {
            return;
        }
        musicCoverGuideClickBubbleHelper.LIZLLL();
    }

    @Override // X.C1348700l5l
    public final void LJJJ(VideoItemParams model) {
        String nickname;
        User author;
        Intrinsics.checkNotNullParameter(model, "model");
        this.I = (MusicCoverView) getQuery().LJIIJ(R.id.rqq).LJJIJL();
        this.f10039J = getQuery().LJIIJ(R.id.sqk).LJJIJL();
        this.K = this.h;
        if (PlayerSettingCenter.isRunPlateAnimationDirectly()) {
            if (this.P0 == null) {
                MusicCoverView musicCoverView = this.I;
                View videoView = model.getFeedPlayerAbility().getVideoView();
                if (musicCoverView != null && videoView != null) {
                    Fragment fragment = model.fragment;
                    Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
                    FeedPlayerContext feedPlayerContext = model.mFeedContext.feedPlayerContext();
                    QContext qContext = getQContext();
                    C1025120cfr feedItemFragment = model.feedItemFragment;
                    Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                    this.P0 = new C1347950l4Y(fragment, musicCoverView, videoView, feedPlayerContext, (FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment), this.g1);
                }
            }
            C1347950l4Y c1347950l4Y = this.P0;
            if (c1347950l4Y != null) {
                Aweme aweme = this.K;
                if (aweme != null && (author = aweme.getAuthor()) != null) {
                    nickname = author.getNickname();
                } else {
                    nickname = null;
                }
                c1347950l4Y.LJFF = nickname;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onBind, mAuthorName = ");
                sb.append(c1347950l4Y.LJFF);
                CrashlyticsWrapper.log(3, "GLPlateAnimation", StringBuilderCache.release(sb));
            }
        }
    }

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        boolean z;
        FeedItemFragmentVM feedItemFragmentVM;
        MutableLiveData<Boolean> mutableLiveDataYk1;
        MutableLiveData<Boolean> mutableLiveDataYk12;
        QLiveData<Set<String>> qLiveData;
        QLiveData<String> qLiveData2;
        QLiveData<String> qLiveData3;
        QLiveData<C1690660tzJ> qLiveData4;
        QLiveData<Boolean> qLiveData5;
        FeedItemFragmentVM feedItemFragmentVM2;
        QLiveData<Boolean> qLiveData6;
        QLiveData<String> qLiveData7;
        QLiveData<String> qLiveData8;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FeedItemFragmentVM feedItemFragmentVM3 = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        this.L = feedItemFragmentVM3;
        if (feedItemFragmentVM3 != null && (qLiveData8 = feedItemFragmentVM3.f10066m) != null) {
            qLiveData8.observe(fragment, this.W);
        }
        FeedItemFragmentVM feedItemFragmentVM4 = this.L;
        if (feedItemFragmentVM4 != null && (qLiveData7 = feedItemFragmentVM4.T4) != null) {
            qLiveData7.observe(fragment, this.f10041X);
        }
        AObjectS165S0100000_28 aObjectS165S0100000_28 = new AObjectS165S0100000_28(this, 50);
        Fragment fragment2 = null;
        if (this.f != null && (feedItemFragmentVM2 = this.L) != null && (qLiveData6 = feedItemFragmentVM2.b) != null && qLiveData6.getValue() != null) {
            z = true;
        } else {
            z = false;
        }
        FeedItemFragmentVM feedItemFragmentVM5 = this.L;
        if (feedItemFragmentVM5 != null && (qLiveData5 = feedItemFragmentVM5.b) != null) {
            qLiveData5.observe(fragment, aObjectS165S0100000_28, z);
        }
        FeedItemFragmentVM feedItemFragmentVM6 = this.L;
        if (feedItemFragmentVM6 != null && (qLiveData4 = feedItemFragmentVM6.L4) != null) {
            qLiveData4.observe(fragment, new AObserverS258S0100000_28(this, 11));
        }
        FeedItemFragmentVM feedItemFragmentVM7 = this.L;
        if (feedItemFragmentVM7 != null && (qLiveData3 = feedItemFragmentVM7.k) != null) {
            qLiveData3.observe(fragment, this.Z);
        }
        FeedItemFragmentVM feedItemFragmentVM8 = this.L;
        if (feedItemFragmentVM8 != null && (qLiveData2 = feedItemFragmentVM8.h) != null) {
            qLiveData2.observe(fragment, this.H0);
        }
        FeedItemFragmentVM feedItemFragmentVM9 = this.L;
        if (feedItemFragmentVM9 != null && (qLiveData = feedItemFragmentVM9.U4) != null) {
            qLiveData.observe(fragment, new AObserverS258S0100000_28(this, 12));
        }
        C1347950l4Y c1347950l4Y = this.P0;
        if (c1347950l4Y != null) {
            FeedItemFragmentVM feedItemFragmentVM10 = this.L;
            VideoItemParams videoItemParams = this.g;
            if (videoItemParams != null) {
                fragment2 = videoItemParams.fragment;
            }
            String mEventType = this.i;
            Intrinsics.checkNotNullExpressionValue(mEventType, "mEventType");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("observeVM, aweme = ");
            sb.append(c1347950l4Y.LJFF);
            C1347950l4Y.LJI(StringBuilderCache.release(sb));
            if (feedItemFragmentVM10 != null) {
                QLiveData<Integer> qLiveData9 = feedItemFragmentVM10.f;
                if (qLiveData9 != null) {
                    qLiveData9.observe(fragment, new AObserverS258S0100000_28(c1347950l4Y, 13));
                }
                QLiveData<Integer> qLiveData10 = feedItemFragmentVM10.e;
                if (qLiveData10 != null) {
                    qLiveData10.observe(fragment, new AObserverS258S0100000_28(c1347950l4Y, 14));
                }
                MutableLiveData<Boolean> mutableLiveData = feedItemFragmentVM10.P6;
                if (mutableLiveData != null) {
                    mutableLiveData.observe(fragment, new C861203Hz(new ALambdaS912S0100000_28(c1347950l4Y, NitaOptAB.OPEN_ALL)));
                }
                QLiveData<Pair<Integer, Integer>> qLiveData11 = feedItemFragmentVM10.N5;
                if (qLiveData11 != null) {
                    qLiveData11.observe(fragment, new AObjectS165S0100000_28(c1347950l4Y, 54));
                }
                MutableLiveData<Boolean> mutableLiveData2 = feedItemFragmentVM10.Q5;
                if (mutableLiveData2 != null) {
                    mutableLiveData2.observe(fragment, new AObjectS165S0100000_28(c1347950l4Y, 55));
                }
            }
            if (ViewLeakFixV3.LIZ()) {
                fragment2 = fragment;
            }
            CleanModeExecutor.INSTANCE.observeHolderClean(fragment2, mEventType, new AObjectS110S1100000_28(c1347950l4Y, mEventType, 0));
            if (feedItemFragmentVM10 != null && (mutableLiveDataYk12 = feedItemFragmentVM10.Yk1()) != null) {
                mutableLiveDataYk12.observe(fragment, new C861203Hz(new ALambdaS912S0100000_28(c1347950l4Y, 128)));
            }
        }
        if (ViewLeakFixV3.LIZ() && (feedItemFragmentVM = this.L) != null && (mutableLiveDataYk1 = feedItemFragmentVM.Yk1()) != null) {
            mutableLiveDataYk1.observe(fragment, new C1649906Ri(new ALambdaS501S0200000_28(this, (FeedMusicCoverPresenterNew) aObjectS165S0100000_28, (Observer<Boolean>) 24)));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter, X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        super.mustBind(qModel, qUIManager);
        EventBusWrapper.register(this);
    }

    public final void LJJLIIIJLJLI(UrlModel coverThumb, Music music) {
        boolean z;
        Music music2;
        UrlModel coverThumb2;
        List<String> urlList;
        Aweme aweme = this.K;
        if (aweme != null && C793202wZ.LIZ && aweme.getOfflineType() > 0 && !NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext()) && (music2 = aweme.getMusic()) != null && (coverThumb2 = music2.getCoverThumb()) != null && (urlList = coverThumb2.getUrlList()) != null && !urlList.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            MusicCoverView musicCoverView = this.I;
            int iDp2px = UnitUtils.dp2px(49.0d);
            int iDp2px2 = UnitUtils.dp2px(49.0d);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(coverThumb));
            lightenImageRequestBuilderLoad.resize(iDp2px, iDp2px2);
            lightenImageRequestBuilderLoad.LJJIZ = true;
            lightenImageRequestBuilderLoad.callerId("offline_mode_avatar_dir");
            lightenImageRequestBuilderLoad.LJJIJ = CacheChoice.CUSTOM;
            lightenImageRequestBuilderLoad.LJJJJI = "offline_mode_avatar_dir";
            lightenImageRequestBuilderLoad.into(musicCoverView);
            lightenImageRequestBuilderLoad.display(null);
        } else {
            Aweme aweme2 = this.K;
            if ((aweme2 == null || aweme2.trendsTopMusic == null) && music != null && music.maskCover == 1) {
                C1347480l3n.LJII(this.I, coverThumb, UnitUtils.dp2px(49.0d), UnitUtils.dp2px(49.0d), this.V);
            } else {
                if (PlayerSettingCenter.isRunPlateAnimationDirectly()) {
                    final C1347950l4Y c1347950l4Y = this.P0;
                    if (c1347950l4Y != null) {
                        final View view = this.f10039J;
                        Intrinsics.checkNotNullParameter(coverThumb, "coverThumb");
                        double d = 49;
                        C1347480l3n.LJII(c1347950l4Y.LIZ, coverThumb, UnitUtils.dp2px(d), UnitUtils.dp2px(d), new DummyImageLoadListener() { // from class: X.0l03
                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onFailed(Throwable th) {
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onCompleted(final Bitmap bitmap) {
                                if (bitmap == null) {
                                    return;
                                }
                                Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
                                final C1347950l4Y c1347950l4Y2 = c1347950l4Y;
                                final View view2 = view;
                                handlerLIZIZ.post(new Runnable() { // from class: X.0l01
                                    public CallbackRunnable _d_p;

                                    /* JADX WARN: Type inference failed for: r0v39, types: [T, android.graphics.drawable.Drawable] */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int iRoundToInt;
                                        Integer numValueOf;
                                        Integer numValueOf2;
                                        Integer numValueOf3;
                                        Integer numValueOf4;
                                        Integer numValueOf5;
                                        MusicCoverView musicCoverView2 = c1347950l4Y2.LIZ;
                                        if (musicCoverView2 != null) {
                                            iRoundToInt = musicCoverView2.getWidth();
                                        } else {
                                            iRoundToInt = 0;
                                        }
                                        Bitmap src = bitmap;
                                        Intrinsics.checkNotNullParameter(src, "src");
                                        if (iRoundToInt <= 0) {
                                            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                        }
                                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(src, iRoundToInt, iRoundToInt, true);
                                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
                                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iRoundToInt, iRoundToInt, Bitmap.Config.ARGB_8888);
                                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                                        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                        Paint paint = new Paint();
                                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
                                        paint.setAntiAlias(true);
                                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                        paint.setShader(new BitmapShader(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, tileMode, tileMode));
                                        float f = iRoundToInt;
                                        float f2 = f / 2.0f;
                                        canvas.drawCircle(f2, f2, f / 2, paint);
                                        c1347950l4Y2.LJIJ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("loadMusicCoverImage done! aweme = ");
                                        sb.append(c1347950l4Y2.LJFF);
                                        sb.append(", origin bitmap size = ");
                                        Bitmap bitmap2 = bitmap;
                                        Integer numValueOf6 = null;
                                        if (bitmap2 != null) {
                                            numValueOf = Integer.valueOf(bitmap2.getWidth());
                                        } else {
                                            numValueOf = null;
                                        }
                                        sb.append(numValueOf);
                                        sb.append('x');
                                        Bitmap bitmap3 = bitmap;
                                        if (bitmap3 != null) {
                                            numValueOf2 = Integer.valueOf(bitmap3.getHeight());
                                        } else {
                                            numValueOf2 = null;
                                        }
                                        sb.append(numValueOf2);
                                        sb.append(", adapted bitmap size = ");
                                        Bitmap bitmap4 = c1347950l4Y2.LJIJ;
                                        if (bitmap4 != null) {
                                            numValueOf3 = Integer.valueOf(bitmap4.getWidth());
                                        } else {
                                            numValueOf3 = null;
                                        }
                                        sb.append(numValueOf3);
                                        sb.append('x');
                                        Bitmap bitmap5 = c1347950l4Y2.LJIJ;
                                        if (bitmap5 != null) {
                                            numValueOf4 = Integer.valueOf(bitmap5.getHeight());
                                        } else {
                                            numValueOf4 = null;
                                        }
                                        sb.append(numValueOf4);
                                        sb.append(", cover view size = ");
                                        MusicCoverView musicCoverView3 = c1347950l4Y2.LIZ;
                                        if (musicCoverView3 != null) {
                                            numValueOf5 = Integer.valueOf(musicCoverView3.getWidth());
                                        } else {
                                            numValueOf5 = null;
                                        }
                                        sb.append(numValueOf5);
                                        sb.append('x');
                                        MusicCoverView musicCoverView4 = c1347950l4Y2.LIZ;
                                        if (musicCoverView4 != null) {
                                            numValueOf6 = Integer.valueOf(musicCoverView4.getHeight());
                                        }
                                        sb.append(numValueOf6);
                                        C1347950l4Y.LJI(StringBuilderCache.release(sb));
                                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                        objectRef.element = C2293861Ejl.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                        final C1347950l4Y c1347950l4Y3 = c1347950l4Y2;
                                        final View view3 = view2;
                                        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0l02
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                MusicCoverView musicCoverView5 = c1347950l4Y3.LIZ;
                                                if (musicCoverView5 != null) {
                                                    musicCoverView5.setImageDrawable(objectRef.element);
                                                }
                                                View view4 = view3;
                                                if (view4 != null) {
                                                    view4.setVisibility(8);
                                                }
                                            }
                                        });
                                    }
                                });
                            }
                        });
                    }
                } else {
                    C1347480l3n.LIZLLL(this.I, coverThumb, UnitUtils.dp2px(49.0d), UnitUtils.dp2px(49.0d));
                }
                getQuery().LJIIJ(R.id.sqk).LJJIJLIJ(8);
            }
        }
        this.f10040O = false;
    }

    public final void LJJLI(Aweme aweme, Music music) {
        UrlModel coverThumb;
        TrendsMusicInfo trendsMusicInfo;
        Integer num;
        MainArchCommon mainArchCommon;
        Aweme aweme2;
        User author;
        UrlModel avatarThumb;
        List<String> urlList;
        List<String> urlList2;
        String str;
        User author2;
        UrlModel avatarThumb2;
        C1347550l3u c1347550l3u = C1347550l3u.LIZ;
        VideoItemParams videoItemParams = this.g;
        c1347550l3u.getClass();
        MusicCoverUnavailableReason musicCoverUnavailableReasonLIZJ = C1347550l3u.LIZJ(videoItemParams);
        boolean zLJFF = C1347550l3u.LJFF(musicCoverUnavailableReasonLIZJ);
        UrlModel avatarThumb3 = null;
        if (!zLJFF && (aweme2 = this.K) != null && (author = aweme2.getAuthor()) != null && (avatarThumb = author.getAvatarThumb()) != null && (urlList = avatarThumb.getUrlList()) != null && !urlList.isEmpty() && (urlList2 = avatarThumb.getUrlList()) != null && (str = urlList2.get(0)) != null && str.length() != 0 && !C1347550l3u.LIZ(this.K) && C1336870kmg.LIZ() && musicCoverUnavailableReasonLIZJ != MusicCoverUnavailableReason.SERVER_POLITICAL_REVIEW_OFFLINE && musicCoverUnavailableReasonLIZJ != MusicCoverUnavailableReason.SERVER_POLITICAL_REVIEW_OFFLINE) {
            if (aweme != null && (author2 = aweme.getAuthor()) != null && (avatarThumb2 = author2.getAvatarThumb()) != null) {
                LJJLIIIJLJLI(avatarThumb2, null);
                return;
            }
            return;
        }
        if (ShootPlayInteractionUIStyle.LIZ().LIZ() && ShootPlayInteractionUIStyle.LIZ().LIZLLL() == 0 && LJJJJLI()) {
            return;
        }
        if (C0SHH.LIZ() && aweme != null && (mainArchCommon = aweme.mainArchCommon) != null && mainArchCommon.musicDetailFailType == MusicCoverUnavailableType.CREATION_MUSIC.getType()) {
            User author3 = aweme.getAuthor();
            if (author3 != null) {
                avatarThumb3 = author3.getAvatarThumb();
            }
            C1347480l3n.LIZLLL(this.I, avatarThumb3, UnitUtils.dp2px(49.0d), UnitUtils.dp2px(49.0d));
            getQuery().LJIIJ(R.id.sqk).LJJIJLIJ(8);
            this.f10040O = false;
            return;
        }
        if (!zLJFF && ABManager.getInstance().getBooleanValue(true, "turntable_show_unusable_when_music_unusable", 31744, false)) {
            getQuery().LJIIJ(R.id.rtj).LIZJ(0.5f);
            LJJLIIIIJ();
            return;
        }
        if (aweme != null && (num = aweme.noSelectedMusic) != null && num.intValue() == 1) {
            LJJLIIIIJ();
            return;
        }
        if (music != null && !music.isVcdNotAuth && ((aweme != null && !C1683800toF.LIZ(aweme)) || C1347480l3n.LJI(aweme, this.P))) {
            Aweme aweme3 = this.K;
            if (((aweme3 == null || (trendsMusicInfo = aweme3.trendsTopMusic) == null || (coverThumb = trendsMusicInfo.coverMedium) == null) && (coverThumb = music.getCoverThumb()) == null) || (C21621719cq.LJIILLIIL(this.K) && music.isOriginalSound())) {
                LJJLIIIIJ();
                return;
            } else {
                LJJLIIIJLJLI(coverThumb, music);
                return;
            }
        }
        LJJLIIIIJ();
    }

    @Override // X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams model) {
        Music music;
        String musicName;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(view, "view");
        VideoItemParams videoItemParams = this.g;
        this.D = videoItemParams.fragment;
        this.E = videoItemParams.LJ();
        C1348200l4x c1348200l4x = C1348200l4x.LIZ;
        Aweme aweme = this.K;
        c1348200l4x.getClass();
        this.P = C1348200l4x.LIZJ(aweme);
        ViewGroup viewGroup = (ViewGroup) getQuery().LJIIJ(R.id.rqu).LJJIJL();
        this.F = viewGroup;
        Music keyClipOrMusic = null;
        if (viewGroup != null && ((Number) RefreshGPUOpt.LIZ.getValue()).intValue() == 1) {
            try {
                final ViewGroup viewGroup2 = (ViewGroup) viewGroup.getParent();
                if (viewGroup2 != null) {
                    boolValueOf = Boolean.valueOf(viewGroup2.getClipChildren());
                } else {
                    boolValueOf = null;
                }
                if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                    ThreadUtils.LIZIZ(new Runnable() { // from class: X.0l4H
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            viewGroup2.setClipChildren(true);
                        }
                    });
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.q.pre.fee27", "trpar4cli1chi1tru1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        getQuery().LJIIJ(R.id.sbh).LJJIJLIJ(8);
        this.Q = new MusicCoverGuideClickBubbleHelper(this.g, view);
        if (this.R) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0l4A
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MusicCoverGuideClickBubbleHelper musicCoverGuideClickBubbleHelper = this.a.Q;
                    if (musicCoverGuideClickBubbleHelper != null) {
                        musicCoverGuideClickBubbleHelper.LIZLLL();
                    }
                    this.a.R = false;
                }
            });
        }
        ViewGroup viewGroup3 = this.F;
        if (viewGroup3 != null) {
            if (SplashAdServices.LIZIZ().LIZIZ(viewGroup3, this.g.getAweme())) {
                this.H = true;
            } else if (this.H) {
                this.H = false;
                SplashAdServices.LIZIZ().LIZLLL(viewGroup3);
            }
        }
        if (this.K != null) {
            getQuery().LJIIJ(R.id.tg4).LJIILIIL(this.G);
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0l49
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FeedMusicCoverPresenterNew feedMusicCoverPresenterNew = this.a;
                    MusicCoverView musicCoverView = feedMusicCoverPresenterNew.I;
                    if (musicCoverView != null) {
                        musicCoverView.setPlaceholderImage(feedMusicCoverPresenterNew.G);
                    }
                }
            });
        }
        InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL = C1ISK.LIZIZ.LJIILIIL();
        if (interfaceC1658650t9gLJIILIIL != null && interfaceC1658650t9gLJIILIIL.LJ(this.K)) {
            getQuery().LJIIJ(R.id.tg4).LJIILIIL(this.G);
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0l48
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FeedMusicCoverPresenterNew feedMusicCoverPresenterNew = this.a;
                    MusicCoverView musicCoverView = feedMusicCoverPresenterNew.I;
                    if (musicCoverView != null) {
                        musicCoverView.setPlaceholderImage(feedMusicCoverPresenterNew.G);
                    }
                }
            });
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
            getQuery().LJIJ(layoutParams);
        }
        final ViewGroup viewGroup4 = this.F;
        if (viewGroup4 != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.07tu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    viewGroup4.setRotation(0.0f);
                }
            });
        }
        Aweme aweme2 = this.K;
        if (aweme2 != null) {
            keyClipOrMusic = aweme2.getKeyClipOrMusic();
        }
        LJJLI(aweme2, keyClipOrMusic);
        MusicCoverView musicCoverView = this.I;
        ViewGroup viewGroup5 = this.F;
        if (musicCoverView != null && viewGroup5 != null) {
            getQuery().LJJ(new ALambdaS553S0200000_28(musicCoverView, this, 43));
        }
        Aweme aweme3 = this.K;
        TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.0l4C
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MusicCoverView musicCoverView2 = this.a.I;
                if (musicCoverView2 != null) {
                    musicCoverView2.setImportantForAccessibility(2);
                }
            }
        });
        if (aweme3 != null && (music = aweme3.getMusic()) != null && (musicName = music.getMusicName()) != null && musicName.length() > 0) {
            AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.rqu);
            String string = getContext().getString(R.string.__res_0x7f115fbf, musicName);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            asyncQueryLJIIJ.LJII(string);
        } else {
            AsyncQuery asyncQueryLJIIJ2 = getQuery().LJIIJ(R.id.rqu);
            String string2 = getContext().getString(R.string.__res_0x7f115fbf, getContext().getResources().getString(R.string.__res_0x7f115f3b));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            asyncQueryLJIIJ2.LJII(string2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on music cover async bind and presenter is ");
        sb.append(hashCode());
        ALog.i("mute_open_douyin", StringBuilderCache.release(sb));
        MuteModeService muteModeService = MuteModeService.LIZIZ;
        if (muteModeService.LIZLLL() && !muteModeService.LJIL()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("music cover invisible when async bind aweme is ");
            sb2.append(this.h.getAid());
            muteModeService.LIZ(StringBuilderCache.release(sb2), new String[]{"a_log"});
            getQuery().LJIIJ(R.id.rqq).LJJIJLIJ(4);
            getQuery().LJIIJ(R.id.sqk).LJJIJLIJ(4);
            getQuery().LJIIJ(R.id.rtj).LJJIJLIJ(4);
        }
        if (((Boolean) MusicCoverAnrDegradeExperiment.LIZ.getValue()).booleanValue()) {
            AnrManager.getInstance().registerListener(this.L0);
        }
        if (ShootPlayInteractionUIStyle.LIZ().LIZ()) {
            if (!LJJJJLI()) {
                getQuery().LJIIJ(R.id.r4j).LJIIL();
                return;
            }
            getQuery().LJIIJ(R.id.r4j).LJJIJLIJ(0);
            getQuery().LJIIJ(R.id.r4l).LJJIII(ShootPlayInteractionUIStyle.LIZ().LIZJ());
            if (ShootPlayInteractionUIStyle.LIZ().LIZLLL() == 0) {
                getQuery().LJIIJ(R.id.tg4).LJIILLIIL();
                getQuery().LJIIJ(R.id.rqq).LJIILLIIL();
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0l1H
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        MusicCoverView musicCoverView2 = this.a.I;
                        if (musicCoverView2 != null) {
                            musicCoverView2.setPlaceholderImage((Drawable) null);
                        }
                    }
                });
            } else {
                if (ShootPlayInteractionUIStyle.LIZ().LIZLLL() != 1) {
                    return;
                }
                getQuery().LJIIJ(R.id.r4i).LJIILIIL(R.drawable.__res_0x7f0812a9);
                getQuery().LJIIJ(R.id.r4k).LJIIL();
            }
        }
    }
}
