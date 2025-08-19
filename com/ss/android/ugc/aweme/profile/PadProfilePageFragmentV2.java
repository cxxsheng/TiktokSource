package com.ss.android.ugc.aweme.profile;

import X.C10RI;
import X.C1681970tlI;
import X.C19384310lq;
import X.C19384510ls;
import X.C2209211BRs;
import X.C864403Jf;
import X.InterfaceC19384410lr;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_api.experiment.FixPadProfilePageListenerExperiment;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.model.PadMultiScreenState;
import com.ss.android.ugc.aweme.profile.experiment.PadMultiScreenSceneOptExperiment;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PadProfilePageFragmentV2 extends ProfilePageFragmentV2 implements InterfaceC19384410lr {
    public final C19384310lq I = new C19384310lq();

    /* renamed from: J, reason: collision with root package name */
    public int f11788J;
    public boolean K;
    public boolean L;
    public Integer M;

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2
    public final boolean KV() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2, X.InterfaceC858790Xfm
    public final boolean SU() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/PadProfilePageFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PadProfilePageFragmentV2";
    }

    @Override // X.InterfaceC19384410lr
    public final boolean qr(String str, String str2) {
        return false;
    }

    @Override // X.InterfaceC19384410lr
    public final int getLevel() {
        return this.f11788J;
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2
    public final boolean JV() {
        Lazy lazy = FixPadProfilePageListenerExperiment.LIZ;
        return ((Boolean) FixPadProfilePageListenerExperiment.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2
    public final void NV() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            IPadMultiScreenDelegate.INSTANCE.LIZJ(activity, true, null, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.I.LIZIZ();
    }

    @Override // X.InterfaceC19384410lr
    public final long KL() {
        C19384310lq c19384310lq = this.I;
        if (c19384310lq.LIZ != -1) {
            c19384310lq.LIZIZ();
            c19384310lq.LIZJ();
        }
        return c19384310lq.LIZJ;
    }

    @Override // X.InterfaceC19384410lr
    public final long getStayTime() {
        C19384310lq c19384310lq = this.I;
        if (c19384310lq.LIZIZ != 0) {
            c19384310lq.LIZIZ();
            c19384310lq.LIZJ();
        }
        return c19384310lq.LIZLLL;
    }

    @Override // X.InterfaceC19384410lr
    public final void hj() {
        if (this.f11788J > 0 && !this.K) {
            this.K = true;
            InterfaceC19384410lr.Z1.getClass();
            int i = C19384510ls.LIZIZ - 1;
            C19384510ls.LIZIZ = i;
            if (i < 0) {
                C19384510ls.LIZIZ = 0;
            }
        }
    }

    @Override // X.InterfaceC19384410lr
    public final void l6() {
        if (this.f11788J == 0 || this.K) {
            InterfaceC19384410lr.Z1.getClass();
            int i = C19384510ls.LIZIZ + 1;
            C19384510ls.LIZIZ = i;
            this.f11788J = i;
            this.K = false;
        }
    }

    @Override // X.InterfaceC19384410lr
    public final boolean OE(Fragment fragment) {
        return Intrinsics.areEqual(this, fragment);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            hj();
            this.I.LIZIZ();
            this.I.LIZJ();
        } else {
            if (this.L) {
                return;
            }
            l6();
            this.I.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            l6();
            this.I.LIZ();
        } else {
            hj();
            this.I.LIZIZ();
            this.I.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2
    public final void wV(Aweme aweme) {
        FragmentActivity activity;
        C1681970tlI value;
        PadMultiScreenState padMultiScreenState;
        C1681970tlI value2;
        PadMultiScreenState padMultiScreenState2;
        FragmentActivity activity2;
        Integer numLJFF;
        C1681970tlI value3;
        if (isViewValid() && aweme != null && !C10RI.LJIILLIIL(aweme, this.h)) {
            PadMultiScreenState padMultiScreenState3 = null;
            if (this.h != null) {
                if (this.M != null && ((Number) PadMultiScreenSceneOptExperiment.LIZ.getValue()).intValue() == 1) {
                    IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
                    FragmentActivity fragmentActivityRequireActivity = requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                    MutableLiveData<C1681970tlI> mutableLiveDataLJJIII = iPadMultiScreenDelegate.LJJIII(fragmentActivityRequireActivity);
                    if (mutableLiveDataLJJIII != null && (value3 = mutableLiveDataLJJIII.getValue()) != null) {
                        padMultiScreenState2 = value3.LIZ;
                    } else {
                        padMultiScreenState2 = null;
                    }
                    if (padMultiScreenState2 == PadMultiScreenState.PAD_MULTI_STATE_OPENED && !Intrinsics.areEqual(iPadMultiScreenDelegate.LJJIIZI(requireActivity()), "profile_split_container") && (activity2 = getActivity()) != null && (numLJFF = C2209211BRs.LIZ(activity2).d.LJFF("page_feed")) != null) {
                        int iIntValue = numLJFF.intValue();
                        Integer num = this.M;
                        if (num != null && iIntValue != num.intValue()) {
                            this.M = Integer.valueOf(iIntValue);
                            onPageSelected(iIntValue);
                        }
                    }
                }
                FragmentActivity activity3 = getActivity();
                if (activity3 != null) {
                    IPadMultiScreenDelegate iPadMultiScreenDelegate2 = IPadMultiScreenDelegate.INSTANCE;
                    if (Intrinsics.areEqual(iPadMultiScreenDelegate2.LJJIIZI(requireActivity()), "profile_split_container")) {
                        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
                        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                        MutableLiveData<C1681970tlI> mutableLiveDataLJJIII2 = iPadMultiScreenDelegate2.LJJIII(fragmentActivityRequireActivity2);
                        if (mutableLiveDataLJJIII2 != null && (value2 = mutableLiveDataLJJIII2.getValue()) != null) {
                            padMultiScreenState = value2.LIZ;
                        } else {
                            padMultiScreenState = null;
                        }
                        if (padMultiScreenState == PadMultiScreenState.PAD_MULTI_STATE_CLOSING) {
                            FV(false);
                            EV(false);
                            Integer numLJFF2 = C2209211BRs.LIZ(activity3).d.LJFF("page_feed");
                            if (numLJFF2 != null) {
                                int iIntValue2 = numLJFF2.intValue();
                                this.M = Integer.valueOf(iIntValue2);
                                onPageSelected(iIntValue2);
                            }
                        }
                    }
                }
            }
            super.wV(aweme);
            if (this.h != null && (activity = getActivity()) != null) {
                IPadMultiScreenDelegate iPadMultiScreenDelegate3 = IPadMultiScreenDelegate.INSTANCE;
                if (Intrinsics.areEqual(iPadMultiScreenDelegate3.LJJIIZI(requireActivity()), "profile_split_container")) {
                    FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
                    MutableLiveData<C1681970tlI> mutableLiveDataLJJIII3 = iPadMultiScreenDelegate3.LJJIII(fragmentActivityRequireActivity3);
                    if (mutableLiveDataLJJIII3 != null && (value = mutableLiveDataLJJIII3.getValue()) != null) {
                        padMultiScreenState3 = value.LIZ;
                    }
                    if (padMultiScreenState3 == PadMultiScreenState.PAD_MULTI_STATE_OPENED) {
                        FV(true);
                        EV(true);
                        Integer numLJFF3 = C2209211BRs.LIZ(activity).d.LJFF("page_profile");
                        if (numLJFF3 != null) {
                            int iIntValue3 = numLJFF3.intValue();
                            this.M = Integer.valueOf(iIntValue3);
                            onPageSelected(iIntValue3);
                        }
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C1681970tlI value;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        String strLIZIZ = FunctoolsKt.LIZIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewCreated=");
        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        MutableLiveData<C1681970tlI> mutableLiveDataLJJIII = iPadMultiScreenDelegate.LJJIII(fragmentActivityRequireActivity);
        if (mutableLiveDataLJJIII != null) {
            value = mutableLiveDataLJJIII.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        ALog.i(strLIZIZ, StringBuilderCache.release(sb));
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        MutableLiveData<C1681970tlI> mutableLiveDataLJJIII2 = iPadMultiScreenDelegate.LJJIII(fragmentActivityRequireActivity2);
        if (mutableLiveDataLJJIII2 != null) {
            mutableLiveDataLJJIII2.observe(getViewLifecycleOwner(), new C864403Jf(new ALambdaS922S0100000_38(this, 639)));
        }
    }
}
