package com.bytedance.kmp.aweme;

import X.C0E8O;
import X.C364600EBb;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AwemeAnchorListStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJ = {new ArrayListSerializer(C0E8O.LIZ), null, null, null};
    public final List<AwemeAnchorsInfoStructV2> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public static final class Companion {
        public final KSerializer<AwemeAnchorListStructV2> serializer() {
            return C364600EBb.LIZ;
        }
    }

    public AwemeAnchorListStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public AwemeAnchorListStructV2(int i, String str, String str2, String str3, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364600EBb.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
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
            this.LIZLLL = str3;
        }
    }
}
