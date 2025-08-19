package com.hihonor.push.sdk;

import java.util.List;

/* loaded from: classes3.dex */
public class r implements k0<List<HonorPushDataMsg>> {
    public final /* synthetic */ HonorPushCallback a;
    public final /* synthetic */ s b;

    @Override // com.hihonor.push.sdk.k0
    public void a(a1 a1Var) {
        if (a1Var.e()) {
            s sVar = this.b;
            HonorPushCallback honorPushCallback = this.a;
            Object objC = a1Var.c();
            sVar.getClass();
            b1.a(new t(sVar, honorPushCallback, objC));
            return;
        }
        s.a(this.b, this.a, -1, a1Var.b().toString());
    }

    public r(s sVar, HonorPushCallback honorPushCallback) {
        this.b = sVar;
        this.a = honorPushCallback;
    }
}
