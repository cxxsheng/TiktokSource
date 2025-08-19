package com.bytedance.kmp.aweme;

import X.C0EEF;
import X.C364860ECb;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CommonBtnStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZIZ = {new ArrayListSerializer(C364860ECb.LIZ)};
    public final List<CommonBtnInfoStructV2> LIZ;

    public static final class Companion {
        public final KSerializer<CommonBtnStructV2> serializer() {
            return C0EEF.LIZ;
        }
    }

    public CommonBtnStructV2() {
        this.LIZ = null;
    }

    public CommonBtnStructV2(int i, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EEF.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
    }
}
