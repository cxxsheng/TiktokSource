package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos;

import X.AbstractC1071590dso;
import X.C1068520dnr;
import X.C1070920drj;
import X.C1071640dst;
import X.C1071660dsv;
import X.C1075030dyM;
import X.C1075040dyN;
import X.InterfaceC1068150dnG;
import android.graphics.Rect;
import android.view.View;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.FocusTrigger;
import com.ss.android.ugc.aweme.R;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class NestedFocusPresenter extends AbstractC1071590dso {
    public boolean n;
    public boolean o;
    public boolean p;
    public View q;
    public int r;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7740t;
    public final OwnerViewModelLazy i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS855S0100000_24(this, 27), null);
    public final OwnerViewModelLazy j = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071640dst.class), new ALambdaS855S0100000_24(this, 26), null);
    public final OwnerViewModelLazy k = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1070920drj.class), new ALambdaS855S0100000_24(this, 28), null);
    public final OwnerViewModelLazy l = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1068520dnr.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 29), null);

    /* renamed from: m, reason: collision with root package name */
    public final OwnerViewModelLazy f7739m = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1075030dyM.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 30), null);
    public final Rect s = new Rect();

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        ((C1070920drj) this.k.getValue()).a.LJIIIIZZ(Boolean.FALSE);
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        ((C1068520dnr) this.l.getValue()).a.LJFF(getOwner(), new C1075040dyN(new ALambdaS908S0100000_24(this, 22)));
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        ((C1071660dsv) this.i.getValue()).k.LIZLLL(getOwner(), new C1075040dyN(new ALambdaS908S0100000_24(this, 23)));
        this.q = LJJII(R.id.c28);
        ((C1071660dsv) this.i.getValue()).g.LIZLLL(getOwner(), new C1075040dyN(new ALambdaS908S0100000_24(this, 21)));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJ(com.bytedance.ies.ugc.aweme.photos.detail.flow.card.FocusTrigger r6) {
        /*
            r5 = this;
            android.view.View r1 = r5.q
            r4 = 0
            java.lang.String r2 = "displayRoot"
            if (r1 != 0) goto Lb
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r1 = r4
        Lb:
            android.graphics.Rect r0 = r5.s
            boolean r0 = r1.getGlobalVisibleRect(r0)
            r3 = 0
            if (r0 == 0) goto L40
            android.graphics.Rect r0 = r5.s
            int r1 = r0.height()
            if (r1 <= 0) goto L40
            int r0 = r5.r
            if (r0 <= 0) goto L40
            android.view.View r0 = r5.q
            if (r0 != 0) goto L3e
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
        L27:
            int r0 = r4.getHeight()
            if (r1 == r0) goto L31
            int r0 = r5.r
            if (r1 < r0) goto L40
        L31:
            r2 = 1
        L32:
            boolean r1 = r5.f7740t
            boolean r0 = r5.n
            if (r0 == 0) goto L3b
            if (r2 == 0) goto L3b
            r3 = 1
        L3b:
            if (r1 != r3) goto L42
            return
        L3e:
            r4 = r0
            goto L27
        L40:
            r2 = 0
            goto L32
        L42:
            r0 = r1 ^ 1
            r5.f7740t = r0
            com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy r0 = r5.f7739m
            java.lang.Object r1 = r0.getValue()
            X.0dyM r1 = (X.C1075030dyM) r1
            boolean r2 = r5.f7740t
            r1.getClass()
            java.lang.String r0 = "trigger"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0dtg<kotlin.Pair<java.lang.Boolean, com.bytedance.ies.ugc.aweme.photos.detail.flow.card.FocusTrigger>> r1 = r1.c
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r6)
            r1.setValue(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.NestedFocusPresenter.LJJJJ(com.bytedance.ies.ugc.aweme.photos.detail.flow.card.FocusTrigger):void");
    }

    public final void LJJJJI(FocusTrigger trigger) {
        boolean z;
        boolean z2 = this.p;
        if (this.n && this.o) {
            z = true;
        } else {
            z = false;
        }
        if (z2 == z) {
            return;
        }
        this.p = !z2;
        C1075030dyM c1075030dyM = (C1075030dyM) this.f7739m.getValue();
        boolean z3 = this.p;
        c1075030dyM.getClass();
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        c1075030dyM.a.setValue(TuplesKt.to(Boolean.valueOf(z3), trigger));
        if (z3 || (trigger != FocusTrigger.LIFECYCLE && trigger != FocusTrigger.APP_BAR)) {
            c1075030dyM.b.LJIIIIZZ(Boolean.valueOf(z3));
        }
    }
}
