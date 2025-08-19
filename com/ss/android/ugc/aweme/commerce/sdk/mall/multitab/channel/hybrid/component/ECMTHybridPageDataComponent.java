package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.channel.hybrid.component;

import X.C0O4K;
import X.C582920Mmt;
import X.C593130N8a;
import X.C593160N8d;
import android.os.Bundle;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECMTHybridPageDataComponent extends MallBaseComponent<C593130N8a, C582920Mmt> {
    public static final /* synthetic */ Collection c;
    public final List<String> b = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"schema", "webcast_schema", "routerParams", "app_theme", "btm_key", "skin_info"});

    static {
        ArrayList arrayList = new ArrayList(2);
        c = arrayList;
        arrayList.add(new C0O4K(101, 0, MallPageState.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, MallPageState.CONTEXT_CHANGED, false, "contextChanged"));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final Collection<C0O4K<MallPageState>> getComponentMessages() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final String key() {
        return "ECMTHybridPageDataComponent";
    }

    public final void LJFF() {
        long jLongValue;
        Map<String, Object> map = getViewModel().a.LIZJ;
        Long l = getViewModel().f;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        map.put("ec_perf_click_time", Long.valueOf(jLongValue));
        if (Intrinsics.areEqual(getViewModel().d, "mall_tab_live")) {
            if (C593160N8d.LIZ == null) {
                C593160N8d.LIZ = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("iesec_mall_tab_live_fallback_inject", true));
            }
            if (Intrinsics.areEqual(C593160N8d.LIZ, Boolean.TRUE)) {
                getViewModel().a.LIZJ.put("inject_config_channel", "ecommerce_live_channel_homepage");
            }
        }
    }

    public final void LJI() {
        HashMap map;
        Map<String, Object> map2 = getViewModel().a.LIZIZ;
        Object obj = getViewModel().f;
        if (obj == null) {
            obj = "";
        }
        map2.put("t_open_time", obj);
        Object obj2 = ((LinkedHashMap) getViewModel().c).get("skin_info");
        if (obj2 != null) {
            map2.put("skin_info", obj2);
            return;
        }
        Bundle arguments = LIZJ().getArguments();
        Serializable serializable = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("skin_info");
        }
        if (!(serializable instanceof HashMap) || (map = (HashMap) serializable) == null || map.isEmpty()) {
            return;
        }
        map2.put("skin_info", map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0290  */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(int r12, android.os.Bundle r13, X.C039G r14) {
        /*
            Method dump skipped, instructions count: 851
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.channel.hybrid.component.ECMTHybridPageDataComponent.LJ(int, android.os.Bundle, X.039G):void");
    }
}
