package com.bytedance.locallife.biz.base;

import X.AnonymousClass0968;
import X.C096R;
import X.C1001440c3f;
import X.InterfaceC1007130cCq;
import X.InterfaceC1007140cCr;
import X.InterfaceC20787516Fy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class DitoReceiverRegisterImpl implements InterfaceC1007130cCq, InterfaceC20787516Fy {
    public InterfaceC1007140cCr a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS335S0000000_37.get$arr$(225));

    @Override // X.InterfaceC20787516Fy
    public final void BJ() {
    }

    @Override // X.InterfaceC20787516Fy
    public final void L8() {
    }

    @Override // X.InterfaceC20787516Fy
    public final void kd() {
        InterfaceC1007140cCr interfaceC1007140cCr = this.a;
        if (interfaceC1007140cCr != null) {
            interfaceC1007140cCr.LJJII();
        }
    }

    @Override // X.InterfaceC20787516Fy
    public void onImShareDialogEvent(boolean z) {
        C096R.onImShareDialogEvent(this, z);
    }

    @Override // X.InterfaceC20787516Fy
    public final void bK(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // X.InterfaceC20787516Fy
    public final void wn(C1001440c3f event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.InterfaceC1007130cCq
    public final void LIZ(InterfaceC1007140cCr eventReceiver) {
        Intrinsics.checkNotNullParameter(eventReceiver, "eventReceiver");
        ((AnonymousClass0968) this.b.getValue()).LIZIZ(this);
        this.a = eventReceiver;
    }

    @Override // X.InterfaceC1007130cCq
    public final void LIZIZ(InterfaceC1007140cCr eventReceiver) {
        Intrinsics.checkNotNullParameter(eventReceiver, "eventReceiver");
        ((AnonymousClass0968) this.b.getValue()).LIZ(this);
        this.a = null;
    }

    @Override // X.InterfaceC20787516Fy
    public void onJsEvent(String str, JSONObject jSONObject) {
        C096R.onJsEvent(this, str, jSONObject);
    }

    @Override // X.InterfaceC20787516Fy
    public void onPoiComboCollectEvent(String str, String str2) {
        C096R.onPoiComboCollectEvent(this, str, str2);
    }

    @Override // X.InterfaceC20787516Fy
    public void onAwemeVideoEvent(int i, String str, Object obj) {
        C096R.onAwemeVideoEvent(this, i, str, obj);
    }

    @Override // X.InterfaceC20787516Fy
    public void onCollectEvent(String str, int i, boolean z, boolean z2, String str2, int i2) {
        C096R.onCollectEvent(this, str, i, z, z2, str2, i2);
    }
}
