package com.ss.android.ugc.aweme.search.common.kiwifruit.bullet;

import X.InterfaceC1181580gkD;
import X.InterfaceC1181610gkG;
import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class KiwiLynxAutoPlayHelper implements InterfaceC1181580gkD {
    public static final /* synthetic */ int e = 0;
    public final /* synthetic */ InterfaceC1181580gkD a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    @Override // X.InterfaceC1181580gkD
    public final View F0() {
        return this.a.F0();
    }

    @Override // X.InterfaceC1181580gkD
    public final InterfaceC1181610gkG J1() {
        return this.a.J1();
    }

    @Override // X.InterfaceC1181580gkD
    public final boolean LLZLLIL() {
        return this.a.LLZLLIL();
    }

    @Override // X.InterfaceC1181580gkD
    public final View getBulletContainer() {
        return this.a.getBulletContainer();
    }

    @Override // X.InterfaceC1181580gkD
    public final boolean l0() {
        return this.a.l0();
    }

    public final int[] LIZJ() {
        return (int[]) this.b.getValue();
    }

    public KiwiLynxAutoPlayHelper(InterfaceC1181580gkD provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.a = provider;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(663));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(664));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(665));
    }

    public final Rect LIZIZ(View view) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, LIZJ());
        ((Rect) this.c.getValue()).set(LIZJ()[0], LIZJ()[1], LIZJ()[0] + view.getWidth(), LIZJ()[1] + view.getHeight());
        return (Rect) this.c.getValue();
    }

    public final void LIZ(View view, Rect rect, boolean z) {
        if (z) {
            View bulletContainer = getBulletContainer();
            if (bulletContainer == null) {
                bulletContainer = F0();
            }
            bulletContainer.getGlobalVisibleRect(rect);
            return;
        }
        View bulletContainer2 = getBulletContainer();
        if (bulletContainer2 == null) {
            bulletContainer2 = F0();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(bulletContainer2, LIZJ());
        rect.set(LIZJ()[0], LIZJ()[1], LIZJ()[0] + view.getWidth(), LIZJ()[1] + view.getHeight());
    }
}
