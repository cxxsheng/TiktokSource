package com.bytedance.android.shopping.utils;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class GalleryEventUtil {
    public static Function2<? super Integer, ? super String, Unit> LIZ;

    public static void LIZ(final Function1 ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        LIZ = new Function2<Integer, String, Unit>() { // from class: com.bytedance.android.shopping.utils.GalleryEventUtil$bind$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) throws JSONException {
                int iIntValue = num.intValue();
                String type = str;
                Intrinsics.checkNotNullParameter(type, "type");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", type);
                jSONObject.put("position", iIntValue);
                ability.invoke(jSONObject);
                return Unit.INSTANCE;
            }
        };
    }

    public static void LIZIZ(int i, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Function2<? super Integer, ? super String, Unit> function2 = LIZ;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(i), type);
        }
    }
}
