package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C365340EDx;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class UserVirtualAnimAvatarStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ;
    public final UrlModel LIZ;
    public final UrlModel LIZIZ;

    public static final class Companion {
        public final KSerializer<UserVirtualAnimAvatarStructV2> serializer() {
            return C365340EDx.LIZ;
        }
    }

    public UserVirtualAnimAvatarStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    static {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UrlModel.class);
        C0E83 c0e83 = C0E83.LIZLLL;
        LIZJ = new KSerializer[]{new ContextualSerializer(orCreateKotlinClass, BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0])};
    }

    public UserVirtualAnimAvatarStructV2(int i, UrlModel urlModel, UrlModel urlModel2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365340EDx.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = urlModel;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = urlModel2;
        }
    }
}
