package com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet;

import X.C0ZJF;
import X.InterfaceC881930Yc0;
import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class KiwiLynxAutoPlayHelper implements InterfaceC881930Yc0 {
    public static final /* synthetic */ int e = 0;
    public final /* synthetic */ InterfaceC881930Yc0 a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    @Override // X.InterfaceC881930Yc0
    public final View F0() {
        return this.a.F0();
    }

    @Override // X.InterfaceC881930Yc0
    public final C0ZJF J1() {
        return this.a.J1();
    }

    @Override // X.InterfaceC881930Yc0
    public final boolean LLZLLIL() {
        return this.a.LLZLLIL();
    }

    @Override // X.InterfaceC881930Yc0
    public final View getBulletContainer() {
        return this.a.getBulletContainer();
    }

    @Override // X.InterfaceC881930Yc0
    public final boolean l0() {
        return this.a.l0();
    }

    public final int[] LIZJ() {
        return (int[]) this.b.getValue();
    }

    public KiwiLynxAutoPlayHelper(InterfaceC881930Yc0 provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.a = provider;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(203));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(204));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(205));
    }

    public final Rect LIZIZ(View view) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, LIZJ());
        ((Rect) this.c.getValue()).set(LIZJ()[0], LIZJ()[1], LIZJ()[0] + view.getWidth(), LIZJ()[1] + view.getHeight());
        return (Rect) this.c.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver r9) {
        /*
            r8 = this;
            boolean r0 = r8.l0()
            r4 = 0
            if (r0 == 0) goto L8
            return r4
        L8:
            boolean r0 = r9 instanceof X.C0Y9G
            r1 = 1
            if (r0 != 0) goto La7
            boolean r0 = r9 instanceof X.C0Y9H
            if (r0 != 0) goto La7
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoScrollObserver
            if (r0 != 0) goto La7
            r2 = 0
        L16:
            r0 = 0
            if (r2 == 0) goto La4
            X.0Y9X r9 = (X.C0Y9X) r9
        L1b:
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.search.components.media.SearchAutoPlayScrollStateObserver
            if (r0 == 0) goto L97
            com.ss.android.ugc.aweme.search.components.media.SearchAutoPlayScrollStateObserver r9 = (com.ss.android.ugc.aweme.search.components.media.SearchAutoPlayScrollStateObserver) r9
            kotlin.jvm.functions.Function0<? extends X.0Y9b> r0 = r9.k
            if (r0 == 0) goto Laa
            java.lang.Object r0 = r0.invoke()
            X.0Y9b r0 = (X.InterfaceC873680Y9b) r0
            if (r0 == 0) goto Laa
            android.view.View r6 = r0.LJJLIIIJLLLLLLLZ()
        L31:
            if (r6 == 0) goto Laa
            android.graphics.Rect r0 = r8.LIZIZ(r6)
            int r5 = r0.height()
            android.graphics.Rect r7 = r8.LIZIZ(r6)
            kotlin.Lazy r0 = r8.d
            java.lang.Object r0 = r0.getValue()
            android.graphics.Rect r0 = (android.graphics.Rect) r0
            r8.LIZ(r6, r0, r1)
            kotlin.Lazy r0 = r8.d
            java.lang.Object r0 = r0.getValue()
            android.graphics.Rect r0 = (android.graphics.Rect) r0
            int r2 = r0.top
            X.0ZJF r0 = r8.J1()
            int r1 = r0.LIZIZ()
            int r1 = r1 + r2
            int r0 = r7.top
            int r3 = java.lang.Math.max(r0, r2)
            int r0 = r7.bottom
            int r2 = java.lang.Math.min(r0, r1)
            int r1 = r7.left
            int r0 = r7.top
            r7.set(r1, r0, r3, r2)
            int r1 = r7.height()
            kotlin.Lazy r0 = r8.d
            java.lang.Object r0 = r0.getValue()
            android.graphics.Rect r0 = (android.graphics.Rect) r0
            r8.LIZ(r6, r0, r4)
            int r3 = r0.height()
            float r2 = (float) r1
            float r1 = (float) r5
            r0 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 * r0
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 >= 0) goto L95
            float r1 = (float) r3
            r0 = 1058642330(0x3f19999a, float:0.6)
            float r1 = r1 * r0
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 < 0) goto L96
        L95:
            r4 = 1
        L96:
            return r4
        L97:
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoScrollObserver
            if (r0 == 0) goto Laa
            com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoScrollObserver r9 = (com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoScrollObserver) r9
            X.0Y9b r0 = r9.k
            android.view.View r6 = r0.LJJLIIIJLLLLLLLZ()
            goto L31
        La4:
            r9 = r0
            goto L1b
        La7:
            r2 = 1
            goto L16
        Laa:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiLynxAutoPlayHelper.LIZLLL(com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver):boolean");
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
