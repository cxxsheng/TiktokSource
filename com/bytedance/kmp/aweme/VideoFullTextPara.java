package com.bytedance.kmp.aweme;

import X.C0EB7;
import X.C364380EAf;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class VideoFullTextPara {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJ = {new ArrayListSerializer(C0EB7.LIZ), null, null, null};
    public final List<VideoFullTextSent> LIZ;
    public final Long LIZIZ;
    public final Long LIZJ;
    public final String LIZLLL;

    public static final class Companion {
        public final KSerializer<VideoFullTextPara> serializer() {
            return C364380EAf.LIZ;
        }
    }

    public VideoFullTextPara() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public VideoFullTextPara(int i, List list, Long l, Long l2, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364380EAf.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = l2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str;
        }
    }
}
