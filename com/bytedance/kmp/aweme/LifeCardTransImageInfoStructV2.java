package com.bytedance.kmp.aweme;

import X.C0EJC;
import X.C0EJD;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LifeCardTransImageInfoStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII = {null, new ArrayListSerializer(C0EJC.LIZ), null, null, null, null, null};
    public final LifeCardImagePoiInfoV2 LIZ;
    public final List<LifeCardImageTabInfoV2> LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final LifeCardSpuInfoV2 LJFF;
    public final String LJI;

    public static final class Companion {
        public final KSerializer<LifeCardTransImageInfoStructV2> serializer() {
            return C0EJD.LIZ;
        }
    }

    public LifeCardTransImageInfoStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    public LifeCardTransImageInfoStructV2(int i, LifeCardImagePoiInfoV2 lifeCardImagePoiInfoV2, List list, Integer num, String str, String str2, LifeCardSpuInfoV2 lifeCardSpuInfoV2, String str3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EJD.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = lifeCardImagePoiInfoV2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = lifeCardSpuInfoV2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str3;
        }
    }
}
