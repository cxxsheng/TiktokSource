package com.ss.android.ugc.aweme.ad.feed.lynx;

import X.C146D;
import X.C1572550quo;
import X.C193D;
import X.C193J;
import X.C194A;
import X.C20027413Hp;
import X.C20210413vn;
import X.C21401518iQ;
import X.C951690alQ;
import X.C951700alR;
import X.C951810alc;
import X.ViewOnLayoutChangeListenerC215309197w;
import Y.AObjectS181S0100000_44;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.feed.lynx.FeedBaseAdLightFeedbackComponent;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.depend.AdSimilarTypeDependImpl;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.disposables.Disposable;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public abstract class FeedBaseAdLightFeedbackComponent extends BaseAdFeedComponent {
    public static final Map<Integer, String> V = MapsKt__MapsKt.mapOf(TuplesKt.to(-1, "default"), TuplesKt.to(1, FreeSpaceBox.TYPE), TuplesKt.to(2, "low_quality"), TuplesKt.to(3, "finish"), TuplesKt.to(4, "repeat"));
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public C1572550quo D;
    public Disposable E;
    public boolean F;
    public boolean G;
    public final Map<Integer, String[]> H;
    public FeedbackSceneInfo I;

    /* renamed from: J, reason: collision with root package name */
    public FeedbackSceneInfo f8491J;
    public boolean K;
    public int L;
    public boolean M;
    public C20210413vn N;

    /* renamed from: O, reason: collision with root package name */
    public final C20027413Hp f8492O;
    public final ViewOnLayoutChangeListenerC215309197w P;
    public C194A Q;
    public C951700alR R;
    public boolean S;
    public final AObjectS181S0100000_44 T;
    public final AObjectS181S0100000_44 U;

    public abstract void LJJLIIIJL(AdLynxContainerModel adLynxContainerModel, Fragment fragment);

    public abstract void LJJLIIIJLJLI(FrameLayout frameLayout, FeedbackSceneInfo feedbackSceneInfo);

    public abstract void LJJLJLI();

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        this.S = false;
        LJJLIL(false);
    }

    public final FrameLayout LJJLIIIJJIZ() {
        return (FrameLayout) this.B.getValue();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        super.LJJJJJL();
        C193J c193j = C193J.LIZIZ;
        String eventType = this.a.getEventType();
        c193j.getClass();
        if (C193J.LIZJ(eventType)) {
            LJJLJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        super.LJJJJL();
        FrameLayout frameLayoutLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (frameLayoutLJJLIIIJJIZ != null && frameLayoutLJJLIIIJJIZ.getChildCount() > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayoutLJJLIIIJJIZ);
        }
        Disposable disposable = this.E;
        if (disposable != null) {
            disposable.dispose();
        }
        this.E = null;
        this.G = false;
        this.M = false;
        this.N = null;
    }

    public void LJJLL() {
        FeedbackSceneInfo feedbackSceneInfo;
        if (!this.K && this.L >= 2 && this.f8491J != null && this.G && !this.M && (feedbackSceneInfo = this.f8491J) != null && new SecureRandom().nextInt(10000) < feedbackSceneInfo.getDisplayRatio()) {
            this.K = true;
            if (this.F) {
                LJJLIIJ(feedbackSceneInfo.getScene());
            } else {
                LJJZ(feedbackSceneInfo);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        C1572550quo c1572550quo;
        C194A c194a;
        C951700alR c951700alR;
        super.LJJIJLIJ();
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            C20210413vn c20210413vn = null;
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                c1572550quo = (C1572550quo) viewModelProviderLIZ.get(C1572550quo.class);
            } else {
                c1572550quo = null;
            }
            this.D = c1572550quo;
            ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ2 != null) {
                c194a = (C194A) viewModelProviderLIZ2.get(C194A.class);
            } else {
                c194a = null;
            }
            this.Q = c194a;
            ViewModelProvider viewModelProviderLIZ3 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ3 != null) {
                c951700alR = (C951700alR) viewModelProviderLIZ3.get(C951700alR.class);
            } else {
                c951700alR = null;
            }
            this.R = c951700alR;
            ViewModelProvider viewModelProviderLIZ4 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ4 != null) {
                c20210413vn = (C20210413vn) viewModelProviderLIZ4.get(C20210413vn.class);
            }
            this.N = c20210413vn;
        }
    }

    public final void LJJLIIIJLLLLLLLZ() {
        QArchLiveData<Integer> qArchLiveData;
        FrameLayout frameLayoutLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (frameLayoutLJJLIIIJJIZ != null && frameLayoutLJJLIIIJJIZ.getVisibility() == 8) {
            return;
        }
        Rect rectLIZLLL = ViewUtils.LIZLLL(LJJLIIIJJIZ());
        View view = (View) this.C.getValue();
        if (view != null) {
            int i = rectLIZLLL.top;
            if (view.getVisibility() != 8) {
                Context context = this.a.getContext();
                int iLJ = AdSimilarTypeDependImpl.LIZ().LJ(context, this.a.getAweme());
                Rect rectLIZLLL2 = ViewUtils.LIZLLL(view);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin += (rectLIZLLL2.bottom - i) + ((int) UIUtils.dip2Px(context, 1.0f)) + iLJ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                C1572550quo c1572550quo = this.D;
                if (c1572550quo != null && (qArchLiveData = c1572550quo.a) != null) {
                    qArchLiveData.setValue(Integer.valueOf((int) view.getY()));
                }
            }
        }
    }

    public final void LJJLJ() {
        AwemeRawAd awemeRawAdLIZIZ;
        FrameLayout frameLayoutLJJLIIIJJIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        List<AdLynxContainerModel> adLynxContainerModel;
        QArchLiveData<Object> qArchLiveData;
        QArchLiveData<Object> qArchLiveData2;
        AwemeRawAd awemeRawAdLIZIZ3;
        List<AdLynxContainerModel> adLynxContainerModel2;
        if (!C193D.LIZIZ(this.a.getAweme()) && !C193D.LIZJ(this.a.getEventType()) && !C193D.LJFF(this.a.getAweme())) {
            Aweme aweme = this.a.getAweme();
            Object obj = null;
            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getCreativeId() != null) {
                if (this.G) {
                    LJJLJLI();
                    return;
                }
                Fragment fragment = this.a.getFragment();
                if (fragment != null && (frameLayoutLJJLIIIJJIZ = LJJLIIIJJIZ()) != null) {
                    Aweme aweme2 = this.a.getAweme();
                    if (aweme2 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (adLynxContainerModel2 = awemeRawAdLIZIZ3.getAdLynxContainerModel()) != null) {
                        Iterator<T> it = adLynxContainerModel2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (((AdLynxContainerModel) next).getLynxType() == 5) {
                                if (next != null) {
                                    return;
                                }
                            }
                        }
                    }
                    Aweme aweme3 = this.a.getAweme();
                    if (aweme3 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && (adLynxContainerModel = awemeRawAdLIZIZ2.getAdLynxContainerModel()) != null) {
                        Iterator<T> it2 = adLynxContainerModel.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next2 = it2.next();
                            if (((AdLynxContainerModel) next2).getLynxType() == 1) {
                                obj = next2;
                                break;
                            }
                        }
                        AdLynxContainerModel adLynxContainerModel3 = (AdLynxContainerModel) obj;
                        if (adLynxContainerModel3 != null && !TextUtils.isEmpty(adLynxContainerModel3.getLynxRawData())) {
                            LJJLIIIJL(adLynxContainerModel3, fragment);
                            adLynxContainerModel3.getLynxRawData();
                            LJJLIIIJLJLI(frameLayoutLJJLIIIJJIZ, this.I);
                            C194A c194a = this.Q;
                            if (c194a != null && (qArchLiveData2 = c194a.a) != null) {
                                qArchLiveData2.observe(fragment, this.T);
                            }
                            C951700alR c951700alR = this.R;
                            if (c951700alR != null && (qArchLiveData = c951700alR.c) != null) {
                                qArchLiveData.observe(fragment, this.U);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIL(C21401518iQ command) {
        Intrinsics.checkNotNullParameter(command, "command");
        super.LJJIL(command);
        LJJLIL(!command.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJI(C951810alc params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJJJI(params);
        if (!this.f) {
            return;
        }
        this.L++;
        LJJLL();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJI(String str) {
        super.LJJJJI(str);
        C193J c193j = C193J.LIZIZ;
        String eventType = this.a.getEventType();
        c193j.getClass();
        if (!C193J.LIZJ(eventType)) {
            LJJLJ();
        }
    }

    public final void LJJZ(FeedbackSceneInfo data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.G && !this.M && !this.S) {
            int scene = data.getScene();
            final long popUpDuration = (long) (data.getPopUpDuration() * 1000);
            MainThreadExecutor.INSTANCE.LIZ(data.getShowFeedbackSeconds() * 1000, new Runnable() { // from class: X.197u
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJLIL(true);
                    FrameLayout frameLayoutLJJLIIIJJIZ = this.a.LJJLIIIJJIZ();
                    if (frameLayoutLJJLIIIJJIZ != null) {
                        frameLayoutLJJLIIIJJIZ.addOnLayoutChangeListener(this.a.P);
                    }
                    ValueAnimator valueAnimatorLIZ = C193D.LIZ(this.a.LJJLIIIJJIZ(), 0, C817760Vvn.LIZJ(R.dimen.__res_0x7f070710), popUpDuration);
                    final FeedBaseAdLightFeedbackComponent feedBaseAdLightFeedbackComponent = this.a;
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZ, new AnimatorListenerAdapter() { // from class: X.13vq
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            C1673830tYA<C20027413Hp> c1673830tYA;
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationStart(animation);
                            FeedBaseAdLightFeedbackComponent feedBaseAdLightFeedbackComponent2 = feedBaseAdLightFeedbackComponent;
                            C20210413vn c20210413vn = feedBaseAdLightFeedbackComponent2.N;
                            if (c20210413vn != null && (c1673830tYA = c20210413vn.a) != null) {
                                c1673830tYA.setValue(feedBaseAdLightFeedbackComponent2.f8492O);
                            }
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            ViewGroup.LayoutParams layoutParams;
                            C1673830tYA<C20027413Hp> c1673830tYA;
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            FrameLayout frameLayoutLJJLIIIJJIZ2 = feedBaseAdLightFeedbackComponent.LJJLIIIJJIZ();
                            if (frameLayoutLJJLIIIJJIZ2 != null) {
                                layoutParams = frameLayoutLJJLIIIJJIZ2.getLayoutParams();
                                if (layoutParams != null) {
                                    layoutParams.height = -2;
                                }
                            } else {
                                layoutParams = null;
                            }
                            FrameLayout frameLayoutLJJLIIIJJIZ3 = feedBaseAdLightFeedbackComponent.LJJLIIIJJIZ();
                            if (frameLayoutLJJLIIIJJIZ3 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayoutLJJLIIIJJIZ3, layoutParams);
                            }
                            FeedBaseAdLightFeedbackComponent feedBaseAdLightFeedbackComponent2 = feedBaseAdLightFeedbackComponent;
                            C20210413vn c20210413vn = feedBaseAdLightFeedbackComponent2.N;
                            if (c20210413vn != null && (c1673830tYA = c20210413vn.b) != null) {
                                c1673830tYA.setValue(feedBaseAdLightFeedbackComponent2.f8492O);
                            }
                        }
                    });
                    valueAnimatorLIZ.start();
                }
            });
            LJJLIIJ(scene);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.197w] */
    public FeedBaseAdLightFeedbackComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(36));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(provider, 60));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(provider, 59));
        this.H = new LinkedHashMap();
        this.L = 1;
        this.f8492O = new C20027413Hp("light_feedback_show", 0L, 6);
        this.P = new View.OnLayoutChangeListener() { // from class: X.197w
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                this.a.LJJLIIIJLLLLLLLZ();
            }
        };
        this.T = new AObjectS181S0100000_44(this, 27);
        this.U = new AObjectS181S0100000_44(this, 28);
    }

    public final void LJJLIIJ(int i) {
        String str;
        String str2;
        String str3 = V.get(Integer.valueOf(i));
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        Object[] objArr = (Object[]) ((LinkedHashMap) this.H).get(Integer.valueOf(i));
        if (objArr == null || (str = (String) ArraysKt___ArraysKt.getOrNull(objArr, 0)) == null) {
            str = "";
        }
        Object[] objArr2 = (Object[]) ((LinkedHashMap) this.H).get(Integer.valueOf(i));
        if (objArr2 != null && (str2 = (String) ArraysKt___ArraysKt.getOrNull(objArr2, 1)) != null) {
            str4 = str2;
        }
        C193D.LJ(this.a.getAweme(), str3, str, str4);
    }

    public final void LJJLIL(boolean z) {
        if (z && this.G && !this.M && !C193D.LIZIZ(this.a.getAweme()) && !this.S) {
            this.F = true;
            FrameLayout frameLayoutLJJLIIIJJIZ = LJJLIIIJJIZ();
            if (frameLayoutLJJLIIIJJIZ != null) {
                frameLayoutLJJLIIIJJIZ.setVisibility(0);
                return;
            }
            return;
        }
        this.F = false;
        FrameLayout frameLayoutLJJLIIIJJIZ2 = LJJLIIIJJIZ();
        if (frameLayoutLJJLIIIJJIZ2 != null) {
            frameLayoutLJJLIIIJJIZ2.setVisibility(8);
        }
        FrameLayout frameLayoutLJJLIIIJJIZ3 = LJJLIIIJJIZ();
        if (frameLayoutLJJLIIIJJIZ3 == null) {
            return;
        }
        frameLayoutLJJLIIIJJIZ3.removeOnLayoutChangeListener(this.P);
    }
}
