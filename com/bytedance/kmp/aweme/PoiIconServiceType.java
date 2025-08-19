package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C364730EBo;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PoiIconServiceType {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL = {null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0]), null};
    public final Integer LIZ;
    public final UrlModel LIZIZ;
    public final Integer LIZJ;

    public static final class Companion {
        public final KSerializer<PoiIconServiceType> serializer() {
            return C364730EBo.LIZ;
        }
    }

    public PoiIconServiceType() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public PoiIconServiceType(int i, UrlModel urlModel, Integer num, Integer num2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364730EBo.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = urlModel;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num2;
        }
    }
}
