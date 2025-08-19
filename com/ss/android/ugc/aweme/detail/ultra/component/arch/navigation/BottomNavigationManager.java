package com.ss.android.ugc.aweme.detail.ultra.component.arch.navigation;

import X.C0LO2;
import X.C0LOT;
import X.C0LOU;
import X.C0LOW;
import X.InterfaceC551280Lcx;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.pad_impl.feed.PadBusinessFeedServiceImpl;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class BottomNavigationManager extends C0LOU implements C0LO2, InterfaceC551280Lcx {
    public final Lazy d = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 215));
    public final Lazy e = FeedDescExternalKt.LIZLLL(AFLambdaS310S0000000_13.get$arr$(79));
    public final Lazy f = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 216));

    @Override // X.InterfaceC551280Lcx
    public final void finish() {
    }

    @Override // X.InterfaceC551280Lcx
    public final boolean onBackPressed() {
        return false;
    }

    @Override // X.InterfaceC551280Lcx
    public final void onWindowFocusChanged(boolean z) {
    }

    @Override // X.C0LOB
    public final void LJIIZILJ() {
        LJJI();
    }

    @Override // X.InterfaceC546360LOd
    public final View getView() {
        return LJIJJLI();
    }

    @Override // X.C0LOU
    public final ViewGroup LJIJJLI() {
        return (ViewGroup) this.d.getValue();
    }

    @Override // X.C0LOU
    public final C0LOT LJIL() {
        return (C0LOT) this.e.getValue();
    }

    @Override // X.C0LOU
    public final C0LOW LJJ() {
        return (C0LOW) this.f.getValue();
    }

    @Override // X.InterfaceC546360LOd
    public final void hide() {
        ViewGroup viewGroupLJIJJLI = LJIJJLI();
        if (viewGroupLJIJJLI != null) {
            viewGroupLJIJJLI.setVisibility(8);
        }
    }

    @Override // X.InterfaceC546360LOd
    public final void show() {
        ViewGroup viewGroupLJIJJLI = LJIJJLI();
        if (viewGroupLJIJJLI != null) {
            viewGroupLJIJJLI.setVisibility(0);
        }
    }

    @Override // X.C0LO2
    public final void update() {
        LJIJJ();
        C0LOT c0lot = this.c;
        if (c0lot != null) {
            c0lot.update();
        }
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551280Lcx
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        PadBusinessFeedServiceImpl.LJIIZILJ().LJIIJJI(LJIJJLI(), newConfig);
    }
}
