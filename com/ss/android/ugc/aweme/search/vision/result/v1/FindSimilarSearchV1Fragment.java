package com.ss.android.ugc.aweme.search.vision.result.v1;

import X.C06UG;
import X.C1183050gma;
import X.C1184050goC;
import X.C1189180gwT;
import X.C1199750hDW;
import X.InterfaceC1198860hC5;
import Y.AObjectS164S0100000_26;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FindSimilarSearchV1Fragment extends AmeBaseFragment {
    public static final /* synthetic */ int k = 0;
    public PhotoSearchModelV1 d;
    public C1189180gwT e;
    public C06UG g;
    public InterfaceC1198860hC5 j;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(861));
    public final C1183050gma f = new C1183050gma(hashCode());
    public final AObjectS164S0100000_26 h = new AObjectS164S0100000_26(this, 182);

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/vision/result/v1/FindSimilarSearchV1Fragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FindSimilarSearchV1Fragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        this.g = null;
        this.j = null;
        super.onDestroyView();
    }

    public final FindSimilarSearchResultV1Fragment uV() {
        return (FindSimilarSearchResultV1Fragment) this.c.getValue();
    }

    public FindSimilarSearchV1Fragment() {
        BtmSDKWrapper.INSTANCE.registerPageClass(FindSimilarSearchV1Fragment.class, "a1128.b00907", true);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C1184050goC.LIZIZ("FindSimilarSearchV1Fragment: onCreate Start");
        BtmSDKWrapper.INSTANCE.registerBtmPageOnCreate(this, "a1128.b00907", C1199750hDW.LIZJ(this));
        C1184050goC.LIZIZ("FindSimilarSearchV1Fragment: onCreate End");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putInt("recreate_key", hashCode());
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0128  */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r8, android.os.Bundle r9) {
        /*
            Method dump skipped, instructions count: 774
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.result.v1.FindSimilarSearchV1Fragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d300d, viewGroup, false);
    }
}
