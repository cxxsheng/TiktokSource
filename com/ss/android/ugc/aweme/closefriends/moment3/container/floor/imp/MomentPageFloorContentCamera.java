package com.ss.android.ugc.aweme.closefriends.moment3.container.floor.imp;

import X.C1403030mVO;
import X.C409920FvX;
import X.InterfaceC1403230mVi;
import X.InterfaceC1403590mWI;
import X.InterfaceC1771840w6F;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.alligator.tools.now.camera.NowCameraFragment;
import com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.MomentPageFloorFloorType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentPageFloorContentCamera implements InterfaceC1403590mWI {
    public final InterfaceC1403230mVi LIZ;
    public final C1403030mVO LIZIZ;

    @Override // X.InterfaceC1403590mWI
    public final void LIZJ(FragmentTransaction transaction, boolean z, InterfaceC1403590mWI target) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(target, "target");
    }

    @Override // X.InterfaceC1403240mVj
    public final boolean r7(C409920FvX c409920FvX) {
        return false;
    }

    @Override // X.InterfaceC1403240mVj
    public final void scrollToTop() {
    }

    @Override // X.InterfaceC1403590mWI
    public final String tag() {
        return "moment_floor_camera_tag";
    }

    @Override // X.InterfaceC1403590mWI
    public final MomentPageFloorFloorType LIZIZ() {
        return MomentPageFloorFloorType.CAMERA;
    }

    @Override // X.InterfaceC1403590mWI
    public final View getContentView() {
        Fragment fragment = getFragment();
        if (fragment != null) {
            return fragment.getView();
        }
        return null;
    }

    @Override // X.InterfaceC1403590mWI
    public final Fragment getFragment() {
        FragmentManager fragmentManager = this.LIZ.LIZLLL().fragmentManager();
        if (fragmentManager != null) {
            return fragmentManager.findFragmentByTag("moment_floor_camera_tag");
        }
        return null;
    }

    @Override // X.InterfaceC1403240mVj
    public final boolean handleBackPress() {
        IMomentCameraFragment iMomentCameraFragmentLIZIZ = this.LIZ.LJIILJJIL().LIZIZ().LIZIZ(this.LIZ);
        if (iMomentCameraFragmentLIZIZ != null) {
            return iMomentCameraFragmentLIZIZ.dealBackPressed();
        }
        return false;
    }

    public MomentPageFloorContentCamera(InterfaceC1403230mVi unionContext) {
        C1403030mVO c1403030mVO;
        Intrinsics.checkNotNullParameter(unionContext, "unionContext");
        this.LIZ = unionContext;
        ViewModelProvider viewModelProviderLJJJJLL = unionContext.LIZLLL().LJJJJLL();
        if (viewModelProviderLJJJJLL != null) {
            c1403030mVO = (C1403030mVO) viewModelProviderLJJJJLL.get(C1403030mVO.class);
        } else {
            c1403030mVO = null;
        }
        this.LIZIZ = c1403030mVO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0mW9] */
    @Override // X.InterfaceC1403590mWI
    public final Fragment LIZ(ViewGroup fragmentContainer) {
        INowCameraComponentService nowComponentService;
        NowCameraFragment nowCameraFragmentLIZLLL;
        Intrinsics.checkNotNullParameter(fragmentContainer, "fragmentContainer");
        ICloseFriendsExternalService iCloseFriendsExternalServiceLIZJ = this.LIZ.LJIIIIZZ().LIZJ().LIZJ();
        if (iCloseFriendsExternalServiceLIZJ != null && (nowComponentService = iCloseFriendsExternalServiceLIZJ.getNowComponentService()) != 0 && (nowCameraFragmentLIZLLL = nowComponentService.LIZLLL(new ALambdaS913S0100000_29(this, 134), new ALambdaS913S0100000_29(this, 135), new InterfaceC1771840w6F() { // from class: X.0mW9
            @Override // X.InterfaceC1771840w6F
            public final void LIZ() {
            }

            @Override // X.InterfaceC1771840w6F
            public final void LIZIZ() {
            }
        })) != null) {
            IMomentCameraFragment.DefaultImpls.initPermissionLayout$default(nowCameraFragmentLIZLLL, fragmentContainer, null, new ALambdaS860S0100000_29(this, 164), new ALambdaS913S0100000_29(this, 136), 2, null);
            nowCameraFragmentLIZLLL.u = fragmentContainer;
            NowCameraFragment nowCameraFragment = nowCameraFragmentLIZLLL.d;
            if (nowCameraFragment != null) {
                return nowCameraFragment;
            }
        }
        CrashlyticsWrapper.log("camera fragment create error");
        return new Fragment();
    }
}
