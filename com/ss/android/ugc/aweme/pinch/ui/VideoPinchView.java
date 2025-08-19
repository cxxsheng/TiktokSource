package com.ss.android.ugc.aweme.pinch.ui;

import X.C0HHR;
import X.C0XNL;
import X.C1044620dBJ;
import X.C1068910doU;
import X.C1072500duH;
import X.C1072560duN;
import X.C1072620duT;
import X.C1120920fAN;
import X.C1240970iI0;
import X.C14HE;
import X.C1655760t51;
import X.C1658270t94;
import X.C1658820t9x;
import X.C1658870tA2;
import X.C1659080tAN;
import X.C1659470tB0;
import X.C1659760tBT;
import X.C1669350tQw;
import X.C1BS2;
import X.C21629519e6;
import X.C787770UoW;
import X.C920003bv;
import X.InterfaceC1658360t9D;
import X.InterfaceC1658930tA8;
import X.InterfaceC1658950tAA;
import X.InterfaceC1659530tB6;
import Y.AObjectS162S0100000_24;
import Y.AObjectS170S0100000_33;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.RootDrawable;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.back_ground_play.settings.PinchMoreButtonExp;
import com.ss.android.ugc.aweme.back_ground_play.settings.PinchPIPButtonExp;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ChapterSeekBarOptExperiment;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.familiar.feed.api.pinch.model.PinchDetailFeedParam;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.UniCleanModeHelper;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.subtitle.SubtitleAndTranslationExp;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.feed.ui.seekbar.SupportSeekBarFrameLayout;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.pinch.experiment.JXPinchLayoutExitOpt;
import com.ss.android.ugc.aweme.pinch.experiment.JXPinchLayoutOpt;
import com.ss.android.ugc.aweme.pinch.experiment.PinchVideoBottomBarSettings;
import com.ss.android.ugc.aweme.pinch.inner.presenter.PinchButtonBarGroupPresenter;
import com.ss.android.ugc.aweme.pinch.inner.presenter.PinchJXLinearSeekBarPresenter;
import com.ss.android.ugc.aweme.pinch.inner.presenter.PinchSubtitlePresenter;
import com.ss.android.ugc.aweme.pinch.inner.presenter.PinchVideoBelowBarPresenter;
import com.ss.android.ugc.aweme.pinch.inner.presenter.PinchVideoChapterBarPresenter;
import com.ss.android.ugc.aweme.pinch.inner.presenter.PinchVideoScaleRestorePresenter;
import com.ss.android.ugc.aweme.pinch.inner.presenter.PinchViewFeedPresenter;
import com.ss.android.ugc.aweme.pinch.inner.presenter.PinchViewImagePresenter;
import com.ss.android.ugc.aweme.pinch.ui.PinchPIPView;
import com.ss.android.ugc.aweme.pinch.ui.VideoPinchView;
import com.ss.android.ugc.aweme.pinch.util.VideoPinchUtil;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class VideoPinchView extends SupportSeekBarFrameLayout implements WeakHandler.IHandler {
    public static final /* synthetic */ int C = 0;
    public final Lazy A;
    public boolean B;
    public ViewGroup j;
    public ViewGroup k;
    public FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public View f11581m;
    public View n;
    public IPinchViewModel o;
    public InterfaceC1658360t9D p;
    public boolean q;
    public final WeakHandler r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public long f11582t;
    public C1658270t94 u;
    public VideoPinchUtil v;
    public boolean w;
    public boolean x;
    public final View y;
    public final C1072560duN z;

    public final boolean getPausedByStable() {
        return this.B;
    }

    public final boolean LJIJJ() {
        if (getParent() != null && getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final Aweme getAweme() {
        C1658270t94 c1658270t94 = this.u;
        if (c1658270t94 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t94 = null;
        }
        return c1658270t94.LJII;
    }

    public final C1659760tBT getMFeedPIPVM() {
        return (C1659760tBT) this.A.getValue();
    }

    public final void LJIJI() {
        if (!this.q) {
            return;
        }
        InterfaceC1658360t9D interfaceC1658360t9D = this.p;
        if (interfaceC1658360t9D != null) {
            interfaceC1658360t9D.Cf0();
        }
        IPinchViewModel iPinchViewModel = this.o;
        if (iPinchViewModel != null) {
            C1658270t94 c1658270t94 = this.u;
            if (c1658270t94 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
                c1658270t94 = null;
            }
            iPinchViewModel.sk0(c1658270t94.LJII);
        }
    }

    public final boolean LJJIJIIJI() {
        C1658270t94 c1658270t94 = this.u;
        if (c1658270t94 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t94 = null;
        }
        if (Intrinsics.areEqual(c1658270t94.LJIJJ, Boolean.FALSE) || this.w) {
            return false;
        }
        return true;
    }

    public final boolean getCommentFixEnable() {
        C1658270t94 c1658270t94 = this.u;
        if (c1658270t94 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t94 = null;
        }
        return C21629519e6.LJJIFFI(c1658270t94.LJII);
    }

    public final View getMOriginView() {
        C1658270t94 c1658270t94 = this.u;
        if (c1658270t94 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t94 = null;
        }
        Function0<? extends View> function0 = c1658270t94.LJIIIIZZ;
        if (function0 == null) {
            return null;
        }
        return function0.invoke();
    }

    public final void LJIJ() {
        View view;
        ViewGroup.LayoutParams layoutParams;
        this.q = false;
        C1240970iI0 c1240970iI0 = C1240970iI0.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PinchViewModel: ");
        sb.append(this.o);
        sb.append(", ");
        C1658270t94 c1658270t94 = this.u;
        FragmentActivity fragmentActivity = null;
        if (c1658270t94 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t94 = null;
        }
        sb.append(c1658270t94.LJ);
        c1240970iI0.i("VideoPinchView.exit", StringBuilderCache.release(sb));
        IPinchViewModel iPinchViewModel = this.o;
        if (iPinchViewModel != null) {
            iPinchViewModel.MP(false);
        }
        C1658270t94 c1658270t942 = this.u;
        if (c1658270t942 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t942 = null;
        }
        IPinchViewModel iPinchViewModelLIZ = C1072620duT.LIZ(c1658270t942.LIZ, null);
        if (iPinchViewModelLIZ != null) {
            iPinchViewModelLIZ.JI0(null);
        }
        if (C1068910doU.LIZIZ.LIZJ(getContext())) {
            IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
            Context context = getContext();
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            }
            if (iPadMultiScreenDelegate.isMultiSplitScreenOpen(fragmentActivity) && (view = this.n) != null && (layoutParams = view.getLayoutParams()) != null) {
                layoutParams.width = -1;
            }
        }
    }

    public final void LJJIIJZLJL() {
        View viewInvoke;
        Object objCreateFailure;
        C1658870tA2.LIZ = null;
        C1658270t94 c1658270t94 = this.u;
        if (c1658270t94 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t94 = null;
        }
        Function0<? extends View> function0 = c1658270t94.LJIIIIZZ;
        if (function0 != null) {
            viewInvoke = function0.invoke();
        } else {
            viewInvoke = null;
        }
        if (viewInvoke instanceof KeepSurfaceTextureView) {
            try {
                LJJIIZ();
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pin.ui.vid84", "salasbitfocovas", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl);
            }
            Result.m1865boximpl(objCreateFailure);
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new VideoPinchView$saveLastBitmapForCoverAsync$3(this, null), 2, null);
    }

    public final boolean LJJIJ() {
        FragmentActivity fragmentActivity;
        Aweme aweme;
        String str;
        Aweme aweme2;
        String str2;
        Context context = getContext();
        String tabName = null;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity == null) {
            return false;
        }
        if (FollowUpPlaybackSequenceExperiment.LIZIZ()) {
            IPinchViewModel iPinchViewModel = this.o;
            if (iPinchViewModel == null) {
                return false;
            }
            C1658270t94 c1658270t94 = this.u;
            if (c1658270t94 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
                aweme2 = null;
            } else {
                aweme2 = c1658270t94.LJII;
            }
            C1658270t94 c1658270t942 = this.u;
            if (c1658270t942 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
                str2 = null;
            } else {
                str2 = c1658270t942.LJ;
            }
            C1658270t94 c1658270t943 = this.u;
            if (c1658270t943 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            } else {
                FeedParam feedParam = c1658270t943.LJIJI;
                if (feedParam != null) {
                    tabName = feedParam.getTabName();
                }
            }
            return iPinchViewModel.JK(fragmentActivity, aweme2, str2, tabName);
        }
        IPinchViewModel iPinchViewModel2 = this.o;
        if (iPinchViewModel2 == null) {
            return false;
        }
        C1658270t94 c1658270t944 = this.u;
        if (c1658270t944 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            aweme = null;
        } else {
            aweme = c1658270t944.LJII;
        }
        C1658270t94 c1658270t945 = this.u;
        if (c1658270t945 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            str = null;
        } else {
            str = c1658270t945.LJ;
        }
        return iPinchViewModel2.JK(fragmentActivity, aweme, str, null);
    }

    public final boolean getFixEnable() {
        Integer numInvoke;
        PhotosScaleService photosScaleService = PhotosScaleService.INSTANCE;
        C1658270t94 c1658270t94 = this.u;
        C1658270t94 c1658270t942 = null;
        if (c1658270t94 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t94 = null;
        }
        Function0<Integer> function0 = c1658270t94.LJJIJIIJI;
        if (function0 != null) {
            numInvoke = function0.invoke();
        } else {
            numInvoke = null;
        }
        C1658270t94 c1658270t943 = this.u;
        if (c1658270t943 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t943 = null;
        }
        if (photosScaleService.LJIILIIL(numInvoke, c1658270t943.LJ)) {
            C1658270t94 c1658270t944 = this.u;
            if (c1658270t944 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
                c1658270t944 = null;
            }
            if (photosScaleService.LIZ(c1658270t944.LJII)) {
                FamiliarFeedService familiarFeedService = FamiliarFeedService.INSTANCE;
                C1658270t94 c1658270t945 = this.u;
                if (c1658270t945 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
                    c1658270t945 = null;
                }
                String str = c1658270t945.LJ;
                C1658270t94 c1658270t946 = this.u;
                if (c1658270t946 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
                } else {
                    c1658270t942 = c1658270t946;
                }
                if (!familiarFeedService.isFeedMixAggregatedEnabled(str, c1658270t942.LJII)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void LJJIIZ() {
        View viewInvoke;
        SurfaceHolder holder;
        Surface surface;
        long jUptimeMillis = SystemClock.uptimeMillis();
        C1658270t94 c1658270t94 = this.u;
        Bitmap bitmapLIZ = null;
        if (c1658270t94 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t94 = null;
        }
        Function0<? extends View> function0 = c1658270t94.LJIIIIZZ;
        if (function0 != null) {
            viewInvoke = function0.invoke();
        } else {
            viewInvoke = null;
        }
        if (viewInvoke instanceof KeepSurfaceTextureView) {
            C1658870tA2.LIZ = ((TextureView) viewInvoke).getBitmap();
            C1659080tAN.LIZ(System.currentTimeMillis(), "save_bitmap");
            return;
        }
        if (viewInvoke instanceof SurfaceView) {
            SurfaceView surfaceView = (SurfaceView) viewInvoke;
            final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) (surfaceView.getWidth() / 2.0d), (int) (surfaceView.getHeight() / 2.0d), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            if (Build.VERSION.SDK_INT < 24 || (holder = surfaceView.getHolder()) == null || (surface = holder.getSurface()) == null || !surface.isValid()) {
                return;
            }
            PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener = new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.0tA4
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i) {
                    if (i == 0) {
                        C1658870tA2.LIZ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                        C1659080tAN.LIZ(System.currentTimeMillis(), "save_bitmap");
                    }
                }
            };
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "VideoPinchView_saveLastBitmapForCoverSync");
            if (!HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
                Object[] objArr = {surfaceView, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, onPixelCopyFinishedListener, transmitHandler};
                if (!HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/SurfaceView;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
                    extraInfo.setHashTokenValue(1602265891);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            PixelCopy.request(surfaceView, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, onPixelCopyFinishedListener, transmitHandler);
            return;
        }
        if (!(viewInvoke instanceof SmartImageView)) {
            return;
        }
        Drawable drawable = ((ImageView) viewInvoke).getDrawable();
        if (drawable instanceof RootDrawable) {
            bitmapLIZ = C1120920fAN.LJ(viewInvoke);
        } else if (drawable != null && drawable.getIntrinsicWidth() > 0 && drawable.getIntrinsicHeight() > 0) {
            bitmapLIZ = C1120920fAN.LIZ(drawable);
        }
        C1658870tA2.LIZ = bitmapLIZ;
        C1659080tAN.LIZ(System.currentTimeMillis(), "save_bitmap");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" SaveBimap cost ");
        sb.append(SystemClock.uptimeMillis() - jUptimeMillis);
        StringBuilderCache.release(sb);
    }

    public final void LJIIZILJ() {
        FragmentActivity fragmentActivity;
        IPinchViewModel iPinchViewModel;
        String string;
        String string2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        FragmentActivity fragmentActivity2;
        Aweme aweme;
        String str;
        Aweme aweme2;
        String str2;
        int i = 0;
        C1658270t94 c1658270t94 = null;
        tabName = null;
        String tabName = null;
        if (LJJIJ()) {
            C1659080tAN.LIZIZ = System.currentTimeMillis();
            Context context = getContext();
            if ((context instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) context) != null) {
                if (FollowUpPlaybackSequenceExperiment.LIZIZ()) {
                    IPinchViewModel iPinchViewModel2 = this.o;
                    if (iPinchViewModel2 != null) {
                        C1658270t94 c1658270t942 = this.u;
                        if (c1658270t942 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
                            aweme2 = null;
                        } else {
                            aweme2 = c1658270t942.LJII;
                        }
                        C1658270t94 c1658270t943 = this.u;
                        if (c1658270t943 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
                            str2 = null;
                        } else {
                            str2 = c1658270t943.LJ;
                        }
                        C1658270t94 c1658270t944 = this.u;
                        if (c1658270t944 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
                        } else {
                            FeedParam feedParam = c1658270t944.LJIJI;
                            if (feedParam != null) {
                                tabName = feedParam.getTabName();
                            }
                        }
                        if (iPinchViewModel2.JK(fragmentActivity2, aweme2, str2, tabName)) {
                            LJJII(new PinchDetailFeedParam(i));
                            return;
                        }
                        return;
                    }
                    return;
                }
                IPinchViewModel iPinchViewModel3 = this.o;
                if (iPinchViewModel3 == null) {
                    return;
                }
                C1658270t94 c1658270t945 = this.u;
                if (c1658270t945 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
                    aweme = null;
                } else {
                    aweme = c1658270t945.LJII;
                }
                C1658270t94 c1658270t946 = this.u;
                if (c1658270t946 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
                    str = null;
                } else {
                    str = c1658270t946.LJ;
                }
                if (!iPinchViewModel3.JK(fragmentActivity2, aweme, str, null)) {
                    return;
                }
                LJJII(new PinchDetailFeedParam(i));
                return;
            }
            return;
        }
        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
        Context context2 = getContext();
        if (context2 instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context2;
        } else {
            fragmentActivity = null;
        }
        if (iPadMultiScreenDelegate.isMultiSplitScreenOpen(fragmentActivity) && !iPadMultiScreenDelegate.LJJIFFI()) {
            if (getWidth() > 0) {
                View view = this.n;
                if (view != null && (layoutParams2 = view.getLayoutParams()) != null) {
                    int width = getWidth();
                    C1068910doU c1068910doU = C1068910doU.LIZIZ;
                    Context context3 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    layoutParams2.width = width - c1068910doU.LIZ(context3);
                }
            } else {
                View view2 = this.n;
                if (view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
                    int screenWidth = ScreenUtils.getScreenWidth(getContext());
                    C1068910doU c1068910doU2 = C1068910doU.LIZIZ;
                    Context context4 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    layoutParams.width = screenWidth - c1068910doU2.LIZ(context4);
                }
            }
        }
        this.q = true;
        C1240970iI0 c1240970iI0 = C1240970iI0.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterStableView, PinchViewModel: ");
        sb.append(this.o);
        sb.append(", ");
        C1658270t94 c1658270t947 = this.u;
        if (c1658270t947 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t947 = null;
        }
        sb.append(c1658270t947.LJ);
        c1240970iI0.i("VideoPinchView.enter", StringBuilderCache.release(sb));
        IPinchViewModel iPinchViewModel4 = this.o;
        if (iPinchViewModel4 != null) {
            iPinchViewModel4.MP(true);
        }
        C1658270t94 c1658270t948 = this.u;
        if (c1658270t948 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t948 = null;
        }
        IPinchViewModel iPinchViewModelLIZ = C1072620duT.LIZ(c1658270t948.LIZ, null);
        if (iPinchViewModelLIZ != null) {
            C1658270t94 c1658270t949 = this.u;
            if (c1658270t949 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
                c1658270t949 = null;
            }
            iPinchViewModelLIZ.JI0(c1658270t949.LJ);
        }
        View view3 = this.f11581m;
        if (view3 != null) {
            C1044620dBJ.LJJJLL(view3, 0);
        }
        if (this.f11582t == 0) {
            this.f11582t = System.nanoTime();
            C1658820t9x.LIZLLL(System.nanoTime());
        }
        String str3 = UniCleanModeHelper.LIZIZ;
        C1658270t94 c1658270t9410 = this.u;
        if (c1658270t9410 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t9410 = null;
        }
        String str4 = c1658270t9410.LJ;
        C1658270t94 c1658270t9411 = this.u;
        if (c1658270t9411 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t9411 = null;
        }
        String str5 = c1658270t9411.LJIJJLI;
        C1658270t94 c1658270t9412 = this.u;
        if (c1658270t9412 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t9412 = null;
        }
        UniCleanModeHelper.LIZIZ(c1658270t9412.LJII, str4, str5, ProfileManager.VERSION);
        requestFocus();
        VideoPinchUtil videoPinchUtil = this.v;
        if (videoPinchUtil == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pinchUtil");
            videoPinchUtil = null;
        }
        videoPinchUtil.l = true;
        C1658270t94 c1658270t9413 = this.u;
        if (c1658270t9413 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t9413 = null;
        }
        FragmentActivity fragmentActivity3 = c1658270t9413.LIZ;
        if (fragmentActivity3 != null) {
            C1658270t94 c1658270t9414 = this.u;
            if (c1658270t9414 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
                c1658270t9414 = null;
            }
            if (Intrinsics.areEqual("homepage_familiar", c1658270t9414.LJ) && FamiliarTabService.INSTANCE.baseService().LLILZIL()) {
                InterfaceC1658930tA8 interfaceC1658930tA8 = (InterfaceC1658930tA8) C787770UoW.LIZ(fragmentActivity3, InterfaceC1658930tA8.class);
                if (interfaceC1658930tA8 != null) {
                    interfaceC1658930tA8.Z1();
                }
            } else {
                C1658270t94 c1658270t9415 = this.u;
                if (c1658270t9415 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
                    c1658270t9415 = null;
                }
                if (Intrinsics.areEqual("homepage_discovery", c1658270t9415.LJ)) {
                    InterfaceC1658950tAA interfaceC1658950tAA = (InterfaceC1658950tAA) C787770UoW.LIZ(fragmentActivity3, InterfaceC1658950tAA.class);
                    if (interfaceC1658950tAA != null) {
                        interfaceC1658950tAA.Z1();
                    }
                } else {
                    C1BS2 iMFViewPagerAbility = EzHomePage.INSTANCE.getIMFViewPagerAbility();
                    if (iMFViewPagerAbility != null) {
                        iMFViewPagerAbility.Z1();
                    }
                }
            }
        }
        if (C0HHR.LIZIZ(getContext())) {
            if (Build.VERSION.SDK_INT >= 28) {
                Context context5 = getContext();
                if (context5 != null) {
                    string2 = context5.getString(R.string.__res_0x7f112cc9);
                } else {
                    string2 = null;
                }
                setAccessibilityPaneTitle(string2);
            } else {
                Context context6 = getContext();
                if (context6 != null) {
                    string = context6.getString(R.string.__res_0x7f112cc9);
                } else {
                    string = null;
                }
                announceForAccessibility(string);
            }
        }
        C1658270t94 c1658270t9416 = this.u;
        if (c1658270t9416 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
        } else {
            c1658270t94 = c1658270t9416;
        }
        if (C21629519e6.LJJJIL(c1658270t94.LJII) && (iPinchViewModel = this.o) != null) {
            iPinchViewModel.QM(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x022a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL() {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.ui.VideoPinchView.LJIL():void");
    }

    public final void setEnteringActivity(boolean z) {
        this.x = z;
    }

    public final void setPausedByStable(boolean z) {
        this.B = z;
    }

    public final void setRefreshingWhenPinchStart(boolean z) {
        this.w = z;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.seekbar.SupportSeekBarFrameLayout, com.bytedance.highperformanceview.fps.FpsControlFrameLayout, com.bytedance.highperformanceview.hpview.HPFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pin.ui.vid84", "com_ss_android_ugc_aweme_pinch_ui_VideoPinchView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(X.C854520XXj r6) {
        /*
            r5 = this;
            java.lang.String r0 = r6.LIZIZ
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L8d
            java.lang.String r4 = r6.LIZIZ
            if (r4 == 0) goto L10
        Lc:
            r0 = 0
            r5.LJIJJLI(r0, r4)
        L10:
            java.lang.Boolean r1 = r6.LIZ
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r3 = 1
            r2 = 0
            if (r0 == 0) goto L78
            r5.LJJIII(r2)
        L1f:
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r0 = r5.o
            if (r0 == 0) goto L26
            r0.QM(r2)
        L26:
            X.0t51 r0 = X.C1655760t51.LIZIZ
            boolean r0 = r0.LIZJ()
            if (r0 == 0) goto L77
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r0 = r5.o
            if (r0 == 0) goto L35
            r0.y41(r2)
        L35:
            boolean r0 = com.ss.android.ugc.aweme.control.speed.experiment.PinchLongPressHotAreaOptAB.LIZ()
            if (r0 != 0) goto L5e
            java.lang.String r1 = r6.LIZIZ
            java.lang.String r0 = "long_press"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L5e
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r0 = r5.o
            if (r0 == 0) goto L5e
            boolean r0 = r0.Sf0()
            if (r0 != r3) goto L5e
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r2 = r5.o
            if (r2 == 0) goto L5e
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            java.lang.String r0 = "lpp_clean"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2.vq(r0)
        L5e:
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r0 = r5.o
            if (r0 == 0) goto L77
            boolean r0 = r0.Sf0()
            if (r0 != r3) goto L77
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r2 = r5.o
            if (r2 == 0) goto L77
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            java.lang.String r0 = ""
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2.vq(r0)
        L77:
            return
        L78:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L1f
            java.lang.String r0 = "enter_stable_page"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            r1 = r0 ^ 1
            r0 = 2
            LJJIIJ(r5, r1, r0)
            goto L1f
        L8d:
            java.lang.String r4 = "back"
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.ui.VideoPinchView.LJIILLIIL(X.0XXj):void");
    }

    public final void LJJ(String str) {
        String aid;
        boolean z;
        String str2;
        User author;
        String uid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C1658270t94 c1658270t94 = this.u;
        C1658270t94 c1658270t942 = null;
        if (c1658270t94 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t94 = null;
        }
        String str3 = c1658270t94.LJ;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        C1658270t94 c1658270t943 = this.u;
        if (c1658270t943 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t943 = null;
        }
        Aweme aweme = c1658270t943.LJII;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        C1658270t94 c1658270t944 = this.u;
        if (c1658270t944 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
        } else {
            c1658270t942 = c1658270t944;
        }
        Aweme aweme2 = c1658270t942.LJII;
        if (aweme2 != null && (author = aweme2.getAuthor()) != null && (uid = author.getUid()) != null) {
            str4 = uid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str4);
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        IPinchViewModel iPinchViewModel = this.o;
        if (iPinchViewModel != null && iPinchViewModel.Sf0()) {
            z = true;
        } else {
            z = false;
        }
        String str5 = ProfileManager.VERSION;
        if (!z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("pure_zoom", str2);
        IPinchViewModel iPinchViewModel2 = this.o;
        if (iPinchViewModel2 == null || !iPinchViewModel2.Eg1()) {
            str5 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("pinch_zoom", str5);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_screen_video_play", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pinch.ui.VideoPinchView", "com.ss.android.ugc.aweme.pinch.ui.VideoPinchView", "mobVideoPlayEvent", "(Ljava/lang/String;)V", "0");
    }

    public final void LJJIIZI(PinchDetailFeedParam pinchDetailFeedParam) {
        IPlayerManager iPlayerManagerLJIIJ;
        long currentPosition;
        long duration;
        float speed;
        IPlayerManager iPlayerManagerLJIIJ2;
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        IPlayerManager iPlayerManagerLJIIJ3;
        IPlayerManager iPlayerManagerLJIIJ4;
        C1658270t94 c1658270t94 = this.u;
        C1658270t94 c1658270t942 = null;
        if (c1658270t94 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t94 = null;
        }
        FeedPlayerContext feedPlayerContext = c1658270t94.LJIILLIIL;
        if (feedPlayerContext != null) {
            iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ();
        } else {
            iPlayerManagerLJIIJ = null;
        }
        pinchDetailFeedParam.B = iPlayerManagerLJIIJ;
        C1658270t94 c1658270t943 = this.u;
        if (c1658270t943 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t943 = null;
        }
        FeedPlayerContext feedPlayerContext2 = c1658270t943.LJIILLIIL;
        if (feedPlayerContext2 != null && (iPlayerManagerLJIIJ4 = feedPlayerContext2.LJIIJ()) != null) {
            currentPosition = iPlayerManagerLJIIJ4.getCurrentPosition();
        } else {
            currentPosition = 0;
        }
        pinchDetailFeedParam.s = currentPosition;
        C1658270t94 c1658270t944 = this.u;
        if (c1658270t944 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t944 = null;
        }
        FeedPlayerContext feedPlayerContext3 = c1658270t944.LJIILLIIL;
        if (feedPlayerContext3 != null && (iPlayerManagerLJIIJ3 = feedPlayerContext3.LJIIJ()) != null) {
            duration = iPlayerManagerLJIIJ3.getDuration();
        } else {
            duration = 60000;
        }
        pinchDetailFeedParam.f9731t = duration;
        C1658270t94 c1658270t945 = this.u;
        if (c1658270t945 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t945 = null;
        }
        if (Intrinsics.areEqual(c1658270t945.LJIJJLI, "speed_auto")) {
            speed = C1669350tQw.LIZJ;
        } else {
            C1658270t94 c1658270t946 = this.u;
            if (c1658270t946 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            } else {
                c1658270t942 = c1658270t946;
            }
            FeedPlayerContext feedPlayerContext4 = c1658270t942.LJIILLIIL;
            if (feedPlayerContext4 != null && (iPlayerManagerLJIIJ2 = feedPlayerContext4.LJIIJ()) != null && (iSimPlayerLLIIJLIL = iPlayerManagerLJIIJ2.LLIIJLIL()) != null && (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
                speed = videoInfoProvider.getSpeed();
            } else {
                speed = 1.0f;
            }
        }
        pinchDetailFeedParam.u = speed;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Integer numValueOf;
        IPlayerManager iPlayerManagerLJIIJ;
        C1658270t94 c1658270t94 = null;
        if (message != null) {
            numValueOf = Integer.valueOf(message.what);
            if (numValueOf != null && numValueOf.intValue() == 0) {
                IPinchViewModel iPinchViewModel = this.o;
                if (iPinchViewModel != null) {
                    iPinchViewModel.yZ("");
                }
                IPinchViewModel iPinchViewModel2 = this.o;
                if (iPinchViewModel2 != null) {
                    iPinchViewModel2.JT0("click");
                }
                LJIJI();
                return;
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return;
        }
        if (numValueOf.intValue() == 1) {
            IPinchViewModel iPinchViewModel3 = this.o;
            if (iPinchViewModel3 != null) {
                iPinchViewModel3.yZ("click_button");
            }
            IPinchViewModel iPinchViewModel4 = this.o;
            if (iPinchViewModel4 != null) {
                iPinchViewModel4.JT0("click_button");
            }
            C1658270t94 c1658270t942 = this.u;
            if (c1658270t942 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            } else {
                c1658270t94 = c1658270t942;
            }
            FeedPlayerContext feedPlayerContext = c1658270t94.LJIILLIIL;
            if (feedPlayerContext != null && feedPlayerContext.LJIJ() && message.what == 1) {
                IPinchViewModel iPinchViewModel5 = this.o;
                if (iPinchViewModel5 != null && iPinchViewModel5.Sf0()) {
                    LJJ("click_play_button");
                } else {
                    IPinchViewModel iPinchViewModel6 = this.o;
                    if (iPinchViewModel6 != null && iPinchViewModel6.Eg1()) {
                        LJJ("click_button");
                    }
                }
            }
            LJIJI();
            return;
        }
        if (numValueOf == null) {
            return;
        }
        if (numValueOf.intValue() == 2) {
            if (!LJIJJ()) {
                return;
            }
            C1658270t94 c1658270t943 = this.u;
            if (c1658270t943 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
                c1658270t943 = null;
            }
            BaseFeedPlayerView baseFeedPlayerView = c1658270t943.LJIILIIL;
            if (baseFeedPlayerView != null) {
                baseFeedPlayerView.getSurface();
            }
            VideoPinchUtil videoPinchUtil = this.v;
            if (videoPinchUtil == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinchUtil");
                videoPinchUtil = null;
            }
            Surface surfaceLJIL = videoPinchUtil.LJIL(getMOriginView());
            C1658270t94 c1658270t944 = this.u;
            if (c1658270t944 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
                c1658270t944 = null;
            }
            FeedPlayerContext feedPlayerContext2 = c1658270t944.LJIILLIIL;
            if (feedPlayerContext2 != null && (iPlayerManagerLJIIJ = feedPlayerContext2.LJIIJ()) != null) {
                iPlayerManagerLJIIJ.LJIIJ(surfaceLJIL);
            }
            LJJIIJ(this, false, 3);
            return;
        }
        if (numValueOf.intValue() == 3) {
            if (!LJIJJ()) {
                return;
            }
            LJIJJLI(null, "from_full_screen");
            LJJIII(true);
            return;
        }
        if (numValueOf.intValue() != 4) {
            return;
        }
        try {
            IPinchViewModel iPinchViewModel7 = this.o;
            if (iPinchViewModel7 == null) {
                return;
            }
            iPinchViewModel7.io0();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pin.ui.vid84", "hms", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0169 A[PHI: r0
      0x0169: PHI (r0v73 java.lang.String) = (r0v16 java.lang.String), (r0v74 java.lang.String) binds: [B:34:0x0059, B:29:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIFFI(com.ss.android.ugc.aweme.familiar.feed.api.pinch.model.PinchDetailFeedParam r8) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.ui.VideoPinchView.LJJIFFI(com.ss.android.ugc.aweme.familiar.feed.api.pinch.model.PinchDetailFeedParam):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x024b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(final com.ss.android.ugc.aweme.familiar.feed.api.pinch.model.PinchDetailFeedParam r10) {
        /*
            Method dump skipped, instructions count: 589
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.ui.VideoPinchView.LJJII(com.ss.android.ugc.aweme.familiar.feed.api.pinch.model.PinchDetailFeedParam):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x0251  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIII(boolean r9) {
        /*
            Method dump skipped, instructions count: 607
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.ui.VideoPinchView.LJJIII(boolean):void");
    }

    public final void LJIILL(C1658270t94 videoPinchParams, VideoPinchUtil pinchUtil) {
        IPinchViewModel iPinchViewModel;
        String desc;
        String aid;
        IPinchViewModel iPinchViewModel2;
        IPinchViewModel iPinchViewModel3;
        String aid2;
        String aid3;
        IPinchViewModel iPinchViewModel4;
        IFeedDataContext iFeedDataContextFeedDataContext;
        Aweme currentItem;
        Intrinsics.checkNotNullParameter(videoPinchParams, "videoPinchParams");
        Intrinsics.checkNotNullParameter(pinchUtil, "pinchUtil");
        IPinchViewModel iPinchViewModel5 = this.o;
        if ((iPinchViewModel5 != null && iPinchViewModel5.Eg1()) || ((iPinchViewModel = this.o) != null && iPinchViewModel.XA0())) {
            LJIL();
            C1658820t9x.LIZLLL(System.nanoTime());
        } else {
            C1658820t9x.LIZLLL(0L);
            this.f11582t = 0L;
        }
        this.u = videoPinchParams;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindaweme ");
        Aweme aweme = videoPinchParams.LJII;
        if (aweme != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        sb.append(' ');
        Aweme aweme2 = videoPinchParams.LJII;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(' ');
        sb.append(videoPinchParams.LJIJJ);
        StringBuilderCache.release(sb);
        C1658270t94 c1658270t94 = this.u;
        if (c1658270t94 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t94 = null;
        }
        WeakHandler weakHandler = this.r;
        c1658270t94.LIZLLL = weakHandler;
        this.v = pinchUtil;
        QmiHandler.removeMessages2(weakHandler, 2);
        IPinchViewModel iPinchViewModel6 = this.o;
        if (iPinchViewModel6 != null) {
            iPinchViewModel6.yZ("");
        }
        IPinchViewModel iPinchViewModel7 = this.o;
        if (iPinchViewModel7 != null) {
            iPinchViewModel7.JT0("");
        }
        IPinchViewModel iPinchViewModel8 = this.o;
        if (iPinchViewModel8 != null && iPinchViewModel8.cB()) {
            InterfaceC1659530tB6 interfaceC1659530tB6 = videoPinchParams.LJIIZILJ;
            if (interfaceC1659530tB6 != null && (iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext()) != null && (currentItem = iFeedDataContextFeedDataContext.getCurrentItem()) != null) {
                aid2 = currentItem.getAid();
            } else {
                aid2 = null;
            }
            Aweme aweme3 = videoPinchParams.LJII;
            if (aweme3 != null) {
                aid3 = aweme3.getAid();
            } else {
                aid3 = null;
            }
            if (Intrinsics.areEqual(aid2, aid3) && (iPinchViewModel4 = this.o) != null) {
                iPinchViewModel4.B90(videoPinchParams.LJII);
            }
        } else {
            IPinchViewModel iPinchViewModel9 = this.o;
            if (iPinchViewModel9 != null) {
                iPinchViewModel9.B90(videoPinchParams.LJII);
            }
        }
        if (!this.q && (((iPinchViewModel2 = this.o) == null || !iPinchViewModel2.cB()) && (iPinchViewModel3 = this.o) != null)) {
            iPinchViewModel3.nE(null);
        }
        LJIIJ(videoPinchParams, pinchUtil);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        FragmentActivity fragmentActivityTryAsFragmentActivity;
        IPinchViewModel iPinchViewModel;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append(" onKeyDown ");
        sb.append(i);
        ALog.d("VideoPinchView", StringBuilderCache.release(sb));
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        Context context = getContext();
        VideoPinchUtil videoPinchUtil = null;
        if (context != null) {
            fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(context);
        } else {
            fragmentActivityTryAsFragmentActivity = null;
        }
        if (commentServiceLLLL.LJJLJ(fragmentActivityTryAsFragmentActivity)) {
            return true;
        }
        if (i == 4) {
            C1655760t51 c1655760t51 = C1655760t51.LIZIZ;
            C1658270t94 c1658270t94 = this.u;
            if (c1658270t94 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
                c1658270t94 = null;
            }
            if (c1655760t51.LIZIZ(c1658270t94.LJII) && (iPinchViewModel = this.o) != null && iPinchViewModel.Sf0()) {
                IPinchViewModel iPinchViewModel2 = this.o;
                if (iPinchViewModel2 != null) {
                    iPinchViewModel2.vq(TuplesKt.to(Boolean.FALSE, "back"));
                }
            } else {
                LJIJJLI(null, "back");
                if (!getFixEnable() && !getCommentFixEnable()) {
                    LJJIII(false);
                    return true;
                }
                VideoPinchUtil videoPinchUtil2 = this.v;
                if (videoPinchUtil2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pinchUtil");
                } else {
                    videoPinchUtil = videoPinchUtil2;
                }
                videoPinchUtil.LJJIIZ(true);
                IPinchViewModel iPinchViewModel3 = this.o;
                if (iPinchViewModel3 != null) {
                    iPinchViewModel3.nE(Boolean.TRUE);
                    return true;
                }
            }
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void LJIJJLI(Integer num, String exitMethod) {
        String aid;
        int followStatus;
        User author;
        User author2;
        String uid;
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        if (this.f11582t == 0) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C1658270t94 c1658270t94 = this.u;
        C1658270t94 c1658270t942 = null;
        if (c1658270t94 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t94 = null;
        }
        String str = c1658270t94.LJ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        C1658270t94 c1658270t943 = this.u;
        if (c1658270t943 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t943 = null;
        }
        Aweme aweme = c1658270t943.LJII;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        C1658270t94 c1658270t944 = this.u;
        if (c1658270t944 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t944 = null;
        }
        Aweme aweme2 = c1658270t944.LJII;
        if (aweme2 != null && (author2 = aweme2.getAuthor()) != null && (uid = author2.getUid()) != null) {
            str2 = uid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        C1658270t94 c1658270t945 = this.u;
        if (c1658270t945 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t945 = null;
        }
        Aweme aweme3 = c1658270t945.LJII;
        if (aweme3 != null && (author = aweme3.getAuthor()) != null) {
            followStatus = author.getFollowStatus();
        } else {
            followStatus = -2;
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", followStatus);
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        eventMapBuilderNewBuilder.appendParam("duration", timeUnit.toMillis(System.nanoTime() - this.f11582t));
        eventMapBuilderNewBuilder.appendParam("exit_method", exitMethod);
        C1658270t94 c1658270t946 = this.u;
        if (c1658270t946 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t946 = null;
        }
        Aweme aweme4 = c1658270t946.LJII;
        C1658270t94 c1658270t947 = this.u;
        if (c1658270t947 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t947 = null;
        }
        eventMapBuilderNewBuilder.appendParam("content_type", C1658820t9x.LIZIZ(aweme4, c1658270t947));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pinch_zoom_exit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pinch.ui.VideoPinchView", "com.ss.android.ugc.aweme.pinch.ui.VideoPinchView", "mobExitPinchView", "(Ljava/lang/String;Ljava/lang/Integer;)V", "0");
        String str3 = UniCleanModeHelper.LIZIZ;
        C1658270t94 c1658270t948 = this.u;
        if (c1658270t948 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t948 = null;
        }
        String str4 = c1658270t948.LJ;
        C1658270t94 c1658270t949 = this.u;
        if (c1658270t949 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t949 = null;
        }
        String str5 = c1658270t949.LJIJJLI;
        C1658270t94 c1658270t9410 = this.u;
        if (c1658270t9410 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
        } else {
            c1658270t942 = c1658270t9410;
        }
        UniCleanModeHelper.LIZJ(str4, str5, exitMethod, ProfileManager.VERSION, c1658270t942.LJII, timeUnit.toMillis(System.nanoTime() - this.f11582t), num);
        this.f11582t = 0L;
        LJIL();
    }

    public static void LJJIIJ(final VideoPinchView videoPinchView, boolean z, int i) {
        final ViewGroup viewGroup;
        if ((i & 1) != 0) {
            z = true;
        }
        if (videoPinchView.LJIJJ()) {
            ViewParent parent = videoPinchView.getParent();
            C1658270t94 c1658270t94 = null;
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0tA6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, videoPinchView);
                    }
                });
            }
            videoPinchView.z.LJIILLIIL();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(videoPinchView.y, R.id.image_view).setTranslationY(0.0f);
            ViewGroup viewGroup2 = videoPinchView.j;
            if (viewGroup2 != null) {
                viewGroup2.setBackgroundColor(0);
            }
            VideoPinchUtil videoPinchUtil = videoPinchView.v;
            if (videoPinchUtil == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinchUtil");
                videoPinchUtil = null;
            }
            videoPinchUtil.l = false;
            videoPinchView.f11582t = 0L;
            if (z) {
                C1658820t9x.LIZLLL(0L);
            }
            videoPinchView.LJIJ();
            IPinchViewModel iPinchViewModel = videoPinchView.o;
            if (iPinchViewModel != null) {
                iPinchViewModel.B90(null);
            }
            IPinchViewModel iPinchViewModel2 = videoPinchView.o;
            if (iPinchViewModel2 != null) {
                iPinchViewModel2.yZ("");
            }
            IPinchViewModel iPinchViewModel3 = videoPinchView.o;
            if (iPinchViewModel3 != null) {
                iPinchViewModel3.JT0("");
            }
            C1658270t94 c1658270t942 = videoPinchView.u;
            if (c1658270t942 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            } else {
                c1658270t94 = c1658270t942;
            }
            C1659470tB0.LIZ(c1658270t94.LIZ, c1658270t94.LJ, c1658270t94.LJII, c1658270t94.LJIJ, false, "familiar_pinch", null, c1658270t94.LJIIZILJ, null);
            IPinchViewModel iPinchViewModel4 = videoPinchView.o;
            if (iPinchViewModel4 != null) {
                iPinchViewModel4.iw0();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0duN] */
    public VideoPinchView(Context context, C1658270t94 videoPinchParams, VideoPinchUtil pinchUtil) {
        int iLJFF;
        ViewGroup.LayoutParams layoutParams;
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        InterfaceC1658360t9D interfaceC1658360t9D;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Activity activity;
        Intent intent;
        Bundle extras;
        PinchDetailFeedParam pinchDetailFeedParam;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoPinchParams, "videoPinchParams");
        Intrinsics.checkNotNullParameter(pinchUtil, "pinchUtil");
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "VideoPinchView_<init>_mHandler");
        WeakHandler weakHandler2 = weakHandler;
        this.r = weakHandler2;
        this.s = true;
        final View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d10c4, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.y = viewInflate;
        this.z = new C1072500duH(viewInflate) { // from class: X.0duN
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewInflate);
                Intrinsics.checkNotNullParameter(viewInflate, "v");
                this.k.add(new PinchViewImagePresenter(viewInflate));
                this.k.add(new AbstractC1072510duI(viewInflate) { // from class: X.0duO
                    public View k;

                    @Override // X.AbstractC1072510duI
                    public final void LJIIJJI() {
                        Fragment fragment;
                        C1658410t9I c1658410t9I = this.f;
                        if (c1658410t9I != null) {
                            C1658270t94 c1658270t94 = this.b;
                            if (c1658270t94 != null) {
                                fragment = c1658270t94.LIZIZ;
                            } else {
                                fragment = null;
                            }
                            c1658410t9I.c4(fragment, new AObjectS162S0100000_24(this, 118));
                        }
                    }

                    @Override // X.AbstractC1072510duI
                    public final void LJIILJJIL() {
                        View viewInvoke;
                        Function0<? extends View> function0;
                        C1658270t94 c1658270t94 = this.b;
                        if (c1658270t94 != null && (function0 = c1658270t94.LJIIIIZZ) != null) {
                            viewInvoke = function0.invoke();
                        } else {
                            viewInvoke = null;
                        }
                        this.k = viewInvoke;
                    }

                    @Override // X.AbstractC1072510duI
                    public final void LJIILLIIL() {
                        if (this.k instanceof KeepSurfaceTextureView) {
                            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.s5u)).setImageBitmap(null);
                        }
                        C1658410t9I c1658410t9I = this.f;
                        if (c1658410t9I != null) {
                            c1658410t9I.I = false;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewInflate);
                        Intrinsics.checkNotNullParameter(viewInflate, "rootView");
                    }
                });
                this.k.add(new PinchViewFeedPresenter(viewInflate));
                ArrayList<AbstractC1072510duI> arrayList = this.k;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ct8);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                arrayList.add(new PinchButtonBarGroupPresenter(viewInflate, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById));
                if (!PadCommonServiceImpl.LIZJ().isPad()) {
                    ArrayList<AbstractC1072510duI> arrayList2 = this.k;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bvr);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                    arrayList2.add(new PinchVideoBelowBarPresenter(viewInflate, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2));
                }
                if (C1655760t51.LIZIZ.LIZJ()) {
                    ArrayList<AbstractC1072510duI> arrayList3 = this.k;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.p4);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                    arrayList3.add(new PinchVideoScaleRestorePresenter(viewInflate, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3));
                }
                if (ChapterSeekBarOptExperiment.LIZ()) {
                    ArrayList<AbstractC1072510duI> arrayList4 = this.k;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.p3);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                    arrayList4.add(new PinchVideoChapterBarPresenter(viewInflate, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4));
                }
                if (JXPinchLayoutOpt.LIZ()) {
                    ArrayList<AbstractC1072510duI> arrayList5 = this.k;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.xmt);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
                    arrayList5.add(new PinchJXLinearSeekBarPresenter(viewInflate, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5));
                }
                if (SubtitleAndTranslationExp.LIZIZ()) {
                    ArrayList<AbstractC1072510duI> arrayList6 = this.k;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tet);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
                    arrayList6.add(new PinchSubtitlePresenter(viewInflate, (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6));
                }
                if (((Boolean) PinchMoreButtonExp.LIZIZ.getValue()).booleanValue()) {
                    if (PinchVideoBottomBarSettings.LIZ()) {
                        ArrayList<AbstractC1072510duI> arrayList7 = this.k;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.v_z_res_0x7f0a91f5);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
                        arrayList7.add(new C1072540duL(viewInflate, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7));
                        return;
                    }
                    return;
                }
                if (!PinchPIPButtonExp.LIZ() || !PinchVideoBottomBarSettings.LIZ()) {
                    return;
                }
                ArrayList<AbstractC1072510duI> arrayList8 = this.k;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.v_3_res_0x7f0a91f9);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
                arrayList8.add(new C1072530duK(viewInflate, (PinchPIPView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8));
            }
        };
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(context, 892));
        this.u = videoPinchParams;
        videoPinchParams.LIZLLL = weakHandler2;
        this.v = pinchUtil;
        this.j = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.container);
        this.l = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dvn);
        this.k = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.td5);
        this.f11581m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.a_p_res_0x7f0a0ca9);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ct8);
        Context context2 = getContext();
        if ((context2 instanceof FragmentActivity) && (activity = (Activity) context2) != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null && (pinchDetailFeedParam = (PinchDetailFeedParam) extras.getParcelable("pinch_detail_param")) != null) {
            int i = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            Boolean boolValueOf = Boolean.valueOf(pinchDetailFeedParam.n);
            c14he.getClass();
            iLJFF = C14HE.LJI(boolValueOf);
        } else {
            int i2 = C14HE.LJIIL;
            C14HE c14he2 = C920003bv.LIZ;
            Context context3 = getContext();
            c14he2.getClass();
            iLJFF = C14HE.LJFF(context3);
        }
        FrameLayout frameLayout = this.l;
        if (frameLayout != null) {
            layoutParams = frameLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.bottomMargin = iLJFF;
            FrameLayout frameLayout2 = this.l;
            if (frameLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, marginLayoutParams);
            }
        }
        View view = this.n;
        if (view != null) {
            C1044620dBJ.LJJJLL(view, iLJFF);
        }
        FrameLayout frameLayout3 = this.l;
        if (frameLayout3 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout3, new View.OnTouchListener() { // from class: X.0tA9
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return false;
                }
            });
        }
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        C1658270t94 c1658270t94 = this.u;
        if (c1658270t94 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t94 = null;
        }
        FragmentActivity fragmentActivity = c1658270t94.LIZ;
        C1658270t94 c1658270t942 = this.u;
        if (c1658270t942 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t942 = null;
        }
        this.o = feedPinchService.getPinchViewModel(fragmentActivity, c1658270t942.LJ);
        C1658270t94 c1658270t943 = this.u;
        if (c1658270t943 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
            c1658270t943 = null;
        }
        this.p = feedPinchService.getPinchItemViewModel(c1658270t943.LIZIZ);
        IPinchViewModel iPinchViewModel = this.o;
        if (iPinchViewModel != null) {
            C1658270t94 c1658270t944 = this.u;
            if (c1658270t944 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
                c1658270t944 = null;
            }
            iPinchViewModel.TI0(c1658270t944.LIZIZ, new AObjectS170S0100000_33(this, 359));
        }
        IPinchViewModel iPinchViewModel2 = this.o;
        if (iPinchViewModel2 != null) {
            iPinchViewModel2.nE(null);
        }
        IPinchViewModel iPinchViewModel3 = this.o;
        if (iPinchViewModel3 != null) {
            C1658270t94 c1658270t945 = this.u;
            if (c1658270t945 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
                c1658270t945 = null;
            }
            iPinchViewModel3.cE0(c1658270t945.LIZIZ, new AObjectS170S0100000_33(this, 360));
        }
        if (((Number) JXPinchLayoutExitOpt.LIZ.getValue()).intValue() == 1 && (interfaceC1658360t9D = this.p) != null) {
            C1658270t94 c1658270t946 = this.u;
            if (c1658270t946 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
                c1658270t946 = null;
            }
            interfaceC1658360t9D.yw(c1658270t946.LIZIZ, new AObjectS170S0100000_33(this, 361));
        }
        InterfaceC1658360t9D interfaceC1658360t9D2 = this.p;
        if (interfaceC1658360t9D2 != null) {
            C1658270t94 c1658270t947 = this.u;
            if (c1658270t947 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
                c1658270t947 = null;
            }
            interfaceC1658360t9D2.UD(c1658270t947.LIZIZ, new AObjectS170S0100000_33(this, 362));
        }
        InterfaceC1658360t9D interfaceC1658360t9D3 = this.p;
        if (interfaceC1658360t9D3 != null) {
            C1658270t94 c1658270t948 = this.u;
            if (c1658270t948 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
                c1658270t948 = null;
            }
            interfaceC1658360t9D3.A90(c1658270t948.LIZIZ, new AObjectS170S0100000_33(this, 363));
        }
        InterfaceC1658360t9D interfaceC1658360t9D4 = this.p;
        if (interfaceC1658360t9D4 != null) {
            C1658270t94 c1658270t949 = this.u;
            if (c1658270t949 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoPinchParams");
                c1658270t949 = null;
            }
            interfaceC1658360t9D4.p31(c1658270t949.LIZIZ);
        }
        Context context4 = getContext();
        if ((context4 instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context4) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0tA3
                public boolean a;

                @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                public final void onPause() {
                    this.a = true;
                }

                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_RESUME) {
                        onResume();
                    } else if (event == Lifecycle.Event.ON_PAUSE) {
                        onPause();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                public final void onResume() {
                    this.b.setEnteringActivity(false);
                    if (this.a) {
                        VideoPinchView videoPinchView = this.b;
                        if (videoPinchView.q) {
                            videoPinchView.z.LJIILL();
                        }
                    }
                    this.a = false;
                }
            });
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
    }
}
