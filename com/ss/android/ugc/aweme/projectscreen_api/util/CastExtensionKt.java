package com.ss.android.ugc.aweme.projectscreen_api.util;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes17.dex */
public final class CastExtensionKt {
    public static final List<Integer> LIZ(JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        ArrayList arrayList = new ArrayList();
        ALambdaS885S0100000_1 aLambdaS885S0100000_1 = new ALambdaS885S0100000_1(arrayList, (List<Long>) 253);
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            aLambdaS885S0100000_1.invoke(Integer.valueOf(jSONArray.optInt(i, -1)));
        }
        return arrayList;
    }

    public static final List<String> LIZIZ(JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        ArrayList arrayList = new ArrayList();
        ALambdaS907S0100000_23 aLambdaS907S0100000_23 = new ALambdaS907S0100000_23((List) arrayList, (List<String>) 455);
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String strOptString = jSONArray.optString(i);
            if (strOptString != null) {
                aLambdaS907S0100000_23.invoke(strOptString);
            }
        }
        return arrayList;
    }
}
