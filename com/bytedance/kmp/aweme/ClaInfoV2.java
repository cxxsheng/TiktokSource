package com.bytedance.kmp.aweme;

import X.C365230EDm;
import X.C367400ELv;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ClaInfoV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {new ArrayListSerializer(C367400ELv.LIZ), null};
    public final List<SubtitleItemV2> LIZ;
    public final OriginalLanguageInfoV2 LIZIZ;

    public static final class Companion {
        public final KSerializer<ClaInfoV2> serializer() {
            return C365230EDm.LIZ;
        }
    }

    public ClaInfoV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public ClaInfoV2(int i, List list, OriginalLanguageInfoV2 originalLanguageInfoV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365230EDm.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = originalLanguageInfoV2;
        }
    }
}
