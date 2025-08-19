package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C367610EMq;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class MusicPreviewInfo {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL = {null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0])};
    public final Long LIZ;
    public final Long LIZIZ;
    public final UrlModel LIZJ;

    public static final class Companion {
        public final KSerializer<MusicPreviewInfo> serializer() {
            return C367610EMq.LIZ;
        }
    }

    public MusicPreviewInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public MusicPreviewInfo(int i, Long l, Long l2, UrlModel urlModel) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367610EMq.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = urlModel;
        }
    }
}
