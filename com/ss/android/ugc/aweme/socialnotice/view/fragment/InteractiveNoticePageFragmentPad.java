package com.ss.android.ugc.aweme.socialnotice.view.fragment;

import X.C0BGF;
import X.C2241931CiC;
import X.InterfaceC1738340vED;
import X.InterfaceC1866050yYC;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class InteractiveNoticePageFragmentPad extends InteractiveNoticePageFragment implements InterfaceC1866050yYC {
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 556));
    public InterfaceC1738340vED l;

    @Override // X.InterfaceC1866050yYC
    public final String AE() {
        return "interactive_session";
    }

    @Override // X.InterfaceC1866050yYC
    public final void WM(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.view.fragment.InteractiveNoticePageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/socialnotice/view/fragment/InteractiveNoticePageFragmentPad";
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.view.fragment.InteractiveNoticePageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "InteractiveNoticePageFragmentPad";
    }

    public final C2241931CiC uV() {
        return (C2241931CiC) this.k.getValue();
    }

    @Override // X.InterfaceC1866050yYC
    public final boolean HT() {
        MutableLiveData mutableLiveData;
        CommentService.LIZ.getClass();
        if (CommentServiceImpl.LLLL().LJJLJ(getContext())) {
            return true;
        }
        C2241931CiC c2241931CiCUV = uV();
        if (c2241931CiCUV != null && (mutableLiveData = c2241931CiCUV.c) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            return false;
        }
        C2241931CiC c2241931CiCUV2 = uV();
        if (c2241931CiCUV2 != null) {
            c2241931CiCUV2.d.setValue(Boolean.TRUE);
        }
        return true;
    }

    @Override // X.InterfaceC1866050yYC
    public final void lu(InterfaceC1738340vED container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.l = container;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.view.fragment.InteractiveNoticePageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Boolean boolValueOf;
        MutableLiveData mutableLiveData;
        int iIntValue;
        super.onCreate(bundle);
        C2241931CiC c2241931CiCUV = uV();
        if (c2241931CiCUV != null) {
            c2241931CiCUV.a = true;
        }
        Bundle arguments = getArguments();
        Integer numValueOf = null;
        if (arguments != null) {
            boolValueOf = Boolean.valueOf(arguments.getBoolean("pad_init_orientation_is_land_scope"));
        } else {
            boolValueOf = null;
        }
        C2241931CiC c2241931CiCUV2 = uV();
        if (c2241931CiCUV2 != null) {
            c2241931CiCUV2.b.setValue(boolValueOf);
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            numValueOf = Integer.valueOf(arguments2.getInt("pad_init_container_max_width"));
        }
        C2241931CiC c2241931CiCUV3 = uV();
        if (c2241931CiCUV3 != null) {
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = -1;
            }
            c2241931CiCUV3.f = iIntValue;
        }
        C2241931CiC c2241931CiCUV4 = uV();
        if (c2241931CiCUV4 != null && (mutableLiveData = c2241931CiCUV4.e) != null) {
            mutableLiveData.observe(this, new C0BGF(new ALambdaS932S0100000_48(this, 447)));
        }
    }

    @Override // X.InterfaceC1866050yYC
    public final void vN(int i, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        C2241931CiC c2241931CiCUV = uV();
        if (c2241931CiCUV != null) {
            c2241931CiCUV.b.setValue(boolValueOf);
        }
    }
}
