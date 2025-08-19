package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C365000ECp;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LabelImageInfoV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0]), null};
    public final UrlModel LIZ;
    public final LabelImageStyleV2 LIZIZ;

    public static final class Companion {
        public final KSerializer<LabelImageInfoV2> serializer() {
            return C365000ECp.LIZ;
        }
    }

    public LabelImageInfoV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public LabelImageInfoV2(int i, UrlModel urlModel, LabelImageStyleV2 labelImageStyleV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365000ECp.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = urlModel;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = labelImageStyleV2;
        }
    }
}
