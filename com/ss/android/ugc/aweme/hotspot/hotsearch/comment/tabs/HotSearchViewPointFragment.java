package com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs;

import X.C859370Xgi;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointViewModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class HotSearchViewPointFragment extends AmeBaseFragment {
    public RecyclerView c;
    public HotSearchViewPointListAdapter d;
    public HotSearchViewPointViewModel e;
    public C859370Xgi f;
    public DmtStatusView g;
    public DmtStatusView.Builder h;
    public boolean j;
    public boolean k;
    public boolean l;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/hotspot/hotsearch/comment/tabs/HotSearchViewPointFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "HotSearchViewPointFragment";
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        uV(false);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        uV(true);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        uV(z);
    }

    public final void uV(boolean z) {
        HotSearchViewPointListAdapter hotSearchViewPointListAdapter;
        if (z) {
            if (!this.j && getUserVisibleHintCompat() && isResumed() && this.c != null) {
                this.j = true;
                HotSearchViewPointViewModel hotSearchViewPointViewModel = this.e;
                if (hotSearchViewPointViewModel != null && hotSearchViewPointViewModel.size() == 0 && (hotSearchViewPointListAdapter = this.d) != null) {
                    EzListViewModel ezListViewModel = hotSearchViewPointListAdapter.e;
                    if (ezListViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        ezListViewModel = null;
                    }
                    ezListViewModel.refresh(true);
                    return;
                }
                return;
            }
            return;
        }
        this.j = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x026b  */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r10, android.os.Bundle r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 625
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSearchViewPointFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1617, viewGroup, false);
    }
}
