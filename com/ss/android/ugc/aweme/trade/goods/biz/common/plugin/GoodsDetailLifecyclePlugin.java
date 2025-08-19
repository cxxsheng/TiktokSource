package com.ss.android.ugc.aweme.trade.goods.biz.common.plugin;

import X.C03MC;
import X.C1906430zbK;
import com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.alog.middleware.ALogService;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class GoodsDetailLifecyclePlugin extends AbsDitoLifeCyclePlugin {
    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        super.LJFF();
        LIZ().LJJIII().observeForever(new C03MC(new ALambdaS921S0100000_37(this, 585)));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJI(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Event Name: page_create, ");
        sb.append(FormatExtensionKtKt.toJSONString(LJIILL(true)));
        ALogService.LIZLLL("GoodsDetailLifecyclePlugin", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIIIZZ(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Event Name: page_destory, ");
        sb.append(FormatExtensionKtKt.toJSONString(LJIILL(false)));
        ALogService.LIZLLL("GoodsDetailLifecyclePlugin", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Event Name: page_pause, ");
        sb.append(FormatExtensionKtKt.toJSONString(LJIILL(false)));
        ALogService.LIZLLL("GoodsDetailLifecyclePlugin", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJJI(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Event Name: page_resume, ");
        sb.append(FormatExtensionKtKt.toJSONString(LJIILL(false)));
        ALogService.LIZLLL("GoodsDetailLifecyclePlugin", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final HashMap<String, String> LJIILL(boolean z) {
        HashMap<String, String> map = new HashMap<>();
        map.putAll(LJ().y);
        if (z) {
            Object obj = ((Map) LJ().b.getValue()).get("router_uri");
            if (!(obj instanceof String) || obj == null) {
                obj = "";
            }
            map.put("schema", obj);
        }
        return map;
    }
}
