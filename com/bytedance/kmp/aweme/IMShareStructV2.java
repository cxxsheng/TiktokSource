package com.bytedance.kmp.aweme;

import X.C0EBZ;
import X.C0EDV;
import X.C364290E9w;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class IMShareStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJ = {new ArrayListSerializer(C364290E9w.LIZ), null, new ArrayListSerializer(C0EDV.LIZ), null};
    public final List<IMShareRecordStructV2> LIZ;
    public final Boolean LIZIZ;
    public final List<IMSmartEmojiStructV2> LIZJ;
    public final String LIZLLL;

    public static final class Companion {
        public final KSerializer<IMShareStructV2> serializer() {
            return C0EBZ.LIZ;
        }
    }

    public IMShareStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public IMShareStructV2(int i, List list, Boolean bool, List list2, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EBZ.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = bool;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = list2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str;
        }
    }
}
