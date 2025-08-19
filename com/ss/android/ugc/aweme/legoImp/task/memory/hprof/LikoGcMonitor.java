package com.ss.android.ugc.aweme.legoImp.task.memory.hprof;

import X.C1262390iqY;
import X.C1262400iqZ;
import X.C1262410iqa;
import android.app.Application;
import com.bytedance.android.ug.Log;
import com.bytedance.common.jato.gc.GCListener;
import com.bytedance.common.jato.gc.GCMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.interfaces.IMemoryMonitor;
import com.ss.android.ugc.aweme.legoImp.task.memory.hprof.LikoGcMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class LikoGcMonitor {
    public static C1262410iqa LIZ;
    public static C1262400iqZ LIZIZ;
    public static List<Triple<Integer, Integer, Integer>> LIZJ;
    public static List<C1262390iqY> LIZLLL;
    public static IMemoryMonitor.Type LJ;
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1267));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1268));

    static {
        GCMonitor.getInstance().addListener(new GCListener() { // from class: X.0iqX
            @Override // com.bytedance.common.jato.gc.GCListener
            public final void onWaitGc(int i, int i2, int i3) {
            }

            @Override // com.bytedance.common.jato.gc.GCListener
            public final void onGCStart(int i, int i2, int i3) {
                LikoGcMonitor.LIZ = new C1262410iqa(i2, i3);
                Lazy lazy = LikoGcMonitor.LJI;
                ((Runtime) lazy.getValue()).totalMemory();
                ((Runtime) lazy.getValue()).freeMemory();
                ((Runtime) lazy.getValue()).maxMemory();
                C1262410iqa c1262410iqa = LikoGcMonitor.LIZ;
                Intrinsics.checkNotNull(c1262410iqa);
                List<Triple<Integer, Integer, Integer>> list = LikoGcMonitor.LIZJ;
                if (list != null) {
                    Iterator it = ((ArrayList) list).iterator();
                    while (it.hasNext()) {
                        Triple triple = (Triple) it.next();
                        if (((Number) triple.getFirst()).intValue() == 0 || c1262410iqa.LIZ == ((Number) triple.getFirst()).intValue()) {
                            if (((Number) triple.getSecond()).intValue() == 0 || c1262410iqa.LIZIZ == ((Number) triple.getSecond()).intValue()) {
                                if (((Random) LikoGcMonitor.LJFF.getValue()).nextInt(((Number) triple.getThird()).intValue()) == 0) {
                                    Application application = ApplicationHolder.getApplication();
                                    Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                                    Map<String, String> mapLIZ = C1259060ilB.LIZ("pre_gc");
                                    C1262850irI.LIZJ(5, mapLIZ);
                                    InterfaceC1262660iqz interfaceC1262660iqzLIZ = C1262610iqu.LIZIZ.LIZ(2);
                                    if (interfaceC1262660iqzLIZ != null) {
                                        interfaceC1262660iqzLIZ.LIZJ(application, mapLIZ, false);
                                    }
                                    Log.d(C1259060ilB.LIZIZ, "OOM dump end");
                                    c1262410iqa.LIZJ = "";
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:78:0x014a A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // com.bytedance.common.jato.gc.GCListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onGCEnd(int r24, int r25, int r26, long r27, boolean r29, long r30, long r32, long r34, long r36, long r38) {
                /*
                    Method dump skipped, instructions count: 441
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1262380iqX.onGCEnd(int, int, int, long, boolean, long, long, long, long, long):void");
            }
        });
    }
}
