package com.ss.android.ugc.aweme.feed.danmaku.ultra;

import X.C0XAI;
import X.C0XB4;
import X.C1025120cfr;
import X.C513860Jyn;
import X.C848010X8i;
import X.C848230X9e;
import X.C848340X9p;
import X.C848360X9r;
import X.C848420X9x;
import X.InterfaceC1234520i7b;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Space;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer;
import com.bytedance.common.ultra.danmaku.data.IDanmakuDataSource;
import com.bytedance.common.ultra.danmaku.empty.ESHolderKey;
import com.bytedance.common.ultra.danmaku.empty.ESTrackCenter;
import com.bytedance.common.ultra.danmaku.view.DanmakuAsyncRenderParent;
import com.bytedance.common.ultra.danmaku.view.DanmakuFunctorView;
import com.bytedance.common.ultra.danmaku.view.IDanmakuView;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuParams;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuPresenter;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuPadUIAB;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuModule;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.async.DanmakuSurfaceViewRenderAdapter;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuStaticCompat;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuSurfaceViewCompat;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.MessageDanmakuCompat;
import com.ss.android.ugc.aweme.feed.danmaku.widget.DanPlayWidget;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes14.dex */
public final class DanmakuModule extends QUIModule {
    public final DanmakuParams a;
    public IDanmakuView b;
    public Space c;
    public FrameLayout d;
    public final MutableStateFlow<Aweme> e;
    public DanmakuFunctorView f;
    public final ESHolderKey g;
    public final MutableStateFlow<BarrageMaskData> h;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DanmakuModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new Presenter();
    }

    public final class Presenter extends DanmakuPresenter implements ByteXGenericLifecycleObserver {
        public DanPlayWidget e;
        public final DanmakuConfig f;
        public IDanmakuPlayer g;
        public long h;
        public DanmakuStaticCompat i;
        public final Set<String> j;
        public final Set<CharSequence> k;
        public final Set<String> l;

        /* renamed from: m, reason: collision with root package name */
        public final Set<CharSequence> f9832m;
        public C848420X9x n;
        public final C848230X9e o;
        public volatile boolean p;
        public C0XAI q;
        public DanmakuSource r;
        public final Lazy s;

        /* renamed from: t, reason: collision with root package name */
        public final C848340X9p f9833t;
        public boolean u;
        public DanmakuSurfaceViewCompat v;
        public DanmakuAsyncRenderParent w;
        public DanmakuMaskCompat x;
        public DanmakuPlaybackAdapter y;

        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_DESTROY) {
                onDestroy();
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        public final void onDestroy() {
            DanmakuSurfaceViewRenderAdapter danmakuSurfaceViewRenderAdapterLIZ;
            DanmakuFunctorView danmakuFunctorView = DanmakuModule.this.f;
            if (danmakuFunctorView != null) {
                danmakuFunctorView.destroy();
            }
            IDanmakuPlayer iDanmakuPlayer = this.g;
            if (iDanmakuPlayer != null) {
                iDanmakuPlayer.release();
            }
            this.g = null;
            DanmakuSurfaceViewCompat danmakuSurfaceViewCompat = this.v;
            if (danmakuSurfaceViewCompat != null && (danmakuSurfaceViewRenderAdapterLIZ = danmakuSurfaceViewCompat.LIZ()) != null) {
                C0XB4 c0xb4 = danmakuSurfaceViewRenderAdapterLIZ.u;
                if (c0xb4 != null) {
                    QmiHandler.removeCallbacksAndMessages2(c0xb4.LJIIIIZZ, null);
                }
                danmakuSurfaceViewRenderAdapterLIZ.w = null;
                danmakuSurfaceViewRenderAdapterLIZ.z = null;
            }
            if (hasBind()) {
                unBindSafe();
            }
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Integer] */
        @Override // com.ss.android.ugc.aweme.feed.danmaku.DanmakuPresenter
        public final void unBindSafe() {
            DanmakuStaticCompat danmakuStaticCompat;
            if (this.p) {
                DanPlayWidget danPlayWidget = this.e;
                if (danPlayWidget == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("danPlayWidget");
                    danPlayWidget = null;
                }
                danPlayWidget.LJFF();
                if (this.u && (danmakuStaticCompat = this.i) != null) {
                    danmakuStaticCompat.LIZIZ(false, false);
                }
                if (DanmakuPadUIAB.LIZ()) {
                    IPadCommonServiceDelegate.INSTANCE.LJIIJJI((C848360X9r) this.s.getValue());
                }
                DanmakuSource danmakuSource = this.r;
                if (danmakuSource != null) {
                    danmakuSource.close();
                }
                this.r = null;
                IDanmakuView iDanmakuView = DanmakuModule.this.b;
                if (iDanmakuView != null) {
                    iDanmakuView.clearContents();
                }
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = 0;
            }
            callScope.getCallResult();
            C848230X9e c848230X9e = this.o;
            c848230X9e.LIZ = null;
            c848230X9e.LIZIZ = null;
            ESTrackCenter.INSTANCE.onUnbind(DanmakuModule.this.g);
        }

        public final void X() {
            IDanmakuPlayer iDanmakuPlayer;
            Aweme aweme;
            IDanmakuDataSource empty;
            C0XAI c0xai = this.q;
            if (c0xai == null || (iDanmakuPlayer = this.g) == null) {
                return;
            }
            DanmakuStaticCompat danmakuStaticCompat = this.i;
            if (danmakuStaticCompat != null) {
                danmakuStaticCompat.LIZIZ(false, false);
            }
            DanmakuStaticCompat danmakuStaticCompat2 = new DanmakuStaticCompat(c0xai, iDanmakuPlayer, this.f);
            this.i = danmakuStaticCompat2;
            iDanmakuPlayer.setDanmakuEventListener(danmakuStaticCompat2);
            DanmakuSource danmakuSource = this.r;
            if (danmakuSource != null) {
                aweme = danmakuSource.b;
            } else {
                aweme = null;
            }
            if (!Intrinsics.areEqual(aweme, c0xai.getAweme())) {
                ArrayList arrayList = new ArrayList();
                if (c0xai.modelType() == 3) {
                    arrayList.add(AFLambdaS378S0000000_20.get$arr$(115));
                }
                arrayList.add(new ALambdaS904S0100000_20(c0xai, 142));
                Aweme aweme2 = c0xai.getAweme();
                if (aweme2 != null) {
                    DanmakuModule danmakuModule = DanmakuModule.this;
                    DanmakuSource danmakuSource2 = this.r;
                    if (danmakuSource2 != null) {
                        danmakuSource2.close();
                    }
                    DanmakuSource danmakuSource3 = new DanmakuSource(aweme2, arrayList, c0xai.modelType(), danmakuModule.g, new ALambdaS851S0100000_20(this, 368));
                    this.r = danmakuSource3;
                    MessageDanmakuCompat.LIZ(danmakuSource3, c0xai, this.f);
                    empty = danmakuSource3;
                } else {
                    empty = IDanmakuDataSource.Companion.getEMPTY();
                }
                iDanmakuPlayer.setDataSource(empty);
            }
        }

        @Override // com.ss.android.ugc.aweme.feed.danmaku.DanmakuPresenter
        public final void observeVM(Fragment fragment) {
            FeedItemFragmentVM feedItemFragmentVM;
            MutableLiveData<Boolean> mutableLiveDataYk1;
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            fragment.getLifecycle().addObserver(this);
            if (ViewLeakFixV3.LIZ() && (fragment instanceof C1025120cfr) && (feedItemFragmentVM = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment)) != null && (mutableLiveDataYk1 = feedItemFragmentVM.Yk1()) != null) {
                mutableLiveDataYk1.observe(fragment, new C513860Jyn(new ALambdaS904S0100000_20(this, 143)));
            }
        }

        /* JADX WARN: Type inference failed for: r0v11, types: [X.0X9p] */
        public Presenter() {
            Lazy<Float> lazy = DanmakuConfig.LJIILJJIL;
            DanmakuParams params = DanmakuModule.this.a;
            Intrinsics.checkNotNullParameter(params, "params");
            this.f = C848010X8i.LIZIZ(params.LIZIZ);
            this.j = new LinkedHashSet();
            this.k = new LinkedHashSet();
            this.l = new LinkedHashSet();
            this.f9832m = new LinkedHashSet();
            this.o = new C848230X9e();
            this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(DanmakuModule.this, 369));
            this.f9833t = new InterfaceC1234520i7b() { // from class: X.0X9p
                @Override // X.InterfaceC1234520i7b
                public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                    DanmakuSurfaceViewCompat danmakuSurfaceViewCompat;
                    DanmakuSurfaceViewRenderAdapter danmakuSurfaceViewRenderAdapterLIZ;
                    C0XB4 c0xb4;
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                    if (!this.a.u) {
                        return;
                    }
                    if (Intrinsics.areEqual(tabId, "homepage_hot") && Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_square")) {
                        final DanmakuModule.Presenter presenter = this.a;
                        ThreadUtils.LIZJ(300L, new Runnable() { // from class: X.0X9s
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                DanmakuSurfaceViewRenderAdapter danmakuSurfaceViewRenderAdapterLIZ2;
                                C0XB4 c0xb42;
                                DanmakuSurfaceViewCompat danmakuSurfaceViewCompat2 = presenter.v;
                                if (danmakuSurfaceViewCompat2 != null && (danmakuSurfaceViewRenderAdapterLIZ2 = danmakuSurfaceViewCompat2.LIZ()) != null && (c0xb42 = danmakuSurfaceViewRenderAdapterLIZ2.u) != null) {
                                    c0xb42.LJI = true;
                                    c0xb42.LIZ();
                                }
                            }
                        });
                    } else {
                        if (!Intrinsics.areEqual(tabId, "homepage_square") || !Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_hot") || (danmakuSurfaceViewCompat = this.a.v) == null || (danmakuSurfaceViewRenderAdapterLIZ = danmakuSurfaceViewCompat.LIZ()) == null || (c0xb4 = danmakuSurfaceViewRenderAdapterLIZ.u) == null) {
                            return;
                        }
                        c0xb4.LJI = false;
                        c0xb4.LIZ();
                    }
                }
            };
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x0055  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0057  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final long V(com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r6) {
            /*
                r5 = this;
                X.1454 r2 = X.AnonymousClass1454.LIZIZ
                X.0XAI r0 = r5.q
                if (r0 == 0) goto L57
                boolean r1 = r0.isLandScape()
                r0 = 1
                if (r1 != r0) goto L57
            Ld:
                r4 = 0
                if (r0 != 0) goto L4c
                X.0XAI r0 = r5.q
                if (r0 == 0) goto L55
                java.lang.String r1 = r0.getEventType()
            L18:
                X.0XAI r0 = r5.q
                if (r0 == 0) goto L4a
                com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            L20:
                boolean r0 = r2.LJIIJJI(r0, r1)
                r2 = 0
                if (r0 != 0) goto L35
                if (r6 == 0) goto L34
                com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IVideoInfoProvider r0 = r6.getVideoInfoProvider()
                if (r0 == 0) goto L34
                long r2 = r0.getCurrentPosition()
            L34:
                return r2
            L35:
                if (r6 == 0) goto L34
                com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IVideoInfoProvider r1 = r6.getVideoInfoProvider()
                if (r1 == 0) goto L34
                X.0XAI r0 = r5.q
                if (r0 == 0) goto L45
                java.lang.String r4 = r0.getSourceId()
            L45:
                long r2 = r1.getCurrentPosition(r4)
                return r2
            L4a:
                r0 = r4
                goto L20
            L4c:
                X.0XAI r0 = r5.q
                if (r0 == 0) goto L55
                java.lang.String r1 = r0.getPreviousPage()
                goto L18
            L55:
                r1 = r4
                goto L18
            L57:
                r0 = 0
                goto Ld
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuModule.Presenter.V(com.ss.android.ugc.aweme.video.simplayer.ISimPlayer):long");
        }

        /* JADX WARN: Removed duplicated region for block: B:109:0x027e  */
        /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Integer] */
        /* JADX WARN: Type inference failed for: r5v85, types: [X.0X9x] */
        @Override // com.ss.android.ugc.aweme.feed.danmaku.DanmakuPresenter
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void U(X.C0XAI r24) {
            /*
                Method dump skipped, instructions count: 916
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuModule.Presenter.U(X.0XAI):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:77:0x0286 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:78:0x0287  */
        /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object W(kotlin.coroutines.Continuation<? super com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer> r40) {
            /*
                Method dump skipped, instructions count: 662
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuModule.Presenter.W(kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuModule(DanmakuParams danmakuParams) {
        super(danmakuParams.LIZ);
        Intrinsics.checkNotNullParameter(danmakuParams, "danmakuParams");
        this.a = danmakuParams;
        this.e = StateFlowKt.MutableStateFlow(null);
        this.g = new ESHolderKey();
        this.h = StateFlowKt.MutableStateFlow(null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        int iLIZIZ = this.a.LJ;
        if (iLIZIZ == 0) {
            iLIZIZ = DimensUtilKt.LIZIZ(64);
        }
        marginLayoutParams.topMargin = iLIZIZ;
        marginLayoutParams.bottomMargin = this.a.LJFF;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, marginLayoutParams);
        this.d = frameLayout;
        return frameLayout;
    }
}
