package com.ss.android.ugc.aweme.commercialize.feed.photo;

import X.C08MQ;
import X.C08OU;
import X.C08OV;
import X.C0G0D;
import X.C146D;
import X.C1567830qnC;
import X.C1572910qvO;
import X.C1657820t8L;
import X.C1666190tLq;
import X.C1666530tMO;
import X.C1672940tWj;
import X.C1673080tWx;
import X.C1673100tWz;
import X.C1673220tXB;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C193E;
import X.C193I;
import X.C195J;
import X.C197U;
import X.C21401518iQ;
import X.C215293197g;
import X.C951690alQ;
import X.InterfaceC944310aZW;
import X.InterfaceC970480bFj;
import X.InterpolatorC836940Wld;
import Y.AObjectS168S0100000_31;
import Y.AObjectS170S0100000_33;
import Y.AObjectS280S0000000_1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.StyleTemplate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.card.AdNativeCardModule;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.exp.SearchAdNativeBtnExp;
import com.ss.android.ugc.aweme.commercialize.feed.photo.exp.PhotoAdComponentShowOptExp;
import com.ss.android.ugc.aweme.commercialize.log.AdLogRawAdInterceptorServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.AdComponentShouldLoadService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.ImageAdData;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class AdPhotoControlComponent extends BaseAdFeedComponent {
    public View A;
    public ViewGroup B;
    public C08MQ C;
    public C1673220tXB D;
    public C1567830qnC E;
    public final C1666190tLq F;
    public boolean G;
    public final QUIManager H;
    public final Handler H0;
    public QUIModule I;

    /* renamed from: J, reason: collision with root package name */
    public IFeedSlidesPhotosVM f9185J;
    public FeedItemFragmentVM K;
    public C195J L;
    public final AObjectS170S0100000_33 L0;
    public C1572910qvO M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f9186O;
    public boolean P;
    public final AObjectS170S0100000_33 P0;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public final AObjectS170S0100000_33 V0;
    public final AObjectS168S0100000_31 W;

    /* renamed from: X, reason: collision with root package name */
    public final List<AnimatorSet> f9187X;

    /* renamed from: Y, reason: collision with root package name */
    public C1666530tMO f9188Y;
    public final AObjectS170S0100000_33 Z;
    public final AObjectS170S0100000_33 b1;
    public final AObjectS168S0100000_31 g1;
    public final AObjectS280S0000000_1 p1;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.AdPhotoHardAdControlCenter;
    }

    public final Aweme LJJLIIIJL() {
        return this.a.getAweme();
    }

    public final ImageAdData LJJLIIIJLJLI() {
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LJJLIIIJL());
        if (awemeRawAdLIZIZ != null) {
            return awemeRawAdLIZIZ.getImageAdData();
        }
        return null;
    }

    public final boolean LJJLIL() {
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LJJLIIIJL());
        if (awemeRawAdLIZIZ != null) {
            return Intrinsics.areEqual(awemeRawAdLIZIZ.getDisableRevealButton(), Boolean.TRUE);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() throws JSONException {
        QArchLiveData<Integer> qArchLiveData;
        super.LJJJJL();
        QUIModule qUIModule = this.I;
        if (qUIModule != null) {
            this.H.unbind(qUIModule.getClass());
        }
        this.T = 0;
        this.I = null;
        C08MQ c08mq = this.C;
        if (c08mq != null && (qArchLiveData = c08mq.c) != null) {
            qArchLiveData.removeObserver(this.W);
        }
        AdLogRawAdInterceptorServiceImpl.LIZJ().LIZ(this.f9188Y);
    }

    public final void LJJLJ() {
        this.S = 0;
        C1672940tWj.LIZ = 0;
        this.P = false;
        this.Q = false;
        this.R = false;
        this.U = 0;
        this.G = false;
        ImageAdData imageAdDataLJJLIIIJLJLI = LJJLIIIJLJLI();
        if (imageAdDataLJJLIIIJLJLI != null && imageAdDataLJJLIIIJLJLI.getHideDescArea()) {
            ViewGroup viewGroup = this.B;
            if (viewGroup != null) {
                viewGroup.setVisibility(4);
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.B;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setAlpha(1.0f);
        viewGroup2.setTranslationY(0.0f);
        viewGroup2.setTranslationX(0.0f);
        viewGroup2.setVisibility(0);
    }

    public final void LJJLJLI() {
        ImageAdData imageAdDataLJJLIIIJLJLI = LJJLIIIJLJLI();
        boolean z = false;
        if (imageAdDataLJJLIIIJLJLI != null && imageAdDataLJJLIIIJLJLI.getAdType() == 1) {
            z = true;
        }
        if (z && !this.G) {
            this.H0.sendEmptyMessage(5);
            this.H0.sendEmptyMessageDelayed(4, 3300L);
        } else {
            this.H0.sendEmptyMessageDelayed(4, PageSessionHandleDelay.DEFAULT);
        }
    }

    public final void LJJLIIIJJIZ() {
        C1673830tYA<Pair<Boolean, Boolean>> c1673830tYA;
        ImageAdData imageAdDataLJJLIIIJLJLI = LJJLIIIJLJLI();
        if ((imageAdDataLJJLIIIJLJLI == null || imageAdDataLJJLIIIJLJLI.getAdType() == 1 || imageAdDataLJJLIIIJLJLI.getAdType() == 0 || CommonAdDataBaseUtils.LJL(LJJLIIIJL())) && this.U == 1 && !this.G) {
            C1673220tXB c1673220tXB = this.D;
            if (c1673220tXB != null && (c1673830tYA = c1673220tXB.b) != null) {
                c1673830tYA.setValue(new Pair<>(Boolean.valueOf(this.f9186O), Boolean.valueOf(CommonAdDataBaseUtils.LJL(LJJLIIIJL()))));
            }
            this.G = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        C1673830tYA<Long> c1673830tYA;
        QArchLiveData<Object> qArchLiveData;
        C1673830tYA<Boolean> c1673830tYA2;
        C1657820t8L c1657820t8LPT0;
        C1657820t8L c1657820t8LGJ;
        C1657820t8L c1657820t8LUE0;
        C1657820t8L c1657820t8LWC;
        super.LJJJJJL();
        LJJLJ();
        Fragment fragment = this.a.getFragment();
        if (fragment == null) {
            return;
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.f9185J;
        if (iFeedSlidesPhotosVM != null && (c1657820t8LWC = iFeedSlidesPhotosVM.wC()) != null) {
            c1657820t8LWC.LIZ(fragment, this.P0, true, AFLambdaS377S0000000_19.get$arr$(33));
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM2 = this.f9185J;
        if (iFeedSlidesPhotosVM2 != null && (c1657820t8LUE0 = iFeedSlidesPhotosVM2.UE0()) != null) {
            c1657820t8LUE0.LIZ(fragment, this.L0, true, AFLambdaS377S0000000_19.get$arr$(33));
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM3 = this.f9185J;
        if (iFeedSlidesPhotosVM3 != null && (c1657820t8LGJ = iFeedSlidesPhotosVM3.GJ()) != null) {
            c1657820t8LGJ.LIZJ(fragment, this.b1);
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM4 = this.f9185J;
        if (iFeedSlidesPhotosVM4 != null && (c1657820t8LPT0 = iFeedSlidesPhotosVM4.pT0()) != null) {
            c1657820t8LPT0.LIZ(fragment, this.g1, true, AFLambdaS377S0000000_19.get$arr$(33));
        }
        C195J c195j = this.L;
        if (c195j != null && (c1673830tYA2 = c195j.v) != null) {
            c1673830tYA2.observe(fragment, this.p1, false);
        }
        C1572910qvO c1572910qvO = this.M;
        if (c1572910qvO != null && (qArchLiveData = c1572910qvO.q) != null) {
            qArchLiveData.observe(fragment, this.V0);
        }
        ImageAdData imageAdDataLJJLIIIJLJLI = LJJLIIIJLJLI();
        if (imageAdDataLJJLIIIJLJLI != null) {
            Integer numValueOf = Integer.valueOf(imageAdDataLJJLIIIJLJLI.getAdType());
            if (numValueOf.intValue() == 1) {
                numValueOf.intValue();
                this.U = 1;
            }
        }
        C1567830qnC c1567830qnC = this.E;
        if (c1567830qnC != null && (c1673830tYA = c1567830qnC.b) != null) {
            c1673830tYA.observe(fragment, this.Z, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        QArchLiveData<Integer> qArchLiveData;
        C1673830tYA<Boolean> c1673830tYA;
        QArchLiveData<Object> qArchLiveData2;
        C1673830tYA<Long> c1673830tYA2;
        C1657820t8L c1657820t8LPT0;
        C1657820t8L c1657820t8LGJ;
        C1657820t8L c1657820t8LUE0;
        C1657820t8L c1657820t8LWC;
        super.LJJJJLI();
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.f9185J;
        if (iFeedSlidesPhotosVM != null && (c1657820t8LWC = iFeedSlidesPhotosVM.wC()) != null) {
            c1657820t8LWC.LJFF(this.P0);
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM2 = this.f9185J;
        if (iFeedSlidesPhotosVM2 != null && (c1657820t8LUE0 = iFeedSlidesPhotosVM2.UE0()) != null) {
            c1657820t8LUE0.LJFF(this.L0);
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM3 = this.f9185J;
        if (iFeedSlidesPhotosVM3 != null && (c1657820t8LGJ = iFeedSlidesPhotosVM3.GJ()) != null) {
            c1657820t8LGJ.LJFF(this.b1);
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM4 = this.f9185J;
        if (iFeedSlidesPhotosVM4 != null && (c1657820t8LPT0 = iFeedSlidesPhotosVM4.pT0()) != null) {
            c1657820t8LPT0.LJFF(this.g1);
        }
        C1567830qnC c1567830qnC = this.E;
        if (c1567830qnC != null && (c1673830tYA2 = c1567830qnC.b) != null) {
            c1673830tYA2.removeObserver(this.Z);
        }
        C1572910qvO c1572910qvO = this.M;
        if (c1572910qvO != null && (qArchLiveData2 = c1572910qvO.q) != null) {
            qArchLiveData2.removeObserver(this.V0);
        }
        C195J c195j = this.L;
        if (c195j != null && (c1673830tYA = c195j.v) != null) {
            c1673830tYA.removeObserver(this.p1);
        }
        LJJLJ();
        Iterator it = ((ArrayList) this.f9187X).iterator();
        while (it.hasNext()) {
            ((AnimatorSet) it.next()).cancel();
        }
        ((ArrayList) this.f9187X).clear();
        C08MQ c08mq = this.C;
        if (c08mq != null && (qArchLiveData = c08mq.a) != null) {
            qArchLiveData.setValue(-1);
        }
        ViewGroup viewGroup = this.B;
        if (viewGroup != null) {
            viewGroup.setAlpha(1.0f);
            viewGroup.setTranslationY(0.0f);
            viewGroup.setTranslationX(0.0f);
            viewGroup.setVisibility(0);
        }
    }

    public final void LJJLIIIJLLLLLLLZ() {
        Object objCreateFailure;
        List<ImageUrlStruct> list;
        ImageUrlStruct imageUrlStruct;
        ImageAdData imageAdDataLJJLIIIJLJLI;
        if (this.P) {
            if (this.U == 0) {
                this.H0.sendEmptyMessage(6);
                this.H0.sendEmptyMessage(7);
            }
            if (!AdComponentShouldLoadService.LJJJJZI().LJIIJJI(this.a) && !AwemeRawAdExtensions.LJIILJJIL(this.a.getAweme())) {
                if (AdComponentShouldLoadService.LJJJJZI().LJJJJJ(this.a) && (imageAdDataLJJLIIIJLJLI = LJJLIIIJLJLI()) != null && imageAdDataLJJLIIIJLJLI.getAdType() == 0) {
                    if (this.U == 0) {
                        this.H0.sendEmptyMessage(1);
                        return;
                    }
                    return;
                }
                Object obj = null;
                try {
                    Aweme awemeLJJLIIIJL = LJJLIIIJL();
                    if (awemeLJJLIIIJL != null && (list = awemeLJJLIIIJL.images) != null && (imageUrlStruct = list.get(C1672940tWj.LIZ)) != null) {
                        objCreateFailure = imageUrlStruct.uri;
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.pho.adp9", "slanddis1natcom2", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                String str = (String) obj;
                if (str == null) {
                    str = "";
                }
                C1572910qvO c1572910qvO = this.M;
                if (c1572910qvO != null) {
                    int i = C1672940tWj.LIZ;
                    c1572910qvO.x.setValue(new C1673100tWz(str, i, true, i, this.S, !this.f9186O));
                }
                if (!this.Q && !LJJLIL()) {
                    ImageAdData imageAdDataLJJLIIIJLJLI2 = LJJLIIIJLJLI();
                    if (imageAdDataLJJLIIIJLJLI2 != null && imageAdDataLJJLIIIJLJLI2.getAdType() == 0) {
                        ImageAdData imageAdDataLJJLIIIJLJLI3 = LJJLIIIJLJLI();
                        if (imageAdDataLJJLIIIJLJLI3 != null && imageAdDataLJJLIIIJLJLI3.getHideNativeCard() == 1) {
                            if (this.U == 0) {
                                this.H0.sendEmptyMessage(1);
                            }
                            if (!this.G) {
                                this.H0.sendEmptyMessage(5);
                            }
                        } else if (this.U == 0) {
                            LJJLJLI();
                        }
                    }
                    ImageAdData imageAdDataLJJLIIIJLJLI4 = LJJLIIIJLJLI();
                    if (imageAdDataLJJLIIIJLJLI4 != null && imageAdDataLJJLIIIJLJLI4.getAdType() == 1 && this.U == 1) {
                        LJJLJLI();
                    }
                }
                this.Q = true;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0tMO] */
    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        int size;
        Integer numValueOf;
        C1673830tYA<Boolean> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        List<ImageUrlStruct> list;
        C1673220tXB c1673220tXB;
        C1567830qnC c1567830qnC;
        C195J c195j;
        FeedItemFragmentVM feedItemFragmentVM;
        C08MQ c08mq;
        C1572910qvO c1572910qvO;
        QArchLiveData<Integer> qArchLiveData;
        List<ImageUrlStruct> list2;
        super.LJJIJLIJ();
        Aweme awemeLJJLIIIJL = LJJLIIIJL();
        if (awemeLJJLIIIJL != null && (list2 = awemeLJJLIIIJL.images) != null) {
            size = list2.size();
        } else {
            size = 0;
        }
        this.T = size;
        Fragment fragment = this.a.getFragment();
        ViewGroup viewGroup = null;
        if (fragment != null) {
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                c1673220tXB = (C1673220tXB) viewModelProviderLIZ.get(C1673220tXB.class);
            } else {
                c1673220tXB = null;
            }
            this.D = c1673220tXB;
            ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ2 != null) {
                c1567830qnC = (C1567830qnC) viewModelProviderLIZ2.get(C1567830qnC.class);
            } else {
                c1567830qnC = null;
            }
            this.E = c1567830qnC;
            this.f9185J = PhotosService.LIZIZ.getFeedSlidesPhotosVM(fragment);
            ViewModelProvider viewModelProviderLIZ3 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ3 != null) {
                c195j = (C195J) viewModelProviderLIZ3.get(C195J.class);
            } else {
                c195j = null;
            }
            this.L = c195j;
            ViewModelProvider viewModelProviderLIZ4 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ4 != null) {
                feedItemFragmentVM = (FeedItemFragmentVM) viewModelProviderLIZ4.get(FeedItemFragmentVM.class);
            } else {
                feedItemFragmentVM = null;
            }
            this.K = feedItemFragmentVM;
            ViewModelProvider viewModelProviderLIZ5 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ5 != null) {
                c08mq = (C08MQ) viewModelProviderLIZ5.get(C08MQ.class);
            } else {
                c08mq = null;
            }
            this.C = c08mq;
            ViewModelProvider viewModelProviderLIZ6 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ6 != null) {
                c1572910qvO = (C1572910qvO) viewModelProviderLIZ6.get(C1572910qvO.class);
            } else {
                c1572910qvO = null;
            }
            this.M = c1572910qvO;
            C08MQ c08mq2 = this.C;
            if (c08mq2 != null && (qArchLiveData = c08mq2.c) != null) {
                qArchLiveData.observe(fragment, this.W);
            }
        }
        this.A = this.a.getRootView();
        C1666190tLq c1666190tLq = this.F;
        C146D provider = this.a;
        c1666190tLq.getClass();
        Intrinsics.checkNotNullParameter(provider, "provider");
        c1666190tLq.LIZJ = provider;
        Aweme awemeLIZ = c1666190tLq.LIZ();
        if (awemeLIZ != null && (list = awemeLIZ.images) != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        c1666190tLq.LJI = C0G0D.LJI(numValueOf);
        Fragment fragmentLIZIZ = c1666190tLq.LIZIZ();
        if (fragmentLIZIZ != null) {
            c1666190tLq.LIZ = C08OV.LIZ(fragmentLIZIZ, 6);
            ViewModelProvider viewModelProviderLIZ7 = C951690alQ.LIZ(fragmentLIZIZ, null, true);
            if (viewModelProviderLIZ7 != null) {
                viewModelProviderLIZ7.get(FeedItemFragmentVM.class);
            }
            c1666190tLq.LIZIZ = PhotosService.LIZIZ.getFeedSlidesPhotosVM(fragmentLIZIZ);
            C1673740tY1 c1673740tY1 = c1666190tLq.LIZ;
            if (c1673740tY1 != null && (c1673830tYA2 = c1673740tY1.b) != null) {
                c1673830tYA2.observe(fragmentLIZIZ, c1666190tLq.LIZLLL, false);
            }
            C1673740tY1 c1673740tY12 = c1666190tLq.LIZ;
            if (c1673740tY12 != null && (c1673830tYA = c1673740tY12.d) != null) {
                c1673830tYA.observe(fragmentLIZIZ, c1666190tLq.LJ, false);
            }
        }
        View rootView = this.a.getRootView();
        if (rootView != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.bh4);
        }
        this.B = viewGroup;
        this.f9188Y = new InterfaceC970480bFj() { // from class: X.0tMO
            public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf("click", "pause", "resume", "realtime_click", "othershow", "info_show");

            @Override // X.InterfaceC970480bFj
            public final void LIZ(Aweme aweme, C19818112Zc innerAdLog) {
                ImageUrlStruct imageUrlStruct;
                String str;
                Intrinsics.checkNotNullParameter(innerAdLog, "innerAdLog");
                if (aweme != null && AwemeRawAdExtensions.LJIIJ(aweme)) {
                    if (TextUtils.equals(innerAdLog.LIZIZ, "othershow")) {
                        innerAdLog.LIZJ("multi_image", Scene.SCENE_SERVICE);
                    }
                    if (!Intrinsics.areEqual(innerAdLog.LIZ, "draw_ad") && !Intrinsics.areEqual(innerAdLog.LIZ, "attention_ad")) {
                        return;
                    }
                    String str2 = innerAdLog.LIZIZ;
                    if (this.LIZ.contains(str2) && str2 != null) {
                        innerAdLog.LIZLLL(Long.valueOf(C1672940tWj.LIZ()), "duration");
                        List<ImageUrlStruct> list3 = aweme.images;
                        if (list3 != null && (imageUrlStruct = list3.get(C1672940tWj.LIZ)) != null && (str = imageUrlStruct.uri) != null) {
                            innerAdLog.LIZJ(str, "pic_url");
                            innerAdLog.LIZJ(Integer.valueOf(C1672940tWj.LIZ), "image_list");
                        }
                    }
                }
            }
        };
        AdLogRawAdInterceptorServiceImpl.LIZJ().LIZIZ(this.f9188Y);
    }

    public final void LJJZ() {
        QArchLiveData<Integer> qArchLiveData;
        Context context;
        User author;
        AwemeRawAd awemeRawAdLIZIZ;
        StyleTemplate styleTemplate;
        Map<String, ComponentData> componentDataMap;
        ImageAdData imageAdDataLJJLIIIJLJLI = LJJLIIIJLJLI();
        if ((imageAdDataLJJLIIIJLJLI != null && imageAdDataLJJLIIIJLJLI.getHideNativeCard() == 1) || AdComponentShouldLoadService.LJJJJZI().LJJJJJ(this.a)) {
            return;
        }
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (styleTemplate = awemeRawAdLIZIZ.styleTemplate) != null && (componentDataMap = styleTemplate.getComponentDataMap()) != null && componentDataMap.containsKey("1254")) {
            return;
        }
        ImageAdData imageAdDataLJJLIIIJLJLI2 = LJJLIIIJLJLI();
        AwemeRawAd awemeRawAdLIZIZ2 = null;
        if (imageAdDataLJJLIIIJLJLI2 != null && imageAdDataLJJLIIIJLJLI2.getAdType() != 1 && imageAdDataLJJLIIIJLJLI2.getAdType() != 0) {
            return;
        }
        ImageAdData imageAdDataLJJLIIIJLJLI3 = LJJLIIIJLJLI();
        if (imageAdDataLJJLIIIJLJLI3 != null && imageAdDataLJJLIIIJLJLI3.getAdType() == 1 && !this.G) {
            LJJLIIIJJIZ();
            this.H0.postDelayed(new Runnable() { // from class: X.0tWw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJZ();
                }
            }, 300L);
            return;
        }
        if ((!((Boolean) PhotoAdComponentShowOptExp.LIZ.getValue()).booleanValue() || C193E.LIZIZ(this.a.getAweme())) && this.U != 2) {
            this.U = 2;
            final ViewGroup viewGroup = this.B;
            if (viewGroup != null) {
                ((ArrayList) this.f9187X).clear();
                List<AnimatorSet> list = this.f9187X;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "alpha", 1.0f, 0.0f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewGroup, "translationY", 0.0f, 16.0f);
                objectAnimatorOfFloat.setDuration(200L);
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(0.4f, 0.0f, 0.2f, 1.0f));
                objectAnimatorOfFloat2.setInterpolator(new InterpolatorC836940Wld(0.4f, 0.0f, 0.2f, 1.0f));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.07ut
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        viewGroup.setVisibility(8);
                    }
                });
                animatorSet.start();
                ((ArrayList) list).add(animatorSet);
            }
            Fragment fragment = this.a.getFragment();
            if (fragment != null && this.I == null && (context = fragment.getContext()) != null) {
                Aweme awemeLJJLIIIJL = LJJLIIIJL();
                if (awemeLJJLIIIJL != null) {
                    author = awemeLJJLIIIJL.getAuthor();
                } else {
                    author = null;
                }
                Aweme awemeLJJLIIIJL2 = LJJLIIIJL();
                if (awemeLJJLIIIJL2 != null) {
                    awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJL2);
                }
                if (author != null && awemeRawAdLIZIZ2 != null) {
                    String source = awemeRawAdLIZIZ2.getSource();
                    if (source == null) {
                        source = author.getNickname();
                    }
                    C08OU c08ou = new C08OU(source, awemeRawAdLIZIZ2.getAvatarUser(), awemeRawAdLIZIZ2.getLearnMoreBgColor(), awemeRawAdLIZIZ2.getButtonText(), awemeRawAdLIZIZ2);
                    if (this.A != null) {
                        C197U c197uLJIILLIIL = C215293197g.LIZIZ.LJIILLIIL();
                        View view = this.A;
                        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
                        AdNativeCardModule adNativeCardModuleLJI = c197uLJIILLIIL.LJI(new C1673080tWx((ViewGroup) view));
                        this.I = adNativeCardModuleLJI;
                        if (adNativeCardModuleLJI != null) {
                            this.H.init(adNativeCardModuleLJI, context);
                            this.H.setFragment(fragment);
                            this.H.bind(AdNativeCardModule.class, c08ou);
                        }
                    }
                }
            }
            C08MQ c08mq = this.C;
            if (c08mq != null && (qArchLiveData = c08mq.a) != null) {
                qArchLiveData.setValue(100);
            }
            Fragment fragment2 = this.a.getFragment();
            if (fragment2 != null) {
                FeedRawAdLogServiceImpl.LJLLI().LJJLIL(fragment2.getContext(), LJJLIIIJL());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIL(C21401518iQ command) {
        QArchLiveData<Boolean> qArchLiveData;
        Intrinsics.checkNotNullParameter(command, "command");
        super.LJJIL(command);
        FeedItemFragmentVM feedItemFragmentVM = this.K;
        if (feedItemFragmentVM != null && (qArchLiveData = feedItemFragmentVM.H1) != null) {
            qArchLiveData.setValue(Boolean.valueOf(command.LIZ));
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIZ(int i) {
        int i2;
        if (!this.f9186O) {
            return;
        }
        this.f9186O = false;
        if (!LJJLIL() && (i2 = this.U) != 2 && i2 != 3) {
            QmiHandler.removeMessages2(this.H0, 4);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJIZL(int i) {
        ImageAdData imageAdDataLJJLIIIJLJLI;
        if (this.f9186O) {
            return;
        }
        this.f9186O = true;
        if (LJJLIL()) {
            return;
        }
        if (this.U == 0 && (this.Q || this.R)) {
            this.H0.sendEmptyMessageDelayed(4, PageSessionHandleDelay.DEFAULT);
        }
        if (this.U == 1 && (imageAdDataLJJLIIIJLJLI = LJJLIIIJLJLI()) != null && imageAdDataLJJLIIIJLJLI.getAdType() == 1) {
            LJJLJLI();
        }
    }

    public final void LJJLIIJ(int i) {
        int showButtonPosition;
        ImageAdData imageAdDataLJJLIIIJLJLI = LJJLIIIJLJLI();
        if (imageAdDataLJJLIIIJLJLI != null) {
            showButtonPosition = imageAdDataLJJLIIIJLJLI.getShowButtonPosition();
        } else {
            showButtonPosition = 0;
        }
        if (showButtonPosition > 0) {
            LJJLL(i, 1, 5);
            return;
        }
        if (i == 2) {
            if (this.S != 0 || this.T < 5) {
                return;
            }
            this.H0.sendEmptyMessage(1);
            return;
        }
        if (i != 0 || this.S < 1) {
            return;
        }
        this.H0.sendEmptyMessageDelayed(4, 100L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdPhotoControlComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.F = new C1666190tLq();
        this.H = new QUIManager();
        this.f9186O = true;
        this.W = new AObjectS168S0100000_31(this, 71);
        this.f9187X = new ArrayList();
        this.Z = new AObjectS170S0100000_33(this, 106);
        this.H0 = provider.LJIIIIZZ(0, new ALambdaS917S0100000_33(this, 189));
        this.L0 = new AObjectS170S0100000_33(this, 109);
        this.P0 = new AObjectS170S0100000_33(this, 108);
        this.V0 = new AObjectS170S0100000_33(this, 107);
        this.b1 = new AObjectS170S0100000_33(this, 105);
        this.g1 = new AObjectS168S0100000_31(this, 72);
        this.p1 = new AObjectS280S0000000_1(this, 0);
    }

    public final void LJJLL(int i, int i2, int i3) {
        boolean z;
        int showButtonPosition;
        int changeColorPosition;
        if (i2 == 1 && C193I.LJIIJJI(this.a.getEventType()) && ((Boolean) SearchAdNativeBtnExp.LIZ.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        int i4 = i + 1 + (this.S * this.T);
        ImageAdData imageAdDataLJJLIIIJLJLI = LJJLIIIJLJLI();
        if (imageAdDataLJJLIIIJLJLI == null || (showButtonPosition = imageAdDataLJJLIIIJLJLI.getShowButtonPosition()) <= 0) {
            showButtonPosition = 2;
        }
        if (i4 == showButtonPosition || z) {
            this.H0.sendEmptyMessage(i2);
        }
        ImageAdData imageAdDataLJJLIIIJLJLI2 = LJJLIIIJLJLI();
        if (imageAdDataLJJLIIIJLJLI2 == null || (changeColorPosition = imageAdDataLJJLIIIJLJLI2.getChangeColorPosition()) <= 0) {
            changeColorPosition = 3;
        }
        if (i4 == changeColorPosition || z) {
            this.H0.sendEmptyMessage(i3);
        }
    }
}
