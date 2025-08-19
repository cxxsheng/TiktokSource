package com.bytedance.kmp.aweme;

import X.C0EOM;
import X.C0EON;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ShopExtraStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJ = {null, new ArrayListSerializer(C0EON.LIZ), null, null};
    public final TagInfo LIZ;
    public final List<EcomCardSellPointsInfo> LIZIZ;
    public final String LIZJ;
    public final Long LIZLLL;

    public static final class Companion {
        public final KSerializer<ShopExtraStruct> serializer() {
            return C0EOM.LIZ;
        }
    }

    public ShopExtraStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public ShopExtraStruct(int i, TagInfo tagInfo, List list, String str, Long l) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EOM.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = tagInfo;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = l;
        }
    }
}
