package com.bytedance.kmp.aweme;

import X.C0EH6;
import X.C2394331IhQ;
import X.C958010avc;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LabelDataV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII = {null, new ArrayListSerializer(C958010avc.LIZ), null, new ArrayListSerializer(C2394331IhQ.LIZ), null, null, null};
    public final LabelCommentStructV2 LIZ;
    public final List<UserStructV2> LIZIZ;
    public final String LIZJ;
    public final List<CommentStructV2> LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final TabGuideLabelInfoV2 LJI;

    public static final class Companion {
        public final KSerializer<LabelDataV2> serializer() {
            return C0EH6.LIZ;
        }
    }

    public LabelDataV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    public LabelDataV2(int i, LabelCommentStructV2 labelCommentStructV2, List list, String str, List list2, String str2, String str3, TabGuideLabelInfoV2 tabGuideLabelInfoV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EH6.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = labelCommentStructV2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = list2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str3;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = tabGuideLabelInfoV2;
        }
    }
}
