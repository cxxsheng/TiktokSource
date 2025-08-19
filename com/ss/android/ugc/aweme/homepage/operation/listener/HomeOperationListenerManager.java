package com.ss.android.ugc.aweme.homepage.operation.listener;

import X.C561530LtU;
import X.C561590Lta;
import X.InterfaceC561550LtW;
import X.InterfaceC807002yn;
import android.os.Build;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class HomeOperationListenerManager {
    public static final C561530LtU LIZ = new C561530LtU();

    public static C561530LtU LIZ(Map map, String str, C561530LtU c561530LtU) {
        if (Build.VERSION.SDK_INT >= 24) {
            final ALambdaS897S0100000_13 aLambdaS897S0100000_13 = new ALambdaS897S0100000_13(c561530LtU, 184);
            Object objComputeIfAbsent = ((ConcurrentHashMap) map).computeIfAbsent(str, new Function(aLambdaS897S0100000_13) { // from class: X.0LtY
                public final /* synthetic */ Function1 LIZ;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS897S0100000_13, "function");
                    this.LIZ = aLambdaS897S0100000_13;
                }

                @Override // java.util.function.Function
                public final /* synthetic */ Object apply(Object obj) {
                    return this.LIZ.invoke(obj);
                }
            });
            Intrinsics.checkNotNull(objComputeIfAbsent);
            return (C561530LtU) objComputeIfAbsent;
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
        C561530LtU c561530LtU2 = (C561530LtU) concurrentHashMap.get(str);
        if (c561530LtU2 == null) {
            concurrentHashMap.put(str, c561530LtU);
            return c561530LtU;
        }
        return c561530LtU2;
    }

    public static void LIZIZ(C561530LtU c561530LtU, InterfaceC807002yn fullConfig, JsonElement jsonElement) {
        InterfaceC807002yn interfaceC807002yn;
        c561530LtU.getClass();
        Intrinsics.checkNotNullParameter(fullConfig, "fullConfig");
        if (!c561530LtU.LIZJ.isEmpty() && !Intrinsics.areEqual(c561530LtU.LIZ, jsonElement)) {
            Iterator<InterfaceC561550LtW> it = c561530LtU.LIZJ.iterator();
            while (it.hasNext()) {
                InterfaceC561550LtW next = it.next();
                if (!(fullConfig instanceof C561590Lta)) {
                    interfaceC807002yn = fullConfig;
                } else {
                    interfaceC807002yn = null;
                }
                next.LIZ(interfaceC807002yn);
            }
            c561530LtU.LIZ = jsonElement;
        }
        if (jsonElement != null && jsonElement.isJsonObject()) {
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            for (Map.Entry<String, C561530LtU> entry : c561530LtU.LIZIZ.entrySet()) {
                LIZIZ(entry.getValue(), fullConfig, asJsonObject.get(entry.getKey()));
            }
        }
    }
}
