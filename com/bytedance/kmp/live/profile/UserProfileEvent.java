package com.bytedance.kmp.live.profile;

import X.C958500awP;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes17.dex */
public final class UserProfileEvent {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJ;
    public String LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public Map<String, String> LIZLLL;

    public static final class Companion {
        public final KSerializer<UserProfileEvent> serializer() {
            return C958500awP.LIZ;
        }
    }

    static {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        LJ = new KSerializer[]{null, null, null, new LinkedHashMapSerializer(stringSerializer, BuiltinSerializersKt.getNullable(stringSerializer))};
    }

    public UserProfileEvent(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.LIZIZ = userId;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public UserProfileEvent(int i, String str, String str2, String str3, Map map) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C958500awP.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = map;
        }
    }
}
