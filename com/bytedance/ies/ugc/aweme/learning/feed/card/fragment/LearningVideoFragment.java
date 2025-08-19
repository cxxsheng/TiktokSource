package com.bytedance.ies.ugc.aweme.learning.feed.card.fragment;

import X.AbstractC20184013rX;
import X.C1075160dyZ;
import X.C19258310Fu;
import X.C1AHQ;
import X.C1AIN;
import X.C1AIS;
import X.C1AIU;
import X.C1AIW;
import X.C1AIX;
import X.C20182513rI;
import X.C20182713rK;
import X.C2227308hI;
import X.C414000G5b;
import X.InterfaceC19442410vD;
import X.InterfaceC20176413qJ;
import X.InterfaceC20184413rb;
import X.InterfaceC20184513rc;
import X.InterfaceC882380Ycj;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS57S0100000_20;
import Y.AObjectS182S0100000_46;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.knowledge.base.BaseQuickFragment;
import com.bytedance.ies.ugc.aweme.learning.base.LearningScene;
import com.bytedance.ies.ugc.aweme.learning.detail.LearningBigCardComponentExtension;
import com.bytedance.ies.ugc.aweme.learning.feed.card.presenter.VideoBigCardInteractivePresenter;
import com.bytedance.ies.ugc.aweme.learning.feed.card.presenter.VideoBigCardNotLikePresenter;
import com.bytedance.ies.ugc.aweme.learning.feed.card.view.LearningSimpleVideoView;
import com.bytedance.ies.ugc.aweme.learning.utils.PageJumper;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class LearningVideoFragment extends BaseQuickFragment implements InterfaceC19442410vD, InterfaceC20184413rb {
    public final int A;
    public volatile boolean B;
    public final PublishSubject<Object> C;
    public boolean D;
    public InterfaceC882380Ycj g;
    public C1AIX h;
    public int j;
    public Aweme k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public LearningSimpleVideoView f7724m;
    public final Lazy n;
    public boolean o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS182S0100000_46 f7725t;
    public final AObjectS182S0100000_46 u;
    public final AObjectS182S0100000_46 v;
    public final C1AIW w;
    public VideoBigCardInteractivePresenter x;
    public C20182713rK y;
    public final C1AIN z;

    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseQuickFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/learning/feed/card/fragment/LearningVideoFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseQuickFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LearningVideoFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseQuickFragment
    public final List<QUIModule> subModules() {
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseQuickFragment
    public final int getLayoutId() {
        return this.A;
    }

    public final C1AIX AV() {
        C1AIX c1aix = this.h;
        if (c1aix != null) {
            return c1aix;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vhContext");
        return null;
    }

    public final C1AHQ BV() {
        return (C1AHQ) this.s.getValue();
    }

    public final AbstractC20184013rX zV() {
        LearningSimpleVideoView learningSimpleVideoView = this.f7724m;
        if (learningSimpleVideoView != null) {
            return learningSimpleVideoView.getDataProvider();
        }
        return null;
    }

    @Override // X.InterfaceC20184413rb
    public final boolean getMute() {
        Boolean value = BV().f.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC19442410vD
    public final boolean io() {
        if (this.B && isVisible() && isAdded()) {
            return true;
        }
        return false;
    }

    public final ImageView xV() {
        View view = getView();
        if (view != null) {
            return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oli);
        }
        return null;
    }

    public final void CV() {
        if (isVisible() && isAdded() && this.B) {
            C1AIS c1ais = ((C1AIU) this.l.getValue()).LIZIZ;
            if (c1ais != null) {
                c1ais.LJIIIIZZ();
            }
            this.C.onNext(new Object());
            this.B = false;
            C1AHQ c1ahqBV = BV();
            c1ahqBV.getClass();
            c1ahqBV.l = "default";
        }
    }

    public final void LLLIIIIL() {
        LearningSimpleVideoView learningSimpleVideoView;
        IPlayerManager iPlayerManager;
        if (this.k == null || (learningSimpleVideoView = this.f7724m) == null) {
            return;
        }
        Context context = learningSimpleVideoView.getContext();
        Intrinsics.checkNotNull(context);
        C19258310Fu c19258310Fu = new C19258310Fu(LearningScene.ID.LEARNING);
        c19258310Fu.LIZJ = "homepage_learn";
        c19258310Fu.LIZIZ.put("outer_type", "top_big_card");
        LearningScene learningSceneLIZ = c19258310Fu.LIZ();
        Aweme aweme = this.k;
        AbstractC20184013rX abstractC20184013rXZV = zV();
        if (abstractC20184013rXZV != null) {
            iPlayerManager = abstractC20184013rXZV.LJIIL;
        } else {
            iPlayerManager = null;
        }
        PageJumper.LIZJ(context, learningSceneLIZ, aweme, iPlayerManager);
    }

    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseQuickFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        String aid;
        super.onResume();
        LearningBigCardComponentExtension.Companion.getClass();
        Map<String, Bitmap> map = LearningBigCardComponentExtension.lastFrameMap;
        Aweme aweme = this.k;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Bitmap bitmap = map.get(aid);
        if (bitmap != null) {
            ImageView imageViewXV = xV();
            if (imageViewXV != null) {
                imageViewXV.setImageDrawable(new BitmapDrawable(bitmap));
            }
            ImageView imageViewXV2 = xV();
            if (imageViewXV2 != null) {
                ViewExtensionsKt.LJIIIIZZ(imageViewXV2);
            }
            LearningBigCardComponentExtension.lastFrameMap.clear();
        } else {
            showCover();
        }
        EV();
    }

    public final void showCover() {
        UrlModel cover;
        Video video;
        ImageView imageViewXV = xV();
        if (imageViewXV == null) {
            return;
        }
        Aweme aweme = this.k;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            cover = video.getCover();
        } else {
            cover = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad.intoImageView(imageViewXV);
        lightenImageRequestBuilderLoad.display((ImageDisplayListener) this.q.getValue());
        imageViewXV.setVisibility(0);
    }

    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseQuickFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.o = false;
        BV().b.removeObserver(this.f7725t);
        BV().h.removeObserver(this.u);
        BV().e.removeObserver(this.v);
        AV().getFragment().getLifecycle().removeObserver(this.z);
        AbstractC20184013rX abstractC20184013rXZV = zV();
        if (abstractC20184013rXZV != null) {
            C20182713rK c20182713rK = this.y;
            if (c20182713rK == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playMob");
                c20182713rK = null;
            }
            abstractC20184013rXZV.LJI(c20182713rK);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseQuickFragment
    public final List<Pair<Integer, QPresenter>> subPresenters() {
        VideoBigCardInteractivePresenter videoBigCardInteractivePresenter = new VideoBigCardInteractivePresenter(AV(), this.j);
        videoBigCardInteractivePresenter.j = this;
        this.x = videoBigCardInteractivePresenter;
        Pair[] pairArr = new Pair[2];
        Integer numValueOf = Integer.valueOf(R.id.olk);
        pairArr[0] = new Pair(numValueOf, new VideoBigCardNotLikePresenter(AV(), this.j));
        VideoBigCardInteractivePresenter videoBigCardInteractivePresenter2 = this.x;
        if (videoBigCardInteractivePresenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactivePresenter");
            videoBigCardInteractivePresenter2 = null;
        }
        pairArr[1] = new Pair(numValueOf, videoBigCardInteractivePresenter2);
        return CollectionsKt__CollectionsKt.mutableListOf(pairArr);
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [X.1AIN] */
    public LearningVideoFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.l = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 61));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(26));
        this.p = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 58));
        this.q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 59));
        this.r = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 26));
        this.s = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 62));
        this.f7725t = new AObjectS182S0100000_46(this, 6);
        this.u = new AObjectS182S0100000_46(this, 5);
        this.v = new AObjectS182S0100000_46(this, 7);
        this.w = new C1AIW();
        this.z = new ByteXGenericLifecycleObserver() { // from class: X.1AIN
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_PAUSE) {
                    contextPause();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void contextPause() {
                this.a.CV();
            }
        };
        this.A = R.layout.__res_0x7f0d2172;
        PublishSubject<Object> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.C = publishSubjectCreate;
        Observable<Object> observableDelay = publishSubjectCreate.delay(60L, TimeUnit.MILLISECONDS);
        Intrinsics.checkNotNullExpressionValue(observableDelay, "delay(...)");
        Disposable disposableLJIIIIZZ = CommonUtilsKt.LJIIIIZZ(CommonUtilsKt.LJIJ(observableDelay), new ALambdaS930S0100000_46(this, 32));
        Intrinsics.checkNotNullParameter(disposableLJIIIIZZ, "<this>");
        C1075160dyZ c1075160dyZ = this.c;
        c1075160dyZ.getClass();
        c1075160dyZ.LIZ(disposableLJIIIIZZ);
    }

    public final void EV() {
        LearningSimpleVideoView learningSimpleVideoView;
        C1AIS c1ais;
        if (isVisible() && isAdded()) {
            VideoBigCardInteractivePresenter videoBigCardInteractivePresenter = null;
            if (Intrinsics.areEqual(BV().f4562m, this.k)) {
                BV().f4562m = null;
                BV().c.postValue(this.k);
                return;
            }
            C1AIW c1aiw = this.w;
            BV();
            c1aiw.getClass();
            InterfaceC882380Ycj interfaceC882380Ycj = this.g;
            if (interfaceC882380Ycj == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollPage");
                interfaceC882380Ycj = null;
            }
            interfaceC882380Ycj.de().LIZLLL(this.w);
            this.w.p = new ALambdaS877S0100000_46(this, 60);
            InterfaceC882380Ycj interfaceC882380Ycj2 = this.g;
            if (interfaceC882380Ycj2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollPage");
                interfaceC882380Ycj2 = null;
            }
            ScrollStateObserver scrollStateObserverLIZ = interfaceC882380Ycj2.de().LIZ();
            if (this.j == BV().i) {
                if (Intrinsics.areEqual(scrollStateObserverLIZ, this.w)) {
                    AbstractC20184013rX abstractC20184013rXZV = zV();
                    if (abstractC20184013rXZV != null && (c1ais = abstractC20184013rXZV.LJFF) != null) {
                        c1ais.LJLJLLL(0L);
                    }
                } else {
                    showCover();
                }
                VideoBigCardInteractivePresenter videoBigCardInteractivePresenter2 = this.x;
                if (videoBigCardInteractivePresenter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactivePresenter");
                } else {
                    videoBigCardInteractivePresenter = videoBigCardInteractivePresenter2;
                }
                videoBigCardInteractivePresenter.Z();
            }
            this.B = true;
            if (scrollStateObserverLIZ == null && (learningSimpleVideoView = this.f7724m) != null) {
                TimonTransmit.android_view_View_postDelayed(learningSimpleVideoView, new Runnable() { // from class: X.1AIL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC882380Ycj interfaceC882380Ycj3 = this.a.g;
                        if (interfaceC882380Ycj3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("scrollPage");
                            interfaceC882380Ycj3 = null;
                        }
                        interfaceC882380Ycj3.de().LIZ();
                    }
                }, 500L);
            }
        }
    }

    @Override // X.InterfaceC20184413rb
    public final long Y0(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Long l = (Long) ((LinkedHashMap) BV().j).get(aid);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final void FV(long j) {
        C1AIS c1ais;
        if (CommonUtilsKt.LJIILJJIL(Boolean.valueOf(this.B))) {
            LearningSimpleVideoView learningSimpleVideoView = this.f7724m;
            if (learningSimpleVideoView != null) {
                TimonTransmit.android_view_View_postDelayed(learningSimpleVideoView, new Runnable() { // from class: X.1AHb
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.FV(0L);
                    }
                }, 200L);
                return;
            }
            return;
        }
        AbstractC20184013rX abstractC20184013rXZV = zV();
        if (abstractC20184013rXZV != null && (c1ais = abstractC20184013rXZV.LJFF) != null) {
            c1ais.LJLJLLL(j);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        int i = 0;
        if (arguments != null) {
            i = arguments.getInt("position", 0);
        }
        this.j = i;
        this.k = ((C414000G5b) ((ArrayList) BV().d).get(this.j)).LIZIZ();
        AV().getFragment().getLifecycle().addObserver(this.z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseQuickFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        LearningSimpleVideoView learningSimpleVideoView;
        UrlModel cover;
        Video video;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = getView();
        C20182713rK playMob = null;
        if (view2 != null) {
            learningSimpleVideoView = (LearningSimpleVideoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._4bi_res_0x7f0ac4e6);
        } else {
            learningSimpleVideoView = null;
        }
        this.f7724m = learningSimpleVideoView;
        if (learningSimpleVideoView != null) {
            learningSimpleVideoView.setPlayControl(this);
        }
        AbstractC20184013rX abstractC20184013rXZV = zV();
        Intrinsics.checkNotNull(abstractC20184013rXZV);
        C20182513rI c20182513rI = new C20182513rI(31);
        c20182513rI.LIZIZ = "homepage_learn";
        c20182513rI.LIZ("outer_type", "top_big_card");
        c20182513rI.LIZ("inner_rank", GeckoXAdapter.INVALID_BUCKET_ID);
        this.y = new C20182713rK(abstractC20184013rXZV, c20182513rI);
        BV().b.observe(AV().getFragment().getViewLifecycleOwner(), this.f7725t);
        BV().h.observe(AV().getFragment().getViewLifecycleOwner(), this.u);
        BV().e.observe(AV().getFragment().getViewLifecycleOwner(), this.v);
        AbstractC20184013rX abstractC20184013rXZV2 = zV();
        if (abstractC20184013rXZV2 != null) {
            InterfaceC20176413qJ[] interfaceC20176413qJArr = new InterfaceC20176413qJ[1];
            C20182713rK c20182713rK = this.y;
            if (c20182713rK == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playMob");
                c20182713rK = null;
            }
            interfaceC20176413qJArr[0] = c20182713rK;
            abstractC20184013rXZV2.LIZIZ(interfaceC20176413qJArr);
        }
        LearningSimpleVideoView learningSimpleVideoView2 = this.f7724m;
        if (learningSimpleVideoView2 != null) {
            ((ArrayList) learningSimpleVideoView2.p).add(new InterfaceC20184513rc() { // from class: X.1AHl
                @Override // X.InterfaceC20184513rc
                public final boolean intercept() {
                    if (Intrinsics.areEqual(this.LIZ.BV().f4562m, this.LIZ.k)) {
                        return true;
                    }
                    return false;
                }
            });
        }
        Aweme aweme = this.k;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            cover = video.getCover();
        } else {
            cover = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad.intoImageView(xV());
        lightenImageRequestBuilderLoad.display();
        ImageView imageViewXV = xV();
        if (imageViewXV != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageViewXV, new ACListenerS40S0100000_2(this, 1119));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS57S0100000_20(this, 47));
        Aweme aweme2 = this.k;
        AbstractC20184013rX abstractC20184013rXZV3 = zV();
        if (abstractC20184013rXZV3 != null) {
            abstractC20184013rXZV3.LIZIZ(this.r.getValue());
        }
        LearningSimpleVideoView learningSimpleVideoView3 = this.f7724m;
        if (learningSimpleVideoView3 != null) {
            learningSimpleVideoView3.setAweme(aweme2);
            learningSimpleVideoView3.getPlayVideoHelper().LJIILIIL(aweme2);
            learningSimpleVideoView3.getDataProvider().LJIIIIZZ(0);
        }
        C1AIU c1aiu = (C1AIU) this.l.getValue();
        LearningSimpleVideoView learningSimpleVideoView4 = this.f7724m;
        if (learningSimpleVideoView4 != null) {
            Intrinsics.checkNotNull(learningSimpleVideoView4);
            c1aiu.LIZ(learningSimpleVideoView4, this.w);
            C20182713rK c20182713rK2 = this.y;
            if (c20182713rK2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playMob");
            } else {
                playMob = c20182713rK2;
            }
            Intrinsics.checkNotNullParameter(playMob, "playMob");
        }
    }
}
