package com.bytedance.kmp.aweme;

import X.C0EPU;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PoiRankStruct {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final PoiRankTag LIZIZ;
    public final PoiRankCoverBox LIZJ;
    public final PoiRankMeta LIZLLL;

    public static final class Companion {
        public final KSerializer<PoiRankStruct> serializer() {
            return C0EPU.LIZ;
        }
    }

    public PoiRankStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public PoiRankStruct(int i, Integer num, PoiRankTag poiRankTag, PoiRankCoverBox poiRankCoverBox, PoiRankMeta poiRankMeta) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EPU.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = poiRankTag;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = poiRankCoverBox;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = poiRankMeta;
        }
    }
}
