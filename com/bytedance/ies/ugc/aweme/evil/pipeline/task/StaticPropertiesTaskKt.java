package com.bytedance.ies.ugc.aweme.evil.pipeline.task;

import X.C1868280ybn;
import X.C1868310ybq;
import X.C1868320ybr;
import X.C1868430yc2;
import X.C1868540ycD;
import X.InterfaceC1868340ybt;
import X.InterfaceC1870790yfq;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.evil.engine.EvilEngine;
import com.bytedance.ies.ugc.aweme.evil.node.EvilNode;
import com.bytedance.ies.ugc.aweme.evil.node.EvilProtoNode;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes32.dex */
public final class StaticPropertiesTaskKt {
    public static final boolean LIZLLL(Object obj) {
        if (obj instanceof String) {
            String isScript = (String) obj;
            Intrinsics.checkNotNullParameter(isScript, "$this$isScript");
            if (!StringsKt__StringsJVMKt.startsWith$default(isScript, "{{", false, 2, null) || !StringsKt__StringsJVMKt.endsWith$default(isScript, "}}", false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean LIZIZ(InterfaceC1870790yfq<? extends Object> method, Object obj, Map<String, ? extends Object> map, C1868320ybr c1868320ybr) {
        Intrinsics.checkNotNullParameter(method, "method");
        boolean z = method instanceof InterfaceC1868340ybt;
        if (z) {
            if (map == null || c1868320ybr == null) {
                return true;
            }
            Object obj2 = c1868320ybr.LIZIZ;
            if (obj2 != null) {
                boolean z2 = false;
                for (Object obj3 : (Object[]) obj2) {
                    if (!LIZLLL(map.get(obj3))) {
                        z2 = true;
                    }
                }
                return z2;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<*>");
        }
        if (!LIZLLL(obj)) {
            return true;
        }
        return false;
    }

    public static final void LJ(C1868540ycD loadConfig, C1868280ybn c1868280ybn, Context context, ConcurrentHashMap<String, NodeHolder> viewCacheMap) {
        Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewCacheMap, "viewCacheMap");
        if (c1868280ybn != null) {
            EvilEngine evilEngine = loadConfig.LJFF;
            Iterator<Map.Entry<String, EvilNode>> it = c1868280ybn.getNodeMap().entrySet().iterator();
            while (it.hasNext()) {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, evilEngine.LJII, null, new StaticPropertiesTaskKt$staticPropertiesTaskWithProtoTree$1(it.next().getValue(), evilEngine, viewCacheMap, context, loadConfig, null), 2, null);
            }
        }
    }

    public static final void LIZ(EvilProtoNode evilProtoNode, Map<String, ? extends Object> map, C1868310ybq c1868310ybq, NodeHolder nodeHolder, C1868540ycD c1868540ycD, String str) {
        InterfaceC1870790yfq<? extends Object> interfaceC1870790yfq;
        HashSet hashSet = new HashSet();
        Map mutableMap = MapsKt__MapsKt.toMutableMap(map);
        for (Map.Entry entry : mutableMap.entrySet()) {
            String key = (String) entry.getKey();
            Object value = entry.getValue();
            c1868310ybq.getClass();
            Intrinsics.checkNotNullParameter(key, "key");
            C1868320ybr c1868320ybr = c1868310ybq.LIZIZ.get(key);
            if (c1868320ybr != null && (interfaceC1870790yfq = c1868320ybr.LIZJ) != null && !hashSet.contains(key) && !LIZIZ(interfaceC1870790yfq, value, mutableMap, c1868320ybr)) {
                C1868430yc2.LIZ(c1868320ybr, mutableMap, key, c1868540ycD, str, hashSet);
                BuildViewTreeTaskKt.LIZJ(evilProtoNode, nodeHolder, str, key, c1868320ybr, hashSet, mutableMap);
            }
        }
    }
}
