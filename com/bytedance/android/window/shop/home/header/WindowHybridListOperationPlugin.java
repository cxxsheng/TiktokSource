package com.bytedance.android.window.shop.home.header;

import X.C612140Nsv;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowHybridListOperationPlugin extends ECWindowJsbPlugin {
    public final LifecycleOwner b;
    public final ECWindowViewModel c;
    public final ECHybridListEngine d;

    @Override // com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin
    public final List<C612140Nsv> LIZIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C612140Nsv[]{new C612140Nsv("ecom.window.header_state_transform", new WindowHybridListOperationPlugin$createJsbActions$1(this)), new C612140Nsv("ecom.window.header_hybrid_list_update", new WindowHybridListOperationPlugin$createJsbActions$2(this))});
    }

    public WindowHybridListOperationPlugin(Fragment lifeCycleOwner, ECWindowViewModel viewModel, ECHybridListEngine hybridEngine) {
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(hybridEngine, "hybridEngine");
        this.b = lifeCycleOwner;
        this.c = viewModel;
        this.d = hybridEngine;
        RecyclerView.ItemAnimator itemAnimator = hybridEngine.getRecyclerView().getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.setAddDuration(120L);
        }
        RecyclerView.ItemAnimator itemAnimator2 = hybridEngine.getRecyclerView().getItemAnimator();
        if (itemAnimator2 != null) {
            itemAnimator2.setMoveDuration(120L);
        }
    }
}
