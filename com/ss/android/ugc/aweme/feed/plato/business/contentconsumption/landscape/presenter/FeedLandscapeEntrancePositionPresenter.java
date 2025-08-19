package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.presenter;

import X.C1670120tSB;
import X.C1670630tT0;
import X.C1672480tVz;
import X.C1692800u2l;
import X.C1692850u2q;
import X.C1693080u3D;
import X.C1CZ5;
import X.C818150VwQ;
import X.InterfaceC1685090tqK;
import X.InterfaceC816100Vt7;
import X.RunnableC1669880tRn;
import X.ViewTreeObserverOnGlobalLayoutListenerC1669930tRs;
import Y.AObserverS263S0100000_33;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.exp.PaymentVideoRefreshOptimizeII;
import com.ss.android.ugc.aweme.experiment.ChapterSeekBarOptExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class FeedLandscapeEntrancePositionPresenter extends C818150VwQ {
    public final InterfaceC816100Vt7 a;
    public final View b;
    public boolean c;
    public int d;
    public final Lazy e;
    public ViewTreeObserverOnGlobalLayoutListenerC1669930tRs f;
    public final C1670120tSB g;
    public final RunnableC1669880tRn h;

    public final View getVideoView() {
        this.videoItemParams.mBaseFeedPlayerView.getVideoView();
        this.a.getVideoView();
        return this.a.getVideoView();
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        Aweme aweme;
        super.unBindSafe();
        C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        c1670630tT0.getClass();
        if (!C1670630tT0.LIZJ(aweme)) {
            return;
        }
        T(false);
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) this.e.getValue();
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.r6) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), new AObserverS263S0100000_33(this, 109));
        }
    }

    public final void T(final boolean z) {
        if (this.videoItemParams.LJJJLL() && this.videoItemParams.getAweme().isStory() && getVideoView() == null) {
            TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.0tRv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.T(z);
                }
            });
            return;
        }
        if (z) {
            if (!this.c) {
                ViewTreeObserverOnGlobalLayoutListenerC1669930tRs viewTreeObserverOnGlobalLayoutListenerC1669930tRs = this.f;
                if (viewTreeObserverOnGlobalLayoutListenerC1669930tRs != null) {
                    viewTreeObserverOnGlobalLayoutListenerC1669930tRs.LIZ();
                }
                View videoView = getVideoView();
                if (videoView != null) {
                    RunnableC1669880tRn runnable = this.h;
                    Intrinsics.checkNotNullParameter(runnable, "runnable");
                    ViewTreeObserverOnGlobalLayoutListenerC1669930tRs viewTreeObserverOnGlobalLayoutListenerC1669930tRs2 = new ViewTreeObserverOnGlobalLayoutListenerC1669930tRs(videoView, runnable);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(videoView.getViewTreeObserver(), viewTreeObserverOnGlobalLayoutListenerC1669930tRs2);
                    videoView.addOnAttachStateChangeListener(viewTreeObserverOnGlobalLayoutListenerC1669930tRs2);
                    this.f = viewTreeObserverOnGlobalLayoutListenerC1669930tRs2;
                }
                this.c = true;
                return;
            }
            return;
        }
        if (!this.c) {
            return;
        }
        ViewTreeObserverOnGlobalLayoutListenerC1669930tRs viewTreeObserverOnGlobalLayoutListenerC1669930tRs3 = this.f;
        if (viewTreeObserverOnGlobalLayoutListenerC1669930tRs3 != null) {
            viewTreeObserverOnGlobalLayoutListenerC1669930tRs3.LIZ();
        }
        this.f = null;
        this.c = false;
    }

    public final void V(int i) {
        int i2;
        int i3 = C1672480tVz.LIZ;
        Aweme aweme = this.videoItemParams.getAweme();
        int translationY = 0;
        if (C1672480tVz.LIZ(aweme, this.videoItemParams.getEventType()) && C1672480tVz.LIZIZ(aweme) && !ChapterSeekBarOptExperiment.LIZ()) {
            i2 = C1672480tVz.LIZ;
        } else {
            i2 = 0;
        }
        View view = this.b;
        if (view != null) {
            translationY = (int) view.getTranslationY();
        }
        int i4 = i + i2;
        if (translationY != i4) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateLandscapePosition, old = ");
            sb.append(translationY);
            sb.append(", y = ");
            sb.append(i);
            sb.append(", boundaryValue = ");
            sb.append(i2);
            U(this, StringBuilderCache.release(sb));
            View view2 = this.b;
            if (view2 != null) {
                view2.setTranslationY(i4);
            }
        }
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        String aid;
        Aweme aweme;
        VideoItemParams videoItemParams;
        Aweme aweme2;
        VideoItemParams videoItemParams2;
        Aweme aweme3;
        C1692850u2q c1692850u2qLIZ = PaymentVideoRefreshOptimizeII.LIZ();
        boolean z = false;
        if (c1692850u2qLIZ != null && c1692850u2qLIZ.LIZJ() && (videoItemParams = this.videoItemParams) != null && (aweme2 = videoItemParams.getAweme()) != null && C1693080u3D.LJIIZILJ(aweme2) && (videoItemParams2 = this.videoItemParams) != null && (aweme3 = videoItemParams2.getAweme()) != null && C1692800u2l.LJ(aweme3)) {
            z = true;
        }
        Aweme aweme4 = null;
        if (z) {
            String paymentEntranceKey = this.videoItemParams.LJJ().getPaymentEntranceKey();
            IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
            if (iPaymentServiceLJIILJJIL != null) {
                VideoItemParams videoItemParams3 = this.videoItemParams;
                if (videoItemParams3 != null && (aweme = videoItemParams3.getAweme()) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                Intrinsics.checkNotNull(paymentEntranceKey);
                InterfaceC1685090tqK interfaceC1685090tqKLJI = iPaymentServiceLJIILJJIL.LJI(aid, paymentEntranceKey);
                if (interfaceC1685090tqKLJI != null) {
                    interfaceC1685090tqKLJI.LIZLLL(this.g);
                }
            }
        }
        C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
        VideoItemParams videoItemParams4 = this.videoItemParams;
        if (videoItemParams4 != null) {
            aweme4 = videoItemParams4.getAweme();
        }
        c1670630tT0.getClass();
        if (!C1670630tT0.LIZJ(aweme4)) {
            return;
        }
        T(true);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0tSB] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0tRn] */
    public FeedLandscapeEntrancePositionPresenter(InterfaceC816100Vt7 videoViewCallBack, View view) {
        Intrinsics.checkNotNullParameter(videoViewCallBack, "videoViewCallBack");
        this.a = videoViewCallBack;
        this.b = view;
        this.e = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS835S0100000_4(this, 255));
        this.g = new C1CZ5() { // from class: X.0tSB
            @Override // X.C1CZ5
            public final void LJI(Long l) {
            }

            @Override // X.C1CZ5
            public final void LJIJI() {
            }

            @Override // X.C1CZ5
            public final void LJFF(C1694220u53 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJII(C960790b06 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJIIJ(C960800b07 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJIILIIL(C1684710tpi params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJIILJJIL(C1695330u6q paymentData) {
                Intrinsics.checkNotNullParameter(paymentData, "paymentData");
            }

            @Override // X.C1CZ5
            public final void LJJ(C1694230u54 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJJI(C1694220u53 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJJJLZIJ(C964790b6Y params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJLJJI(C1670160tSF params) {
                String aid;
                String aid2;
                Aweme aweme;
                Aweme aweme2;
                Intrinsics.checkNotNullParameter(params, "params");
                if (params.LIZ) {
                    VideoItemParams videoItemParams = this.a.videoItemParams;
                    Aweme aweme3 = null;
                    if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    if (!TextUtils.isEmpty(aid)) {
                        String str = params.LIZIZ;
                        VideoItemParams videoItemParams2 = this.a.videoItemParams;
                        if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null) {
                            aid2 = aweme.getAid();
                        } else {
                            aid2 = null;
                        }
                        if (TextUtils.equals(str, aid2)) {
                            C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
                            VideoItemParams videoItemParams3 = this.a.videoItemParams;
                            if (videoItemParams3 != null) {
                                aweme3 = videoItemParams3.getAweme();
                            }
                            c1670630tT0.getClass();
                            if (C1670630tT0.LIZJ(aweme3)) {
                                this.a.T(true);
                            }
                        }
                    }
                }
            }
        };
        this.h = new Runnable() { // from class: X.0tRn
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:46:0x00b4  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r8 = this;
                    com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.presenter.FeedLandscapeEntrancePositionPresenter r3 = r8.a
                    android.view.View r4 = r3.getVideoView()
                    if (r4 == 0) goto L4c
                    X.0tT0 r2 = X.C1670630tT0.LIZ
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r3.videoItemParams
                    r1 = 0
                    if (r0 == 0) goto Lc5
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
                L13:
                    r2.getClass()
                    boolean r0 = X.C1670630tT0.LIZJ(r0)
                    if (r0 == 0) goto L4c
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r3.videoItemParams
                    if (r0 == 0) goto Lc2
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
                L24:
                    boolean r0 = com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils.LIZ(r0)
                    if (r0 == 0) goto Lbc
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r3.videoItemParams
                    if (r0 == 0) goto Lb9
                    com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.getAweme()
                L32:
                    android.view.View r7 = r3.getVideoView()
                    if (r7 != 0) goto L4d
                    r1 = 0
                L39:
                    int r0 = r3.d
                    if (r0 == r1) goto L4c
                    r3.d = r1
                    android.view.View r0 = r3.b
                    if (r0 == 0) goto Lc8
                    int r0 = r0.getVisibility()
                    if (r0 != 0) goto Lc8
                    r3.V(r1)
                L4c:
                    return
                L4d:
                    if (r2 != 0) goto L54
                    int r1 = r7.getBottom()
                    goto L39
                L54:
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r2.getVideo()
                    if (r0 == 0) goto Lb2
                    int r0 = r0.getHeight()
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                L62:
                    X.C0G0D.LJI(r0)
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r2.getVideo()
                    if (r0 == 0) goto L73
                    int r0 = r0.getHeight()
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                L73:
                    int r0 = X.C0G0D.LJI(r1)
                    double r5 = (double) r0
                    com.ss.ugc.aweme.FakeHorizontalStruct r0 = r2.fakeHorizontalInfo
                    if (r0 == 0) goto Laf
                    double r0 = r0.bottom
                L7e:
                    double r5 = r5 * r0
                    float r4 = (float) r5
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r2.getVideo()
                    if (r0 == 0) goto Lb4
                    int r0 = r0.getHeight()
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    int r0 = r1.intValue()
                    if (r0 <= 0) goto Lb4
                    int r1 = r1.intValue()
                    int r0 = r7.getHeight()
                    float r2 = (float) r0
                    float r0 = (float) r1
                    float r2 = r2 / r0
                    int r1 = r7.getBottom()
                    int r0 = r7.getHeight()
                    int r1 = r1 - r0
                    float r4 = r4 * r2
                    int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r4)
                    int r1 = r1 + r0
                    goto L39
                Laf:
                    r0 = 0
                    goto L7e
                Lb2:
                    r0 = r1
                    goto L62
                Lb4:
                    int r1 = r7.getBottom()
                    goto L39
                Lb9:
                    r2 = r1
                    goto L32
                Lbc:
                    int r1 = r4.getBottom()
                    goto L39
                Lc2:
                    r0 = r1
                    goto L24
                Lc5:
                    r0 = r1
                    goto L13
                Lc8:
                    java.lang.String r0 = "calcPosition: visibility != View.VISIBLE"
                    com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.presenter.FeedLandscapeEntrancePositionPresenter.U(r3, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1669880tRn.run():void");
            }
        };
    }

    public static void U(FeedLandscapeEntrancePositionPresenter feedLandscapeEntrancePositionPresenter, String str) {
        String nickname;
        Aweme aweme;
        User author;
        feedLandscapeEntrancePositionPresenter.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" -- ");
        VideoItemParams videoItemParams = feedLandscapeEntrancePositionPresenter.videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append("");
        ALog.i("FeedLandscapeEntranceV2", StringBuilderCache.release(sb));
    }
}
