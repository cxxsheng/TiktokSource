package com.bytedance.kmp.aweme;

import X.C368130EOq;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AwemeV1StickerDetailResponse {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJI = {null, null, new ArrayListSerializer(NewFaceStickerStructV2$$serializer.LIZ), null, null, null};
    public final Integer LIZ;
    public final String LIZIZ;
    public final List<NewFaceStickerStructV2> LIZJ;
    public final Integer LIZLLL;
    public final LogPbStructV2 LJ;
    public final ExtraStructV2 LJFF;

    public static final class Companion {
        public final KSerializer<AwemeV1StickerDetailResponse> serializer() {
            return C368130EOq.LIZ;
        }
    }

    public AwemeV1StickerDetailResponse() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    public AwemeV1StickerDetailResponse(int i, Integer num, String str, List list, Integer num2, LogPbStructV2 logPbStructV2, ExtraStructV2 extraStructV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368130EOq.LIZIZ);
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
            this.LJ = logPbStructV2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = extraStructV2;
        }
    }
}
