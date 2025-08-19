package com.ss.android.ugc.aweme.goldbooster.manager;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public final class RecommendTaskManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(480));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(479));

    public static String LIZ(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Lazy lazy = LIZ;
        if (!((List) lazy.getValue()).isEmpty() && !((List) LIZIZ.getValue()).isEmpty()) {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (Object obj : (List) lazy.getValue()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                sb.append((String) obj);
                Lazy lazy2 = LIZIZ;
                if (i < ((List) lazy2.getValue()).size()) {
                    sb.append(data.optString((String) ((List) lazy2.getValue()).get(i)));
                }
                i = i2;
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return "";
    }

    public static void LIZIZ(String taskTips) {
        Intrinsics.checkNotNullParameter(taskTips, "taskTips");
        ((List) LIZ.getValue()).clear();
        ((List) LIZIZ.getValue()).clear();
        int i = 0;
        int i2 = 0;
        int i3 = -1;
        int i4 = 0;
        while (i < taskTips.length()) {
            char cCharAt = taskTips.charAt(i);
            int i5 = i2 + 1;
            if (cCharAt == '{') {
                List list = (List) LIZ.getValue();
                String strSubstring = taskTips.substring(i4, i2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                list.add(strSubstring);
                i3 = i2;
            } else if (cCharAt == '}') {
                List list2 = (List) LIZIZ.getValue();
                String strSubstring2 = taskTips.substring(i3 + 1, i2);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                list2.add(strSubstring2);
                i4 = i5;
            }
            i++;
            i2 = i5;
        }
        if (i4 != taskTips.length()) {
            List list3 = (List) LIZ.getValue();
            String strSubstring3 = taskTips.substring(i4);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            list3.add(strSubstring3);
        }
    }
}
