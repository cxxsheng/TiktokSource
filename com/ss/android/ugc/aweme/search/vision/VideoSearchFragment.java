package com.ss.android.ugc.aweme.search.vision;

import X.C1198680hBn;
import X.C1199750hDW;
import X.C1220130hkO;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.search.vision.result.abtest.ShortVideoCommentOptimizationExperiment;
import com.ss.android.ugc.aweme.settings.SearchBcmChainSettings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class VideoSearchFragment extends AmeBaseFragment {
    public static final C1198680hBn e = new Object() { // from class: X.0hBn
    };
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(845));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(846));

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/vision/VideoSearchFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VideoSearchFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (SearchBcmChainSettings.LIZ()) {
            BtmSDKWrapper.INSTANCE.registerBtmPageOnCreate(this, "a1128.b87438", C1199750hDW.LIZJ(this));
        } else {
            BtmSDK.INSTANCE.registerPageClass(VideoSearchFragment.class, "a1128.b87438", true);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4a__res_0x7f0ac4da);
        if (ShortVideoCommentOptimizationExperiment.LIZ()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f0856fd);
        } else {
            Context context = getContext();
            if (context != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0618b2));
            }
        }
        C1220130hkO.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jws));
        if (ShortVideoCommentOptimizationExperiment.LIZ()) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.ic4, (Fragment) this.d.getValue(), "VideoSearchResultFragmentNew");
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        } else {
            FragmentTransaction fragmentTransactionBeginTransaction2 = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction2.replace(R.id.ic4, (Fragment) this.c.getValue(), "VideoSearchResultFragment");
            fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d300d, viewGroup, false);
    }
}
