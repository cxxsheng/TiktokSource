package com.ss.android.ugc.aweme.sticker.generic;

import X.C05VJ;
import X.C0RGC;
import X.C0WNN;
import X.C0WNQ;
import X.C1365130lWG;
import X.C1632070sSo;
import X.C1824510xTC;
import X.C1825800xVH;
import X.C1826240xVz;
import X.C1826360xWB;
import X.C1826370xWC;
import X.C1826420xWH;
import X.C567970M9g;
import X.C706770RhA;
import X.InterfaceC1826330xW8;
import X.InterfaceC1826480xWN;
import X.InterfaceC1826520xWR;
import X.InterfaceC1826580xWX;
import X.InterfaceC1826600xWZ;
import X.InterfaceC1826670xWg;
import Y.ACListenerS57S0100000_20;
import Y.AConsumerS107S0100000_20;
import Y.AConsumerS123S0100000_36;
import Y.AObjectS158S0100000_20;
import Y.AObjectS89S0200000_36;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.search.view.SearchGenericEffectViewContainer;
import com.ss.android.ugc.aweme.sticker.generic.util.AutoUseGenericEffectMatcherController;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Optional;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Required;
import com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericPanelView;
import com.ss.android.ugc.aweme.sticker.generic.view.gesture.StickerViewGestureLayout;
import com.ss.android.ugc.aweme.sticker.generic.view.internal.viewmodel.IGenericEffectCategoryListViewModel;
import com.ss.android.ugc.aweme.sticker.generic.view.tab.GenericEffectTabListView;
import com.ss.android.ugc.aweme.sticker.utils.StickerIconLoadListener;
import com.ss.android.ugc.aweme.sticker.view.api.StickerViewState;
import com.ss.android.ugc.aweme.sticker.view.internal.main.StickerTransitionView;
import com.ss.android.ugc.aweme.sticker.view.internal.search.StickerSearchEntranceView;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import com.ss.android.ugc.tools.view.style.StyleView;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS135S0101000_36;
import kotlin.jvm.internal.ALambdaS259S0300000_36;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes31.dex */
public abstract class AbstractGenericEffectView implements IGenericPanelView, ByteXGenericLifecycleObserver {
    public final PublishSubject<C0WNN> A;
    public final PublishSubject B;
    public final PublishSubject<Integer> C;
    public final Lazy D;
    public final CoroutineScope E;
    public boolean F;
    public final FragmentActivity a;
    public final ViewGroup b;
    public final LifecycleOwner c;
    public final GenericEffectDependency$Required d;
    public final GenericEffectDependency$Optional e;
    public final C1826370xWC f;
    public final InterfaceC1826480xWN g;
    public final boolean h;
    public final FragmentManager i;
    public final Lazy j;
    public ViewGroup k;
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public View f12762m;
    public InterfaceC1826670xWg n;
    public ViewGroup o;
    public StyleTabLayout p;
    public ConstraintLayout q;
    public StyleView r;
    public InterfaceC1826520xWR s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC1826600xWZ f12763t;
    public ViewGroup u;
    public SearchGenericEffectViewContainer v;
    public FrameLayout w;
    public C1826420xWH x;
    public final CompositeDisposable y;
    public boolean z;

    public void LJIIIZ() {
    }

    public abstract GenericEffectTabListView LJIJ(ViewGroup viewGroup);

    public AutoUseGenericEffectMatcherController getAutoUseGenericEffectMatcherController() {
        return null;
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            destroy$creativex_feature_effect_record_release();
        }
    }

    @Override // X.InterfaceC1826540xWT
    public final RecyclerView xO() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericPanelView
    public final C0RGC getStickerSearchView() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericPanelView
    public final void hideSearchKeyboard() {
        SearchGenericEffectViewContainer searchGenericEffectViewContainer = this.v;
        if (searchGenericEffectViewContainer != null) {
            searchGenericEffectViewContainer.hideKeyboard();
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericPanelView
    public final ViewGroup lT() {
        return LJI();
    }

    public final ViewGroup LJI() {
        ViewGroup viewGroup = this.k;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
        return null;
    }

    public final ViewGroup LJII() {
        ViewGroup viewGroup = this.o;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tabBarLayout");
        return null;
    }

    public final InterfaceC1826670xWg LJIIIIZZ() {
        InterfaceC1826670xWg interfaceC1826670xWg = this.n;
        if (interfaceC1826670xWg != null) {
            return interfaceC1826670xWg;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tabListView");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericPanelView
    public final Observable<StickerViewState> LJLIL() {
        InterfaceC1826520xWR interfaceC1826520xWR = this.s;
        if (interfaceC1826520xWR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transitionView");
            interfaceC1826520xWR = null;
        }
        return interfaceC1826520xWR.LJLIL();
    }

    @Override // X.InterfaceC1826250xW0
    public final Observable<Integer> LLLLZI() {
        Observable<Integer> observableHide = this.C.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void destroy$creativex_feature_effect_record_release() {
        this.y.clear();
        CoroutineScopeKt.cancel$default(this.E, null, 1, null);
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericPanelView
    public final void showSearchStickerPanel() {
        C0RGC stickerSearchView = getStickerSearchView();
        if (stickerSearchView != null) {
            stickerSearchView.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericPanelView
    public void prepare() {
        if (!this.z) {
            this.z = true;
            this.A.onNext(new C0WNQ(LJI()));
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericPanelView
    public final Boolean xS() {
        StickerViewGestureLayout stickerViewGestureLayout;
        View view = this.f12762m;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerView");
            view = null;
        }
        if (!(view instanceof StickerViewGestureLayout) || (stickerViewGestureLayout = (StickerViewGestureLayout) view) == null) {
            return null;
        }
        return Boolean.valueOf(stickerViewGestureLayout.i);
    }

    public void LJIIJ() {
        C1826360xWB c1826360xWB;
        InterfaceC1826330xW8 interfaceC1826330xW8LJIILJJIL = LJIILJJIL(LJI());
        interfaceC1826330xW8LJIILJJIL.setOnClickListener(new ACListenerS57S0100000_20(this, 184));
        C1826370xWC c1826370xWC = this.f;
        if (c1826370xWC != null && (c1826360xWB = c1826370xWC.LJIIJJI) != null && !c1826360xWB.LJJIIJZLJL) {
            interfaceC1826330xW8LJIILJJIL.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericPanelView
    public final void hide() {
        InterfaceC1826520xWR interfaceC1826520xWR = null;
        if (this.h) {
            InterfaceC1826520xWR interfaceC1826520xWR2 = this.s;
            if (interfaceC1826520xWR2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transitionView");
            } else {
                interfaceC1826520xWR = interfaceC1826520xWR2;
            }
            interfaceC1826520xWR.hide();
            return;
        }
        InterfaceC1826520xWR interfaceC1826520xWR3 = this.s;
        if (interfaceC1826520xWR3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transitionView");
        } else {
            interfaceC1826520xWR = interfaceC1826520xWR3;
        }
        interfaceC1826520xWR.LJ();
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericPanelView
    public final void jK() {
        StickerViewGestureLayout stickerViewGestureLayout;
        View view = this.f12762m;
        C1826240xVz c1826240xVz = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerView");
            view = null;
        }
        if ((view instanceof StickerViewGestureLayout) && (stickerViewGestureLayout = (StickerViewGestureLayout) view) != null) {
            stickerViewGestureLayout.i = false;
            C1826240xVz c1826240xVz2 = stickerViewGestureLayout.c;
            if (c1826240xVz2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelDragConfig");
            } else {
                c1826240xVz = c1826240xVz2;
            }
            stickerViewGestureLayout.LIZ(c1826240xVz.LIZLLL, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericPanelView
    public final void show() throws Throwable {
        LJFF();
        InterfaceC1826520xWR interfaceC1826520xWR = null;
        if (this.h) {
            InterfaceC1826520xWR interfaceC1826520xWR2 = this.s;
            if (interfaceC1826520xWR2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transitionView");
            } else {
                interfaceC1826520xWR = interfaceC1826520xWR2;
            }
            interfaceC1826520xWR.show();
            return;
        }
        InterfaceC1826520xWR interfaceC1826520xWR3 = this.s;
        if (interfaceC1826520xWR3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transitionView");
        } else {
            interfaceC1826520xWR = interfaceC1826520xWR3;
        }
        interfaceC1826520xWR.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericPanelView
    public final FrameLayout ye() {
        if (this.w == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJI(), R.id.oh8);
            FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            frameLayout.setPadding((int) this.f.LJIIJJI.LJJII, frameLayout.getPaddingTop(), frameLayout.getPaddingRight(), (int) this.f.LJIIJJI.LJJIII);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
            this.w = frameLayout;
        }
        FrameLayout frameLayout2 = this.w;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("favoriteViewInternal");
            return null;
        }
        return frameLayout2;
    }

    public final void LJFF() throws Throwable {
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams;
        StickerViewGestureLayout stickerViewGestureLayout;
        float f;
        Observable<Pair<Integer, Integer>> observable;
        if (this.n != null) {
            return;
        }
        LJIIJJI(LJI());
        GenericEffectTabListView genericEffectTabListViewLJIJ = LJIJ(LJI());
        Observable<Pair<GenericEffectCategoryModel, Integer>> observableLIZJ = genericEffectTabListViewLJIJ.LIZJ();
        AConsumerS107S0100000_20 aConsumerS107S0100000_20 = new AConsumerS107S0100000_20(this, 80);
        C1632070sSo c1632070sSo = Functions.LJ;
        Disposable disposableSubscribe = observableLIZJ.subscribe(aConsumerS107S0100000_20, c1632070sSo);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LJ(disposableSubscribe);
        Disposable disposableSubscribe2 = genericEffectTabListViewLJIJ.LIZLLL().subscribe(new AConsumerS107S0100000_20(this, 81), c1632070sSo);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        LJ(disposableSubscribe2);
        Disposable disposableSubscribe3 = genericEffectTabListViewLJIJ.LLLLZI().subscribe(new AConsumerS107S0100000_20(this, 82), C567970M9g.LIZ);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
        LJ(disposableSubscribe3);
        this.n = genericEffectTabListViewLJIJ;
        LJIIJ();
        int i = this.f.LJII;
        if (i != 1 && i != 2) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            ViewGroup content = LJI();
            int i2 = this.f.LJII;
            Intrinsics.checkNotNullParameter(content, "content");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.oh__res_0x7f0a6118);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            View view = this.f12762m;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerView");
                view = null;
            }
            ViewGroup viewGroup = this.u;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerViewContainer");
                viewGroup = null;
            }
            StickerSearchEntranceView stickerSearchEntranceView = new StickerSearchEntranceView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, view, viewGroup, i2, this.f);
            SearchGenericEffectViewContainer searchGenericEffectViewContainerLJ = stickerSearchEntranceView.LJ(this.a, this.c, LJI(), this.d, this.e, this.d.LIZIZ.LJIILLIIL.invoke(), this.f);
            View view2 = searchGenericEffectViewContainerLJ.LJI();
            Intrinsics.checkNotNullParameter(view2, "view");
            stickerSearchEntranceView.LJFF = view2;
            Observable<C1825800xVH> observableHide = searchGenericEffectViewContainerLJ.A.hide();
            Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
            Disposable disposableSubscribe4 = observableHide.subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS509S0200000_36(this, stickerSearchEntranceView, 88), 84));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe4, "subscribe(...)");
            LJ(disposableSubscribe4);
            Disposable disposableSubscribe5 = LJLIL().subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS259S0300000_36(searchGenericEffectViewContainerLJ, this, stickerSearchEntranceView, 20), 84));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe5, "subscribe(...)");
            LJ(disposableSubscribe5);
            this.v = searchGenericEffectViewContainerLJ;
            List<GenericEffectCategoryModel> categoryList = this.d.LIZ.getCategoryList();
            if (categoryList != null) {
                Iterator<T> it = categoryList.iterator();
                int i3 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Long id = ((GenericEffectCategoryModel) next).getId();
                    if (id != null && id.longValue() == 1) {
                        if (i3 >= 0 && (observable = this.e.LJI) != null) {
                            Disposable disposableSubscribe6 = observable.subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS135S0101000_36(i3, this, 7), 84));
                            Intrinsics.checkNotNullExpressionValue(disposableSubscribe6, "subscribe(...)");
                            LJ(disposableSubscribe6);
                        }
                    } else {
                        i3 = i4;
                    }
                }
            }
        }
        InterfaceC1826600xWZ interfaceC1826600xWZLJIILLIIL = LJIILLIIL(LJI());
        LiveData<CommonUiState> liveDataLJIILIIL = ((IGenericEffectCategoryListViewModel) this.j.getValue()).LJIILIIL();
        C1365130lWG.LIZ(liveDataLJIILIIL, this.E, AFLambdaS387S0000000_29.get$arr$(195), AFLambdaS387S0000000_29.get$arr$(196));
        liveDataLJIILIIL.observe(this.c, new AObjectS89S0200000_36(this, interfaceC1826600xWZLJIILLIIL, 3));
        interfaceC1826600xWZLJIILLIIL.LIZIZ(new ALambdaS867S0100000_36(this, 851));
        this.f12763t = interfaceC1826600xWZLJIILLIIL;
        if (!this.z) {
            this.z = true;
            this.A.onNext(new C0WNQ(LJI()));
        }
        ((IGenericEffectCategoryListViewModel) this.j.getValue()).Ef().observe(this.c, new AObjectS158S0100000_20(this, 134));
        if (((C1826240xVz) this.D.getValue()).LIZ) {
            View view3 = this.f12762m;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerView");
                view3 = null;
            }
            if ((view3 instanceof StickerViewGestureLayout) && (stickerViewGestureLayout = (StickerViewGestureLayout) view3) != null) {
                ViewGroup root = this.u;
                if (root == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickerViewContainer");
                    root = null;
                }
                InterfaceC1826670xWg tabListView = LJIIIIZZ();
                C1826240xVz panelDragConfig = (C1826240xVz) this.D.getValue();
                IGenericEffectCategoryListViewModel listViewModel = (IGenericEffectCategoryListViewModel) this.j.getValue();
                ViewGroup tabBarLayout = LJII();
                Intrinsics.checkNotNullParameter(root, "root");
                Intrinsics.checkNotNullParameter(tabListView, "tabListView");
                Intrinsics.checkNotNullParameter(panelDragConfig, "panelDragConfig");
                Intrinsics.checkNotNullParameter(listViewModel, "listViewModel");
                Intrinsics.checkNotNullParameter(tabBarLayout, "tabBarLayout");
                stickerViewGestureLayout.a = root;
                stickerViewGestureLayout.b = tabListView;
                stickerViewGestureLayout.c = panelDragConfig;
                stickerViewGestureLayout.d = listViewModel;
                stickerViewGestureLayout.e = tabBarLayout;
                if (panelDragConfig.LIZIZ) {
                    stickerViewGestureLayout.i = true;
                    C1826240xVz c1826240xVz = stickerViewGestureLayout.c;
                    if (c1826240xVz == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("panelDragConfig");
                        c1826240xVz = null;
                    }
                    f = c1826240xVz.LIZJ;
                } else {
                    stickerViewGestureLayout.i = false;
                    C1826240xVz c1826240xVz2 = stickerViewGestureLayout.c;
                    if (c1826240xVz2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("panelDragConfig");
                        c1826240xVz2 = null;
                    }
                    f = c1826240xVz2.LIZLLL;
                }
                stickerViewGestureLayout.LIZ(f, true);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJI(), R.id.oic);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams()) != null) {
                layoutParams.height = (int) UIUtils.dip2Px(this.a, 56.0f);
            }
            ConstraintLayout constraintLayout = this.q;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabHandleLayout");
                constraintLayout = null;
            }
            constraintLayout.setVisibility(0);
            ConstraintLayout constraintLayout2 = this.q;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabHandleLayout");
                constraintLayout2 = null;
            }
            constraintLayout2.setClickable(true);
            StyleView styleView = this.r;
            if (styleView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLine");
                styleView = null;
            }
            ViewGroup.LayoutParams layoutParams2 = styleView.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.height = (int) UIUtils.dip2Px(this.a, 18.0f);
                marginLayoutParams.topMargin = (int) UIUtils.dip2Px(this.a, 9.0f);
            }
        }
    }

    @Override // X.InterfaceC1826550xWU
    public final void LIZ(List<? extends GenericEffectCategoryModel> list) throws Throwable {
        Intrinsics.checkNotNullParameter(list, "list");
        LJFF();
        LJIIIIZZ().LIZ(list);
    }

    public final Disposable LJ(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.y.add(disposable);
        return disposable;
    }

    @Override // X.C0RO6
    public void LIZIZ(InterfaceC1826580xWX stickerBarView) {
        Intrinsics.checkNotNullParameter(stickerBarView, "stickerBarView");
        C1826420xWH c1826420xWH = this.x;
        if (c1826420xWH == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerBarViewController");
            c1826420xWH = null;
        }
        c1826420xWH.LIZIZ(stickerBarView);
    }

    public ViewGroup LJIILL(ViewGroup root) throws Throwable {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(root.getContext()), R.layout.__res_0x7f0d3709, root, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public InterfaceC1826600xWZ LJIILLIIL(ViewGroup content) {
        Intrinsics.checkNotNullParameter(content, "content");
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.ojx);
        Intrinsics.checkNotNull(frameLayout);
        return new C05VJ(frameLayout, this.f.LJIIJJI.LIZ);
    }

    public View LJIIZILJ(ViewGroup content) {
        Intrinsics.checkNotNullParameter(content, "content");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.oid);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public InterfaceC1826520xWR LJIJI(ViewGroup content) {
        Intrinsics.checkNotNullParameter(content, "content");
        ViewGroup viewGroup = this.b;
        ViewGroup viewGroup2 = this.l;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheet");
            viewGroup2 = null;
        }
        C1826370xWC c1826370xWC = this.f;
        return new StickerTransitionView(viewGroup, content, viewGroup2, c1826370xWC.LJIIIZ, c1826370xWC.LJIIJJI.LJIIIIZZ);
    }

    public void LJIJJ(InterfaceC1826580xWX stickerBarView) {
        Intrinsics.checkNotNullParameter(stickerBarView, "stickerBarView");
        C1826420xWH c1826420xWH = this.x;
        if (c1826420xWH == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerBarViewController");
            c1826420xWH = null;
        }
        c1826420xWH.getClass();
        ((ArrayList) c1826420xWH.a).remove(stickerBarView);
    }

    public void LJIIL(C1826370xWC stickerViewConfigure) {
        Intrinsics.checkNotNullParameter(stickerViewConfigure, "stickerViewConfigure");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJI(), R.id.u7x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i = stickerViewConfigure.LIZLLL;
        if (i > 0) {
            marginLayoutParams.topMargin = i;
        }
        marginLayoutParams.topMargin += C706770RhA.LJIILIIL(LJI().getContext());
    }

    public ViewGroup LJIILIIL(ViewGroup content) {
        int i;
        Intrinsics.checkNotNullParameter(content, "content");
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.y3p);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.b.getContext());
        if (((C1826240xVz) this.D.getValue()).LIZ) {
            i = R.layout.__res_0x7f0d2131;
        } else {
            i = R.layout.__res_0x7f0d2130;
        }
        Intrinsics.checkNotNull(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, viewGroup, true), "null cannot be cast to non-null type android.view.ViewGroup");
        Intrinsics.checkNotNull(viewGroup);
        return viewGroup;
    }

    public final InterfaceC1826330xW8 LJIILJJIL(ViewGroup content) {
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC1826330xW8 interfaceC1826330xW8LIZIZ = this.g.LIZIZ(LJII());
        if (interfaceC1826330xW8LIZIZ == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.lj0);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            return new C1824510xTC(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        return interfaceC1826330xW8LIZIZ;
    }

    public void LIZLLL(C1826370xWC stickerViewConfigure) {
        Intrinsics.checkNotNullParameter(stickerViewConfigure, "stickerViewConfigure");
        LJIIL(stickerViewConfigure);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJI(), R.id.oic);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && stickerViewConfigure.LIZ != 0) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(this.a.getResources().getDrawable(stickerViewConfigure.LIZ));
        }
        if (stickerViewConfigure.LIZIZ != 0) {
            ViewGroup viewGroup = this.u;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerViewContainer");
                viewGroup = null;
            }
            viewGroup.setBackground(this.a.getResources().getDrawable(stickerViewConfigure.LIZIZ));
        }
        StickerIconLoadListener.LIZ.getClass();
        StickerIconLoadListener.LIZIZ = 15;
    }

    public void LJIIJJI(ViewGroup content) throws Throwable {
        Intrinsics.checkNotNullParameter(content, "content");
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.oiq);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(content.getContext()), this.g.LJ(), viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(viewGroup2, "<set-?>");
        this.o = viewGroup2;
        viewGroup.addView(LJII());
        StyleTabLayout styleTabLayoutLIZJ = this.g.LIZJ(LJII());
        Intrinsics.checkNotNullParameter(styleTabLayoutLIZJ, "<set-?>");
        this.p = styleTabLayoutLIZJ;
    }

    @Override // X.InterfaceC1826540xWT
    public final void Q0(int i, boolean z) throws Throwable {
        LJFF();
        LJIIIIZZ().Q0(i, true);
    }

    @Override // X.InterfaceC1826250xW0
    public final void ca(GenericEffectPanelModel target, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(target, "target");
        LJFF();
        LJIIIIZZ().ca(target, i);
    }

    @Override // X.InterfaceC1826250xW0
    public final void l(int i, boolean z) throws Throwable {
        LJFF();
        LJIIIIZZ().l(i, false);
    }

    @Override // X.InterfaceC1826540xWT
    public final void pA(GenericEffectCategoryModel genericEffectCategoryModel, boolean z) throws Throwable {
        LJFF();
        LJIIIIZZ().pA(genericEffectCategoryModel, z);
    }

    @Override // X.InterfaceC1826250xW0
    public final void KM(GenericEffectPanelModel targetEffect, GenericEffectCategoryModel targetCategory) throws Throwable {
        Intrinsics.checkNotNullParameter(targetEffect, "targetEffect");
        Intrinsics.checkNotNullParameter(targetCategory, "targetCategory");
        LJFF();
        LJIIIIZZ().KM(targetEffect, targetCategory);
    }

    public AbstractGenericEffectView(FragmentActivity activity, ViewGroup root, LifecycleOwner lifecycleOwner, GenericEffectDependency$Required requiredDependency, GenericEffectDependency$Optional optionalDependency, C1826370xWC stickerViewConfigure, InterfaceC1826480xWN tabBarProvider, FragmentManager fragmentManager, IGenericEffectCategoryListViewModel iGenericEffectCategoryListViewModel, boolean z) throws Throwable {
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
        Intrinsics.checkNotNullParameter(stickerViewConfigure, "stickerViewConfigure");
        Intrinsics.checkNotNullParameter(tabBarProvider, "tabBarProvider");
        this.a = activity;
        this.b = root;
        this.c = lifecycleOwner;
        this.d = requiredDependency;
        this.e = optionalDependency;
        this.f = stickerViewConfigure;
        this.g = tabBarProvider;
        this.h = z;
        if (fragmentManager == null) {
            if (lifecycleOwner instanceof Fragment) {
                fragmentManager = ((Fragment) lifecycleOwner).getChildFragmentManager();
                str = "getChildFragmentManager(...)";
            } else {
                fragmentManager = activity.getSupportFragmentManager();
                str = "getSupportFragmentManager(...)";
            }
            Intrinsics.checkNotNullExpressionValue(fragmentManager, str);
        }
        this.i = fragmentManager;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS561S0200000_36(iGenericEffectCategoryListViewModel, this, 167));
        this.y = new CompositeDisposable();
        PublishSubject<C0WNN> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.A = publishSubjectCreate;
        PublishSubject publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.B = publishSubjectCreate2;
        PublishSubject<Integer> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        this.C = publishSubjectCreate3;
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 852));
        this.E = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        lifecycleOwner.getLifecycle().addObserver(this);
        this.x = new C1826420xWH();
        ViewGroup viewGroupLJIILL = LJIILL(root);
        Intrinsics.checkNotNullParameter(viewGroupLJIILL, "<set-?>");
        this.k = viewGroupLJIILL;
        LJIIIZ();
        ViewGroup viewGroupLJIILIIL = LJIILIIL(LJI());
        Intrinsics.checkNotNullParameter(viewGroupLJIILIIL, "<set-?>");
        this.l = viewGroupLJIILIIL;
        View viewLJIIZILJ = LJIIZILJ(LJI());
        Intrinsics.checkNotNullParameter(viewLJIIZILJ, "<set-?>");
        this.f12762m = viewLJIIZILJ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJI(), R.id.oie);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.u = viewGroup;
        this.s = LJIJI(LJI());
        MutableLiveData mutableLiveData = new MutableLiveData();
        Disposable disposableSubscribe = LJLIL().subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS489S0200000_16(mutableLiveData, (MutableLiveData<StickerViewState>) this, (AbstractGenericEffectView) 286), 84), Functions.LJ);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LJ(disposableSubscribe);
        optionalDependency.LIZLLL = mutableLiveData;
        LIZLLL(stickerViewConfigure);
    }
}
