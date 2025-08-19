package com.ss.android.ugc.aweme;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SafeJsonDeserializer<T> implements JsonDeserializer<T> {
    public final T LIZ;

    public SafeJsonDeserializer(T t2) {
        this.LIZ = t2;
    }

    @Override // com.google.gson.JsonDeserializer
    public final T deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return (T) context.deserialize(json, typeOfT);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.SafeJsonDeserializer", "des2", "java/lang/Throwable", ProfileManager.VERSION);
            return this.LIZ;
        }
    }
}
