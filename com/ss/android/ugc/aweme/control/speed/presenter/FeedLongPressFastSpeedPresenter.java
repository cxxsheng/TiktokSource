package com.ss.android.ugc.aweme.control.speed.presenter;

import X.C1025120cfr;
import X.C1072590duQ;
import X.C1075890dzk;
import X.C1240980iI1;
import X.C1328480kZ9;
import X.C1655810t56;
import X.C1656370t60;
import X.C1658270t94;
import X.C1658820t9x;
import X.C1669300tQr;
import X.C1669330tQu;
import X.C1669350tQw;
import X.C1669360tQx;
import X.C1669400tR1;
import X.C1669410tR2;
import X.C1669500tRB;
import X.C1690660tzJ;
import X.C1972707hK;
import X.C21629519e6;
import X.C509140JrB;
import X.C818380Vwn;
import X.C882420Ycn;
import X.InterfaceC1659530tB6;
import X.InterfaceC1669340tQv;
import X.InterfaceC1669370tQy;
import X.InterfaceC2195308c8;
import X.InterfaceC861103Hy;
import X.RunnableC1669250tQm;
import Y.AObjectS170S0100000_33;
import Y.AObserverS259S0100000_29;
import Y.AObserverS263S0100000_33;
import Y.ATListenerS639S0100000_33;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.VideoViewHolderRootView;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.control.speed.experiment.FeedLongPressRenderStartStatusFix;
import com.ss.android.ugc.aweme.control.speed.experiment.PinchLongPressHotAreaOptAB;
import com.ss.android.ugc.aweme.control.speed.presenter.FeedLongPressFastSpeedPresenter;
import com.ss.android.ugc.aweme.control.speed.util.LongPressLockSpeedHelper;
import com.ss.android.ugc.aweme.control.speed.util.PinchLongPressHotAreaOptHelper;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.familiar.feed.speed.LongPressFastSpeedLockOrientation;
import com.ss.android.ugc.aweme.familiar.feed.speed.LongPressFastSpeedModeSource;
import com.ss.android.ugc.aweme.feed.long_press.play_control_modal.ab.LongPressPlayControlModalFastSpeedUpThresholdExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomProgressPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.settings.SplashAdClickEventSettings;
import com.ss.android.ugc.aweme.feed.subtitle.SubtitleAndTranslationExp;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class FeedLongPressFastSpeedPresenter extends C818380Vwn {
    public C1656370t60 B;
    public IFeedSlidesPhotosVM C;
    public C1669300tQr D;
    public boolean F;

    /* renamed from: m, reason: collision with root package name */
    public final View f9282m;
    public C1669400tR1 n;
    public float q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public float f9283t;
    public float u;
    public float v;
    public C1656370t60 z;
    public float o = 1.0f;
    public int p = -1;
    public float w = -1.0f;
    public long x = -1;
    public final C1669360tQx y = new FeedBottomProgressPresenter() { // from class: X.0tQx
        @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomProgressPresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
        public final void LJJJJJL(QModel qModel) {
        }
    };
    public String A = "";
    public final C1669330tQu E = new C1669330tQu(this);
    public final Lazy G = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 198));
    public final Lazy H = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, CameraPositionSearchWaitTime.DEFAULT));
    public final RunnableC1669250tQm I = new Runnable() { // from class: X.0tQm
        public CallbackRunnable _d_p;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:124:0x0245  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0098  */
        /* JADX WARN: Removed duplicated region for block: B:285:0x0583  */
        /* JADX WARN: Removed duplicated region for block: B:303:0x0610  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00c3  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x0186  */
        /* JADX WARN: Type inference failed for: r8v11, types: [X.0tQo, java.lang.Runnable] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 1799
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1669250tQm.run():void");
        }
    };

    /* renamed from: J, reason: collision with root package name */
    public final ATListenerS639S0100000_33 f9281J = new ATListenerS639S0100000_33(this, 2);

    @Override // X.C818380Vwn
    public final void unBind() {
        unbind();
    }

    public final void V() {
        InterfaceC1669370tQy interfaceC1669370tQy;
        Worker.cancelMain(this.I);
        C1669300tQr c1669300tQr = this.D;
        if (c1669300tQr != null && (interfaceC1669370tQy = c1669300tQr.LIZIZ) != null) {
            interfaceC1669370tQy.LIZ();
        }
    }

    public final C1658270t94 c0() {
        FeedPlayerContext feedPlayerContext;
        C1658270t94 c1658270t94 = new C1658270t94();
        c1658270t94.LJII = this.j;
        c1658270t94.LJ = this.h;
        c1658270t94.LJJIIJ = this.videoItemParams.LJJJLIIL();
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.videoItemParams.mFeedContext;
        if (interfaceC1659530tB6 != null) {
            feedPlayerContext = interfaceC1659530tB6.feedPlayerContext();
        } else {
            feedPlayerContext = null;
        }
        c1658270t94.LJIILLIIL = feedPlayerContext;
        c1658270t94.LJIIIIZZ = new ALambdaS860S0100000_29(this, 230);
        return c1658270t94;
    }

    @Override // X.C818380Vwn, X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        super.mustUnbind();
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            C1669330tQu c1669330tQu = this.E;
            C1025120cfr feedItemFragment = videoItemParams.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            c1669330tQu.getClass();
            if (c1669330tQu.LIZ.getValue() != null && feedItemFragment.isAdded() && feedItemFragment.getActivity() != null) {
                C1328480kZ9.LIZ(feedItemFragment).LIZ((Class) c1669330tQu.LIZIZ.getValue());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W() {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.control.speed.presenter.FeedLongPressFastSpeedPresenter.W():void");
    }

    public final boolean X(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.f9282m;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
            Rect rect = new Rect();
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getGlobalVisibleRect(rect);
            return rect.contains((int) this.s, (int) this.f9283t);
        }
        return false;
    }

    public final void d0(MotionEvent event) {
        if (C1669350tQw.LIZ) {
            LongPressLockSpeedHelper longPressLockSpeedHelper = (LongPressLockSpeedHelper) this.G.getValue();
            longPressLockSpeedHelper.getClass();
            Intrinsics.checkNotNullParameter(event, "event");
            InterfaceC1669340tQv interfaceC1669340tQv = longPressLockSpeedHelper.LIZJ;
            if (interfaceC1669340tQv != null) {
                if (event.getActionMasked() == 1 || event.getActionMasked() == 3) {
                    longPressLockSpeedHelper.LIZ(false);
                }
                if (interfaceC1669340tQv.LIZ(event)) {
                    longPressLockSpeedHelper.LIZ(true);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0tQm] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0tQx] */
    public FeedLongPressFastSpeedPresenter(View view) {
        this.f9282m = view;
    }

    public final boolean Y(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.f9282m;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return false;
        }
        Rect rect = new Rect();
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getGlobalVisibleRect(rect);
        if (rect.width() == 0 || rect.height() == 0) {
            return false;
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        rect.left -= iRoundToInt;
        rect.right += iRoundToInt;
        rect.top -= iRoundToInt2;
        rect.bottom += iRoundToInt2;
        return rect.contains((int) this.s, (int) this.f9283t);
    }

    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        FragmentActivity activity;
        View rootView;
        View rootView2;
        String aid;
        Aweme aweme;
        InterfaceC2195308c8 interfaceC2195308c8;
        VideoViewHolderRootView videoViewHolderRootView;
        InterfaceC2195308c8 interfaceC2195308c82;
        Fragment fragment;
        InterfaceC1669340tQv interfaceC1669340tQv = null;
        if (videoItemParams != null && (fragment = videoItemParams.fragment) != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        this.z = C1072590duQ.LIZ(activity, this.h);
        if (this.a != null) {
            this.w = ViewConfiguration.get(r0).getScaledTouchSlop();
        }
        if (videoItemParams != null && (interfaceC2195308c82 = videoItemParams.mFeedUGView) != null) {
            rootView = interfaceC2195308c82.getRootView();
        } else {
            rootView = null;
        }
        if ((rootView instanceof VideoViewHolderRootView) && (videoViewHolderRootView = (VideoViewHolderRootView) rootView) != null) {
            videoViewHolderRootView.setLongPressFastSpeedListener(this.f9281J);
            long jNanoTime = System.nanoTime() - System.nanoTime();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("interceptSystemBackGesture coast ");
            sb.append(jNanoTime);
            StringBuilderCache.release(sb);
        } else {
            C1240980iI1 c1240980iI1 = C1240980iI1.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Incorrect RootView: ");
            if (videoItemParams != null && (interfaceC2195308c8 = videoItemParams.mFeedUGView) != null) {
                rootView2 = interfaceC2195308c8.getRootView();
            } else {
                rootView2 = null;
            }
            sb2.append(rootView2);
            sb2.append(", aid: ");
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb2.append(aid);
            c1240980iI1.i("bind", StringBuilderCache.release(sb2));
        }
        bind(videoItemParams, getView(), getQContext().getUiManager());
        final LongPressLockSpeedHelper longPressLockSpeedHelper = (LongPressLockSpeedHelper) this.G.getValue();
        longPressLockSpeedHelper.getClass();
        if (C1669500tRB.LIZ(longPressLockSpeedHelper.LIZ.getAweme(), longPressLockSpeedHelper.LIZ.getEventType()) && (interfaceC1669340tQv = longPressLockSpeedHelper.LIZJ) == null) {
            interfaceC1669340tQv = new InterfaceC1669340tQv() { // from class: X.0tQn
                public final int LIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 250, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                public final float LIZIZ = 2.0f;
                public float LIZJ = -1.0f;
                public boolean LIZLLL;
                public boolean LJ;

                @Override // X.InterfaceC1669340tQv
                public final boolean LIZ(MotionEvent event) throws Resources.NotFoundException {
                    NextLiveData<C1990007k7> nextLiveData;
                    Context context;
                    InterfaceC1669370tQy interfaceC1669370tQy;
                    NextLiveData<C1990007k7> nextLiveData2;
                    InterfaceC1669370tQy interfaceC1669370tQy2;
                    NextLiveData<C1990007k7> nextLiveData3;
                    Intrinsics.checkNotNullParameter(event, "event");
                    int actionMasked = event.getActionMasked();
                    if (actionMasked != 1) {
                        if (actionMasked != 2) {
                            return false;
                        }
                        if (!this.LJ && LIZJ(event, this)) {
                            this.LJ = true;
                            C1669400tR1 c1669400tR1Invoke = longPressLockSpeedHelper.LIZIZ.invoke();
                            if (c1669400tR1Invoke != null) {
                                c1669400tR1Invoke.LJIIJ(true);
                            }
                            C1669400tR1 c1669400tR1Invoke2 = longPressLockSpeedHelper.LIZIZ.invoke();
                            if (c1669400tR1Invoke2 != null) {
                                c1669400tR1Invoke2.performHapticFeedback(0, 1);
                            }
                            LongPressLockSpeedHelper longPressLockSpeedHelper2 = longPressLockSpeedHelper;
                            longPressLockSpeedHelper2.getClass();
                            LongPressLockSpeedHelper.LJIIIZ = false;
                            C1669400tR1 c1669400tR1Invoke3 = longPressLockSpeedHelper2.LIZIZ.invoke();
                            if (c1669400tR1Invoke3 != null) {
                                c1669400tR1Invoke3.LJ(false);
                            }
                        } else if (this.LJ && !LIZJ(event, this)) {
                            this.LJ = false;
                            C1669400tR1 c1669400tR1Invoke4 = longPressLockSpeedHelper.LIZIZ.invoke();
                            if (c1669400tR1Invoke4 != null) {
                                c1669400tR1Invoke4.LJIIJ(false);
                            }
                        }
                        return LIZJ(event, this);
                    }
                    LongPressLockSpeedHelper longPressLockSpeedHelper3 = longPressLockSpeedHelper;
                    longPressLockSpeedHelper3.getClass();
                    LongPressLockSpeedHelper.LJIIIZ = false;
                    C1669400tR1 c1669400tR1Invoke5 = longPressLockSpeedHelper3.LIZIZ.invoke();
                    if (c1669400tR1Invoke5 != null) {
                        c1669400tR1Invoke5.LJ(true);
                    }
                    String str = "";
                    if (LIZJ(event, this)) {
                        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        C1669400tR1 c1669400tR1Invoke6 = longPressLockSpeedHelper.LIZIZ.invoke();
                        if (c1669400tR1Invoke6 != null) {
                            context = c1669400tR1Invoke6.getContext();
                        } else {
                            context = null;
                        }
                        if (this.LIZLLL) {
                            C1656390t62 c1656390t62 = (C1656390t62) longPressLockSpeedHelper.LJFF.getValue();
                            if (c1656390t62 != null && (nextLiveData3 = c1656390t62.g) != null) {
                                String eventType = longPressLockSpeedHelper.LIZ.getEventType();
                                if (eventType != null) {
                                    str = eventType;
                                }
                                nextLiveData3.setValue(new C1990007k7(str, 2));
                            }
                            C1669300tQr c1669300tQr = longPressLockSpeedHelper.LJ;
                            if (c1669300tQr != null && (interfaceC1669370tQy2 = c1669300tQr.LIZIZ) != null) {
                                interfaceC1669370tQy2.LIZIZ(false);
                            }
                            if (context != null) {
                                DuxToast.showText(context, context.getString(R.string.__res_0x7f112e1c), 48, 0, iRoundToInt);
                            }
                        } else {
                            C1656390t62 c1656390t622 = (C1656390t62) longPressLockSpeedHelper.LJFF.getValue();
                            if (c1656390t622 != null && (nextLiveData2 = c1656390t622.g) != null) {
                                String eventType2 = longPressLockSpeedHelper.LIZ.getEventType();
                                if (eventType2 != null) {
                                    str = eventType2;
                                }
                                nextLiveData2.setValue(new C1990007k7(str, 1));
                            }
                            C1669300tQr c1669300tQr2 = longPressLockSpeedHelper.LJ;
                            if (c1669300tQr2 != null && (interfaceC1669370tQy = c1669300tQr2.LIZIZ) != null) {
                                interfaceC1669370tQy.LIZIZ(true);
                            }
                            if (context != null) {
                                DuxToast.showText(context, context.getString(R.string.__res_0x7f112e15), 48, 0, iRoundToInt);
                                return false;
                            }
                        }
                    } else {
                        C1656390t62 c1656390t623 = (C1656390t62) longPressLockSpeedHelper.LJFF.getValue();
                        if (c1656390t623 != null && (nextLiveData = c1656390t623.g) != null) {
                            String eventType3 = longPressLockSpeedHelper.LIZ.getEventType();
                            if (eventType3 != null) {
                                str = eventType3;
                            }
                            nextLiveData.setValue(new C1990007k7(str, 0));
                            return false;
                        }
                    }
                    return false;
                }

                public static final boolean LIZJ(MotionEvent motionEvent, C1669260tQn c1669260tQn) {
                    int i = C1669290tQq.LIZ[FeedPinchService.INSTANCE.getSpeedService().LJIIL().ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            if (motionEvent.getRawY() < c1669260tQn.LIZJ) {
                                return false;
                            }
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else if (motionEvent.getRawY() > c1669260tQn.LIZJ) {
                        return false;
                    }
                    return true;
                }

                @Override // X.InterfaceC1669340tQv
                public final void LIZIZ(Context context, float f) {
                    float speed;
                    int iIntValue;
                    float f2;
                    ISimPlayer.IVideoInfoProvider videoInfoProvider;
                    Intrinsics.checkNotNullParameter(context, "context");
                    boolean z = false;
                    this.LJ = false;
                    C1690690tzM.LIZJ().getClass();
                    ISimPlayer iSimPlayerLJI = DPlayerFeedUtilsKt.LJI();
                    if (iSimPlayerLJI != null && (videoInfoProvider = iSimPlayerLJI.getVideoInfoProvider()) != null) {
                        speed = videoInfoProvider.getSpeed();
                    } else {
                        speed = 1.0f;
                    }
                    if (speed == this.LIZIZ) {
                        z = true;
                    }
                    this.LIZLLL = z;
                    C1656390t62 c1656390t62 = (C1656390t62) longPressLockSpeedHelper.LJFF.getValue();
                    if (c1656390t62 != null) {
                        c1656390t62.f = this.LIZLLL;
                    }
                    FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
                    LongPressFastSpeedLockOrientation longPressFastSpeedLockOrientationLJIIL = feedPinchService.getSpeedService().LJIIL();
                    int[] iArr = C1669290tQq.LIZ;
                    int i = iArr[longPressFastSpeedLockOrientationLJIIL.ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            iIntValue = this.LIZ;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        iIntValue = ((Number) LongPressPlayControlModalFastSpeedUpThresholdExp.LIZ.getValue()).intValue();
                    }
                    int i2 = iArr[feedPinchService.getSpeedService().LJIIL().ordinal()];
                    if (i2 != 1) {
                        if (i2 == 2) {
                            f2 = f + iIntValue;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        f2 = f - iIntValue;
                    }
                    this.LIZJ = f2;
                }
            };
        }
        longPressLockSpeedHelper.LIZJ = interfaceC1669340tQv;
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        boolean z;
        QLiveData<Configuration> qLiveData;
        QLiveData<Boolean> qLiveData2;
        QLiveData<Boolean> qLiveData3;
        QLiveData<C1690660tzJ> qLiveData4;
        QLiveData<String> qLiveData5;
        QLiveData<Integer> qLiveData6;
        QLiveData<Boolean> qLiveData7;
        QLiveData<String> qLiveData8;
        QLiveData<String> qLiveData9;
        String aid;
        String value;
        QLiveData<String> qLiveData10;
        Aweme aweme;
        QArchLiveData<C1075890dzk> qArchLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        this.B = C1072590duQ.LIZ(fragment.getActivity(), this.h);
        this.C = PhotosService.LIZIZ.getFeedSlidesPhotosVM(fragment);
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qArchLiveData = c1655810t56.s) != null) {
            qArchLiveData.observe(fragment, new C509140JrB(new ALambdaS913S0100000_29(this, 291)));
        }
        FragmentActivity activity = null;
        if (((Boolean) FeedLongPressRenderStartStatusFix.LIZ.getValue()).booleanValue()) {
            VideoItemParams videoItemParams = this.d;
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            FeedItemFragmentVM feedItemFragmentVM = this.e;
            if (feedItemFragmentVM != null && (qLiveData10 = feedItemFragmentVM.k) != null) {
                value = qLiveData10.getValue();
            } else {
                value = null;
            }
            if (TextUtils.equals(aid, value)) {
                this.F = true;
            }
        }
        VideoItemParams videoItemParams2 = this.videoItemParams;
        boolean z2 = false;
        if (videoItemParams2 != null && videoItemParams2.LLIIII()) {
            z = true;
        } else {
            z = false;
        }
        C1240980iI1 c1240980iI1 = C1240980iI1.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("longPressRunnable-");
        sb.append(this.videoItemParams.getEventType());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("observe renderFirstFrame, isSticky = ");
        sb2.append(z);
        sb2.append(", already notify = ");
        FeedItemFragmentVM feedItemFragmentVM2 = this.e;
        if (feedItemFragmentVM2 != null && (qLiveData9 = feedItemFragmentVM2.k) != null && qLiveData9.getValue() != null) {
            z2 = true;
        }
        sb2.append(z2);
        sb2.append(", mHasRenderFirstFrame = ");
        sb2.append(this.F);
        c1240980iI1.i(strRelease, StringBuilderCache.release(sb2));
        if (z) {
            this.F = true;
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.e;
        if (feedItemFragmentVM3 != null && (qLiveData8 = feedItemFragmentVM3.k) != null) {
            qLiveData8.observe(fragment, new AObserverS259S0100000_29(this, 63));
        }
        FeedItemFragmentVM feedItemFragmentVM4 = this.e;
        if (feedItemFragmentVM4 != null && (qLiveData7 = feedItemFragmentVM4.v5) != null) {
            qLiveData7.observe(fragment, new AObserverS259S0100000_29(this, 64));
        }
        FeedItemFragmentVM feedItemFragmentVM5 = this.e;
        if (feedItemFragmentVM5 != null && (qLiveData6 = feedItemFragmentVM5.Q) != null) {
            qLiveData6.observe(fragment, new AObserverS259S0100000_29(this, 65));
        }
        FeedItemFragmentVM feedItemFragmentVM6 = this.e;
        if (feedItemFragmentVM6 != null && (qLiveData5 = feedItemFragmentVM6.h) != null) {
            qLiveData5.observe(fragment, new AObserverS259S0100000_29(this, 66));
        }
        FeedItemFragmentVM feedItemFragmentVM7 = this.e;
        if (feedItemFragmentVM7 != null && (qLiveData4 = feedItemFragmentVM7.K4) != null) {
            qLiveData4.observe(fragment, new AObserverS263S0100000_33(this, 87));
        }
        FeedItemFragmentVM feedItemFragmentVM8 = this.e;
        if (feedItemFragmentVM8 != null && (qLiveData3 = feedItemFragmentVM8.b) != null) {
            qLiveData3.observe(fragment, new AObserverS259S0100000_29(this, 67));
        }
        FeedItemFragmentVM feedItemFragmentVM9 = this.e;
        if (feedItemFragmentVM9 != null && (qLiveData2 = feedItemFragmentVM9.S5) != null) {
            qLiveData2.observe(fragment, new AObserverS259S0100000_29(this, 68));
        }
        FeedItemFragmentVM feedItemFragmentVM10 = this.e;
        if (feedItemFragmentVM10 != null && (qLiveData = feedItemFragmentVM10.S4) != null) {
            qLiveData.observe(fragment, new Observer() { // from class: X.0UjH
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    ScreenUtils.clearScreenCache();
                }
            });
        }
        if (PinchLongPressHotAreaOptAB.LIZ()) {
            PinchLongPressHotAreaOptHelper pinchLongPressHotAreaOptHelper = (PinchLongPressHotAreaOptHelper) this.H.getValue();
            pinchLongPressHotAreaOptHelper.getClass();
            IPinchViewModel iPinchViewModel = (IPinchViewModel) pinchLongPressHotAreaOptHelper.LIZJ.getValue();
            if (iPinchViewModel != null) {
                iPinchViewModel.V30(fragment, new AObjectS170S0100000_33(pinchLongPressHotAreaOptHelper, 129));
            }
        }
        if (SubtitleAndTranslationExp.LIZIZ()) {
            FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
            Fragment fragment2 = this.c;
            if (fragment2 != null) {
                activity = fragment2.getActivity();
            }
            final IPinchViewModel pinchViewModel = feedPinchService.getPinchViewModel(activity, this.h);
            FeedPlayContextObserver feedPlayContextObserver = new FeedPlayContextObserver() { // from class: X.0mPT
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                public final long getFeedPlayerContextFlags() {
                    return FeedPlayContextObserver.X0;
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LI(FeedPausePlayParam feedPausePlayParam) {
                    FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Na(FeedResumePlayParam feedResumePlayParam) {
                    FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void eN(FeedPlayingParam feedPlayingParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                    FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                    FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void wm(FeedResumeParam feedResumeParam) {
                    FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void yF(boolean z3) {
                    FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z3);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void I1(FeedTryPreRenderParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void In(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Ks(FeedSeekStartParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void OG(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void PJ(FeedSeekEndParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void a4(FeedPlayStopParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void yD(FeedResumePlayParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void SL(FeedSubtitleInfoParam param) {
                    String aid2;
                    String strLIZJ;
                    float fLJII;
                    FeedPlayerContext feedPlayerContext;
                    Aweme aweme2;
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (!C1669350tQw.LIZ) {
                        return;
                    }
                    IPinchViewModel iPinchViewModel2 = pinchViewModel;
                    if (iPinchViewModel2 != null && iPinchViewModel2.Eg1()) {
                        return;
                    }
                    String id = param.getId();
                    VideoItemParams videoItemParams3 = this.videoItemParams;
                    if (videoItemParams3 != null && (aweme2 = videoItemParams3.getAweme()) != null) {
                        aid2 = aweme2.getAid();
                    } else {
                        aid2 = null;
                    }
                    if (Intrinsics.areEqual(id, aid2) && (strLIZJ = param.LIZJ()) != null) {
                        FeedLongPressFastSpeedPresenter feedLongPressFastSpeedPresenter = this;
                        try {
                            JSONObject jSONObject = new JSONObject(strLIZJ);
                            long jOptLong = jSONObject.optLong("pts", 0L);
                            long jOptLong2 = jSONObject.optLong("duration", 0L);
                            if (jOptLong2 != 0 && jOptLong != feedLongPressFastSpeedPresenter.x) {
                                feedLongPressFastSpeedPresenter.x = jOptLong;
                                String strOptString = jSONObject.optString("info");
                                InterfaceC1659530tB6 interfaceC1659530tB6 = feedLongPressFastSpeedPresenter.videoItemParams.mFeedContext;
                                if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                                    fLJII = feedPlayerContext.LJII();
                                } else {
                                    fLJII = 1.0f;
                                }
                                C1669400tR1 c1669400tR1 = feedLongPressFastSpeedPresenter.n;
                                if (c1669400tR1 != null) {
                                    c1669400tR1.LJIIL((long) (jOptLong2 / fLJII), strOptString);
                                }
                            }
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con7.spe13.pre.FeedLongPressFastSpeedPresenter$observeVM$subtitleListener$1", "onSubtitleInfo", "org/json/JSONException", ProfileManager.VERSION);
                            C1669400tR1 c1669400tR12 = feedLongPressFastSpeedPresenter.n;
                            if (c1669400tR12 != null) {
                                c1669400tR12.LJIIL(0L, null);
                            }
                        }
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Xu(FeedPlayProgressParam param, String str, boolean z3) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }
            };
            if (ViewLeakFixV3.LIZ()) {
                this.videoItemParams.mFeedContext.feedPlayerContext().observer(fragment, feedPlayContextObserver);
            } else {
                this.videoItemParams.mFeedContext.feedPlayerContext().observerForever(feedPlayContextObserver);
            }
        }
    }

    public static boolean Z(Aweme aweme, VideoItemParams videoItemParams) {
        if (videoItemParams != null && videoItemParams.LJJJLL() && C21629519e6.LJJLI(aweme) && aweme != null && aweme.isStory()) {
            return true;
        }
        return false;
    }

    @Override // X.C818380Vwn, X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        super.mustBind(qModel, qUIManager);
        if (qModel instanceof VideoItemParams) {
            C1669330tQu c1669330tQu = this.E;
            C1025120cfr feedItemFragment = ((VideoItemParams) qModel).feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            c1669330tQu.getClass();
            InterfaceC861103Hy interfaceC861103Hy = (InterfaceC861103Hy) c1669330tQu.LIZ.getValue();
            if (interfaceC861103Hy != null) {
                C1328480kZ9.LIZ(feedItemFragment).LJ((Class) c1669330tQu.LIZIZ.getValue(), interfaceC861103Hy);
            }
        }
    }

    public final boolean a0(MotionEvent motionEvent, View view) {
        boolean z;
        int i;
        VideoViewHolderRootView videoViewHolderRootView;
        boolean z2;
        FragmentActivity activity;
        if (SplashAdClickEventSettings.LIZ()) {
            SplashAdServices.LIZ().LIZIZ();
        }
        ViewParent parent = null;
        String aid = null;
        if (!this.F) {
            FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
            Fragment fragment = this.c;
            if (fragment != null) {
                activity = fragment.getActivity();
            } else {
                activity = null;
            }
            IPinchViewModel pinchViewModel = feedPinchService.getPinchViewModel(activity, this.h);
            if (pinchViewModel == null || !pinchViewModel.Zj() || !this.videoItemParams.mFeedContext.feedPlayerContext().LJIJI(this.videoItemParams.getAweme())) {
                C1240980iI1 c1240980iI1 = C1240980iI1.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fastSpeedListener-");
                sb.append(this.videoItemParams.getEventType());
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("First frame not ready. ");
                Aweme aweme = this.videoItemParams.getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                sb2.append(aid);
                c1240980iI1.i(strRelease, StringBuilderCache.release(sb2));
                return false;
            }
        }
        if (C1669350tQw.LIZ && C1669350tQw.LIZIZ == LongPressFastSpeedModeSource.LONG_PRESS_FAST_MODE) {
            z = true;
        } else {
            z = false;
        }
        if (this.p == -1) {
            this.p = motionEvent.getPointerId(0);
        }
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(motionEvent.findPointerIndex(this.p), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
        motionEvent.getX(iCoerceAtLeast);
        motionEvent.getY(iCoerceAtLeast);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == this.p) {
                                this.p = -1;
                            }
                        } else {
                            V();
                        }
                    } else {
                        this.p = -1;
                        V();
                        d0(motionEvent);
                        W();
                    }
                } else {
                    int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(motionEvent.findPointerIndex(this.p), 0);
                    this.u = motionEvent.getX(iCoerceAtLeast2);
                    this.v = motionEvent.getY(iCoerceAtLeast2);
                    float fAbs = Math.abs(this.q - this.u);
                    float fAbs2 = Math.abs(this.r - this.v);
                    float f = this.w;
                    if (fAbs <= f && fAbs2 <= f) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    C1669300tQr c1669300tQr = this.D;
                    if ((c1669300tQr == null || c1669300tQr.LJFF) && z2) {
                        V();
                    }
                    d0(motionEvent);
                }
            } else {
                V();
                int iCoerceAtLeast3 = RangesKt___RangesKt.coerceAtLeast(motionEvent.findPointerIndex(this.p), 0);
                motionEvent.getX(iCoerceAtLeast3);
                motionEvent.getY(iCoerceAtLeast3);
                this.p = -1;
                d0(motionEvent);
                W();
                if (z) {
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.setAction(3);
                    View view2 = this.f9282m;
                    if (view2 != null) {
                        parent = view2.getParent();
                    }
                    if ((parent instanceof VideoViewHolderRootView) && (videoViewHolderRootView = (VideoViewHolderRootView) parent) != null) {
                        Intrinsics.checkNotNull(motionEventObtain);
                        videoViewHolderRootView.dispatchTouchEvent(motionEventObtain);
                    }
                }
            }
        } else {
            this.p = motionEvent.getPointerId(0);
            this.q = motionEvent.getX();
            this.r = motionEvent.getY();
            this.s = motionEvent.getRawX();
            this.f9283t = motionEvent.getRawY();
            C1656370t60 c1656370t60 = this.z;
            if (c1656370t60 != null) {
                c1656370t60.b = this.q;
                c1656370t60.c = this.r;
            }
            RunnableC1669250tQm runnableC1669250tQm = this.I;
            C1669300tQr c1669300tQr2 = this.D;
            if (c1669300tQr2 != null) {
                i = c1669300tQr2.LJ;
            } else {
                i = 300;
            }
            Worker.postMain(runnableC1669250tQm, i);
        }
        if (C1669410tR2.LIZIZ.LJIIIIZZ(getQContext().context(), this.videoItemParams.getEventType())) {
            if (!z && !PinchLongPressHotAreaOptHelper.LJFF) {
                return false;
            }
            return true;
        }
        return z;
    }

    public final void b0(String str, float f, boolean z) throws JSONException {
        String aid;
        String uid;
        Integer numValueOf;
        String str2;
        float f2;
        String str3;
        Video video;
        int duration;
        String str4;
        User author;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", this.h);
        Aweme aweme = this.j;
        String requestId = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        jSONObject.put("group_id", aid);
        jSONObject.put("previous_page", this.i);
        Aweme aweme2 = this.j;
        if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        jSONObject.put("author_id", uid);
        Aweme aweme3 = this.j;
        if (aweme3 != null) {
            numValueOf = Integer.valueOf(aweme3.getAwemeType());
        } else {
            numValueOf = null;
        }
        jSONObject.put("aweme_type", numValueOf);
        C1669300tQr c1669300tQr = this.D;
        if (c1669300tQr != null && (str4 = c1669300tQr.LJI) != null) {
            str = str4;
        }
        jSONObject.put("enter_method", str);
        jSONObject.put("to_status", String.valueOf(f));
        if (FeedPinchService.INSTANCE.isPinchStableView(getQContext().context(), this.h)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        jSONObject.put("pinch_zoom", str2);
        C1656370t60 c1656370t60 = this.z;
        float f3 = 0.0f;
        if (c1656370t60 != null) {
            f2 = c1656370t60.b;
        } else {
            f2 = 0.0f;
        }
        jSONObject.put("long_press_x", Float.valueOf(f2 / ScreenUtils.getScreenWidth(getQContext().context())));
        C1656370t60 c1656370t602 = this.z;
        if (c1656370t602 != null) {
            f3 = c1656370t602.c;
        }
        jSONObject.put("long_press_y", Float.valueOf(f3 / ScreenUtils.getScreenHeight(getQContext().context())));
        jSONObject.put("content_type", C1658820t9x.LIZ(this.j));
        Aweme aweme4 = this.j;
        if (aweme4 != null && aweme4.isStory()) {
            str3 = "fast_video";
        } else {
            str3 = "";
        }
        jSONObject.put("fast_type", str3);
        String strLJIIJ = C1669410tR2.LIZIZ.LJIIJ(this.j, this.h);
        if (strLJIIJ != null) {
            jSONObject.put("ad_type", strLJIIJ);
        }
        if (z) {
            jSONObject.put("cancel_method", "side_long_press_down");
        }
        if (Intrinsics.areEqual(this.h, "recommend_page")) {
            C882420Ycn c882420Ycn = C1972707hK.LIZ;
            Aweme aweme5 = this.j;
            if (aweme5 != null) {
                requestId = aweme5.getRequestId();
            }
            jSONObject.put("log_pb", c882420Ycn.LIZIZ(requestId));
        }
        Aweme aweme6 = this.j;
        if (aweme6 != null && (video = aweme6.getVideo()) != null && (duration = video.getDuration()) > 0) {
            jSONObject.put("item_duration", duration / 1000);
        }
        IPadCommonService iPadCommonServiceLIZJ = PadCommonServiceImpl.LIZJ();
        if (iPadCommonServiceLIZJ != null && iPadCommonServiceLIZJ.isPad()) {
            jSONObject.put("hotzone_dismiss", iPadCommonServiceLIZJ.LJJII());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("change_speed_mode", jSONObject, "com.ss.android.ugc.aweme.control.speed.presenter.FeedLongPressFastSpeedPresenter", "com.ss.android.ugc.aweme.control.speed.presenter.FeedLongPressFastSpeedPresenter", "mobChangeSpeedMode", "(FLjava/lang/String;Z)V", "0");
    }
}
