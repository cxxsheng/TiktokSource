package com.ss.android.ugc.aweme.search.components.filter;

import X.AbstractViewOnClickListenerC1187620gtx;
import X.InterfaceC1187200gtH;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.pool.util.PoolUtilKt;
import com.ss.android.common.applog.GlobalContext;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FilterComponentManager {
    public static final Map<String, Map<String, InterfaceC1187200gtH>> LJFF = new LinkedHashMap();
    public boolean LIZJ;
    public boolean LJ;
    public final Map<String, List<AbstractViewOnClickListenerC1187620gtx>> LIZ = new LinkedHashMap();
    public final Map<String, List<AbstractViewOnClickListenerC1187620gtx>> LIZIZ = new LinkedHashMap();
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(711));

    public final void LIZ() {
        for (Map.Entry entry : ((LinkedHashMap) this.LIZ).entrySet()) {
            String str = (String) entry.getKey();
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                LIZJ(str, (AbstractViewOnClickListenerC1187620gtx) it.next());
            }
        }
        ((LinkedHashMap) this.LIZ).clear();
    }

    public final AbstractViewOnClickListenerC1187620gtx LJFF(RenderItem renderItem) {
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        String componentId = renderItem.getComponentId();
        AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtx = null;
        if (componentId == null) {
            return null;
        }
        List<AbstractViewOnClickListenerC1187620gtx> list = (List) ((LinkedHashMap) this.LIZ).get(componentId);
        if (list != null) {
            for (AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtx2 : list) {
                if (Intrinsics.areEqual(abstractViewOnClickListenerC1187620gtx2.LIZ(), renderItem)) {
                    abstractViewOnClickListenerC1187620gtx = abstractViewOnClickListenerC1187620gtx2;
                }
            }
        }
        return LJI(componentId, abstractViewOnClickListenerC1187620gtx);
    }

    public final AbstractViewOnClickListenerC1187620gtx LJ(String componentName) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        if (((Boolean) this.LIZLLL.getValue()).booleanValue() && !this.LJ) {
            this.LJ = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(GlobalContext.getContext(), "使用筛选复用池", 0));
        }
        List list = (List) ((LinkedHashMap) this.LIZIZ).get(componentName);
        if (list != null && list.size() > 0) {
            return (AbstractViewOnClickListenerC1187620gtx) list.remove(0);
        }
        return null;
    }

    public final void LIZJ(String componentName, AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtx) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        if (abstractViewOnClickListenerC1187620gtx == null) {
            return;
        }
        List<AbstractViewOnClickListenerC1187620gtx> arrayList = (List) ((LinkedHashMap) this.LIZIZ).get(componentName);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.LIZIZ.put(componentName, arrayList);
        }
        if (!arrayList.contains(abstractViewOnClickListenerC1187620gtx)) {
            PoolUtilKt.removeParent(abstractViewOnClickListenerC1187620gtx.a);
            abstractViewOnClickListenerC1187620gtx.onPutCachedPool();
            arrayList.add(abstractViewOnClickListenerC1187620gtx);
        }
    }

    public final void LIZLLL(String componentName, AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtx) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        if (abstractViewOnClickListenerC1187620gtx == null) {
            return;
        }
        List<AbstractViewOnClickListenerC1187620gtx> arrayList = (List) ((LinkedHashMap) this.LIZ).get(componentName);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.LIZ.put(componentName, arrayList);
        }
        arrayList.add(abstractViewOnClickListenerC1187620gtx);
    }

    public final AbstractViewOnClickListenerC1187620gtx LJI(String componentName, AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtx) {
        List list;
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        if (abstractViewOnClickListenerC1187620gtx != null && (list = (List) ((LinkedHashMap) this.LIZ).get(componentName)) != null && list.contains(abstractViewOnClickListenerC1187620gtx) && list.remove(abstractViewOnClickListenerC1187620gtx)) {
            return abstractViewOnClickListenerC1187620gtx;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.content.Context r9, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.components.filter.FilterComponentManager.LIZIZ(android.content.Context, java.lang.String):void");
    }
}
