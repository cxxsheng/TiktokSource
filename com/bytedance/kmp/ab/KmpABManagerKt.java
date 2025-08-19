package com.bytedance.kmp.ab;

import X.C384780Ew5;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonKt;

/* loaded from: classes54.dex */
public final class KmpABManagerKt {
    public static final Json LIZ = JsonKt.Json$default(null, AFLambdaS360S0000000_8.get$arr$(136), 1, null);

    public static final Object LIZ(C384780Ew5 c384780Ew5, String key, KClass clazz, Object obj) {
        Intrinsics.checkNotNullParameter(c384780Ew5, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (!c384780Ew5.contains(key)) {
            return obj;
        }
        Json json = LIZ;
        KSerializer kSerializerSerializer = SerializersKt.serializer(clazz);
        String strLIZJ = c384780Ew5.LIZJ(key, null);
        Intrinsics.checkNotNull(strLIZJ);
        return json.decodeFromString(kSerializerSerializer, strLIZJ);
    }
}
