package com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.user_profile.split_config;

import X.AbstractC21647719h2;
import X.C21626719de;
import X.C21626919dg;
import X.C21648619hB;
import X.C565630M0g;
import X.InterfaceC2265901Dfl;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class UserProfileContainerCallback extends C21648619hB {
    public final FragmentActivity LJIIIIZZ;
    public final InterfaceC2265901Dfl LJIIIZ;
    public Fragment LJIIJ;
    public final String LJIIJJI;
    public final AbstractC21647719h2 LJIIL;
    public String LJIILIIL;
    public final List<Integer> LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;
    public final Lazy LJIJJ;

    @Override // X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    public final boolean Z() {
        return false;
    }

    @Override // X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    public final boolean a0() {
        return true;
    }

    @Override // X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    public final void b0(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    public final boolean h0() {
        return true;
    }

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

    public final C21626919dg LIZLLL() {
        return (C21626919dg) this.LJIJI.getValue();
    }

    @Override // X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    public final boolean Y() {
        return C21626719de.LIZIZ.LJI(this.LJIIJ);
    }

    @Override // X.C21648619hB, X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    public final void setFragment(Fragment fragment) {
        this.LJIIJ = fragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0388  */
    @Override // X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDrawerOpened(android.view.View r22) {
        /*
            Method dump skipped, instructions count: 910
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.user_profile.split_config.UserProfileContainerCallback.onDrawerOpened(android.view.View):void");
    }

    @Override // X.C21648619hB, X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    public final void f0(View drawerView, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(drawerView, "drawerView");
        super.f0(drawerView, z, z2);
        this.LJIILIIL = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserProfileContainerCallback(FragmentActivity activity, InterfaceC2265901Dfl containerFragment, Fragment fragment, String splitScreenType) {
        super(activity, containerFragment, fragment, splitScreenType);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
        Intrinsics.checkNotNullParameter(splitScreenType, "splitScreenType");
        this.LJIIIIZZ = activity;
        this.LJIIIZ = containerFragment;
        this.LJIIJ = fragment;
        this.LJIIJJI = splitScreenType;
        AbstractC21647719h2.w.getClass();
        this.LJIIL = C565630M0g.LIZ(activity);
        this.LJIILJJIL = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{7000, 140});
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 436));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 434));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(509));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 437));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 435));
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 438));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00aa  */
    @Override // X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean c0(android.view.MotionEvent r9, float r10, float r11, float r12) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.user_profile.split_config.UserProfileContainerCallback.c0(android.view.MotionEvent, float, float, float):boolean");
    }

    public static boolean LIZJ(View view, int i, boolean z, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            int scrollX = view.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
                int i5 = i2 + scrollX;
                if (i5 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() && i5 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight() && (i4 = i3 + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() && i4 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom()) {
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    if (LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i, true, i5 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft(), i4 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop())) {
                        return true;
                    }
                }
            }
        }
        if (z && view.canScrollHorizontally(-i)) {
            return true;
        }
        return false;
    }
}
