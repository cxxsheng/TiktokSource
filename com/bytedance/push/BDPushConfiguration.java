package com.bytedance.push;

import X.AbstractC447980Haj;
import X.C447790HaQ;
import X.C447960Hah;
import X.C448850Hc8;
import X.InterfaceC448950HcI;
import android.app.Application;

/* loaded from: classes3.dex */
public class BDPushConfiguration extends AbstractC447980Haj {
    @Override // X.AbstractC447980Haj
    public C448850Hc8 getBDPushBaseConfiguration() {
        return null;
    }

    @Override // X.AbstractC447980Haj
    public InterfaceC448950HcI getOnPushClickListener() {
        return null;
    }

    @Override // X.AbstractC447980Haj
    public C447790HaQ getConfiguration() {
        return C447960Hah.LIZJ();
    }

    public BDPushConfiguration(Application application) {
        super(application);
    }
}
