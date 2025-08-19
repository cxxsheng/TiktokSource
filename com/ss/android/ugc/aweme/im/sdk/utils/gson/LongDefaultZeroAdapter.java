package com.ss.android.ugc.aweme.im.sdk.utils.gson;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LongDefaultZeroAdapter implements JsonSerializer<Long>, JsonDeserializer<Long> {
    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(Long l, Type type, JsonSerializationContext jsonSerializationContext) {
        return new JsonPrimitive((Number) l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Long] */
    @Override // com.google.gson.JsonDeserializer
    public final Long deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        String str;
        ?? ValueOf = null;
        if (jsonElement == null) {
            return null;
        }
        try {
            ValueOf = Long.valueOf(jsonElement.getAsLong());
            return ValueOf;
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.gs.lon16", "des2", "java/lang/NumberFormatException", ProfileManager.VERSION);
            try {
                String asString = jsonElement.getAsString();
                Result.m1866constructorimpl(asString);
                str = asString;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.gs.lon16", "des2", "java/lang/Throwable", ProfileManager.VERSION);
                ?? CreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(CreateFailure);
                str = CreateFailure;
            }
            if (!Result.m1872isFailureimpl(str)) {
                ValueOf = str;
            }
            if (Intrinsics.areEqual((Object) ValueOf, "")) {
                return 0L;
            }
            throw e;
        }
    }
}
