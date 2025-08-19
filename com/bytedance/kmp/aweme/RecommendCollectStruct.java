package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0EBS;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.UInt;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class RecommendCollectStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL = {null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0])};
    public final UInt LIZ;
    public final String LIZIZ;
    public final UrlModel LIZJ;

    public static final class Companion {
        public final KSerializer<RecommendCollectStruct> serializer() {
            return C0EBS.LIZ;
        }
    }

    public RecommendCollectStruct(int i, UInt uInt, String str, UrlModel urlModel) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EBS.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = uInt;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = urlModel;
        }
    }
}
