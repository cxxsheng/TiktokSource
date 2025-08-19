package com.ss.android.ugc.aweme.mate.obd.ui;

import X.AbstractC1025460cgP;
import X.C850603Dx;
import X.InterfaceC972203kL;
import X.InterfaceC973003kT;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.mate.obd.utils.MateObdStateUtils;
import com.ss.android.ugc.aweme.mate.obd.vm.MateObdPagingVM;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MateObdStoryFlowLogic extends AbstractC1025460cgP {
    public final InterfaceC972203kL b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateObdStoryFlowLogic(InterfaceC972203kL storyFlowContext) {
        super(storyFlowContext);
        Intrinsics.checkNotNullParameter(storyFlowContext, "storyFlowContext");
        this.b = storyFlowContext;
    }

    @Override // X.AbstractC1025460cgP
    public final void LJII(View view) {
        Fragment fragmentRequireParentFragment;
        Intrinsics.checkNotNullParameter(view, "view");
        FamiliarTabService familiarTabService = FamiliarTabService.INSTANCE;
        if (familiarTabService.baseService().LLJ()) {
            fragmentRequireParentFragment = this.b.getFragment();
        } else {
            Fragment fragment = this.b.getFragment();
            if (fragment != null) {
                fragmentRequireParentFragment = fragment.requireParentFragment();
            } else {
                return;
            }
        }
        if (fragmentRequireParentFragment != null) {
            MateObdPagingVM mateObdPagingVM = (MateObdPagingVM) ViewModelProviders.of(fragmentRequireParentFragment).get(MateObdPagingVM.class);
            if (MateObdStateUtils.LIZJ() || Intrinsics.areEqual(mateObdPagingVM.al1().getValue(), Boolean.TRUE)) {
                if (familiarTabService.baseService().LLJ()) {
                    MateObdFirstFragment mateObdFirstFragment = new MateObdFirstFragment();
                    Bundle bundle = new Bundle();
                    bundle.putInt("key_mate_obd_scene", 1);
                    bundle.putString("enter_from", "homepage_familiar");
                    mateObdFirstFragment.setArguments(bundle);
                    mateObdFirstFragment.show(fragmentRequireParentFragment.getChildFragmentManager(), "MateObdFirstFragment");
                } else {
                    InterfaceC973003kT interfaceC973003kTLIZ = this.b.LIZ();
                    if (interfaceC973003kTLIZ != null) {
                        interfaceC973003kTLIZ.Mx0(false);
                    }
                }
                mateObdPagingVM.al1().observe(fragmentRequireParentFragment, new C850603Dx(new ALambdaS885S0100000_1(this, CameraPositionSearchWaitTime.DEFAULT)));
            }
        }
    }
}
