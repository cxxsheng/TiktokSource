package com.bytedance.kmp.aweme;

import X.C368040EOh;
import X.C368050EOi;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AwemeV1InspirationCategoryDetailResponse {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJFF = {null, null, new ArrayListSerializer(C368050EOi.LIZ), null, null};
    public final Integer LIZ;
    public final String LIZIZ;
    public final List<MaterialDetail> LIZJ;
    public final Integer LIZLLL;
    public final Boolean LJ;

    public static final class Companion {
        public final KSerializer<AwemeV1InspirationCategoryDetailResponse> serializer() {
            return C368040EOh.LIZ;
        }
    }

    public AwemeV1InspirationCategoryDetailResponse() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public AwemeV1InspirationCategoryDetailResponse(int i, Integer num, String str, List list, Integer num2, Boolean bool) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368040EOh.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = list;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = num2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = bool;
        }
    }
}
