package com.bytedance.kmp.aweme;

import X.C0EBA;
import X.C0EBR;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PoiDcardStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII = {null, new ArrayListSerializer(C0EBR.LIZ), null, null, null, null, null};
    public final String LIZ;
    public final List<PoiDcardLayerV2> LIZIZ;
    public final String LIZJ;
    public final PoiDcardControlStructV2 LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    public static final class Companion {
        public final KSerializer<PoiDcardStructV2> serializer() {
            return C0EBA.LIZ;
        }
    }

    public PoiDcardStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    public PoiDcardStructV2(int i, String str, List list, String str2, PoiDcardControlStructV2 poiDcardControlStructV2, String str3, String str4, String str5) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EBA.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = poiDcardControlStructV2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str3;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str4;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str5;
        }
    }
}
