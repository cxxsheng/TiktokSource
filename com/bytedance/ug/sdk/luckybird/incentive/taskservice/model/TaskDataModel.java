package com.bytedance.ug.sdk.luckybird.incentive.taskservice.model;

import X.C1134360fW3;
import X.C1137200fad;
import X.C1137210fae;
import X.C1137290fam;
import X.C782880Ugd;
import X.InterfaceC1137420faz;
import X.InterfaceC1137490fb6;
import X.InterfaceC782870Ugc;
import android.widget.RemoteViews;
import com.bytedance.ug.sdk.luckybird.atomicservice.LuckyUserStateName;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS438S0000000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class TaskDataModel {
    public static final ConcurrentHashMap<SourceType, InterfaceC1137420faz> LIZ = new ConcurrentHashMap<>();
    public static final CopyOnWriteArrayList<InterfaceC1137490fb6> LIZIZ = new CopyOnWriteArrayList<>();
    public static final CopyOnWriteArrayList<InterfaceC1137420faz> LIZJ = new CopyOnWriteArrayList<>();

    static {
        InterfaceC782870Ugc interfaceC782870UgcLIZIZ;
        C1137200fad c1137200fad = C1137210fae.LIZIZ;
        if (c1137200fad != null && (interfaceC782870UgcLIZIZ = c1137200fad.LIZIZ()) != null) {
            interfaceC782870UgcLIZIZ.LIZJ(LuckyUserStateName.LOGIN, AFLambdaS438S0000000_25.get$arr$(3));
        }
    }

    public static void LIZIZ() {
        C1134360fW3 c1134360fW3 = C1134360fW3.LIZ;
        SourceType sourceType = SourceType.COLD_START;
        if (sourceType != null) {
            LIZ.put(sourceType, c1134360fW3);
        }
        c1134360fW3.LIZ(sourceType.name(), AFLambdaS383S0000000_25.get$arr$(221));
        LuckyUserStateName luckyUserStateName = LuckyUserStateName.LOGIN;
        if (luckyUserStateName != null && C782880Ugd.LIZ[luckyUserStateName.ordinal()] == 1) {
            LIZJ.add(c1134360fW3);
        }
    }

    public static void LIZ(C1137290fam c1137290fam) {
        Iterator<InterfaceC1137490fb6> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(c1137290fam);
        }
    }

    public static void LJ(Object obj, InterfaceC1137420faz interfaceC1137420faz) {
        if (interfaceC1137420faz != null) {
            interfaceC1137420faz.updatePendantData(obj, AFLambdaS383S0000000_25.get$arr$(223));
        }
    }

    public static void LIZJ(SourceType sourceType, String from) {
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(from, "from");
        InterfaceC1137420faz interfaceC1137420faz = LIZ.get(sourceType);
        if (interfaceC1137420faz != null) {
            interfaceC1137420faz.LIZ(from, AFLambdaS383S0000000_25.get$arr$(222));
        }
    }

    public static void LIZLLL(SourceType sourceType, JsonObject requestInfo, Function1 onDataReceived) {
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(requestInfo, "requestInfo");
        Intrinsics.checkNotNullParameter(onDataReceived, "onDataReceived");
        InterfaceC1137420faz interfaceC1137420faz = LIZ.get(sourceType);
        if (interfaceC1137420faz != null) {
            interfaceC1137420faz.LIZIZ(requestInfo, new ALambdaS909S0100000_25(onDataReceived, (Function1<? super RemoteViews, Unit>) 35));
        }
    }
}
