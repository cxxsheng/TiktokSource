package com.bytedance.kmp.aweme;

import X.C0EGS;
import X.C366240EHj;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AvailableLocationInfo {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJFF = {null, new ArrayListSerializer(C0EGS.LIZ), null, null, null};
    public final String LIZ;
    public final List<LifeVideoText> LIZIZ;
    public final Boolean LIZJ;
    public final JumpPageInfo LIZLLL;
    public final String LJ;

    public static final class Companion {
        public final KSerializer<AvailableLocationInfo> serializer() {
            return C366240EHj.LIZ;
        }
    }

    public AvailableLocationInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public AvailableLocationInfo(int i, String str, List list, Boolean bool, JumpPageInfo jumpPageInfo, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366240EHj.LIZIZ);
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
            this.LIZJ = bool;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = jumpPageInfo;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str2;
        }
    }
}
