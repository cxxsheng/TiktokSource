package com.bytedance.ies.ugc.aweme.dito.plugin;

import X.C03G2;
import X.C1909560zgN;
import X.C1913760zn9;
import X.C964590b6E;
import X.InterfaceC1910600zi3;
import X.InterfaceC1910650zi8;
import X.InterfaceC1910660zi9;
import Y.AObjectS174S0100000_37;
import android.util.LruCache;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;

/* loaded from: classes32.dex */
public final class DitoPresetSizePlugin extends AbsDitoPlugin {
    public static final InterfaceC1910600zi3 f;
    public static final InterfaceC1910660zi9 g;
    public final LruCache<String, C964590b6E> d = new LruCache<>(30);
    public boolean e;

    static {
        C1913760zn9 c1913760zn9LIZ;
        Dito dito = Dito.LIZ;
        f = (InterfaceC1910600zi3) Dito.LIZ().LIZ(InterfaceC1910600zi3.class);
        InterfaceC1910650zi8 interfaceC1910650zi8 = (InterfaceC1910650zi8) Dito.LIZ().LIZ(InterfaceC1910650zi8.class);
        if (interfaceC1910650zi8 != null) {
            c1913760zn9LIZ = interfaceC1910650zi8.LIZ("DitoPresetSizePlugin");
        } else {
            c1913760zn9LIZ = null;
        }
        g = c1913760zn9LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        super.LJFF();
        AObjectS174S0100000_37 aObjectS174S0100000_37 = new AObjectS174S0100000_37(this, 13);
        LIZ().LJIIJ().observeForever(aObjectS174S0100000_37);
        Dito dito = Dito.LIZ;
        if (Dito.LIZJ().getDisableUsePresetHeightCacheAfterFmp()) {
            LIZ().LJJLIIIJILLIZJL().observeForever(new C03G2(new ALambdaS510S0200000_37(this, (DitoPresetSizePlugin) aObjectS174S0100000_37, (Observer<C1909560zgN>) 26)));
        }
        LIZ().LJIILIIL().observeForever(new C03G2(new ALambdaS921S0100000_37(this, 189)));
        LIZ().LJJLI().observeForever(new C03G2(new ALambdaS921S0100000_37(this, BuildConfig.VERSION_CODE)));
    }
}
