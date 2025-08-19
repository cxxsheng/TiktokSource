package com.bytedance.ies.ugc.aweme.evil.pipeline.task;

import X.AbstractC1868520ycB;
import X.C1868310ybq;
import X.C1868320ybr;
import X.C1868430yc2;
import X.C1868540ycD;
import android.util.Pair;
import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.NativeCard;
import com.bytedance.ies.ugc.aweme.evil.engine.EvilEngine;
import com.bytedance.ies.ugc.aweme.script.core.log.LogMonitor;
import com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodContext;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class NativeStreeTask {
    public static final NativeStreeTask LIZ = new NativeStreeTask();

    public final native long native_load_prototree(EvilEngine evilEngine, LogMonitor logMonitor, String str, ByteBuffer byteBuffer, PreCreateNodeView preCreateNodeView, boolean z);

    public final native Object native_load_stretchtree(EvilEngine evilEngine, Card card, long j, long j2, long j3, IScriptMethodContext iScriptMethodContext, long j4, PreCreateNodeView preCreateNodeView, LogMonitor logMonitor, boolean z);

    public static AbstractC1868520ycB LIZ(C1868540ycD c1868540ycD, String str) {
        AbstractC1868520ycB abstractC1868520ycBLJ = c1868540ycD.LJFF.LJ(str);
        if (abstractC1868520ycBLJ == null) {
            LogMonitor logMonitor = c1868540ycD.LJIIL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("原型树中存在不支持的widget类型[");
            sb.append(str);
            sb.append(']');
            String strRelease = StringBuilderCache.release(sb);
            Pair<String, String>[] pairArr = new Pair[1];
            if (str == null) {
                str = "";
            }
            pairArr[0] = new Pair<>("name", str);
            logMonitor.logLoadWarn(-401, strRelease, pairArr);
            return null;
        }
        return abstractC1868520ycBLJ;
    }

    public static void LIZIZ(NativeCard nativeCard, String str, C1868310ybq c1868310ybq, Map map) {
        C1868540ycD c1868540ycD = nativeCard.LJIIJ;
        HashSet hashSet = new HashSet();
        Object[] array = map.keySet().toArray(new String[0]);
        if (array != null) {
            for (Object obj : array) {
                String key = (String) obj;
                if (!hashSet.contains(key)) {
                    c1868310ybq.getClass();
                    Intrinsics.checkNotNullParameter(key, "key");
                    C1868320ybr c1868320ybr = c1868310ybq.LIZIZ.get(key);
                    if (c1868320ybr != null) {
                        C1868430yc2.LIZ(c1868320ybr, map, key, c1868540ycD, str, hashSet);
                    }
                }
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }
}
