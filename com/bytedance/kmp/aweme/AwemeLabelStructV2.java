package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0EC5;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AwemeLabelStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0]), null};
    public final UrlModel LIZ;
    public final Integer LIZIZ;

    public static final class Companion {
        public final KSerializer<AwemeLabelStructV2> serializer() {
            return C0EC5.LIZ;
        }
    }

    public AwemeLabelStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public AwemeLabelStructV2(int i, UrlModel urlModel, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EC5.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = urlModel;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
    }
}
