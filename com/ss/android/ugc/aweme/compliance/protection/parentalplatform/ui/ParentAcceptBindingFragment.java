package com.ss.android.ugc.aweme.compliance.protection.parentalplatform.ui;

import X.AbstractC1313640kBD;
import X.C1313660kBF;
import X.C1315200kDj;
import X.C440390H8o;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ParentAcceptBindingFragment extends AbstractC1313640kBD {
    public final long g;
    public final MutableLiveData<String> h = new MutableLiveData<>();
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 167));

    @Override // X.AbstractC1313640kBD, X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/parentalplatform/ui/ParentAcceptBindingFragment";
    }

    @Override // X.AbstractC1313640kBD, X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ParentAcceptBindingFragment";
    }

    @Override // X.AbstractC1314610kCm
    public final void xV(boolean z) {
    }

    @Override // X.AbstractC1313640kBD
    public final void CV() {
        wV(this.c);
        this.h.postValue("verify_success");
        C1313660kBF c1313660kBF = (C1313660kBF) this.j.getValue();
        if (c1313660kBF != null) {
            c1313660kBF.LIZIZ = null;
            c1313660kBF.LIZ.dispose();
        }
    }

    public ParentAcceptBindingFragment(long j) {
        this.g = j;
    }

    @Override // X.AbstractC1314610kCm
    public final void AV(String str) {
        String strLIZ;
        if (C440390H8o.LIZJ()) {
            wV(this.c);
        }
        C1313660kBF c1313660kBF = (C1313660kBF) this.j.getValue();
        if (c1313660kBF != null) {
            long j = this.g;
            if (str == null || (strLIZ = C1315200kDj.LIZ(str)) == null) {
                strLIZ = "";
            }
            c1313660kBF.LIZ(j, strLIZ);
        }
    }

    @Override // X.AbstractC1313640kBD, X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dwy);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 1743));
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a5f, viewGroup, false);
    }
}
