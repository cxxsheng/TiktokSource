package com.ss.android.ugc.aweme.sticker.view.internal.search;

import X.C0RSW;
import X.C1369710lde;
import X.C1369720ldf;
import X.C1825260xUP;
import X.C1825320xUV;
import X.C1826370xWC;
import X.C697840RIt;
import X.InterfaceC1825340xUX;
import X.InterfaceC1825450xUi;
import X.InterfaceC1826730xWm;
import Y.ACListenerS16S0200000_2;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS310S0300000_36;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SearchStickerCategoryTabView implements InterfaceC1825340xUX<C1369710lde, Fragment> {
    public final LifecycleOwner LIZ;
    public final InterfaceC1825450xUi LIZIZ;
    public final C1826370xWC LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Lazy LJ;
    public final MutableLiveData<Unit> LJFF;
    public final Lazy LJI;

    @Override // X.InterfaceC1825340xUX
    public final C1369710lde LIZ(FragmentActivity activity, EffectCategoryModel model, TabLayout tabLayout, Function0 onClick) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        C1369710lde c1369710ldeLIZ = C1369720ldf.LIZ(activity);
        c1369710ldeLIZ.setTextVisibility(false);
        c1369710ldeLIZ.setImage(R.drawable.__res_0x7f083422);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1369710ldeLIZ, new ACListenerS16S0200000_2(this, onClick, 1102));
        ViewCompat.setAccessibilityDelegate(c1369710ldeLIZ, new C697840RIt(c1369710ldeLIZ));
        return c1369710ldeLIZ;
    }

    @Override // X.InterfaceC1825340xUX
    public final InterfaceC1826730xWm<Fragment> LIZIZ(int i, C0RSW requiredDependency, C1825260xUP optionalDependency, RecyclerView.RecycledViewPool viewPool) {
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
        Intrinsics.checkNotNullParameter(viewPool, "viewPool");
        InterfaceC1825450xUi searchStickerViewModel = this.LIZIZ;
        Function0<Unit> showSearchPanel = this.LIZLLL;
        C1825320xUV searchViewContainer = (C1825320xUV) this.LJI.getValue();
        MutableLiveData<Unit> tabClickLiveData = this.LJFF;
        Intrinsics.checkNotNullParameter(searchStickerViewModel, "searchStickerViewModel");
        Intrinsics.checkNotNullParameter(showSearchPanel, "showSearchPanel");
        Intrinsics.checkNotNullParameter(searchViewContainer, "searchViewContainer");
        Intrinsics.checkNotNullParameter(tabClickLiveData, "tabClickLiveData");
        SearchStickerFragment searchStickerFragment = new SearchStickerFragment();
        searchStickerFragment.setData(i, requiredDependency, optionalDependency, viewPool);
        searchStickerFragment.s = showSearchPanel;
        searchStickerFragment.q = searchStickerViewModel;
        searchStickerFragment.p = searchViewContainer;
        searchStickerFragment.r = tabClickLiveData;
        return searchStickerFragment;
    }

    public SearchStickerCategoryTabView(FragmentActivity activity, LifecycleOwner lifecycleOwner, InterfaceC1825450xUi searchStickerViewModel, C0RSW requiredDependency, C1826370xWC stickerViewConfigure, Function0<Unit> showSearchPanel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(searchStickerViewModel, "searchStickerViewModel");
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(stickerViewConfigure, "stickerViewConfigure");
        Intrinsics.checkNotNullParameter(showSearchPanel, "showSearchPanel");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = searchStickerViewModel;
        this.LIZJ = stickerViewConfigure;
        this.LIZLLL = showSearchPanel;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS833S0100000_2(activity, 414));
        this.LJFF = new MutableLiveData<>();
        this.LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS310S0300000_36(activity, this, requiredDependency, 36));
    }
}
