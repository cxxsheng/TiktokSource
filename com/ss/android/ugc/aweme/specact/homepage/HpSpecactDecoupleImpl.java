package com.ss.android.ugc.aweme.specact.homepage;

import X.C1BTA;
import Y.ARunnableS340S0100000_1;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.specact.legacy.SpecActServiceImpl;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import kotlin.Lazy;

/* loaded from: classes12.dex */
public final class HpSpecactDecoupleImpl implements HpSpecactDecoupleApi {
    public static volatile HpSpecactDecoupleImpl LIZ;

    public static HpSpecactDecoupleImpl LJI() {
        if (LIZ == null) {
            synchronized (HpSpecactDecoupleImpl.class) {
                if (LIZ == null) {
                    LIZ = new HpSpecactDecoupleImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.specact.homepage.HpSpecactDecoupleApi
    public final BaseComponent<ViewModel> LIZ() {
        return new HpSpecactMFComponent();
    }

    @Override // com.ss.android.ugc.aweme.specact.homepage.HpSpecactDecoupleApi
    public final BaseComponent<ViewModel> LIZJ() {
        return new HpSpecactMPFComponent();
    }

    @Override // com.ss.android.ugc.aweme.specact.homepage.HpSpecactDecoupleApi
    public final boolean LIZIZ() {
        Lazy lazy = HpSpecactMPFDecoupleAb.LIZ;
        return ((Boolean) HpSpecactMPFDecoupleAb.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.specact.homepage.HpSpecactDecoupleApi
    public final boolean LIZLLL() {
        Lazy lazy = HpSpecactMFDecoupleAb.LIZ;
        return ((Boolean) HpSpecactMFDecoupleAb.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.specact.homepage.HpSpecactDecoupleApi
    public final void LJ(Fragment fragment) {
        HpSpecactDecoupleHelper hpSpecactDecoupleHelper = HpSpecactDecoupleHelper.LIZ;
        if (fragment != null) {
            C1BTA.LIZIZ.LJIILIIL(new ARunnableS340S0100000_1(hpSpecactDecoupleHelper, 5));
            SpecActServiceImpl.LJIILJJIL().LIZJ(fragment);
        }
    }

    @Override // com.ss.android.ugc.aweme.specact.homepage.HpSpecactDecoupleApi
    public final void LJFF(FrameLayout frameLayout, Fragment fragment) {
        AbsFragment absFragment;
        HpSpecactDecoupleHelper hpSpecactDecoupleHelper = HpSpecactDecoupleHelper.LIZ;
        if (fragment instanceof AbsFragment) {
            absFragment = (AbsFragment) fragment;
        } else {
            absFragment = null;
        }
        hpSpecactDecoupleHelper.LIZJ(absFragment, frameLayout);
    }
}
