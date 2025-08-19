package com.bytedance.locallife.pdp.biz.common.plugin;

import X.C02A7;
import X.C1906380zbF;
import X.InterfaceC1912620zlJ;
import Y.AObserverS267S0100000_37;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class GoodsDetailLifecyclePlugin extends AbsDitoLifeCyclePlugin {
    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        super.LJII();
        LJ().LJJIII().observeForever(new AObserverS267S0100000_37(this, 103));
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIIZ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
        if (interfaceC1912620zlJLJIIIIZZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Event Name: page_create, ");
            sb.append(C02A7.LIZIZ(LJIJI(true)));
            interfaceC1912620zlJLJIIIIZZ.LJII("GoodsDetailLifecyclePlugin", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
        if (interfaceC1912620zlJLJIIIIZZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Event Name: page_destory, ");
            sb.append(C02A7.LIZIZ(LJIJI(false)));
            interfaceC1912620zlJLJIIIIZZ.LJII("GoodsDetailLifecyclePlugin", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILJJIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
        if (interfaceC1912620zlJLJIIIIZZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Event Name: page_pause, ");
            sb.append(C02A7.LIZIZ(LJIJI(false)));
            interfaceC1912620zlJLJIIIIZZ.LJII("GoodsDetailLifecyclePlugin", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
        if (interfaceC1912620zlJLJIIIIZZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Event Name: page_resume, ");
            sb.append(C02A7.LIZIZ(LJIJI(false)));
            interfaceC1912620zlJLJIIIIZZ.LJII("GoodsDetailLifecyclePlugin", StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final HashMap<String, String> LJIJI(boolean z) {
        HashMap<String, String> map = new HashMap<>();
        map.putAll(LJI().z);
        if (z) {
            Object obj = ((Map) LJI().b.getValue()).get("router_uri");
            if (!(obj instanceof String) || obj == null) {
                obj = "";
            }
            map.put("schema", obj);
        }
        return map;
    }
}
