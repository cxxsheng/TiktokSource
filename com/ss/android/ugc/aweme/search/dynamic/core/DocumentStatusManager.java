package com.ss.android.ugc.aweme.search.dynamic.core;

import X.C1181130gjU;
import X.C889660YoT;
import X.C893630Yus;
import X.C893960YvP;
import X.InterfaceC893640Yut;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class DocumentStatusManager {
    public final DynamicDocument a;
    public volatile int b;

    public DocumentStatusManager(DynamicDocument document) {
        Intrinsics.checkNotNullParameter(document, "document");
        this.a = document;
    }

    public final void LIZ(Function1<? super InterfaceC893640Yut, ? extends Object> runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Iterator<Object> it = this.a.LIZJ().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!(next instanceof InterfaceC893640Yut)) {
                next = null;
            }
            runnable.invoke(next);
        }
    }

    public final void LIZLLL(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        int i2 = this.b;
        if (i2 != 0) {
            if (i2 == 1) {
                LIZ(AFLambdaS379S0000000_21.get$arr$(96));
                return;
            }
            return;
        }
        LIZ(AFLambdaS379S0000000_21.get$arr$(95));
    }

    public void LIZIZ(DynamicCardEngine dynamicCardEngine, String type) {
        Integer numLIZJ;
        Integer numLIZJ2;
        Intrinsics.checkNotNullParameter(dynamicCardEngine, "dynamicCardEngine");
        Intrinsics.checkNotNullParameter(type, "type");
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "CardEngine:sendShowToFe");
        }
        try {
            boolean z = C893630Yus.LIZ;
            Map<String, ? extends Object> map = null;
            if (C893630Yus.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sendShowToFe pos = ");
                C893960YvP c893960YvP = dynamicCardEngine.c;
                if (c893960YvP != null) {
                    numLIZJ2 = C889660YoT.LIZJ(c893960YvP);
                } else {
                    numLIZJ2 = null;
                }
                sb.append(numLIZJ2);
                C1181130gjU.LIZJ("DynamicCardEngine", StringBuilderCache.release(sb));
            }
            if (dynamicCardEngine.a.j.LJJIII) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sendShowToFe enter : pos = ");
                C893960YvP c893960YvP2 = dynamicCardEngine.c;
                if (c893960YvP2 != null) {
                    numLIZJ = C889660YoT.LIZJ(c893960YvP2);
                } else {
                    numLIZJ = null;
                }
                sb2.append(numLIZJ);
                C1181130gjU.LIZJ("PhotoSearchLog", StringBuilderCache.release(sb2));
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "show");
            dynamicCardEngine.g.LIZLLL("show", jSONObject);
            dynamicCardEngine.sendEvent("pageScroll", jSONObject);
            if (DynamicTool.LIZIZ() && !TraceEvent.enableTrace()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("sendShowToFe $");
                C893960YvP c893960YvP3 = dynamicCardEngine.c;
                if (c893960YvP3 != null) {
                    map = c893960YvP3.LJ;
                }
                sb3.append(map);
                sb3.append(" duration: ");
                sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                StringBuilderCache.release(sb3);
            }
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "CardEngine:sendShowToFe");
            }
        }
    }

    public void LIZJ(DynamicCardEngine engine, View view, Function0<Unit> runnable) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        runnable.invoke();
    }
}
