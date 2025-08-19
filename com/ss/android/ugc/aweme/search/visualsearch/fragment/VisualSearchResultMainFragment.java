package com.ss.android.ugc.aweme.search.visualsearch.fragment;

import X.AbstractC1190640gyp;
import X.AbstractC1199580hDF;
import X.C0KJ2;
import X.C0Y5L;
import X.C0YIN;
import X.C0ZH1;
import X.C0ZJD;
import X.C1190240gyB;
import X.C1191840h0l;
import X.C1194740h5R;
import X.C1194790h5W;
import X.C1195090h60;
import X.C1195110h62;
import X.C1195120h63;
import X.C1195140h65;
import X.C1195190h6A;
import X.C1195220h6D;
import X.C1195240h6F;
import X.C1195340h6P;
import X.C1195400h6V;
import X.C1195420h6X;
import X.C1199050hCO;
import X.C1202850hIW;
import X.C1313704yK;
import X.C142700Zq;
import X.C1IUN;
import X.C837900WnB;
import X.C850710XIs;
import X.C876030YIc;
import X.C891240Yr1;
import X.C895310Yxa;
import X.C896130Yyu;
import X.C896150Yyw;
import X.InterfaceC1178870gfq;
import X.InterfaceC1190330gyK;
import X.InterfaceC1190580gyj;
import X.InterfaceC1190660gyr;
import X.InterfaceC1194750h5S;
import X.InterfaceC1195040h5v;
import X.InterfaceC1195200h6B;
import X.InterfaceC1195320h6N;
import X.InterfaceC1195410h6W;
import X.InterfaceC1195530h6i;
import X.InterfaceC836540Wkz;
import X.InterpolatorC699100RNp;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS63S0100000_26;
import Y.AConsumerS113S0100000_26;
import Y.AObserverS256S0100000_26;
import Y.AUListenerS205S0100000_20;
import Y.AUListenerS211S0100000_26;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResultLauncher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.util.ToastUtil;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.lego.lazy.LazyViewPager;
import com.ss.android.ugc.aweme.newhubble.ability.AbilityId;
import com.ss.android.ugc.aweme.newhubble.model.SearchData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.search.abtest.settings.VSearchBehaviorSettings;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAiUiService;
import com.ss.android.ugc.aweme.search.component.ui.event.Type;
import com.ss.android.ugc.aweme.search.component.ui.input.config.BasicInputConfig;
import com.ss.android.ugc.aweme.search.component.ui.input.config.VoiceConfig;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.mob.visualsearch.ScreenPercentageShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.visualsearch.ShowSearchMobEvent;
import com.ss.android.ugc.aweme.search.mob.visualsearch.VisionSearchFailMobEvent;
import com.ss.android.ugc.aweme.search.mob.visualsearch.VisualScanQRCodeMonitor;
import com.ss.android.ugc.aweme.search.model.QueryContentType;
import com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodEntranceViewCompanion;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.search.vision.result.panel.widget.PhotoSearchCoordinatorLayout;
import com.ss.android.ugc.aweme.search.visualsearch.VisualSearchBehavior;
import com.ss.android.ugc.aweme.search.visualsearch.VisualTextSearchGuideHelper;
import com.ss.android.ugc.aweme.search.visualsearch.container.fragment.VisualSearchModuleFragment;
import com.ss.android.ugc.aweme.search.visualsearch.ecom.bubble.SearchEcomBubbleHelper;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.SearchVisionDynamicTextSearchBtnExp;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchClickBordEnable;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchDrawCircleEnable;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchEntranceDrawCircleWhiteList;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchResultAIRatioOptCollapsed;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchResultAIRatioOptHidden;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchResultBgGuide;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchResultRatioOpt;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchResultTextBlackList;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchResultTextEnable;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VisualSearchUpgrade;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchResultMainFragment;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.MixCircleBackgroundHolder;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.ScrollBackgroundHolder;
import com.ss.android.ugc.aweme.search.visualsearch.helper.SearchVisualPageRatioHelper;
import com.ss.android.ugc.aweme.search.visualsearch.helper.SearchVisualResultPanelDefaultStateExperiment;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.search.visualsearch.ui.DrawCircleView;
import com.ss.android.ugc.aweme.search.visualsearch.ui.SlideType;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualResultState;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchQRCodeViewModel;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IScanExtService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class VisualSearchResultMainFragment extends AmeBaseFragment implements ViewPager.OnPageChangeListener, InterfaceC1178870gfq, C0ZH1 {
    public static final float p1;
    public InterfaceC1190330gyK A;
    public C1195240h6F B;
    public LottieAnimationView D;
    public TextView E;
    public VisualSearchBehavior<?> F;
    public VisualSearchViewModel H;
    public CountDownTimer H0;
    public VisualSearchResultViewModel I;

    /* renamed from: J, reason: collision with root package name */
    public InterfaceC1195410h6W f12203J;
    public float L0;
    public final Keva P0;
    public boolean Q;
    public boolean S;
    public ActivityResultLauncher<Intent> U;
    public boolean V0;

    /* renamed from: Y, reason: collision with root package name */
    public SearchEcomBubbleHelper f12206Y;
    public Disposable Z;
    public boolean b1;
    public FrameLayout c;
    public FrameLayout d;
    public FrameLayout e;
    public FrameLayout f;
    public RelativeLayout g;
    public final AObserverS256S0100000_26 g1;
    public ImageView h;
    public ImageView j;
    public View k;
    public DuxButton l;

    /* renamed from: m, reason: collision with root package name */
    public AutoRTLImageView f12207m;
    public DmtTextView n;
    public RecyclerView o;
    public DmtTabLayout p;
    public LinearLayout q;
    public ConstraintLayout r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public View f12208t;
    public LazyViewPager u;
    public PhotoSearchCoordinatorLayout v;
    public AppBarLayout w;
    public LinearLayout x;
    public TextView y;
    public InterfaceC1195320h6N z;
    public final Lazy C = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(875));
    public final List<C1195140h65> G = new ArrayList();
    public final Lazy K = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(169));
    public final Lazy L = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(941));
    public final Lazy M = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1040));
    public final Lazy N = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(938));

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f12204O = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(937));
    public final Lazy P = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(940));
    public boolean R = true;
    public boolean T = true;
    public final ACListenerS63S0100000_26 V = new ACListenerS63S0100000_26(this, 70);
    public final ACListenerS63S0100000_26 W = new ACListenerS63S0100000_26(this, 71);

    /* renamed from: X, reason: collision with root package name */
    public final C1195110h62 f12205X = new InterfaceC836540Wkz() { // from class: X.0h62
        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.InterfaceC836540Wkz
        public final void LIZ(SlideType slideType) {
            List<RectF> listGl1;
            Integer numValueOf;
            VisualSearchResultViewModel visualSearchResultViewModel;
            MutableLiveData mutableLiveDataDl1;
            Integer num;
            int iIntValue;
            String value;
            String str;
            List<RectF> listGl12;
            Integer numLl1;
            MutableLiveData<String> mutableLiveData;
            Intrinsics.checkNotNullParameter(slideType, "slideType");
            VisualSearchResultMainFragment visualSearchResultMainFragment = this.LIZ;
            VisualSearchBehavior<?> visualSearchBehavior = visualSearchResultMainFragment.F;
            if (visualSearchBehavior != null && visualSearchBehavior.o) {
                return;
            }
            VisualSearchResultViewModel visualSearchResultViewModel2 = visualSearchResultMainFragment.I;
            RectF rectF = null;
            if (visualSearchResultViewModel2 != null && (listGl1 = visualSearchResultViewModel2.gl1("vision_question")) != null && (numValueOf = Integer.valueOf(listGl1.size())) != null && numValueOf.intValue() > 1 && (visualSearchResultViewModel = this.LIZ.I) != null && (mutableLiveDataDl1 = visualSearchResultViewModel.dl1("vision_question")) != null && (num = (Integer) mutableLiveDataDl1.getValue()) != null) {
                num.intValue();
                int i = C0UL3.LIZ[slideType.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        iIntValue = num.intValue() - 1;
                        if (iIntValue < 0) {
                            return;
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    iIntValue = num.intValue() + 1;
                    if (iIntValue >= numValueOf.intValue()) {
                        return;
                    }
                }
                VisualSearchResultMainFragment visualSearchResultMainFragment2 = this.LIZ;
                VisualSearchViewModel visualSearchViewModel = visualSearchResultMainFragment2.H;
                VisualSearchResultViewModel visualSearchResultViewModel3 = visualSearchResultMainFragment2.I;
                if (visualSearchResultViewModel3 != null && (mutableLiveData = visualSearchResultViewModel3.d) != null) {
                    value = mutableLiveData.getValue();
                } else {
                    value = null;
                }
                VisualSearchResultViewModel visualSearchResultViewModel4 = this.LIZ.I;
                if (visualSearchResultViewModel4 != null && (numLl1 = visualSearchResultViewModel4.ll1("vision_question")) != null && iIntValue == numLl1.intValue()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                VisualSearchResultViewModel visualSearchResultViewModel5 = this.LIZ.I;
                if (visualSearchResultViewModel5 != null && (listGl12 = visualSearchResultViewModel5.gl1("vision_question")) != null) {
                    rectF = listGl12.get(iIntValue);
                }
                C1195430h6Y.LIZ(visualSearchViewModel, value, iIntValue, str, C1195720h71.LIZJ(rectF), "slide_num");
                VisualSearchResultViewModel visualSearchResultViewModel6 = this.LIZ.I;
                if (visualSearchResultViewModel6 != null) {
                    visualSearchResultViewModel6.j = "switch_entity";
                    visualSearchResultViewModel6.ql1(Integer.valueOf(iIntValue), "vision_question");
                }
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/visualsearch/fragment/VisualSearchResultMainFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VisualSearchResultMainFragment";
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0873  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x0959  */
    /* JADX WARN: Type inference failed for: r4v3, types: [X.0h6P] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(final android.view.View r24, android.os.Bundle r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2885
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchResultMainFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    public final C1194740h5R uV() {
        return (C1194740h5R) this.N.getValue();
    }

    public final boolean AV() {
        String searchFrom;
        NextLiveData<VisualSearchParams> nextLiveDataAl1;
        VisualSearchParams value;
        VisualSearchViewModel visualSearchViewModel = this.H;
        if (visualSearchViewModel != null && (nextLiveDataAl1 = visualSearchViewModel.al1()) != null && (value = nextLiveDataAl1.getValue()) != null) {
            searchFrom = value.getSearchFrom();
        } else {
            searchFrom = null;
        }
        return Intrinsics.areEqual(searchFrom, "multi_query");
    }

    public final void EV() {
        FrameLayout frameLayout = this.f;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            LottieAnimationView lottieAnimationView = this.D;
            if (lottieAnimationView != null) {
                lottieAnimationView.cancelAnimation();
            }
            FrameLayout frameLayout2 = this.f;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
    }

    public final boolean GV() {
        NextLiveData<VisualSearchParams> nextLiveDataAl1;
        VisualSearchParams value;
        VisualSearchViewModel visualSearchViewModel = this.H;
        if (visualSearchViewModel == null || (nextLiveDataAl1 = visualSearchViewModel.al1()) == null || (value = nextLiveDataAl1.getValue()) == null || value.isSuggestMode() != 1) {
            return false;
        }
        return true;
    }

    public final boolean HV() {
        String enterFromSecond;
        NextLiveData<VisualSearchParams> nextLiveDataAl1;
        VisualSearchParams value;
        VisualSearchViewModel visualSearchViewModel = this.H;
        if (visualSearchViewModel != null && (nextLiveDataAl1 = visualSearchViewModel.al1()) != null && (value = nextLiveDataAl1.getValue()) != null) {
            enterFromSecond = value.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        return VisualSearchUpgrade.LIZ(enterFromSecond);
    }

    public final void PV() {
        InterfaceC1195200h6B interfaceC1195200h6BWV;
        C1195240h6F c1195240h6FLIZIZ;
        VisualSearchBehavior<?> visualSearchBehavior = this.F;
        if ((visualSearchBehavior != null && visualSearchBehavior.k == 5) || (interfaceC1195200h6BWV = wV()) == null || (c1195240h6FLIZIZ = interfaceC1195200h6BWV.LIZIZ()) == null) {
            return;
        }
        c1195240h6FLIZIZ.LJJ();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        C896130Yyu c896130YyuLIZ = C896150Yyw.LIZ(getActivity());
        if (c896130YyuLIZ != null) {
            c896130YyuLIZ.a = System.currentTimeMillis();
        }
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
        EV();
    }

    static {
        float dimension;
        Application context = SearchTool.LJ();
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        float dimension2 = 0.0f;
        if (resources != null) {
            dimension = resources.getDimension(R.dimen.__res_0x7f070a1f);
        } else {
            dimension = 0.0f;
        }
        Application context2 = SearchTool.LJ();
        Intrinsics.checkNotNullParameter(context2, "context");
        Resources resources2 = context2.getResources();
        if (resources2 != null) {
            dimension2 = resources2.getDimension(R.dimen.__res_0x7f070a20);
        }
        p1 = dimension - dimension2;
    }

    public final void hideLoading() {
        FrameLayout frameLayout = this.c;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        if (!C1190240gyB.LIZ(this.H)) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove((Fragment) this.K.getValue());
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        if (GV()) {
            ThreadExtensionKt.postOnUiThread(new ALambdaS857S0100000_26(this, 1038));
        }
    }

    public final InterfaceC1195200h6B wV() {
        int iIntValue;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        if (HV()) {
            return null;
        }
        List<C1195140h65> list = this.G;
        VisualSearchResultViewModel visualSearchResultViewModel = this.I;
        if (visualSearchResultViewModel != null && (mutableLiveData = visualSearchResultViewModel.e) != null && (value = mutableLiveData.getValue()) != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        return ((C1195140h65) ((ArrayList) list).get(iIntValue)).LIZJ;
    }

    public final String xV() {
        int iIntValue;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        if (HV()) {
            return "";
        }
        List<C1195140h65> list = this.G;
        VisualSearchResultViewModel visualSearchResultViewModel = this.I;
        if (visualSearchResultViewModel != null && (mutableLiveData = visualSearchResultViewModel.e) != null && (value = mutableLiveData.getValue()) != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        String strLIZJ = ((C1195140h65) ((ArrayList) list).get(iIntValue)).LIZIZ.LIZJ();
        if (strLIZJ == null) {
            return "vision_general";
        }
        return strLIZJ;
    }

    public final int zV() {
        NextLiveData<VisualSearchParams> nextLiveDataAl1;
        VisualSearchParams value;
        Float pageRatio;
        float f = this.L0;
        if (f == 0.0f) {
            VisualSearchViewModel visualSearchViewModel = this.H;
            if (visualSearchViewModel != null && (nextLiveDataAl1 = visualSearchViewModel.al1()) != null && (value = nextLiveDataAl1.getValue()) != null && (pageRatio = value.getPageRatio()) != null && pageRatio.floatValue() > 0.0f) {
                boolean z = SearchVisualPageRatioHelper.LIZ;
                return C1195190h6A.LIZ(pageRatio.floatValue());
            }
            VisualSearchBehavior<?> visualSearchBehavior = this.F;
            if (visualSearchBehavior != null && ((Boolean) VSearchBehaviorSettings.LIZ.getValue()).booleanValue() && visualSearchBehavior.G) {
                return visualSearchBehavior.k;
            }
            if (SearchVisualPageRatioHelper.LIZ && ((Number) SearchVisualResultPanelDefaultStateExperiment.LIZ.getValue()).floatValue() == 0.2f) {
                return C1195190h6A.LIZ(0.6f);
            }
            return SearchVisualPageRatioHelper.LIZIZ.getValue().intValue();
        }
        boolean z2 = SearchVisualPageRatioHelper.LIZ;
        return C1195190h6A.LIZ(f);
    }

    /* JADX WARN: Type inference failed for: r0v30, types: [X.0h62] */
    public VisualSearchResultMainFragment() {
        Keva repo = Keva.getRepo("visual_search_result_bg_guide_keva");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.P0 = repo;
        this.g1 = new AObserverS256S0100000_26(this, 94);
    }

    public final void SV() {
        View viewFindViewById;
        Window window;
        if (this.S) {
            return;
        }
        FrameLayout frameLayout = this.e;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            return;
        }
        FV();
        hideLoading();
        if (HV()) {
            FragmentActivity activity = getActivity();
            if (activity != null && (window = activity.getWindow()) != null) {
                window.setSoftInputMode(49);
            }
            BasicInputConfig basicInputConfig = new BasicInputConfig() { // from class: com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchResultMainFragment$bindInputKeyboard$fragment$1
                @Override // com.ss.android.ugc.aweme.search.component.ui.input.config.BaseAiInputConfig
                public boolean getEnableInputBoxBlueStroke() {
                    ISearchAiUiService iSearchAiUiServiceLIZIZ = C1191840h0l.LIZIZ();
                    if (iSearchAiUiServiceLIZIZ != null && !iSearchAiUiServiceLIZIZ.LIZLLL()) {
                        return true;
                    }
                    return false;
                }
            };
            basicInputConfig.setShouldUseAutoHideWhenFold(true);
            basicInputConfig.setShouldHideDefaultMarginBottom(true);
            basicInputConfig.setShouldShowClearContent(true);
            basicInputConfig.setShouldInterceptLogin(true);
            basicInputConfig.setVoiceConfig(new VoiceConfig(R.drawable.__res_0x7f08747b));
            basicInputConfig.setGetAsrState(new ALambdaS857S0100000_26(this, 1036));
            C1202850hIW c1202850hIW = new C1202850hIW();
            Bundle bundle = new Bundle();
            bundle.putSerializable("config_key", basicInputConfig);
            c1202850hIW.setArguments(bundle);
            c1202850hIW.e = new InterfaceC1195530h6i() { // from class: X.0h5B
                @Override // X.InterfaceC1195530h6i
                public final void LIZ(C1201590hGU aiSendQueryEvent) {
                    InterfaceC1190580gyj interfaceC1190580gyj;
                    String str;
                    Intrinsics.checkNotNullParameter(aiSendQueryEvent, "aiSendQueryEvent");
                    InterfaceC1190660gyr interfaceC1190660gyrDf = this.LIZ.df(AbilityId.VISUAL_SEARCH_ABILITY.getId());
                    if ((interfaceC1190660gyrDf instanceof InterfaceC1190580gyj) && (interfaceC1190580gyj = (InterfaceC1190580gyj) interfaceC1190660gyrDf) != null) {
                        String str2 = aiSendQueryEvent.LIZ.LJIILJJIL;
                        if (str2 == null) {
                            str2 = "";
                        }
                        this.LIZ.getClass();
                        if (aiSendQueryEvent.LIZLLL) {
                            if (aiSendQueryEvent.LIZ.LIZIZ == Type.Voice) {
                                str = "ai_visual_voice_input";
                            } else {
                                str = "ai_visual_normal_search";
                            }
                        } else {
                            str = aiSendQueryEvent.LIZ.LIZ;
                        }
                        interfaceC1190580gyj.LJFF(new SearchData(str2, null, new com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData(Boolean.FALSE), new com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData(Boolean.FALSE), 0, null, null, null, str, System.currentTimeMillis(), System.currentTimeMillis(), null, QueryContentType.TEXT, false, false, false, false, null, false, 0, null, null, false, null, C867790XuI.LIZ(), null, null, null));
                    }
                    VisualSearchBehavior<?> visualSearchBehavior = this.LIZ.F;
                    if (visualSearchBehavior != null) {
                        visualSearchBehavior.setState(3);
                    }
                }
            };
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.w9k, c1202850hIW, "visual_search_result_input_fragment_tag");
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            FragmentActivity activity2 = getActivity();
            if (activity2 != null && (viewFindViewById = activity2.findViewById(R.id._47l_res_0x7f0ac9f8)) != null) {
                viewFindViewById.setVisibility(0);
            }
        }
        VisualSearchBehavior<?> visualSearchBehavior = this.F;
        if (visualSearchBehavior != null) {
            visualSearchBehavior.z = true;
        }
        FrameLayout frameLayout2 = this.e;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        RelativeLayout relativeLayout = this.g;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0h5O
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String scanType;
                    NextLiveData<VisualSearchParams> nextLiveDataAl1;
                    VisualSearchParams value;
                    String strValueOf;
                    VisualSearchResultMainFragment visualSearchResultMainFragment = this.a;
                    VisualSearchBehavior<?> visualSearchBehavior2 = visualSearchResultMainFragment.F;
                    if (visualSearchBehavior2 != null) {
                        visualSearchBehavior2.z = true;
                    }
                    final int iZV = visualSearchResultMainFragment.zV();
                    VisualSearchBehavior<?> visualSearchBehavior3 = this.a.F;
                    if (visualSearchBehavior3 != null) {
                        visualSearchBehavior3.setState(iZV);
                    }
                    if (iZV == 5) {
                        VisualSearchResultMainFragment visualSearchResultMainFragment2 = this.a;
                        if (VSearchResultRatioOpt.LIZ() != 0) {
                            strValueOf = String.valueOf(VSearchResultRatioOpt.LIZ());
                        } else {
                            strValueOf = "2";
                        }
                        visualSearchResultMainFragment2.KV(strValueOf);
                    }
                    VisualSearchViewModel visualSearchViewModel = this.a.H;
                    if (visualSearchViewModel != null && (nextLiveDataAl1 = visualSearchViewModel.al1()) != null && (value = nextLiveDataAl1.getValue()) != null) {
                        scanType = value.getScanType();
                    } else {
                        scanType = null;
                    }
                    if (Intrinsics.areEqual(scanType, "scan")) {
                        VisualTextSearchGuideHelper visualTextSearchGuideHelper = (VisualTextSearchGuideHelper) this.a.C.getValue();
                        visualTextSearchGuideHelper.getClass();
                        if (C1194670h5K.LIZLLL || C1194670h5K.LIZJ) {
                            if (!visualTextSearchGuideHelper.LIZIZ && ((Keva) visualTextSearchGuideHelper.LIZ.getValue()).getInt("visual_text_search_guide_show", 0) <= 0) {
                                final VisualSearchResultMainFragment visualSearchResultMainFragment3 = this.a;
                                VisualSearchBehavior<?> visualSearchBehavior4 = visualSearchResultMainFragment3.F;
                                if (visualSearchBehavior4 != null) {
                                    visualSearchBehavior4.LJFF(new AbstractC1199580hDF() { // from class: X.0h5D
                                        @Override // X.AbstractC1199580hDF
                                        public final void LIZ(View bottomSheet, float f) {
                                            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                        }

                                        @Override // X.AbstractC1199580hDF
                                        public final void LIZIZ(View bottomSheet, int i) {
                                            float screenWidth;
                                            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                            if (i == iZV) {
                                                VisualTextSearchGuideHelper visualTextSearchGuideHelper2 = (VisualTextSearchGuideHelper) visualSearchResultMainFragment3.C.getValue();
                                                FragmentActivity activity3 = visualSearchResultMainFragment3.getActivity();
                                                View view2 = visualSearchResultMainFragment3.k;
                                                visualTextSearchGuideHelper2.getClass();
                                                if (activity3 != null && view2 != null && view2.getVisibility() == 0) {
                                                    DuxPopover.Builder builder = new DuxPopover.Builder(activity3);
                                                    builder.setAutoDismissDelayMillis(PageSessionHandleDelay.DEFAULT);
                                                    builder.setNeedShadow(true);
                                                    builder.LJJIIJZLJL = true;
                                                    builder.setBubbleText("追加图片问题");
                                                    builder.LJJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000");
                                                    DuxPopover duxPopoverBuild = builder.build();
                                                    Rect rect = new Rect();
                                                    duxPopoverBuild.LJII(view2, 80, true, rect);
                                                    float fLIZ = C938603ev.LIZ(8) - DuxPopoverLayout.C;
                                                    float f = rect.left;
                                                    if (f < fLIZ) {
                                                        screenWidth = fLIZ - f;
                                                    } else {
                                                        screenWidth = 0.0f;
                                                    }
                                                    if (rect.right > UIUtils.getScreenWidth(activity3) - fLIZ) {
                                                        screenWidth = (UIUtils.getScreenWidth(activity3) - fLIZ) - rect.right;
                                                    }
                                                    duxPopoverBuild.show(view2, 80, true, 0.0f - screenWidth, (int) screenWidth, -((int) C938603ev.LIZ(4)));
                                                    visualTextSearchGuideHelper2.LIZIZ = true;
                                                    ((Keva) visualTextSearchGuideHelper2.LIZ.getValue()).storeInt("visual_text_search_guide_show", 1);
                                                }
                                                VisualSearchBehavior<?> visualSearchBehavior5 = visualSearchResultMainFragment3.F;
                                                if (visualSearchBehavior5 != null) {
                                                    ((ArrayList) visualSearchBehavior5.s).remove(this);
                                                }
                                            }
                                        }
                                    });
                                }
                            } else {
                                visualTextSearchGuideHelper.LIZIZ = true;
                            }
                        }
                    }
                    InterfaceC1194750h5S interfaceC1194750h5S = this.a.uV().g;
                    if (interfaceC1194750h5S != null) {
                        interfaceC1194750h5S.LJI();
                    }
                    InterfaceC1194750h5S interfaceC1194750h5S2 = this.a.uV().g;
                    if (interfaceC1194750h5S2 != null) {
                        interfaceC1194750h5S2.LJII();
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C876030YIc.LIZ.LIZ(hashCode());
        VisualSearchResultViewModel visualSearchResultViewModel = this.I;
        if (visualSearchResultViewModel != null) {
            for (C1195120h63 c1195120h63 : visualSearchResultViewModel.c.values()) {
                c1195120h63.LIZIZ = null;
                c1195120h63.LIZJ = null;
                c1195120h63.LIZLLL = null;
                c1195120h63.LJFF = null;
                c1195120h63.LJIIIZ = null;
                c1195120h63.LJIIJJI = null;
                c1195120h63.LJIIL = null;
                c1195120h63.LJIILJJIL = null;
                c1195120h63.LJIILL = null;
            }
            visualSearchResultViewModel.a.setValue(null);
            visualSearchResultViewModel.b.setValue(null);
            visualSearchResultViewModel.d.setValue(null);
            visualSearchResultViewModel.e.setValue(null);
            visualSearchResultViewModel.f12215m.setValue(null);
            visualSearchResultViewModel.bl1();
        }
        C896130Yyu c896130YyuLIZ = C896150Yyw.LIZ(getActivity());
        if (c896130YyuLIZ != null) {
            c896130YyuLIZ.a = 0L;
        }
        CountDownTimer countDownTimer = this.H0;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        Disposable disposable = this.Z;
        if (disposable != null && disposable.isDisposed()) {
            return;
        }
        Disposable disposable2 = this.Z;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.Z = null;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        int iIntValue;
        String scanType;
        C896130Yyu c896130YyuLIZ;
        NextLiveData<VisualSearchParams> nextLiveDataAl1;
        VisualSearchParams value;
        MutableLiveData<Integer> mutableLiveData;
        Integer value2;
        super.onResume();
        C876030YIc.LJ = hashCode();
        VisualSearchResultViewModel visualSearchResultViewModel = this.I;
        if (visualSearchResultViewModel != null && (mutableLiveData = visualSearchResultViewModel.e) != null && (value2 = mutableLiveData.getValue()) != null) {
            iIntValue = value2.intValue();
        } else {
            iIntValue = 0;
        }
        VisualSearchViewModel visualSearchViewModel = this.H;
        if (visualSearchViewModel != null && (nextLiveDataAl1 = visualSearchViewModel.al1()) != null && (value = nextLiveDataAl1.getValue()) != null) {
            scanType = value.getScanType();
        } else {
            scanType = null;
        }
        String strLIZIZ = VisualSearchTabFragmentManager.LIZIZ(iIntValue, scanType);
        if (!HV()) {
            Iterator it = ((ArrayList) this.G).iterator();
            while (it.hasNext()) {
                C1195140h65 c1195140h65 = (C1195140h65) it.next();
                if (Intrinsics.areEqual(c1195140h65.LIZIZ.LIZ(), strLIZIZ) && (c1195140h65.LIZ instanceof VisualSearchModuleFragment) && (c896130YyuLIZ = C896150Yyw.LIZ(getActivity())) != null) {
                    c896130YyuLIZ.Yk1(getActivity(), c1195140h65.LIZ);
                }
            }
        }
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
    }

    public final void FV() {
        NextLiveData<VisualSearchParams> nextLiveDataAl1;
        VisualSearchParams value;
        Integer showSelector;
        String scanType;
        VisualSearchParams value2;
        String groupId;
        String authorId;
        String enterFromSecond;
        NextLiveData<VisualSearchParams> nextLiveDataAl12;
        View view;
        MutableLiveData<Integer> mutableLiveData;
        Integer value3;
        View view2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        NextLiveData<VisualSearchParams> nextLiveDataAl13;
        VisualSearchParams value4;
        VisualSearchViewModel visualSearchViewModel = this.H;
        if (visualSearchViewModel == null || (nextLiveDataAl1 = visualSearchViewModel.al1()) == null || (value = nextLiveDataAl1.getValue()) == null || (showSelector = value.getShowSelector()) == null || showSelector.intValue() != 1 || this.b1 || HV()) {
            return;
        }
        int iLIZIZ = (int) C850710XIs.LIZIZ(44);
        ImageView imageView = this.j;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        C0YIN.LIZJ(this.j, iLIZIZ, iLIZIZ, false);
        ImageView imageView2 = this.j;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(this, 3726));
        }
        ImageView imageView3 = this.j;
        if (imageView3 != null && SearchTools.LJI() >= 1.15f) {
            imageView3.setScaleX(1.15f);
            imageView3.setScaleY(1.15f);
        }
        VisualSearchViewModel visualSearchViewModel2 = this.H;
        String searchFrom = null;
        if (visualSearchViewModel2 != null && (nextLiveDataAl13 = visualSearchViewModel2.al1()) != null && (value4 = nextLiveDataAl13.getValue()) != null) {
            scanType = value4.getScanType();
        } else {
            scanType = null;
        }
        if (!Intrinsics.areEqual(scanType, "question") && !GV() && !NewHubbleHomePageSearchPlan.LIZ()) {
            View view3 = this.k;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            View view4 = this.k;
            if (view4 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._4x2_res_0x7f0ac871)) != null) {
                textView.setText((String) SearchVisionDynamicTextSearchBtnExp.LIZ.getValue());
            }
            C0YIN.LIZJ(this.k, iLIZIZ, iLIZIZ, false);
            View view5 = this.k;
            if (view5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, this.V);
            }
            View view6 = this.k;
            if ((view6 instanceof LinearLayout) && view6 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._4x3_res_0x7f0ac872)) != null && SearchTools.LJI() >= 1.15f) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleX(1.15f);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleY(1.15f);
            }
            VisualSearchResultViewModel visualSearchResultViewModel = this.I;
            if (visualSearchResultViewModel != null && (mutableLiveData = visualSearchResultViewModel.e) != null && (value3 = mutableLiveData.getValue()) != null && value3.intValue() == 2 && (view2 = this.k) != null) {
                view2.setVisibility(8);
            }
            if (SearchTool.LJIIJJI() && (view = this.k) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, new View.OnLongClickListener() { // from class: X.058w
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view7) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            return LIZ(this, view7);
                        }
                        OperateMonitor.onLongClick(view7, ViewOnLongClickListenerC13471058w.class.getName());
                        return LIZ(this, view7);
                    }

                    public static boolean LIZ(ViewOnLongClickListenerC13471058w viewOnLongClickListenerC13471058w, View view7) {
                        String simpleName;
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",3,");
                                sb.append(viewOnLongClickListenerC13471058w.toString());
                                sb.append(',');
                                if (view7 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view7.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.fra.VisualSearchResultMainFragment$initSearchBtn$2", "com_ss_android_ugc_aweme_search_visualsearch_fragment_VisualSearchResultMainFragment$initSearchBtn$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        ToastUtil.showToast(viewOnLongClickListenerC13471058w.a.getActivity(), "清理成功");
                        viewOnLongClickListenerC13471058w.a.P0.clear();
                        if (Boolean.TRUE != null) {
                            return true;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                });
            }
        }
        VisualSearchViewModel visualSearchViewModel3 = this.H;
        if (visualSearchViewModel3 != null && (nextLiveDataAl12 = visualSearchViewModel3.al1()) != null) {
            value2 = nextLiveDataAl12.getValue();
        } else {
            value2 = null;
        }
        ShowSearchMobEvent showSearchMobEvent = new ShowSearchMobEvent();
        if (value2 != null) {
            groupId = value2.getGroupId();
        } else {
            groupId = null;
        }
        showSearchMobEvent.LJJIJIL(groupId);
        if (value2 != null) {
            authorId = value2.getAuthorId();
        } else {
            authorId = null;
        }
        showSearchMobEvent.LJJIFFI(authorId);
        showSearchMobEvent.LJJIJIIJI("scan_identify");
        if (value2 != null) {
            enterFromSecond = value2.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        showSearchMobEvent.LJJJLL(enterFromSecond);
        if (value2 != null) {
            searchFrom = value2.getSearchFrom();
        }
        showSearchMobEvent.LJJJLZIJ(searchFrom);
        showSearchMobEvent.post();
        this.b1 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean IV() {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchResultMainFragment.IV():boolean");
    }

    public final void JV() {
        boolean z;
        Context context;
        int left;
        int width;
        VisualSearchBehavior<?> visualSearchBehavior;
        if (this.Q || ((visualSearchBehavior = this.F) != null && visualSearchBehavior.k == 3)) {
            z = true;
        } else {
            z = false;
        }
        if (!this.R || ((AnimatorSet) this.f12204O.getValue()).isRunning() || !z || (context = getContext()) == null) {
            return;
        }
        this.R = false;
        InterpolatorC699100RNp interpolatorC699100RNp = new InterpolatorC699100RNp(0.25f, 0.1f, 0.25f, 1.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(C850710XIs.LIZIZ(154), C850710XIs.LIZIZ(48));
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS205S0100000_20(this, 81));
        valueAnimatorOfFloat.setDuration(260L);
        float fLIZIZ = C850710XIs.LIZIZ(12);
        float screenWidth = (ScreenUtils.getScreenWidth(context) - fLIZIZ) - C850710XIs.LIZIZ(24);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, screenWidth - (ScreenUtils.getScreenWidth(context) * 0.5f));
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS205S0100000_20(this, 82));
        valueAnimatorOfFloat2.setDuration(260L);
        AutoRTLImageView autoRTLImageView = this.f12207m;
        if (autoRTLImageView != null) {
            left = autoRTLImageView.getLeft();
        } else {
            left = 0;
        }
        float f = left;
        AutoRTLImageView autoRTLImageView2 = this.f12207m;
        if (autoRTLImageView2 != null) {
            width = autoRTLImageView2.getWidth();
        } else {
            width = 0;
        }
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, screenWidth - (f + (width * 0.5f)));
        valueAnimatorOfFloat3.addUpdateListener(new AUListenerS211S0100000_26(this, 36));
        valueAnimatorOfFloat3.setDuration(260L);
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat4.addUpdateListener(new AUListenerS205S0100000_20(this, 83));
        valueAnimatorOfFloat4.setDuration(100L);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06103a), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
        valueAnimatorOfInt.addUpdateListener(new AUListenerS205S0100000_20(this, 84));
        valueAnimatorOfInt.setEvaluator(new ArgbEvaluator());
        valueAnimatorOfInt.setDuration(260L);
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse));
        valueAnimatorOfInt2.addUpdateListener(new AUListenerS211S0100000_26(this, 37));
        valueAnimatorOfInt2.setEvaluator(new ArgbEvaluator());
        valueAnimatorOfInt2.setDuration(260L);
        TimonTransmit.android_animation_Animator_addListener((Animator) this.f12204O.getValue(), new AnimatorListenerAdapter() { // from class: X.0h6C
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                DuxButton duxButton = this.a.l;
                if (duxButton != null) {
                    duxButton.setElevation(C850710XIs.LIZIZ(2));
                }
                AutoRTLImageView autoRTLImageView3 = this.a.f12207m;
                if (autoRTLImageView3 != null) {
                    autoRTLImageView3.setElevation(C850710XIs.LIZIZ(2));
                }
            }
        });
        ((AnimatorSet) this.f12204O.getValue()).play(valueAnimatorOfFloat).with(valueAnimatorOfFloat2).with(valueAnimatorOfFloat3).with(valueAnimatorOfFloat4).with(valueAnimatorOfInt).with(valueAnimatorOfInt2);
        ((AnimatorSet) this.f12204O.getValue()).setInterpolator(interpolatorC699100RNp);
        ((AnimatorSet) this.f12204O.getValue()).start();
    }

    public final void initBehavior() {
        boolean zAreEqual;
        Number numberValueOf;
        String scanType;
        NextLiveData<VisualSearchParams> nextLiveDataAl1;
        VisualSearchParams value;
        int iLIZIZ;
        MixCircleBackgroundHolder mixCircleBackgroundHolder;
        DrawCircleView drawCircleView;
        NextLiveData<VisualSearchParams> nextLiveDataAl12;
        VisualSearchParams value2;
        Float pageRatio;
        NextLiveData<VisualSearchParams> nextLiveDataAl13;
        VisualSearchParams value3;
        NextLiveData<VisualSearchParams> nextLiveDataAl14;
        VisualSearchParams value4;
        ViewGroup.LayoutParams layoutParams;
        NextLiveData<VisualSearchParams> nextLiveDataAl15;
        VisualSearchParams value5;
        boolean z = SearchVisualPageRatioHelper.LIZ;
        int iLIZIZ2 = C1195190h6A.LIZIZ(getActivity());
        VisualSearchViewModel visualSearchViewModel = this.H;
        if (visualSearchViewModel != null && (nextLiveDataAl15 = visualSearchViewModel.al1()) != null && (value5 = nextLiveDataAl15.getValue()) != null) {
            zAreEqual = Intrinsics.areEqual(value5.getNoPageRatio2(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            numberValueOf = Integer.valueOf(iLIZIZ2);
        } else {
            numberValueOf = Float.valueOf((iLIZIZ2 - ((ScreenUtils.getStatusBarHeight() + iLIZIZ2) * 0.2f)) - p1);
        }
        FrameLayout frameLayout = this.e;
        if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null) {
            layoutParams.height = iLIZIZ2;
        }
        VisualSearchBehavior<?> visualSearchBehavior = this.F;
        if (visualSearchBehavior != null) {
            visualSearchBehavior.A = false;
            visualSearchBehavior.x = numberValueOf.intValue();
            visualSearchBehavior.h = true;
            visualSearchBehavior.z = false;
            visualSearchBehavior.setState(5);
            LazyViewPager lazyViewPager = this.u;
            lazyViewPager.addOnPageChangeListener(new C1195220h6D(lazyViewPager, visualSearchBehavior));
            VisualSearchViewModel visualSearchViewModel2 = this.H;
            String enterFromSecond = null;
            if (visualSearchViewModel2 != null && (nextLiveDataAl14 = visualSearchViewModel2.al1()) != null && (value4 = nextLiveDataAl14.getValue()) != null) {
                scanType = value4.getScanType();
            } else {
                scanType = null;
            }
            if (Intrinsics.areEqual(scanType, "question") && ((Boolean) this.P.getValue()).booleanValue()) {
                visualSearchBehavior.j = false;
                InterfaceC1194750h5S interfaceC1194750h5S = uV().g;
                if (interfaceC1194750h5S != null) {
                    interfaceC1194750h5S.LIZLLL();
                }
            }
            if (HV()) {
                float f = iLIZIZ2;
                float f2 = 10;
                float statusBarHeight = f - (((ScreenUtils.getStatusBarHeight() + iLIZIZ2) * ((Number) VSearchResultAIRatioOptHidden.LIZ.getValue()).floatValue()) / f2);
                float f3 = p1;
                visualSearchBehavior.x = (int) (statusBarHeight - f3);
                VisualSearchViewModel visualSearchViewModel3 = this.H;
                if (visualSearchViewModel3 != null && (nextLiveDataAl13 = visualSearchViewModel3.al1()) != null && (value3 = nextLiveDataAl13.getValue()) != null) {
                    pageRatio = value3.getPageRatio();
                } else {
                    pageRatio = null;
                }
                visualSearchBehavior.H = Integer.valueOf((int) ((f - (((iLIZIZ2 + ScreenUtils.getStatusBarHeight()) * ((Number) VSearchResultAIRatioOptCollapsed.LIZ.getValue()).floatValue()) / f2)) - f3));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initBehavior: ratio = ");
                sb.append(pageRatio);
                StringBuilderCache.release(sb);
            } else if (VSearchResultRatioOpt.LIZ() != 0) {
                visualSearchBehavior.j = true;
                visualSearchBehavior.x = (int) ((iLIZIZ2 - (((ScreenUtils.getStatusBarHeight() + iLIZIZ2) * VSearchResultRatioOpt.LIZ()) / 10)) - p1);
                VisualSearchViewModel visualSearchViewModel4 = this.H;
                if (visualSearchViewModel4 != null && (nextLiveDataAl1 = visualSearchViewModel4.al1()) != null && (value = nextLiveDataAl1.getValue()) != null) {
                    value.getPageRatio();
                }
                this.L0 = 0.2f;
            }
            if (((ArrayList) this.G).size() > 0 && VSearchResultTextEnable.LIZ()) {
                String[] strArr = VSearchResultTextBlackList.LIZ;
                VisualSearchViewModel visualSearchViewModel5 = this.H;
                if (visualSearchViewModel5 != null && (nextLiveDataAl12 = visualSearchViewModel5.al1()) != null && (value2 = nextLiveDataAl12.getValue()) != null) {
                    enterFromSecond = value2.getEnterFromSecond();
                }
                if (VSearchResultTextBlackList.LIZ(enterFromSecond)) {
                    C1195140h65 c1195140h65 = (C1195140h65) ((ArrayList) this.G).get(0);
                    VisualSearchBehavior<?> visualSearchBehavior2 = this.F;
                    if (visualSearchBehavior2 != null) {
                        iLIZIZ = visualSearchBehavior2.LJIIIIZZ();
                    } else {
                        iLIZIZ = C1195190h6A.LIZIZ(getActivity());
                    }
                    InterfaceC1194750h5S interfaceC1194750h5S2 = c1195140h65.LIZLLL;
                    if ((interfaceC1194750h5S2 instanceof MixCircleBackgroundHolder) && (mixCircleBackgroundHolder = (MixCircleBackgroundHolder) interfaceC1194750h5S2) != null && (drawCircleView = mixCircleBackgroundHolder.LJJIJLIJ) != null) {
                        drawCircleView.setCollapsedViewTop(iLIZIZ + ScreenUtils.getStatusBarHeight());
                    }
                }
            }
        }
        VisualSearchBehavior<?> visualSearchBehavior3 = this.F;
        if (visualSearchBehavior3 != null) {
            visualSearchBehavior3.LJFF(new AbstractC1199580hDF() { // from class: X.0h61
                @Override // X.AbstractC1199580hDF
                public final void LIZ(View bottomSheet, float f4) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    FrameLayout frameLayout2 = this.LIZ.e;
                    if ((frameLayout2 != null && frameLayout2.getVisibility() == 0) || !this.LIZ.HV()) {
                        InterfaceC1194750h5S interfaceC1194750h5S3 = this.LIZ.uV().g;
                        if (interfaceC1194750h5S3 != null) {
                            interfaceC1194750h5S3.LIZJ(f4);
                        }
                        this.LIZ.JV();
                    }
                }

                @Override // X.AbstractC1199580hDF
                public final void LIZIZ(View bottomSheet, int i) {
                    C1195240h6F c1195240h6FLIZIZ;
                    FrameLayout frameLayout2;
                    ISearchFeelGoodEntranceViewCompanion iSearchFeelGoodEntranceViewCompanion;
                    String strValueOf;
                    String strValueOf2;
                    NextLiveData<VisualSearchParams> nextLiveDataAl16;
                    VisualSearchParams value6;
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    InterfaceC1195410h6W interfaceC1195410h6W = this.LIZ.f12203J;
                    if (interfaceC1195410h6W != null) {
                        interfaceC1195410h6W.To0(i);
                    }
                    if (this.LIZ.GV()) {
                        return;
                    }
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i == 5) {
                                    this.LIZ.NV(false);
                                    VisualSearchViewModel visualSearchViewModel6 = this.LIZ.H;
                                    if (visualSearchViewModel6 != null && (nextLiveDataAl16 = visualSearchViewModel6.al1()) != null && (value6 = nextLiveDataAl16.getValue()) != null && Intrinsics.areEqual(value6.getNoPageRatio2(), Boolean.TRUE)) {
                                        FragmentActivity activity = this.LIZ.getActivity();
                                        if (activity != null) {
                                            activity.finish();
                                        }
                                    } else {
                                        VisualSearchResultMainFragment visualSearchResultMainFragment = this.LIZ;
                                        if (visualSearchResultMainFragment.HV()) {
                                            strValueOf2 = String.valueOf(((Number) VSearchResultAIRatioOptHidden.LIZ.getValue()).floatValue());
                                        } else if (VSearchResultRatioOpt.LIZ() != 0) {
                                            strValueOf2 = String.valueOf(VSearchResultRatioOpt.LIZ());
                                        } else {
                                            strValueOf2 = "2";
                                        }
                                        visualSearchResultMainFragment.KV(strValueOf2);
                                    }
                                }
                            } else {
                                this.LIZ.NV(false);
                                VisualSearchResultMainFragment visualSearchResultMainFragment2 = this.LIZ;
                                if (visualSearchResultMainFragment2.HV()) {
                                    strValueOf = String.valueOf(((Number) VSearchResultAIRatioOptCollapsed.LIZ.getValue()).floatValue());
                                } else {
                                    strValueOf = "6";
                                }
                                visualSearchResultMainFragment2.KV(strValueOf);
                            }
                        } else {
                            this.LIZ.NV(true);
                            this.LIZ.KV("10");
                        }
                    } else {
                        VisualSearchResultMainFragment visualSearchResultMainFragment3 = this.LIZ;
                        if (!visualSearchResultMainFragment3.Q) {
                            visualSearchResultMainFragment3.Q = true;
                            visualSearchResultMainFragment3.EV();
                        }
                    }
                    InterfaceC1194750h5S interfaceC1194750h5S3 = this.LIZ.uV().g;
                    if (interfaceC1194750h5S3 != null) {
                        interfaceC1194750h5S3.LJFF(i);
                    }
                    if (i == 5) {
                        InterfaceC1195200h6B interfaceC1195200h6BWV = this.LIZ.wV();
                        if (interfaceC1195200h6BWV != null && (c1195240h6FLIZIZ = interfaceC1195200h6BWV.LIZIZ()) != null) {
                            c1195240h6FLIZIZ.n.postValue(Boolean.TRUE);
                            if (!c1195240h6FLIZIZ.f3040m && (frameLayout2 = c1195240h6FLIZIZ.f) != null && (iSearchFeelGoodEntranceViewCompanion = c1195240h6FLIZIZ.g) != null) {
                                iSearchFeelGoodEntranceViewCompanion.hideEntrance(frameLayout2, c1195240h6FLIZIZ.LJIJI());
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (i == 1) {
                        return;
                    }
                    this.LIZ.PV();
                }
            });
        }
    }

    @Override // X.InterfaceC1178870gfq
    public final InterfaceC1190660gyr df(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return ((AbstractC1190640gyp) this.L.getValue()).df(id);
    }

    @Override // X.C0ZH1
    public final C891240Yr1 eS(String identification) {
        Intrinsics.checkNotNullParameter(identification, "identification");
        VisualSearchResultPanelFragment visualSearchResultPanelFragment = (VisualSearchResultPanelFragment) this.L.getValue();
        if (visualSearchResultPanelFragment != null) {
            return visualSearchResultPanelFragment.eS(identification);
        }
        return null;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCircleGuideEvent(C1195090h60 event) {
        final FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!C1190240gyB.LIZ(this.H) && (frameLayout = this.f) != null) {
            TimonTransmit.android_view_View_postDelayed(frameLayout, new Runnable() { // from class: X.0h5T
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iLIZIZ;
                    int iLIZIZ2;
                    String strLIZJ;
                    ScrollBackgroundHolder scrollBackgroundHolder;
                    int i;
                    PagerAdapter adapter;
                    MutableLiveData<Integer> mutableLiveData;
                    Integer value;
                    VisualSearchResultMainFragment visualSearchResultMainFragment = this.a;
                    visualSearchResultMainFragment.getClass();
                    String[] strArr = VSearchEntranceDrawCircleWhiteList.LIZ;
                    VisualSearchResultViewModel visualSearchResultViewModel = visualSearchResultMainFragment.I;
                    String str = null;
                    if (visualSearchResultViewModel != null) {
                        str = visualSearchResultViewModel.j;
                    }
                    if (VSearchEntranceDrawCircleWhiteList.LIZ(str)) {
                        if (!visualSearchResultMainFragment.HV()) {
                            LazyViewPager lazyViewPager = visualSearchResultMainFragment.u;
                            if (lazyViewPager != null && (adapter = lazyViewPager.getAdapter()) != null && adapter.getCount() != 1) {
                                VisualSearchResultViewModel visualSearchResultViewModel2 = visualSearchResultMainFragment.I;
                                if (visualSearchResultViewModel2 != null && (mutableLiveData = visualSearchResultViewModel2.e) != null && (value = mutableLiveData.getValue()) != null && value.intValue() == 2) {
                                    visualSearchResultMainFragment.V0 = true;
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        visualSearchResultMainFragment.V0 = false;
                        C1190470gyY c1190470gyYLIZ = VSearchResultBgGuide.LIZ();
                        int i2 = visualSearchResultMainFragment.P0.getInt("visual_search_result_bg_guide", 0);
                        if (i2 >= c1190470gyYLIZ.LJFF()) {
                            return;
                        }
                        visualSearchResultMainFragment.P0.storeInt("visual_search_result_bg_guide", i2 + 1);
                        frameLayout.setVisibility(0);
                        frameLayout.setAlpha(0.0f);
                        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                        if (VSearchResultRatioOpt.LIZ() == 0) {
                            boolean z = SearchVisualPageRatioHelper.LIZ;
                            int iLIZIZ3 = C1195190h6A.LIZIZ(this.a.getActivity());
                            InterfaceC1194750h5S interfaceC1194750h5S = this.a.uV().g;
                            if ((interfaceC1194750h5S instanceof ScrollBackgroundHolder) && (scrollBackgroundHolder = (ScrollBackgroundHolder) interfaceC1194750h5S) != null && (i = (int) scrollBackgroundHolder.LJIJ) != 0) {
                                iLIZIZ2 = iLIZIZ3 - i;
                            } else {
                                iLIZIZ2 = 0;
                            }
                        } else {
                            VisualSearchResultMainFragment visualSearchResultMainFragment2 = this.a;
                            VisualSearchBehavior<?> visualSearchBehavior = visualSearchResultMainFragment2.F;
                            if (visualSearchBehavior != null) {
                                iLIZIZ = visualSearchBehavior.LJIIIIZZ();
                            } else {
                                boolean z2 = SearchVisualPageRatioHelper.LIZ;
                                iLIZIZ = C1195190h6A.LIZIZ(visualSearchResultMainFragment2.getActivity());
                            }
                            iLIZIZ2 = iLIZIZ + ((int) C850710XIs.LIZIZ(64));
                        }
                        layoutParams.height = iLIZIZ2;
                        TextView textView = this.a.E;
                        if (textView != null) {
                            textView.setTextSize(0, SearchTools.LJII(20));
                            Lazy lazy = VSearchClickBordEnable.LIZ;
                            if (((Boolean) lazy.getValue()).booleanValue() && VSearchDrawCircleEnable.LIZ()) {
                                strLIZJ = VSearchResultBgGuide.LIZ().LIZJ();
                            } else if (VSearchDrawCircleEnable.LIZ()) {
                                strLIZJ = VSearchResultBgGuide.LIZ().LIZLLL();
                            } else if (((Boolean) lazy.getValue()).booleanValue()) {
                                strLIZJ = VSearchResultBgGuide.LIZ().LJ();
                            } else {
                                strLIZJ = VSearchResultBgGuide.LIZ().LIZJ();
                            }
                            textView.setText(strLIZJ);
                        }
                        final FrameLayout frameLayout2 = frameLayout;
                        final VisualSearchResultMainFragment visualSearchResultMainFragment3 = this.a;
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout2, new View.OnTouchListener() { // from class: X.0h5U
                            @Override // android.view.View.OnTouchListener
                            public final boolean onTouch(View view, MotionEvent motionEvent) {
                                if (motionEvent.getAction() == 1) {
                                    visualSearchResultMainFragment3.EV();
                                }
                                frameLayout2.performClick();
                                return true;
                            }
                        });
                        frameLayout.animate().alpha(1.0f).setDuration(300L).start();
                        LottieAnimationView lottieAnimationView = this.a.D;
                        if (lottieAnimationView != null) {
                            lottieAnimationView.setImageAssetsFolder("gesture/images/");
                            if (VSearchDrawCircleEnable.LIZ()) {
                                lottieAnimationView.setAnimation("gesture/v_search_draw_circle_guide.json");
                                lottieAnimationView.playAnimation();
                            } else {
                                lottieAnimationView.setAnimation("gesture/tap.json");
                                lottieAnimationView.playAnimation();
                            }
                        }
                        final VisualSearchResultMainFragment visualSearchResultMainFragment4 = this.a;
                        LottieAnimationView lottieAnimationView2 = visualSearchResultMainFragment4.D;
                        if (lottieAnimationView2 != null) {
                            TimonTransmit.android_view_View_postDelayed(lottieAnimationView2, new Runnable() { // from class: X.0h5V
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    visualSearchResultMainFragment4.EV();
                                }
                            }, (long) (VSearchResultBgGuide.LIZ().LIZ() * 1000));
                        }
                    }
                }
            }, 300L);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onInnerSearchEvent(C0KJ2 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (isResumed() && params.LIZJ == VisualResultState.TEXT_SEARCH) {
            CV(params.LIZ, params.LIZIZ, false);
        }
    }

    public final InterfaceC1194750h5S vV(Integer num) {
        int iIntValue;
        if (HV()) {
            return null;
        }
        List<C1195140h65> list = this.G;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        return ((C1195140h65) ((ArrayList) list).get(iIntValue)).LIZLLL;
    }

    public final void NV(boolean z) {
        ViewGroup.LayoutParams layoutParams;
        int i;
        if (z == this.T) {
            return;
        }
        this.T = z;
        RelativeLayout relativeLayout = this.g;
        AppBarLayout.LayoutParams layoutParams2 = null;
        if (relativeLayout != null) {
            layoutParams = relativeLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof AppBarLayout.LayoutParams) {
            layoutParams2 = (AppBarLayout.LayoutParams) layoutParams;
        }
        if (z) {
            i = 21;
        } else {
            i = 0;
        }
        if (layoutParams2 != null) {
            if (i != layoutParams2.getScrollFlags()) {
                layoutParams2.setScrollFlags(i);
            } else {
                return;
            }
        }
        RelativeLayout relativeLayout2 = this.g;
        if (relativeLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout2, layoutParams2);
        }
    }

    public final void OV(final Function0<Unit> function0) {
        if (this.S) {
            return;
        }
        FV();
        hideLoading();
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        RelativeLayout relativeLayout = this.g;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0h5P
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    VisualSearchResultMainFragment visualSearchResultMainFragment = this.a;
                    VisualSearchBehavior<?> visualSearchBehavior = visualSearchResultMainFragment.F;
                    if (visualSearchBehavior != null) {
                        visualSearchBehavior.z = true;
                        visualSearchBehavior.setState(visualSearchResultMainFragment.zV());
                    }
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    InterfaceC1194750h5S interfaceC1194750h5S = this.a.uV().g;
                    if (interfaceC1194750h5S != null) {
                        interfaceC1194750h5S.LJI();
                    }
                    InterfaceC1194750h5S interfaceC1194750h5S2 = this.a.uV().g;
                    if (interfaceC1194750h5S2 != null) {
                        interfaceC1194750h5S2.LJII();
                    }
                }
            });
        }
    }

    public final void RV(final Function0<Unit> function0) {
        if (this.S) {
            return;
        }
        FV();
        hideLoading();
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        RelativeLayout relativeLayout = this.g;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0h5Q
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    VisualSearchResultMainFragment visualSearchResultMainFragment = this.a;
                    VisualSearchBehavior<?> visualSearchBehavior = visualSearchResultMainFragment.F;
                    if (visualSearchBehavior != null) {
                        visualSearchBehavior.z = true;
                        visualSearchBehavior.setState(visualSearchResultMainFragment.zV());
                    }
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    InterfaceC1194750h5S interfaceC1194750h5S = this.a.uV().g;
                    if (interfaceC1194750h5S != null) {
                        interfaceC1194750h5S.LJI();
                    }
                    InterfaceC1194750h5S interfaceC1194750h5S2 = this.a.uV().g;
                    if (interfaceC1194750h5S2 != null) {
                        interfaceC1194750h5S2.LJII();
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        C1199050hCO c1199050hCOLJIJJLI;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.H = C1194790h5W.LIZ(activity);
            this.I = C837900WnB.LIZ(activity);
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            if (ecommerceServiceLIZIZ != null) {
                c1199050hCOLJIJJLI = ecommerceServiceLIZIZ.LJIJJLI(activity);
            } else {
                c1199050hCOLJIJJLI = null;
            }
            this.f12203J = c1199050hCOLJIJJLI;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEcomMoreClickEvent(C1195420h6X event) {
        InterfaceC1190580gyj interfaceC1190580gyj;
        VisualSearchResultViewModel visualSearchResultViewModelLIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        if (str != null && str.length() != 0 && (visualSearchResultViewModelLIZ = C837900WnB.LIZ(getActivity())) != null) {
            visualSearchResultViewModelLIZ.j = event.LIZ;
        }
        InterfaceC1190660gyr interfaceC1190660gyrDf = df(AbilityId.VISUAL_SEARCH_ABILITY.getId());
        if ((interfaceC1190660gyrDf instanceof InterfaceC1190580gyj) && (interfaceC1190580gyj = (InterfaceC1190580gyj) interfaceC1190660gyrDf) != null) {
            interfaceC1190580gyj.LIZJ();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        MutableLiveData<Integer> mutableLiveData;
        if (i != 0) {
            EV();
        }
        VisualSearchResultViewModel visualSearchResultViewModel = this.I;
        if (visualSearchResultViewModel != null && (mutableLiveData = visualSearchResultViewModel.e) != null) {
            mutableLiveData.setValue(Integer.valueOf(i));
        }
        uV().uV(vV(Integer.valueOf(i)));
        InterfaceC1195200h6B interfaceC1195200h6BWV = wV();
        if (interfaceC1195200h6BWV != null && !interfaceC1195200h6BWV.isLoaded()) {
            VisualSearchResultViewModel visualSearchResultViewModel2 = this.I;
            if (visualSearchResultViewModel2 != null) {
                visualSearchResultViewModel2.j = "switch_tab";
            }
            interfaceC1195200h6BWV.LIZ(this, new InterfaceC1195040h5v() { // from class: X.0h6H
                @Override // X.InterfaceC1195040h5v
                public final void onSuccess() {
                    this.LIZ.SV();
                }

                @Override // X.InterfaceC1195040h5v
                public final void LIZ(Function0<Unit> function0) {
                    this.LIZ.RV(function0);
                }

                @Override // X.InterfaceC1195040h5v
                public final void LIZIZ(Function0<Unit> function0) {
                    this.LIZ.OV(function0);
                }
            });
        }
    }

    public final void KV(String str) {
        VisualSearchParams value;
        String groupId;
        String authorId;
        String enterFrom;
        String enterFromSecond;
        String searchFrom;
        String strKl1;
        String str2;
        HashMap<String, String> logMap;
        HashMap<String, String> logMap2;
        NextLiveData<VisualSearchParams> nextLiveDataAl1;
        VisualSearchViewModel visualSearchViewModel = this.H;
        String str3 = null;
        if (visualSearchViewModel != null && (nextLiveDataAl1 = visualSearchViewModel.al1()) != null) {
            value = nextLiveDataAl1.getValue();
        } else {
            value = null;
        }
        ScreenPercentageShowMobEvent screenPercentageShowMobEvent = new ScreenPercentageShowMobEvent();
        if (value != null) {
            groupId = value.getGroupId();
        } else {
            groupId = null;
        }
        screenPercentageShowMobEvent.LJJIJIL(groupId);
        if (value != null) {
            authorId = value.getAuthorId();
        } else {
            authorId = null;
        }
        screenPercentageShowMobEvent.LJJIFFI(authorId);
        if (value != null) {
            enterFrom = value.getEnterFrom();
        } else {
            enterFrom = null;
        }
        screenPercentageShowMobEvent.LJJIJIIJI(enterFrom);
        if (value != null) {
            enterFromSecond = value.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        screenPercentageShowMobEvent.LJJJLL(enterFromSecond);
        if (value != null) {
            searchFrom = value.getSearchFrom();
        } else {
            searchFrom = null;
        }
        screenPercentageShowMobEvent.LJJJLZIJ(searchFrom);
        VisualSearchResultViewModel visualSearchResultViewModel = this.I;
        if (visualSearchResultViewModel != null) {
            strKl1 = visualSearchResultViewModel.kl1(xV());
        } else {
            strKl1 = null;
        }
        screenPercentageShowMobEvent.LJJLL(strKl1);
        screenPercentageShowMobEvent.LJJI("screen_percentage", str);
        if (value != null && (logMap2 = value.getLogMap()) != null) {
            str2 = logMap2.get("room_id");
        } else {
            str2 = null;
        }
        screenPercentageShowMobEvent.LJJI("room_id", str2);
        Intrinsics.checkNotNull(screenPercentageShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
        if (value != null && (logMap = value.getLogMap()) != null) {
            str3 = logMap.get("anchor_id");
        }
        screenPercentageShowMobEvent.LJJI("anchor_id", str3);
        Intrinsics.checkNotNull(screenPercentageShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
        screenPercentageShowMobEvent.post();
    }

    @Override // X.C0ZH1
    public final void Hu(String identification, C891240Yr1 savedState) {
        Intrinsics.checkNotNullParameter(identification, "identification");
        Intrinsics.checkNotNullParameter(savedState, "savedState");
        VisualSearchResultPanelFragment visualSearchResultPanelFragment = (VisualSearchResultPanelFragment) this.L.getValue();
        if (visualSearchResultPanelFragment != null) {
            visualSearchResultPanelFragment.Hu(identification, savedState);
        }
    }

    public final void MV(int i, long j) {
        VisualSearchParams value;
        String enterFrom;
        String enterFromSecond;
        NextLiveData<VisualSearchParams> nextLiveDataAl1;
        VisualSearchViewModel visualSearchViewModel = this.H;
        String searchFrom = null;
        if (visualSearchViewModel != null && (nextLiveDataAl1 = visualSearchViewModel.al1()) != null) {
            value = nextLiveDataAl1.getValue();
        } else {
            value = null;
        }
        VisualScanQRCodeMonitor visualScanQRCodeMonitor = new VisualScanQRCodeMonitor();
        if (value != null) {
            enterFrom = value.getEnterFrom();
        } else {
            enterFrom = null;
        }
        visualScanQRCodeMonitor.LJJIJIIJI(enterFrom);
        if (value != null) {
            enterFromSecond = value.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        visualScanQRCodeMonitor.LJJJLL(enterFromSecond);
        if (value != null) {
            searchFrom = value.getSearchFrom();
        }
        visualScanQRCodeMonitor.LJJJLZIJ(searchFrom);
        visualScanQRCodeMonitor.LJJI(MiPushMessage.KEY_CONTENT, String.valueOf(Integer.valueOf(i)));
        visualScanQRCodeMonitor.LJJJLIIL(j);
        visualScanQRCodeMonitor.LJJI("search_session_id", C1IUN.LIZJ.getSearchSessionId());
        visualScanQRCodeMonitor.post();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (HV()) {
            i = R.layout.__res_0x7f0d3013;
        } else {
            i = R.layout.__res_0x7f0d3012;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, viewGroup, false);
    }

    public final void CV(String str, String str2, boolean z) {
        NextLiveData<VisualResultState> nextLiveDataZk1;
        MixCircleBackgroundHolder mixCircleBackgroundHolder;
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<VisualResultState> nextLiveDataZk12;
        VisualSearchResultViewModel visualSearchResultViewModel = this.I;
        if (visualSearchResultViewModel != null) {
            visualSearchResultViewModel.j = str2;
        }
        VisualSearchViewModel visualSearchViewModel = this.H;
        if (visualSearchViewModel != null) {
            visualSearchViewModel.j = str;
        }
        if (visualSearchResultViewModel != null && visualSearchResultViewModel.k) {
            if (visualSearchViewModel != null && (nextLiveDataZk12 = visualSearchViewModel.Zk1()) != null) {
                nextLiveDataZk12.setValue(VisualResultState.OCR_SEARCH);
            }
            if (z) {
                VisualSearchResultViewModel visualSearchResultViewModel2 = this.I;
                String str3 = null;
                if (visualSearchResultViewModel2 != null) {
                    str3 = visualSearchResultViewModel2.r;
                }
                if (Intrinsics.areEqual(str, str3)) {
                    VisualSearchResultViewModel visualSearchResultViewModel3 = this.I;
                    if (visualSearchResultViewModel3 != null) {
                        visualSearchResultViewModel3.s = 0;
                    }
                } else {
                    VisualSearchResultViewModel visualSearchResultViewModel4 = this.I;
                    if (visualSearchResultViewModel4 != null) {
                        visualSearchResultViewModel4.s = 1;
                    }
                    InterfaceC1194750h5S interfaceC1194750h5S = uV().g;
                    if ((interfaceC1194750h5S instanceof MixCircleBackgroundHolder) && (mixCircleBackgroundHolder = (MixCircleBackgroundHolder) interfaceC1194750h5S) != null) {
                        DrawCircleView drawCircleView = mixCircleBackgroundHolder.LJJIJLIJ;
                        if (drawCircleView != null) {
                            drawCircleView.A = drawCircleView.getOCRDegradeRect();
                            drawCircleView.P1.clear();
                            drawCircleView.setupPopupType(DrawCircleView.PopupType.NONE);
                        }
                        VisualSearchViewModel visualSearchViewModel2 = mixCircleBackgroundHolder.LJIILIIL;
                        if (visualSearchViewModel2 != null && (nextLiveData = visualSearchViewModel2.r) != null) {
                            nextLiveData.setValue(Boolean.TRUE);
                        }
                    }
                }
            }
            VisualSearchResultViewModel visualSearchResultViewModel5 = this.I;
            if (visualSearchResultViewModel5 != null) {
                Intrinsics.checkNotNullParameter(str, "str");
                visualSearchResultViewModel5.fl1("vision_general").LJII.setValue(str);
            }
        } else {
            if (visualSearchViewModel != null && (nextLiveDataZk1 = visualSearchViewModel.Zk1()) != null) {
                nextLiveDataZk1.setValue(VisualResultState.TEXT_SEARCH);
            }
            EventBusWrapper.post(new C1195400h6V());
        }
        VisualSearchBehavior<?> visualSearchBehavior = this.F;
        if (visualSearchBehavior != null) {
            visualSearchBehavior.setState(3);
        }
    }

    public final void BV(final VisualSearchParams visualSearchParams, String str, Bitmap bitmap, final C1195340h6P c1195340h6P) {
        final String searchFrom;
        VisualSearchQRCodeViewModel visualSearchQRCodeViewModel;
        NextLiveData<Boolean> nextLiveDataYk1;
        C0Y5L.LIZ("visual_qr_opt", "handleQRCode: start");
        VisualSearchViewModel visualSearchViewModel = this.H;
        if (visualSearchViewModel != null) {
            visualSearchViewModel.c = true;
        }
        VisualSearchViewModel visualSearchViewModel2 = this.H;
        if (visualSearchViewModel2 != null && (visualSearchQRCodeViewModel = visualSearchViewModel2.b) != null && (nextLiveDataYk1 = visualSearchQRCodeViewModel.Yk1()) != null) {
            nextLiveDataYk1.observeForever(new C1313704yK(new ALambdaS910S0100000_26(this, 637)));
        }
        final FragmentActivity activity = getActivity();
        if (activity != null) {
            String qrcodeEnterMethod = visualSearchParams.getQrcodeEnterMethod();
            if (qrcodeEnterMethod != null && qrcodeEnterMethod.length() != 0) {
                searchFrom = visualSearchParams.getQrcodeEnterMethod();
            } else {
                searchFrom = visualSearchParams.getSearchFrom();
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            final long j = (long) (C142700Zq.LIZ * 1000);
            CountDownTimer countDownTimer = new CountDownTimer(this, j, booleanRef, c1195340h6P) { // from class: X.0h64
                public final /* synthetic */ VisualSearchResultMainFragment LIZIZ;
                public final /* synthetic */ Ref.BooleanRef LIZJ;
                public final /* synthetic */ InterfaceC1195380h6T LIZLLL;
                public AsyncContext _async_context;

                @Override // android.os.CountDownTimer
                public final void onTick(long j2) {
                }

                @Override // android.os.CountDownTimer
                public final void onFinish() {
                    VisualSearchQRCodeViewModel visualSearchQRCodeViewModel2;
                    NextLiveData<Boolean> nextLiveDataYk12;
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        if (!this.LIZ.element) {
                            VisualSearchResultMainFragment visualSearchResultMainFragment = this.LIZIZ;
                            visualSearchResultMainFragment.getClass();
                            FragmentActivity activity2 = visualSearchResultMainFragment.getActivity();
                            if (activity2 != null && (visualSearchQRCodeViewModel2 = (VisualSearchQRCodeViewModel) ViewModelProviders.of(activity2).get(VisualSearchQRCodeViewModel.class)) != null && (nextLiveDataYk12 = visualSearchQRCodeViewModel2.Yk1()) != null) {
                                nextLiveDataYk12.setValue(Boolean.FALSE);
                            }
                            this.LIZIZ.H0 = null;
                            this.LIZJ.element = true;
                            this.LIZLLL.onFailed();
                        }
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(j, j);
                    this.LIZJ = booleanRef;
                    this.LIZLLL = c1195340h6P;
                }
            };
            CallbackContextCarrier.captureAndSet(countDownTimer);
            this.H0 = countDownTimer.start();
            Disposable disposableSubscribe = null;
            IScanExtService iScanExtServiceScanService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).scanService();
            String enterFromSecond = visualSearchParams.getEnterFromSecond();
            String str2 = "";
            if (enterFromSecond == null) {
                enterFromSecond = "";
            }
            if (searchFrom != null) {
                str2 = searchFrom;
            }
            Observable<ArrayList<?>> observableScanOnlyQRCode = iScanExtServiceScanService.scanOnlyQRCode(activity, str, enterFromSecond, str2, bitmap, false);
            if (observableScanOnlyQRCode != null) {
                disposableSubscribe = observableScanOnlyQRCode.subscribe(new AConsumerS113S0100000_26(new Function1<ArrayList<?>, Unit>() { // from class: com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchResultMainFragment$handleQRCodeInner$2$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ArrayList<?> arrayList) {
                        int i;
                        VisualSearchQRCodeViewModel visualSearchQRCodeViewModel2;
                        NextLiveData<Boolean> nextLiveDataYk12;
                        C0ZJD<?> c0zjdLIZLLL;
                        Boolean boolValueOf;
                        boolean z;
                        String str3;
                        VisualSearchQRCodeViewModel visualSearchQRCodeViewModel3;
                        NextLiveData<Boolean> nextLiveDataYk13;
                        ArrayList<?> arrayList2 = arrayList;
                        booleanRef2.element = true;
                        VisualSearchResultMainFragment visualSearchResultMainFragment = this;
                        if (arrayList2.size() > 0) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        visualSearchResultMainFragment.MV(i, System.currentTimeMillis() - jCurrentTimeMillis);
                        if (!booleanRef.element) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("handleQRCode: over : ");
                            sb.append(arrayList2.size());
                            C0Y5L.LIZ("visual_qr_opt", StringBuilderCache.release(sb));
                            if (arrayList2.size() > 0) {
                                VisualSearchResultMainFragment visualSearchResultMainFragment2 = this;
                                visualSearchResultMainFragment2.getClass();
                                FragmentActivity activity2 = visualSearchResultMainFragment2.getActivity();
                                if (activity2 != null && (visualSearchQRCodeViewModel3 = (VisualSearchQRCodeViewModel) ViewModelProviders.of(activity2).get(VisualSearchQRCodeViewModel.class)) != null && (nextLiveDataYk13 = visualSearchQRCodeViewModel3.Yk1()) != null) {
                                    nextLiveDataYk13.setValue(Boolean.TRUE);
                                }
                                VisualSearchResultMainFragment visualSearchResultMainFragment3 = this;
                                visualSearchResultMainFragment3.S = true;
                                InterfaceC1195200h6B interfaceC1195200h6BWV = visualSearchResultMainFragment3.wV();
                                if (interfaceC1195200h6BWV != null) {
                                    c0zjdLIZLLL = interfaceC1195200h6BWV.LIZLLL();
                                } else {
                                    c0zjdLIZLLL = null;
                                }
                                Object[] objArr = new Object[1];
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("handleQRCode: over - task status : ");
                                if (c0zjdLIZLLL != null) {
                                    boolValueOf = Boolean.valueOf(c0zjdLIZLLL.b);
                                } else {
                                    boolValueOf = null;
                                }
                                sb2.append(boolValueOf);
                                objArr[0] = StringBuilderCache.release(sb2);
                                C0Y5L.LIZ("visual_qr_opt", objArr);
                                if (c0zjdLIZLLL != null && !c0zjdLIZLLL.b) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    VisionSearchFailMobEvent visionSearchFailMobEvent = new VisionSearchFailMobEvent();
                                    visionSearchFailMobEvent.LJLJL("qrcode");
                                    VisualSearchResultViewModel visualSearchResultViewModel = this.I;
                                    if (visualSearchResultViewModel != null) {
                                        str3 = visualSearchResultViewModel.j;
                                    } else {
                                        str3 = null;
                                    }
                                    visionSearchFailMobEvent.LJJJLZIJ(str3);
                                    visionSearchFailMobEvent.LJLJLLL(visualSearchParams);
                                    visionSearchFailMobEvent.post();
                                }
                                if (c0zjdLIZLLL != null) {
                                    c0zjdLIZLLL.a = true;
                                    c0zjdLIZLLL.c = "qrcode";
                                }
                                this.hideLoading();
                                FrameLayout frameLayout = this.e;
                                if (frameLayout != null) {
                                    frameLayout.setVisibility(8);
                                }
                                RelativeLayout relativeLayout = this.g;
                                if (relativeLayout != null) {
                                    relativeLayout.setVisibility(8);
                                }
                                ImageView imageView = this.h;
                                if (imageView != null) {
                                    imageView.setVisibility(8);
                                }
                                IScanExtService iScanExtServiceScanService2 = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).scanService();
                                FragmentActivity fragmentActivity = activity;
                                Object obj = arrayList2.get(0);
                                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                                String enterFromSecond2 = visualSearchParams.getEnterFromSecond();
                                String str4 = "";
                                if (enterFromSecond2 == null) {
                                    enterFromSecond2 = "";
                                }
                                String str5 = searchFrom;
                                if (str5 != null) {
                                    str4 = str5;
                                }
                                iScanExtServiceScanService2.handleQRCode(fragmentActivity, obj, false, enterFromSecond2, str4);
                            } else {
                                VisualSearchResultMainFragment visualSearchResultMainFragment4 = this;
                                visualSearchResultMainFragment4.getClass();
                                FragmentActivity activity3 = visualSearchResultMainFragment4.getActivity();
                                if (activity3 != null && (visualSearchQRCodeViewModel2 = (VisualSearchQRCodeViewModel) ViewModelProviders.of(activity3).get(VisualSearchQRCodeViewModel.class)) != null && (nextLiveDataYk12 = visualSearchQRCodeViewModel2.Yk1()) != null) {
                                    nextLiveDataYk12.setValue(Boolean.FALSE);
                                }
                                c1195340h6P.onFailed();
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, 51), new AConsumerS113S0100000_26(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchResultMainFragment$handleQRCodeInner$2$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        VisualSearchQRCodeViewModel visualSearchQRCodeViewModel2;
                        NextLiveData<Boolean> nextLiveDataYk12;
                        booleanRef2.element = true;
                        this.MV(0, System.currentTimeMillis() - jCurrentTimeMillis);
                        if (!booleanRef.element) {
                            VisualSearchResultMainFragment visualSearchResultMainFragment = this;
                            visualSearchResultMainFragment.getClass();
                            FragmentActivity activity2 = visualSearchResultMainFragment.getActivity();
                            if (activity2 != null && (visualSearchQRCodeViewModel2 = (VisualSearchQRCodeViewModel) ViewModelProviders.of(activity2).get(VisualSearchQRCodeViewModel.class)) != null && (nextLiveDataYk12 = visualSearchQRCodeViewModel2.Yk1()) != null) {
                                nextLiveDataYk12.setValue(Boolean.FALSE);
                            }
                            C0Y5L.LIZ("visual_qr_opt", "handleQRCode: error");
                            c1195340h6P.onFailed();
                        }
                        return Unit.INSTANCE;
                    }
                }, 51));
            }
            this.Z = disposableSubscribe;
        }
    }
}
