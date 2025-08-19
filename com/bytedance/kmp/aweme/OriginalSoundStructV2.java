package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C365300EDt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class OriginalSoundStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZIZ = {new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0])};
    public final UrlModel LIZ;

    public static final class Companion {
        public final KSerializer<OriginalSoundStructV2> serializer() {
            return C365300EDt.LIZ;
        }
    }

    public OriginalSoundStructV2() {
        this.LIZ = null;
    }

    public OriginalSoundStructV2(int i, UrlModel urlModel) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365300EDt.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = urlModel;
        }
    }
}
