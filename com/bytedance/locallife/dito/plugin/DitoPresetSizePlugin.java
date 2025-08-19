package com.bytedance.locallife.dito.plugin;

import X.C1912680zlP;
import X.C964600b6F;
import X.InterfaceC1910640zi7;
import Y.AObjectS174S0100000_37;
import Y.AObserverS267S0100000_37;
import Y.AObserverS398S0200000_37;
import android.util.LruCache;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.core.AbsDitoPlugin;

/* loaded from: classes32.dex */
public final class DitoPresetSizePlugin extends AbsDitoPlugin {
    public static final InterfaceC1910640zi7 f;
    public final LruCache<String, C964600b6F> d = new LruCache<>(30);
    public boolean e;

    static {
        Dito dito = Dito.LIZ;
        f = (InterfaceC1910640zi7) Dito.LIZ().LIZ(InterfaceC1910640zi7.class);
    }

    @Override // com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        super.LJII();
        AObjectS174S0100000_37 aObjectS174S0100000_37 = new AObjectS174S0100000_37(this, 31);
        LJ().LJIIJ().observeForever(aObjectS174S0100000_37);
        Dito dito = Dito.LIZ;
        if (C1912680zlP.LJIIJ().getDisableUsePresetHeightCacheAfterFmp()) {
            LJ().LJJLIIIJJI().observeForever(new AObserverS398S0200000_37(this, aObjectS174S0100000_37, 4));
        }
        LJ().LJIILIIL().observeForever(new AObserverS267S0100000_37(this, 84));
        LJ().LJJLIIIIJ().observeForever(new AObserverS267S0100000_37(this, 85));
    }
}
