package com.bytedance.kmp.aweme;

import X.C0EIS;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class BtnUnitV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII = {null, null, null, null, null, null, new ArrayListSerializer(StringSerializer.INSTANCE)};
    public final BtnTextInfoV2 LIZ;
    public final BtnIconInfoV2 LIZIZ;
    public final Integer LIZJ;
    public final BtnActionInfoV2 LIZLLL;
    public final BtnContainerStyleV2 LJ;
    public final Integer LJFF;
    public final List<String> LJI;

    public static final class Companion {
        public final KSerializer<BtnUnitV2> serializer() {
            return C0EIS.LIZ;
        }
    }

    public BtnUnitV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    public BtnUnitV2(int i, BtnTextInfoV2 btnTextInfoV2, BtnIconInfoV2 btnIconInfoV2, Integer num, BtnActionInfoV2 btnActionInfoV2, BtnContainerStyleV2 btnContainerStyleV2, Integer num2, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EIS.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = btnTextInfoV2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = btnIconInfoV2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = btnActionInfoV2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = btnContainerStyleV2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = num2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = list;
        }
    }
}
