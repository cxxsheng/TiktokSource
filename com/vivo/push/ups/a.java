package com.vivo.push.ups;

import com.vivo.push.IPushActionListener;

/* loaded from: classes43.dex */
public final class a implements IPushActionListener {
    public final /* synthetic */ UPSRegisterCallback a;
    public final /* synthetic */ VUpsManager b;

    @Override // com.vivo.push.IPushActionListener
    public final void onStateChanged(int i) {
        this.a.onResult(new TokenResult(i, com.vivo.push.restructure.a.a().h().b()));
    }

    public a(VUpsManager vUpsManager, UPSRegisterCallback uPSRegisterCallback) {
        this.b = vUpsManager;
        this.a = uPSRegisterCallback;
    }
}
