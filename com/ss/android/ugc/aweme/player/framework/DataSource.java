package com.ss.android.ugc.aweme.player.framework;

import X.InterfaceC20099313ds;
import java.io.Serializable;

/* loaded from: classes36.dex */
public class DataSource implements Serializable {
    public final InterfaceC20099313ds dataProvider;

    public InterfaceC20099313ds getDataProvider() {
        return this.dataProvider;
    }

    public DataSource(InterfaceC20099313ds interfaceC20099313ds) {
        this.dataProvider = interfaceC20099313ds;
    }
}
