package com.bytedance.kmp.aweme;

import X.C0EA5;
import X.C0EBN;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LinkMatchStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJFF = {null, null, new ArrayListSerializer(C0EBN.LIZ), null, null};
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final List<MatchInfoStructV2> LIZJ;
    public final CaptionInfoStructV2 LIZLLL;
    public final CaptionAnchorStructV2 LJ;

    public static final class Companion {
        public final KSerializer<LinkMatchStructV2> serializer() {
            return C0EA5.LIZ;
        }
    }

    public LinkMatchStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public LinkMatchStructV2(int i, Integer num, Integer num2, List list, CaptionInfoStructV2 captionInfoStructV2, CaptionAnchorStructV2 captionAnchorStructV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EA5.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = list;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = captionInfoStructV2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = captionAnchorStructV2;
        }
    }
}
