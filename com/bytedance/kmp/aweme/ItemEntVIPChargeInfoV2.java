package com.bytedance.kmp.aweme;

import X.C0ECC;
import X.C0EEH;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ItemEntVIPChargeInfoV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZIZ = {new ArrayListSerializer(C0ECC.LIZ)};
    public final List<ItemEntVIPConfigV2> LIZ;

    public static final class Companion {
        public final KSerializer<ItemEntVIPChargeInfoV2> serializer() {
            return C0EEH.LIZ;
        }
    }

    public ItemEntVIPChargeInfoV2() {
        this.LIZ = null;
    }

    public ItemEntVIPChargeInfoV2(int i, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EEH.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
    }
}
