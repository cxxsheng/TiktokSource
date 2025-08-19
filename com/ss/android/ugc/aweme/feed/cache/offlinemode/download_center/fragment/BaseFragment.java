package com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment;

import X.C1501005nR;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public abstract class BaseFragment extends Fragment implements SceneInterface {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 244));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 246));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 245));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/cache/offlinemode/download_center/fragment/BaseFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseFragment";
    }

    public abstract int layoutResId();

    public void initView() {
        initRecyclerView();
    }

    public final DmtStatusView getStatusView() {
        return (DmtStatusView) this.d.getValue();
    }

    public final RecyclerView uV() {
        return (RecyclerView) this.c.getValue();
    }

    public final C1501005nR vV() {
        return (C1501005nR) this.e.getValue();
    }

    public final void initRecyclerView() {
        RecyclerView recyclerViewUV = uV();
        if (recyclerViewUV != null) {
            recyclerViewUV.setItemAnimator(null);
        }
        RecyclerView recyclerViewUV2 = uV();
        if (recyclerViewUV2 != null) {
            recyclerViewUV2.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, layoutResId(), viewGroup, false);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setClickable(true);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
