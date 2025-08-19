package com.bytedance.locallife.tempo2.pipeline.task;

import X.C1869680ye3;
import X.C1869690ye4;
import X.C1869700ye5;
import X.C1874110ylC;
import X.InterfaceC1869520ydn;
import X.InterfaceC1869560ydr;
import android.util.Pair;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.UpdateSource;
import com.bytedance.locallife.tempo2.basic.UpdateType;
import com.bytedance.locallife.tempo2.log.LogMonitor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class BuildVMTaskKt {
    public static final List<C1869690ye4> LIZJ(TempoTemplateCard tempoTemplateCard, TempoTemplateCard currentCard) {
        ConcurrentHashMap<String, C1869700ye5> concurrentHashMap;
        C1869700ye5 c1869700ye5;
        Intrinsics.checkNotNullParameter(currentCard, "currentCard");
        ArrayList arrayList = new ArrayList();
        ConcurrentHashMap<String, C1869700ye5> concurrentHashMap2 = currentCard.LJFF;
        if (tempoTemplateCard != null) {
            concurrentHashMap = tempoTemplateCard.LJFF;
        } else {
            concurrentHashMap = null;
        }
        for (Map.Entry<String, C1869700ye5> entry : concurrentHashMap2.entrySet()) {
            String key = entry.getKey();
            C1869700ye5 value = entry.getValue();
            if (concurrentHashMap != null && (c1869700ye5 = concurrentHashMap.get(key)) != null) {
                if (!Intrinsics.areEqual(c1869700ye5.LIZJ, value.LIZJ)) {
                    arrayList.add(new C1869690ye4(UpdateType.UPDATE_DATA_AND_PROPS, key, value.LIZ, c1869700ye5.LIZJ, c1869700ye5.LIZLLL, value.LIZJ, value.LIZLLL));
                } else if (!Intrinsics.areEqual(c1869700ye5.LIZLLL, value.LIZLLL)) {
                    arrayList.add(new C1869690ye4(UpdateType.UPDATE_DATA, key, value.LIZ, c1869700ye5.LIZJ, c1869700ye5.LIZLLL, value.LIZJ, value.LIZLLL));
                }
            } else {
                arrayList.add(new C1869690ye4(UpdateType.ADD, key, value.LIZ, null, null, value.LIZJ, value.LIZLLL));
            }
        }
        if (concurrentHashMap != null) {
            for (Map.Entry<String, C1869700ye5> entry2 : concurrentHashMap.entrySet()) {
                String key2 = entry2.getKey();
                C1869700ye5 c1869700ye52 = concurrentHashMap2.get(key2);
                C1869700ye5 value2 = entry2.getValue();
                if (c1869700ye52 == null) {
                    arrayList.add(new C1869690ye4(UpdateType.DELETE, key2, value2.LIZ, null, null, null, null));
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.Map LIZIZ(java.lang.String r4, boolean r5, java.util.Map r6, java.util.Map r7, java.util.Map r8) {
        /*
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            java.lang.String r0 = "containerID"
            r3.put(r0, r4)
            if (r5 != 0) goto Le
            if (r6 == 0) goto L15
        Le:
            java.lang.String r0 = "data"
            r3.put(r0, r6)
            if (r5 != 0) goto L17
        L15:
            if (r7 == 0) goto L1e
        L17:
            java.lang.String r0 = "props"
            r3.put(r0, r7)
            if (r5 != 0) goto L20
        L1e:
            if (r8 == 0) goto L37
        L20:
            java.lang.String r2 = "__globalProps"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r8)
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r0)
            java.lang.String r0 = "lynx"
            r3.put(r0, r1)
            r3.put(r2, r8)
            java.lang.String r0 = "globalProps"
            r3.put(r0, r8)
        L37:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.pipeline.task.BuildVMTaskKt.LIZIZ(java.lang.String, boolean, java.util.Map, java.util.Map, java.util.Map):java.util.Map");
    }

    public static final void LIZ(final TempoTemplateCard templateCard, List<C1869690ye4> tempoUpdateActions, UpdateSource updateSource, final TempoView tempoView, final InterfaceC1869520ydn interfaceC1869520ydn) {
        C1869690ye4 c1869690ye4;
        Map<String, Object> map;
        UpdateType updateType;
        Intrinsics.checkNotNullParameter(templateCard, "templateCard");
        Intrinsics.checkNotNullParameter(tempoUpdateActions, "tempoUpdateActions");
        Intrinsics.checkNotNullParameter(updateSource, "updateSource");
        Intrinsics.checkNotNullParameter(tempoView, "tempoView");
        final List listLIZ = C1869680ye3.LIZ(tempoUpdateActions, updateSource);
        ArrayList arrayList = new ArrayList();
        for (Object obj : tempoUpdateActions) {
            C1869690ye4 c1869690ye42 = (C1869690ye4) obj;
            if (Intrinsics.areEqual(c1869690ye42.LIZIZ, "main") && ((updateType = c1869690ye42.LIZ) == UpdateType.UPDATE_DATA || updateType == UpdateType.UPDATE_DATA_AND_PROPS)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            c1869690ye4 = null;
        } else {
            c1869690ye4 = (C1869690ye4) arrayList.get(0);
        }
        String containerID = tempoView.getContainerID();
        if (c1869690ye4 != null) {
            map = c1869690ye4.LJI;
        } else {
            map = null;
        }
        tempoView.getVmRuntime().LIZJ(LIZIZ(containerID, false, map, null, templateCard.LJI), new InterfaceC1869560ydr() { // from class: com.bytedance.locallife.tempo2.pipeline.task.BuildVMTaskKt$callLifeCycleMethodInVM$1
            @Override // X.InterfaceC1869560ydr
            public final void LIZ(Throwable th) {
                if (th == null) {
                    List<C1874110ylC> list = listLIZ;
                    if (list != null && !list.isEmpty()) {
                        tempoView.getVmRuntime().LJI(listLIZ, new ALambdaS921S0100000_37(interfaceC1869520ydn, 280));
                        return;
                    }
                    InterfaceC1869520ydn interfaceC1869520ydn2 = interfaceC1869520ydn;
                    if (interfaceC1869520ydn2 == null) {
                        return;
                    }
                    interfaceC1869520ydn2.LIZ(null);
                    return;
                }
                InterfaceC1869520ydn interfaceC1869520ydn3 = interfaceC1869520ydn;
                if (interfaceC1869520ydn3 != null) {
                    interfaceC1869520ydn3.LIZ(th);
                }
                LogMonitor logMonitor = templateCard.LIZJ.LJIIIIZZ;
                String localizedMessage = th.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "unknown error";
                }
                logMonitor.logVMError(-700, localizedMessage, new Pair[0]);
            }
        });
    }
}
