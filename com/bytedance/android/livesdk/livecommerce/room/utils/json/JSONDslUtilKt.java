package com.bytedance.android.livesdk.livecommerce.room.utils.json;

import X.AnonymousClass0334;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS164S1100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class JSONDslUtilKt {
    public static final JSONObject LIZ(AnonymousClass0334... envPair) {
        Intrinsics.checkNotNullParameter(envPair, "envPair");
        JSONObject jSONObject = new JSONObject();
        for (AnonymousClass0334 anonymousClass0334 : envPair) {
            anonymousClass0334.getClass();
            anonymousClass0334.LIZ.invoke(jSONObject);
        }
        return jSONObject;
    }

    public static final AnonymousClass0334 LIZIZ(final int i, final String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new AnonymousClass0334(new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.room.utils.json.JSONDslUtilKt$objto$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) throws JSONException {
                JSONObject JSONObjectEnvPair = jSONObject;
                Intrinsics.checkNotNullParameter(JSONObjectEnvPair, "$this$JSONObjectEnvPair");
                JSONObjectEnvPair.put(str, i);
                return Unit.INSTANCE;
            }
        });
    }

    public static final AnonymousClass0334 LJ(final String str, final boolean z) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new AnonymousClass0334(new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.room.utils.json.JSONDslUtilKt$objto$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) throws JSONException {
                JSONObject JSONObjectEnvPair = jSONObject;
                Intrinsics.checkNotNullParameter(JSONObjectEnvPair, "$this$JSONObjectEnvPair");
                JSONObjectEnvPair.put(str, z);
                return Unit.INSTANCE;
            }
        });
    }

    public static final AnonymousClass0334 LIZJ(final String str, final String value) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        return new AnonymousClass0334(new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.room.utils.json.JSONDslUtilKt$objto$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) throws JSONException {
                JSONObject JSONObjectEnvPair = jSONObject;
                Intrinsics.checkNotNullParameter(JSONObjectEnvPair, "$this$JSONObjectEnvPair");
                JSONObjectEnvPair.put(str, value);
                return Unit.INSTANCE;
            }
        });
    }

    public static final AnonymousClass0334 LIZLLL(String str, JSONObject value) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        return new AnonymousClass0334(new ALambdaS164S1100000_39(str, value, 11));
    }
}
