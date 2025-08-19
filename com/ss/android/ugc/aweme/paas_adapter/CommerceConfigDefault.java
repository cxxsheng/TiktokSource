package com.ss.android.ugc.aweme.paas_adapter;

/* loaded from: classes12.dex */
public final class CommerceConfigDefault implements ICommerceConfig {
    public static volatile CommerceConfigDefault LIZ;

    public static CommerceConfigDefault LIZIZ() {
        if (LIZ == null) {
            synchronized (CommerceConfigDefault.class) {
                if (LIZ == null) {
                    LIZ = new CommerceConfigDefault();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.paas_adapter.ICommerceConfig
    public final void LIZ() {
    }
}
