package com.ss.android.ugc.aweme.teen.search.fragment;

import X.C08SP;
import X.InterfaceC1311010k6y;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParam;
import com.ss.android.ugc.aweme.teen.search.viewmodel.TeenSearchViewModel;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public abstract class TeenSearchResultAbsFragment extends TeenAmeBaseFragment implements C08SP, InterfaceC1311010k6y {
    public TeenSearchRequestParam g;
    public TeenSearchRequestParam h;
    public HashMap<String, String> j;
    public final HashMap<String, String> k = new HashMap<>();
    public boolean l;

    public abstract TeenSearchViewModel AV();

    public abstract void BV(View view, Bundle bundle);

    public abstract int getLayout();

    public RecyclerView getRecyclerView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/search/fragment/TeenSearchResultAbsFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TeenSearchResultAbsFragment";
    }

    public abstract void initPresenter();

    public abstract void initViewModel();

    public void refreshData() {
        this.l = true;
    }

    @Override // X.C08SP
    public final HashMap<String, String> Hj() {
        return this.k;
    }

    @Override // X.C08SP
    public final HashMap<String, String> TC() {
        return zV();
    }

    public final HashMap<String, String> zV() {
        HashMap<String, String> map = this.j;
        if (map != null) {
            return map;
        }
        Intrinsics.throwUninitializedPropertyAccessException("outMobMap");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r5, android.os.Bundle r6) {
        /*
            r4 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            super.onViewCreated(r5, r6)
            android.os.Bundle r1 = r4.getArguments()
            if (r1 == 0) goto L1c
            java.lang.String r0 = "mob_map"
            java.io.Serializable r1 = r1.getSerializable(r0)
            boolean r0 = r1 instanceof java.util.HashMap
            if (r0 == 0) goto L1c
            java.util.HashMap r1 = (java.util.HashMap) r1
            if (r1 != 0) goto L21
        L1c:
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
        L21:
            r4.j = r1
            r4.BV(r5, r6)
            r4.initPresenter()
            r4.initViewModel()
            X.0k6i r0 = new X.0k6i
            r0.<init>()
            r4.uV(r0)
            boolean r0 = X.C1295300jhd.LIZ()
            if (r0 == 0) goto L6d
            androidx.fragment.app.FragmentActivity r3 = r4.getActivity()
            if (r3 == 0) goto L6d
            androidx.recyclerview.widget.RecyclerView r2 = r4.getRecyclerView()
            if (r2 == 0) goto L54
            android.content.res.Resources r1 = r3.getResources()
            r0 = 2131099655(0x7f060007, float:1.781167E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r1, r0)
            r2.setBackgroundColor(r0)
        L54:
            com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel$Companion r0 = com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel.Companion
            com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel r0 = r0.get(r3)
            androidx.lifecycle.LiveData r2 = r0.getScreenOrientation()
            kotlin.jvm.internal.ALambdaS888S0100000_4 r1 = new kotlin.jvm.internal.ALambdaS888S0100000_4
            r0 = 743(0x2e7, float:1.041E-42)
            r1.<init>(r4, r0)
            X.06Ok r0 = new X.06Ok
            r0.<init>(r1)
            r2.observe(r3, r0)
        L6d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAbsFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayout(), viewGroup, false);
    }
}
