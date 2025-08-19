package com.ss.android.ugc.aweme.horizon;

import X.C1657430t7i;
import X.C1657820t8L;
import X.C1658310t98;
import X.C1659180tAX;
import X.C1659240tAd;
import X.C1660250tCG;
import X.C1660260tCH;
import X.C1660350tCQ;
import X.C1660520tCh;
import X.C1660630tCs;
import X.C1660760tD5;
import X.C1664360tIt;
import X.C786602vV;
import X.InterfaceC1072160dtj;
import X.InterfaceC1657760t8F;
import X.InterfaceC1657780t8H;
import X.InterfaceC1659110tAQ;
import X.InterfaceC1660290tCK;
import X.InterfaceC1660360tCR;
import X.InterfaceC1660400tCV;
import X.InterfaceC1661330tE0;
import X.InterfaceC20181013r3;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.HorizonView;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.adapter.HorizonProviderConfig;
import com.bytedance.android.horizon.base.model.HorizonConfig;
import com.bytedance.android.horizon.base.model.HorizonScaleType;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.presenter.VideoPlayerPresenter;
import com.bytedance.android.horizon.viewmodel.HorizonItemViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.api.IPlayerContext;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.horizon.model.HorizonImageLoadParams;
import com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter;
import com.ss.android.ugc.aweme.horizon.presenter.HorizonGroupPresenter;
import com.ss.android.ugc.aweme.horizon.presenter.IHorizonPresenterRegistry;
import com.ss.android.ugc.aweme.horizon.viewmodel.CommonHorizonItemViewModel;
import com.ss.android.ugc.aweme.horizon.viewmodel.HolderAbilityVM;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class CommonHorizonView extends HorizonView implements ICommonHorizonView, InterfaceC1660360tCR, HorizonImageLoadListener {
    public final CommonHorizonParams E;
    public final CommonHorizonItemViewModel F;
    public final CopyOnWriteArrayList<HorizonImageLoadListener> G;
    public C1659240tAd H;
    public final HorizonGroupPresenter I;

    @Override // X.InterfaceC1660360tCR
    public final CommonHorizonItemViewModel LIZJ() {
        return this.F;
    }

    @Override // com.bytedance.android.horizon.HorizonView
    public final C1660630tCs LJIILIIL() {
        return this.I;
    }

    @Override // com.bytedance.android.horizon.HorizonView
    public final HorizonConfig LJIIL() {
        return this.E.LIZIZ();
    }

    @Override // com.bytedance.android.horizon.HorizonView
    public final C1657430t7i LJIIZILJ() {
        return C1660260tCH.LIZIZ("Horizon", null, new ALambdaS917S0100000_33(this, 314));
    }

    @Override // com.bytedance.android.horizon.HorizonView, com.bytedance.android.horizon.api.IHorizonView
    public final CommonHorizonStruct getCurrentStruct() {
        HorizonStruct currentStruct = super.getCurrentStruct();
        if (currentStruct instanceof CommonHorizonStruct) {
            return (CommonHorizonStruct) currentStruct;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView
    public final C1660520tCh getHorizonPlayInfo() {
        Function0<C1660520tCh> function0 = this.F.f;
        if (function0 != null) {
            return function0.invoke();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView, X.InterfaceC1657780t8H
    public final <T extends C1658310t98> InterfaceC1657760t8F<T> getPinchController() {
        InterfaceC1657780t8H interfaceC1657780t8HInvoke;
        Function0<? extends InterfaceC1657780t8H> function0 = this.F.b;
        if (function0 != null && (interfaceC1657780t8HInvoke = function0.invoke()) != null) {
            return interfaceC1657780t8HInvoke.getPinchController();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView, X.InterfaceC1657780t8H
    public final boolean isFixScaleAndLooping() {
        InterfaceC1657780t8H interfaceC1657780t8HInvoke;
        Function0<? extends InterfaceC1657780t8H> function0 = this.F.b;
        if (function0 == null || (interfaceC1657780t8HInvoke = function0.invoke()) == null || !interfaceC1657780t8HInvoke.isFixScaleAndLooping()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView
    public final boolean isMusicBeatsDrive() {
        Function0<Boolean> function0 = this.F.a;
        if (function0 != null && function0.invoke().booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView
    public final void unbind() {
        LJIJJLI();
        this.G.clear();
        CommonHorizonItemViewModel commonHorizonItemViewModel = this.F;
        commonHorizonItemViewModel.d = true;
        this.E.LJIJJLI = null;
        commonHorizonItemViewModel.getClass();
        C1659240tAd c1659240tAd = this.H;
        if (c1659240tAd != null) {
            c1659240tAd.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView
    public final Integer getPinchDeltaPivotY() {
        Reference<Function0<Integer>> reference;
        Function0<Integer> function0;
        HorizonPagerAdapter.Holder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder == null) {
            return null;
        }
        ViewModel viewModel = new ViewModelProvider(currentViewHolder.getInnerOwner()).get((Class<ViewModel>) HolderAbilityVM.class);
        Intrinsics.checkNotNullExpressionValue(viewModel, "ViewModelProvider(innerOwner).get(VM::class.java)");
        HolderAbilityVM holderAbilityVM = (HolderAbilityVM) viewModel;
        if (holderAbilityVM == null || (reference = holderAbilityVM.b) == null || (function0 = reference.get()) == null) {
            return null;
        }
        return function0.invoke();
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView
    public final View getPinchOriginView() {
        HorizonPagerAdapter.Holder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null) {
            ViewModel viewModel = new ViewModelProvider(currentViewHolder.getInnerOwner()).get((Class<ViewModel>) HolderAbilityVM.class);
            Intrinsics.checkNotNullExpressionValue(viewModel, "ViewModelProvider(innerOwner).get(VM::class.java)");
            HolderAbilityVM holderAbilityVM = (HolderAbilityVM) viewModel;
            if (holderAbilityVM != null) {
                return holderAbilityVM.Yk1();
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView
    public final void tryDismissInteractStickerPop() {
        HorizonPagerAdapter.Holder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null) {
            ViewModel viewModel = new ViewModelProvider(currentViewHolder.getInnerOwner()).get((Class<ViewModel>) HolderAbilityVM.class);
            Intrinsics.checkNotNullExpressionValue(viewModel, "ViewModelProvider(innerOwner).get(VM::class.java)");
            HolderAbilityVM holderAbilityVM = (HolderAbilityVM) viewModel;
            if (holderAbilityVM != null) {
                Unit value = Unit.INSTANCE;
                Intrinsics.checkNotNullParameter(value, "value");
                holderAbilityVM.e.LJI(value);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView
    public final void setExposureGalleryItemSet(Set<Integer> set) {
        this.F.g.setValue(set);
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView
    public final void setPlayerContext(IPlayerContext iPlayerContext) {
        this.E.setPlayerContext(iPlayerContext);
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView
    public final void addImageLoadListener(HorizonImageLoadListener horizonImageLoadListener) {
        if (horizonImageLoadListener != null && !this.G.contains(horizonImageLoadListener)) {
            this.G.add(horizonImageLoadListener);
        }
    }

    @Override // com.bytedance.android.horizon.HorizonView, com.bytedance.android.horizon.api.IHorizonView
    public final void removeOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        if (onPageChangeListener == null) {
            return;
        }
        this.f5534m.remove(onPageChangeListener);
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView
    public final void setSelectBySeekBar(boolean z) {
        this.F.e.setValue(Boolean.valueOf(z));
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView, X.InterfaceC1657780t8H
    public final void setGestureListener(InterfaceC1659110tAQ interfaceC1659110tAQ) {
        InterfaceC1657780t8H interfaceC1657780t8HInvoke;
        Function0<? extends InterfaceC1657780t8H> function0 = this.F.b;
        if (function0 != null && (interfaceC1657780t8HInvoke = function0.invoke()) != null) {
            interfaceC1657780t8HInvoke.setGestureListener(interfaceC1659110tAQ);
        }
    }

    @Override // com.bytedance.android.horizon.HorizonView, com.bytedance.android.horizon.api.IHorizonView
    public final void setIsSelected(boolean z) {
        C1657820t8L<Boolean> c1657820t8L;
        HorizonItemViewModel horizonItemViewModel = this.F.h;
        if (horizonItemViewModel != null && (c1657820t8L = horizonItemViewModel.e) != null) {
            c1657820t8L.LJI(Boolean.valueOf(z));
        }
        super.setIsSelected(z);
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView, X.InterfaceC1657780t8H
    public final void setPinchCallback(InterfaceC1072160dtj interfaceC1072160dtj) {
        InterfaceC1657780t8H interfaceC1657780t8HInvoke;
        Function0<? extends InterfaceC1657780t8H> function0 = this.F.b;
        if (function0 != null && (interfaceC1657780t8HInvoke = function0.invoke()) != null) {
            interfaceC1657780t8HInvoke.setPinchCallback(interfaceC1072160dtj);
        }
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView, X.InterfaceC1657780t8H
    public final <T extends C1658310t98> void setPinchController(InterfaceC1657760t8F<T> interfaceC1657760t8F) {
        InterfaceC1657780t8H interfaceC1657780t8HInvoke;
        Function0<? extends InterfaceC1657780t8H> function0 = this.F.b;
        if (function0 != null && (interfaceC1657780t8HInvoke = function0.invoke()) != null) {
            interfaceC1657780t8HInvoke.setPinchController(interfaceC1657760t8F);
        }
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
    public final void onBlurHashCompleted(C1664360tIt params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator<HorizonImageLoadListener> it = this.G.iterator();
        while (it.hasNext()) {
            it.next().onBlurHashCompleted(params);
        }
        HorizonGroupPresenter horizonGroupPresenter = this.I;
        Intrinsics.checkNotNull(horizonGroupPresenter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.horizon.presenter.HorizonGroupPresenter");
        horizonGroupPresenter.onBlurHashCompleted(params);
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
    public final void onCompleted(HorizonImageLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator<HorizonImageLoadListener> it = this.G.iterator();
        while (it.hasNext()) {
            it.next().onCompleted(params);
        }
        HorizonGroupPresenter horizonGroupPresenter = this.I;
        Intrinsics.checkNotNull(horizonGroupPresenter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.horizon.presenter.HorizonGroupPresenter");
        horizonGroupPresenter.onCompleted(params);
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
    public final void onFailed(HorizonImageLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator<HorizonImageLoadListener> it = this.G.iterator();
        while (it.hasNext()) {
            it.next().onFailed(params);
        }
        HorizonGroupPresenter horizonGroupPresenter = this.I;
        Intrinsics.checkNotNull(horizonGroupPresenter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.horizon.presenter.HorizonGroupPresenter");
        horizonGroupPresenter.onFailed(params);
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
    public final void onStarted(int i) {
        Iterator<HorizonImageLoadListener> it = this.G.iterator();
        while (it.hasNext()) {
            it.next().onStarted(i);
        }
        HorizonGroupPresenter horizonGroupPresenter = this.I;
        Intrinsics.checkNotNull(horizonGroupPresenter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.horizon.presenter.HorizonGroupPresenter");
        horizonGroupPresenter.onStarted(i);
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView
    public final void setConfig(CommonHorizonConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.LIZLLL = true;
        config.LJI = C1660350tCQ.LIZ.optimizeHorizonInflate;
        this.D.setConfig(config);
        InterfaceC1660290tCK hook = LJIILJJIL();
        if (hook instanceof InterfaceC1661330tE0) {
            HorizonProviderConfig horizonProviderConfig = config.LJJIJ;
            horizonProviderConfig.getClass();
            Intrinsics.checkNotNullParameter(hook, "hook");
            if (!((ArrayList) horizonProviderConfig.LJFF).contains(hook)) {
                ((ArrayList) horizonProviderConfig.LJFF).add(hook);
            }
        }
        LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView
    public final void changeToFullPreview(boolean z) {
        if (this.E.LIZIZ().LJJJJZI) {
            return;
        }
        if (z) {
            CommonHorizonConfig commonHorizonConfigLJI = this.E.LIZIZ();
            HorizonScaleType horizonScaleType = HorizonScaleType.FIT_CENTER;
            commonHorizonConfigLJI.getClass();
            Intrinsics.checkNotNullParameter(horizonScaleType, "<set-?>");
            commonHorizonConfigLJI.LJIILJJIL = horizonScaleType;
            HorizonPagerAdapter.Holder currentViewHolder = getCurrentViewHolder();
            if (currentViewHolder != null) {
                ViewModel viewModel = new ViewModelProvider(currentViewHolder.getInnerOwner()).get((Class<ViewModel>) HolderAbilityVM.class);
                Intrinsics.checkNotNullExpressionValue(viewModel, "ViewModelProvider(innerOwner).get(VM::class.java)");
                HolderAbilityVM holderAbilityVM = (HolderAbilityVM) viewModel;
                if (holderAbilityVM != null) {
                    holderAbilityVM.d.LJI(Boolean.valueOf(z));
                    return;
                }
                return;
            }
            return;
        }
        CommonHorizonConfig commonHorizonConfigLJI2 = this.E.LIZIZ();
        HorizonScaleType horizonScaleType2 = HorizonScaleType.AUTO_MODE;
        commonHorizonConfigLJI2.getClass();
        Intrinsics.checkNotNullParameter(horizonScaleType2, "<set-?>");
        commonHorizonConfigLJI2.LJIILJJIL = horizonScaleType2;
    }

    @Override // com.bytedance.android.horizon.HorizonView
    public final void LJIJ(int i) {
        CommonHorizonStruct commonHorizonStruct;
        String aid;
        ImageUrlStruct urlStruct;
        Aweme aweme;
        super.LJIJ(i);
        if (i == 0) {
            int childCount = LJIILL().getChildCount();
            String str = null;
            int i2 = 0;
            View view = null;
            for (int i3 = 0; i3 < childCount; i3++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(LJIILL(), i3);
                int left = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() - LJIILL().getScrollX();
                if (left > -100 && left < 100) {
                    i2++;
                    view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                }
            }
            if (view == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("currentChild: null, currentCount: ");
                sb.append(i2);
                CrashlyticsWrapper.log(4, "Horizon", StringBuilderCache.release(sb));
                return;
            }
            HorizonPagerAdapter.Holder childViewHolder = getChildViewHolder(view);
            if (childViewHolder == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("currentVH: null, currentCount: ");
                sb2.append(i2);
                CrashlyticsWrapper.log(4, "Horizon", StringBuilderCache.release(sb2));
                return;
            }
            HorizonStruct horizonStruct = childViewHolder.g;
            if (horizonStruct instanceof CommonHorizonStruct) {
                commonHorizonStruct = (CommonHorizonStruct) horizonStruct;
            } else {
                commonHorizonStruct = null;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("currentVH: ");
            sb3.append(childViewHolder.hashCode());
            sb3.append(", currentCount: ");
            sb3.append(i2);
            sb3.append(", aid ");
            if (commonHorizonStruct != null && (aweme = commonHorizonStruct.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb3.append(aid);
            sb3.append(", index ");
            sb3.append(childViewHolder.f);
            sb3.append(", uri ");
            if (commonHorizonStruct != null && (urlStruct = commonHorizonStruct.getUrlStruct()) != null) {
                str = urlStruct.uri;
            }
            sb3.append(str);
            CrashlyticsWrapper.log(4, "Horizon", StringBuilderCache.release(sb3));
        }
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView
    public final void bind(CommonHorizonModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        model.LJIIIZ = this.E.getEventType();
        CommonHorizonParams commonHorizonParams = this.E;
        commonHorizonParams.LJIJ = model;
        commonHorizonParams.LJIJJLI = model.getAweme();
        CommonHorizonItemViewModel commonHorizonItemViewModel = this.F;
        model.getAweme();
        commonHorizonItemViewModel.getClass();
        if (this.E.LIZIZ().LIZLLL && (this.i instanceof C1660760tD5)) {
            VideoPlayerPresenter videoPlayerPresenter = new VideoPlayerPresenter(this.E);
            InterfaceC1660400tCV interfaceC1660400tCV = this.i;
            Intrinsics.checkNotNull(interfaceC1660400tCV, "null cannot be cast to non-null type com.ss.android.ugc.aweme.horizon.presenter.EmptyLogPlayerPresenter");
            List<InterfaceC20181013r3> list = ((C1660760tD5) interfaceC1660400tCV).a;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    videoPlayerPresenter.addIPlayListener((InterfaceC20181013r3) it.next());
                }
            }
            this.I.LIZIZ(this.i);
            this.i = videoPlayerPresenter;
            this.I.LIZ(videoPlayerPresenter);
        }
        this.E.LIZIZ().LJFF = false;
        LJIIJJI(model);
        HorizonGroupPresenter horizonGroupPresenter = this.I;
        Intrinsics.checkNotNull(horizonGroupPresenter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.horizon.presenter.HorizonGroupPresenter");
        horizonGroupPresenter.bindModel(model);
        C1659240tAd c1659240tAd = this.H;
        if (c1659240tAd != null) {
            c1659240tAd.LIZ(model.getAweme(), this.E);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonHorizonView(ViewGroup container, final CommonHorizonParams params) {
        super(container, params);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(params, "params");
        this.E = params;
        CommonHorizonItemViewModel commonHorizonItemViewModelLIZ = C1659180tAX.LIZ(this, params);
        this.F = commonHorizonItemViewModelLIZ == null ? new CommonHorizonItemViewModel() : commonHorizonItemViewModelLIZ;
        this.G = new CopyOnWriteArrayList<>();
        BaseCommonHorizonPresenter baseCommonHorizonPresenter = new BaseCommonHorizonPresenter(params) { // from class: X.0tCF
            public final FpsMonitor l;

            @Override // com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter
            public final void onBind(CommonHorizonModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
            }

            @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
            public final void onUnbind() {
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(params);
                Intrinsics.checkNotNullParameter(params, "params");
                this.l = FpsMonitorFactory.Companion.create("slides");
            }

            @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                if (i != 0) {
                    if (i != 1) {
                        this.l.start();
                        return;
                    } else {
                        this.l.start();
                        return;
                    }
                }
                this.l.stop();
            }
        };
        HorizonGroupPresenter horizonGroupPresenter = new HorizonGroupPresenter(params);
        horizonGroupPresenter.LIZ(this.i);
        horizonGroupPresenter.LIZ(baseCommonHorizonPresenter);
        IHorizonPresenterRegistry.LIZ.getClass();
        for (IHorizonPresenterRegistry iHorizonPresenterRegistry : C786602vV.LIZIZ) {
            if (iHorizonPresenterRegistry.isEnable(this.E)) {
                horizonGroupPresenter.LIZ(iHorizonPresenterRegistry.createPresenter(this.E));
            }
        }
        this.I = horizonGroupPresenter;
        CommonHorizonParams commonHorizonParams = this.E;
        commonHorizonParams.LJJI = this;
        commonHorizonParams.LJJ = this;
        commonHorizonParams.LJIILJJIL = this;
        commonHorizonParams.LJIILIIL = this;
        commonHorizonParams.LJJIII = this;
        super.LJIILLIIL();
        LJIILL().addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0t8J
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                    int i9 = i3 - i;
                    int i10 = i4 - i2;
                    CommonHorizonView commonHorizonView = this.a;
                    commonHorizonView.getClass();
                    if (C218500m4.LIZ) {
                        CommonHorizonParams commonHorizonParams2 = commonHorizonView.E;
                        if (i10 == commonHorizonParams2.LJJIIJ && i9 == commonHorizonParams2.LJJIIJZLJL) {
                            return;
                        }
                    }
                    CommonHorizonView commonHorizonView2 = this.a;
                    CommonHorizonParams commonHorizonParams3 = commonHorizonView2.E;
                    commonHorizonParams3.LJJIIJZLJL = i9;
                    commonHorizonParams3.LJJIIJ = i10;
                    int childCount = commonHorizonView2.LJIILL().getChildCount();
                    for (int i11 = 0; i11 < childCount; i11++) {
                        CommonHorizonView commonHorizonView3 = this.a;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(commonHorizonView3.LJIILL(), i11);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                        HorizonPagerAdapter.Holder childViewHolder = commonHorizonView3.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                        if (childViewHolder != null) {
                            ViewModel viewModel = new ViewModelProvider(childViewHolder.getInnerOwner()).get((Class<ViewModel>) HolderAbilityVM.class);
                            Intrinsics.checkNotNullExpressionValue(viewModel, "ViewModelProvider(innerOwner).get(VM::class.java)");
                            HolderAbilityVM holderAbilityVM = (HolderAbilityVM) viewModel;
                            if (holderAbilityVM != null) {
                                holderAbilityVM.Zk1(true, Unit.INSTANCE);
                            }
                        }
                    }
                }
            }
        });
        if (this.E.LIZIZ().LJJJJL && this.E.LIZIZ().LJJJJLI != null) {
            this.H = this.E.LIZIZ().LJJJJLI;
            LJIILL().LJJIIZI(this.H);
        }
        C1660250tCG.LIZIZ.init();
    }

    @Override // com.bytedance.android.horizon.HorizonView, com.bytedance.android.horizon.api.IHorizonView
    public final void setCurrentPosition(int i, boolean z, long j) {
        setCurrentPosition(i, z, j, false, true);
    }

    @Override // com.bytedance.android.horizon.HorizonView
    public final void LJIJI(int i, float f, int i2) {
        int clipCount;
        super.LJIJI(i, f, i2);
        if (getClipCount() > 0) {
            clipCount = i % getClipCount();
        } else {
            clipCount = i;
        }
        if (i == 0 && f == 0.0f && this.F.d) {
            LJIJJ(clipCount);
        }
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView
    public final void setCurrentPosition(int i, boolean z, long j, boolean z2, boolean z3) {
        HorizonGroupPresenter horizonGroupPresenter = this.I;
        Intrinsics.checkNotNull(horizonGroupPresenter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.horizon.presenter.HorizonGroupPresenter");
        horizonGroupPresenter.setCurrentPosition(i, z, j, z2, z3);
        try {
            super.setCurrentPosition(i, z, j);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hor.com348", "secupos", "java/lang/NullPointerException", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }
}
