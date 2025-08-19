package com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.compilation_inner;

import X.C21648619hB;
import X.C2265941Dfp;
import X.InterfaceC1699280uDD;
import X.InterfaceC2265901Dfl;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class CompilationInnerContainerCallback extends C21648619hB {
    public final FragmentActivity LJIIIIZZ;
    public final InterfaceC2265901Dfl LJIIIZ;
    public Fragment LJIIJ;
    public final String LJIIJJI;

    @Override // X.C21648619hB, X.AbstractC21648819hD
    public final FragmentActivity LIZIZ() {
        return this.LJIIIIZZ;
    }

    @Override // X.C21648619hB, X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    public final Fragment getFragment() {
        return this.LJIIJ;
    }

    @Override // X.C21648619hB, X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    public final String p0() {
        return this.LJIIJJI;
    }

    @Override // X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    public final void LIZ() {
        InterfaceC1699280uDD interfaceC1699280uDD;
        ActivityResultCaller activityResultCaller = this.LJIIJ;
        if ((activityResultCaller instanceof InterfaceC1699280uDD) && (interfaceC1699280uDD = (InterfaceC1699280uDD) activityResultCaller) != null) {
            interfaceC1699280uDD.hide("click_blank");
        }
    }

    @Override // X.C21648619hB, X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    public final void setFragment(Fragment fragment) {
        this.LJIIJ = fragment;
    }

    @Override // X.C21648619hB, X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    public final void f0(View drawerView, boolean z, boolean z2) {
        String str;
        InterfaceC1699280uDD interfaceC1699280uDD;
        Intrinsics.checkNotNullParameter(drawerView, "drawerView");
        if (z) {
            String strLIZ = C2265941Dfp.LIZ(false);
            if (Intrinsics.areEqual(strLIZ, "slide_right")) {
                str = "slide_video_right";
            } else {
                str = "slide_video";
                if (!Intrinsics.areEqual(strLIZ, "slide_video")) {
                    str = null;
                }
            }
            ActivityResultCaller activityResultCaller = this.LJIIJ;
            if ((activityResultCaller instanceof InterfaceC1699280uDD) && (interfaceC1699280uDD = (InterfaceC1699280uDD) activityResultCaller) != null) {
                interfaceC1699280uDD.hide(str);
            }
        }
        super.f0(drawerView, z, z2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompilationInnerContainerCallback(FragmentActivity activity, InterfaceC2265901Dfl containerFragment, Fragment fragment, String splitScreenType) {
        super(activity, containerFragment, fragment, splitScreenType);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
        Intrinsics.checkNotNullParameter(splitScreenType, "splitScreenType");
        this.LJIIIIZZ = activity;
        this.LJIIIZ = containerFragment;
        this.LJIIJ = fragment;
        this.LJIIJJI = splitScreenType;
    }
}
