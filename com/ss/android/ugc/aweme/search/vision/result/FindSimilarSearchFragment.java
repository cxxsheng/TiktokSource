package com.ss.android.ugc.aweme.search.vision.result;

import X.C06UG;
import X.C1183050gma;
import X.C1189180gwT;
import X.C1198720hBr;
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
import com.ss.android.ugc.aweme.search.vision.FindSimilarSearchResultFragment;
import com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FindSimilarSearchFragment extends AmeBaseFragment {
    public static final C1198720hBr k = new Object() { // from class: X.0hBr
    };
    public PhotoSearchModel d;
    public C1189180gwT e;
    public C06UG g;
    public InterfaceC1198860hC5 j;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(851));
    public final C1183050gma f = new C1183050gma(hashCode());
    public final AObjectS164S0100000_26 h = new AObjectS164S0100000_26(this, 180);

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/vision/result/FindSimilarSearchFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FindSimilarSearchFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        this.g = null;
        this.j = null;
        super.onDestroyView();
    }

    public final FindSimilarSearchResultFragment uV() {
        return (FindSimilarSearchResultFragment) this.c.getValue();
    }

    public FindSimilarSearchFragment() {
        BtmSDKWrapper.INSTANCE.registerPageClass(FindSimilarSearchFragment.class, "a1128.b00907", true);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BtmSDKWrapper.INSTANCE.registerBtmPageOnCreate(this, "a1128.b00907", C1199750hDW.LIZJ(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00f6  */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r7, android.os.Bundle r8) {
        /*
            Method dump skipped, instructions count: 635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.result.FindSimilarSearchFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d300d, viewGroup, false);
    }
}
