package com.vivo.push.ups;

import com.vivo.push.IPushActionListener;

/* loaded from: classes43.dex */
public final class d implements IPushActionListener {
    public final /* synthetic */ UPSTurnCallback a;
    public final /* synthetic */ VUpsManager b;

    @Override // com.vivo.push.IPushActionListener
    public final void onStateChanged(int i) {
        this.a.onResult(new CodeResult(i));
    }

    public d(VUpsManager vUpsManager, UPSTurnCallback uPSTurnCallback) {
        this.b = vUpsManager;
        this.a = uPSTurnCallback;
    }
}
