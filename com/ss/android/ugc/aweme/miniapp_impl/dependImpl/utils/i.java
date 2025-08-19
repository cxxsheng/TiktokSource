package com.ss.android.ugc.aweme.miniapp_impl.dependImpl.utils;

import X.InterfaceC21655219iF;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class i implements InterfaceC21655219iF {
    public final /* synthetic */ j LIZ;

    @Override // X.InterfaceC21655219iF
    public final void LIZ(long j, String str, JSONObject jSONObject) {
    }

    @Override // X.InterfaceC21655219iF
    public final void LIZIZ(long j) {
    }

    public i(j jVar) {
        this.LIZ = jVar;
    }

    @Override // X.InterfaceC21655219iF
    public void onLogSessionBatchEvent(long j, String str, JSONObject jSONObject) {
        this.LIZ.LIZIZ = str;
    }
}
