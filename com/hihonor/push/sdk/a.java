package com.hihonor.push.sdk;

/* loaded from: classes3.dex */
public class a implements k0<HonorPushDataMsg> {
    public final /* synthetic */ HonorMessageService a;

    public a(HonorMessageService honorMessageService) {
        this.a = honorMessageService;
    }

    @Override // com.hihonor.push.sdk.k0
    public void a(a1 a1Var) {
        if (a1Var.e()) {
            HonorPushDataMsg honorPushDataMsg = (HonorPushDataMsg) a1Var.c();
            if (honorPushDataMsg != null) {
                this.a.onMessageReceived(honorPushDataMsg);
                return;
            }
            return;
        }
        a1Var.b();
    }
}
