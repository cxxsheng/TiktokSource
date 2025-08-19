package com.bytedance.kmp.aweme;

import X.C0ENQ;
import X.C0ENR;
import X.C0EPC;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SongStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJI = {null, null, null, new ArrayListSerializer(C0EPC.LIZ), null, new ArrayListSerializer(C0ENR.LIZ)};
    public final Long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final List<MusicArtistStructV2> LIZLLL;
    public final ChorusStructV2 LJ;
    public final List<ChorusStructV3> LJFF;

    public static final class Companion {
        public final KSerializer<SongStructV2> serializer() {
            return C0ENQ.LIZ;
        }
    }

    public SongStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    public SongStructV2(int i, Long l, String str, String str2, List list, ChorusStructV2 chorusStructV2, List list2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ENQ.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = list;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = chorusStructV2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = list2;
        }
    }
}
