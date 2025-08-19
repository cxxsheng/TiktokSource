package com.ss.android.ugc.aweme.search.vm;

import X.C013F;
import X.C0ZJA;
import Y.AObjectS164S0100000_26;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.tabguide.TabGuideSyncManager;
import com.ss.android.ugc.aweme.search.tabguide.model.GuideIconInfo;
import com.ss.android.ugc.aweme.search.tabguide.model.TabGuideDataFromByteSync;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchUpdateDynamicTabViewModel extends ViewModel implements C0ZJA {
    public final NextLiveData<List<TabFeedModel>> a = new NextLiveData<>();
    public final NextLiveData<String> b = new NextLiveData<>();
    public final NextLiveData<String> c = new NextLiveData<>();
    public final NextLiveData<GuideIconInfo> d = new NextLiveData<>();
    public final NextLiveData<Boolean> e = new NextLiveData<>();
    public final NextLiveData<Boolean> f = new NextLiveData<>();
    public final NextLiveData<TabGuideDataFromByteSync> g = new NextLiveData<>();
    public final AObjectS164S0100000_26 h;
    public final Lazy i;

    @Override // X.C0ZJA
    public final LiveData<String> D9() {
        return this.c;
    }

    @Override // X.C0ZJA
    public final LiveData<String> Kc() {
        return this.b;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        if (((Boolean) this.i.getValue()).booleanValue()) {
            TabGuideSyncManager.LIZ.getClass();
            TabGuideSyncManager.LIZJ.removeObserver(this.h);
        }
    }

    public SearchUpdateDynamicTabViewModel() {
        AObjectS164S0100000_26 aObjectS164S0100000_26 = new AObjectS164S0100000_26(this, 199);
        this.h = aObjectS164S0100000_26;
        Lazy lazy = LazyKt__LazyJVMKt.lazy((SearchUpdateDynamicTabViewModel$isPreFetchEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.search.vm.SearchUpdateDynamicTabViewModel$isPreFetchEnable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean z = C013F.LIZ;
                return Boolean.valueOf(C013F.LIZ);
            }
        });
        this.i = lazy;
        if (((Boolean) lazy.getValue()).booleanValue()) {
            TabGuideSyncManager.LIZ.getClass();
            TabGuideSyncManager.LIZJ.observeForever(aObjectS164S0100000_26);
        }
    }

    public final void Yk1(boolean z) {
        this.e.setValue(Boolean.valueOf(z));
    }

    public final void Zk1(List<? extends TabFeedModel> tabFeedModels, GuideIconInfo guideIconInfo) {
        boolean z;
        Intrinsics.checkNotNullParameter(tabFeedModels, "tabFeedModels");
        this.a.setValue(tabFeedModels);
        this.d.setValue(guideIconInfo);
        TabGuideDataFromByteSync value = this.g.getValue();
        if (guideIconInfo == null && value != null) {
            String logid = value.getLogid();
            if (logid != null && logid.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z && Intrinsics.areEqual(logid, this.b.getValue())) {
                this.g.setValue(value);
                this.g.setValue(null);
            } else {
                this.g.setValue(null);
            }
        }
    }
}
