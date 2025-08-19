package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C365200EDj;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AnchorIconInfoV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZIZ = {new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0])};
    public final UrlModel LIZ;

    public static final class Companion {
        public final KSerializer<AnchorIconInfoV2> serializer() {
            return C365200EDj.LIZ;
        }
    }

    public AnchorIconInfoV2() {
        this.LIZ = null;
    }

    public AnchorIconInfoV2(int i, UrlModel urlModel) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365200EDj.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = urlModel;
        }
    }
}
