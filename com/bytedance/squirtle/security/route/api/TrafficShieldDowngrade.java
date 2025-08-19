package com.bytedance.squirtle.security.route.api;

import X.C0IQT;
import X.C0IQU;
import X.C1235670i9S;
import X.C1235720i9X;
import X.C1235760i9b;
import X.C1236010iA0;
import X.C1238960iEl;
import X.C1632020sSj;
import android.app.Activity;
import android.content.Context;
import android.webkit.WebView;
import io.reactivex.Flowable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class TrafficShieldDowngrade implements ITrafficShield {
    @Override // com.bytedance.squirtle.security.route.api.ITrafficShield
    public final void LIZJ(Context context, C1235670i9S c1235670i9S) {
    }

    @Override // com.bytedance.squirtle.security.route.api.ITrafficShield
    public final boolean LIZLLL(String str, String str2, String str3, boolean z) {
        return true;
    }

    @Override // com.bytedance.squirtle.security.route.api.ITrafficShield
    public final void LJ(C1235720i9X c1235720i9X) {
    }

    @Override // com.bytedance.squirtle.security.route.api.ITrafficShield
    public final void LJFF(C1238960iEl c1238960iEl) {
    }

    @Override // com.bytedance.squirtle.security.route.api.ITrafficShield
    public final void LJI(C1236010iA0 c1236010iA0) {
    }

    @Override // com.bytedance.squirtle.security.route.api.ITrafficShield
    public final boolean LJII(Activity activity, String str, String str2) {
        return true;
    }

    @Override // com.bytedance.squirtle.security.route.api.ITrafficShield
    public final void LJIIIIZZ(C1235670i9S c1235670i9S) {
    }

    @Override // com.bytedance.squirtle.security.route.api.ITrafficShield
    public final void LJIIIZ(boolean z, boolean z2) {
    }

    @Override // com.bytedance.squirtle.security.route.api.ITrafficShield
    public final void LJIIJ(int i, String str, boolean z) {
    }

    @Override // com.bytedance.squirtle.security.route.api.ITrafficShield
    public final void LJIIJJI(boolean z, boolean z2) {
    }

    @Override // com.bytedance.squirtle.security.route.api.ITrafficShield
    public final Flowable<C1235760i9b> LIZ() {
        int i = Flowable.a;
        C1632020sSj c1632020sSj = C1632020sSj.b;
        Intrinsics.checkExpressionValueIsNotNull(c1632020sSj, "Flowable.empty()");
        return c1632020sSj;
    }

    @Override // com.bytedance.squirtle.security.route.api.ITrafficShield
    public final Pair<Boolean, C0IQT> LIZIZ(WebView webView, C1235720i9X c1235720i9X) {
        return new Pair<>(Boolean.TRUE, C0IQU.LIZ);
    }
}
