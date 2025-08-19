package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0EAR;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AnchorPanelActionStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL = {new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0]), null, null};
    public final UrlModel LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;

    public static final class Companion {
        public final KSerializer<AnchorPanelActionStructV2> serializer() {
            return C0EAR.LIZ;
        }
    }

    public AnchorPanelActionStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public AnchorPanelActionStructV2(int i, UrlModel urlModel, Integer num, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EAR.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = urlModel;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num;
        }
    }
}
