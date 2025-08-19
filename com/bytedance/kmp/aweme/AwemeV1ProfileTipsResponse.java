package com.bytedance.kmp.aweme;

import X.C0EPN;
import X.C0EPO;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AwemeV1ProfileTipsResponse {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJFF = {new ArrayListSerializer(C0EPO.LIZ), null, null, null, null};
    public final List<Tip> LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final Long LIZLLL;
    public final String LJ;

    public static final class Companion {
        public final KSerializer<AwemeV1ProfileTipsResponse> serializer() {
            return C0EPN.LIZ;
        }
    }

    public AwemeV1ProfileTipsResponse() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public AwemeV1ProfileTipsResponse(int i, List list, Integer num, String str, Long l, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EPN.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = l;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str2;
        }
    }
}
