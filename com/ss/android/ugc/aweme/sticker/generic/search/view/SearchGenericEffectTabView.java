package com.ss.android.ugc.aweme.sticker.generic.search.view;

import X.C1369710lde;
import X.C1369720ldf;
import X.C1826370xWC;
import X.C697840RIt;
import X.InterfaceC1826720xWl;
import Y.ACListenerS16S0200000_2;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.search.ISearchGenericEffectViewModel;
import com.ss.android.ugc.aweme.sticker.generic.search.SearchGenericEffectFragment;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Optional;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Required;
import com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericCategoryView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS310S0300000_36;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SearchGenericEffectTabView implements IGenericCategoryView<C1369710lde, Fragment> {
    public final LifecycleOwner LIZ;
    public final ISearchGenericEffectViewModel LIZIZ;
    public final C1826370xWC LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Lazy LJ;
    public final MutableLiveData<Unit> LJFF;
    public final Lazy LJI;

    public final SearchGenericEffectViewContainer getSearchStickerViewContainer() {
        return (SearchGenericEffectViewContainer) this.LJI.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericCategoryView
    public final C1369710lde LIZ(FragmentActivity activity, GenericEffectCategoryModel model, TabLayout tabLayout, Function0 onClick) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        C1369710lde c1369710ldeLIZ = C1369720ldf.LIZ(activity);
        c1369710ldeLIZ.setTextVisibility(false);
        c1369710ldeLIZ.setImage(R.drawable.__res_0x7f083422);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1369710ldeLIZ, new ACListenerS16S0200000_2(this, onClick, 1093));
        ViewCompat.setAccessibilityDelegate(c1369710ldeLIZ, new C697840RIt(c1369710ldeLIZ));
        return c1369710ldeLIZ;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericCategoryView
    public final InterfaceC1826720xWl<Fragment> LIZIZ(int i, GenericEffectDependency$Required requiredDependency, GenericEffectDependency$Optional optionalDependency, RecyclerView.RecycledViewPool viewPool) {
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
        Intrinsics.checkNotNullParameter(viewPool, "viewPool");
        ISearchGenericEffectViewModel searchStickerViewModel = this.LIZIZ;
        Function0<Unit> showSearchPanel = this.LIZLLL;
        SearchGenericEffectViewContainer searchViewContainer = getSearchStickerViewContainer();
        MutableLiveData<Unit> tabClickLiveData = this.LJFF;
        Intrinsics.checkNotNullParameter(searchStickerViewModel, "searchStickerViewModel");
        Intrinsics.checkNotNullParameter(showSearchPanel, "showSearchPanel");
        Intrinsics.checkNotNullParameter(searchViewContainer, "searchViewContainer");
        Intrinsics.checkNotNullParameter(tabClickLiveData, "tabClickLiveData");
        SearchGenericEffectFragment searchGenericEffectFragment = new SearchGenericEffectFragment();
        searchGenericEffectFragment.EV(i, requiredDependency, optionalDependency, viewPool);
        searchGenericEffectFragment.s = showSearchPanel;
        searchGenericEffectFragment.q = searchStickerViewModel;
        searchGenericEffectFragment.p = searchViewContainer;
        searchGenericEffectFragment.r = tabClickLiveData;
        return searchGenericEffectFragment;
    }

    public SearchGenericEffectTabView(AppCompatActivity activity, LifecycleOwner lifecycleOwner, GenericEffectDependency$Required requiredDependency, ISearchGenericEffectViewModel searchGenericEffectViewModel, C1826370xWC stickerViewConfigure, Function0 showSearchPanel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(searchGenericEffectViewModel, "searchGenericEffectViewModel");
        Intrinsics.checkNotNullParameter(stickerViewConfigure, "stickerViewConfigure");
        Intrinsics.checkNotNullParameter(showSearchPanel, "showSearchPanel");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = searchGenericEffectViewModel;
        this.LIZJ = stickerViewConfigure;
        this.LIZLLL = showSearchPanel;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS833S0100000_2((FragmentActivity) activity, 412));
        this.LJFF = new MutableLiveData<>();
        this.LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS310S0300000_36(activity, this, requiredDependency, 33));
    }
}
