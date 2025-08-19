package com.bytedance.kmp.aweme;

import X.C0E9G;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class AwemeStarAtlasStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJI;
    public final Integer LIZ;
    public final StarAtlasLinkStructV2 LIZIZ;
    public final String LIZJ;
    public final StarAtlasLiveInfoForBarStructV2 LIZLLL;
    public final List<String> LJ;
    public final List<String> LJFF;

    public static final class Companion {
        public final KSerializer<AwemeStarAtlasStructV2> serializer() {
            return C0E9G.LIZ;
        }
    }

    public AwemeStarAtlasStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    static {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        LJI = new KSerializer[]{null, null, null, null, new ArrayListSerializer(stringSerializer), new ArrayListSerializer(stringSerializer)};
    }

    public AwemeStarAtlasStructV2(int i, Integer num, StarAtlasLinkStructV2 starAtlasLinkStructV2, String str, StarAtlasLiveInfoForBarStructV2 starAtlasLiveInfoForBarStructV2, List list, List list2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E9G.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = starAtlasLinkStructV2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = starAtlasLiveInfoForBarStructV2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = list;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = list2;
        }
    }
}
