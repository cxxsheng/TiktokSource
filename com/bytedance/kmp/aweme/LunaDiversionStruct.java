package com.bytedance.kmp.aweme;

import X.C367220ELd;
import X.C368480EPz;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LunaDiversionStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL = {null, new ArrayListSerializer(C367220ELd.LIZ), null};
    public final String LIZ;
    public final List<LunaDiversionBtnStruct> LIZIZ;
    public final String LIZJ;

    public static final class Companion {
        public final KSerializer<LunaDiversionStruct> serializer() {
            return C368480EPz.LIZ;
        }
    }

    public LunaDiversionStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public LunaDiversionStruct(int i, String str, String str2, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368480EPz.LIZIZ);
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
    }
}
