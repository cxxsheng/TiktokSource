package com.bytedance.kmp.aweme;

import X.C364860ECb;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CommonBtnInfoStructV2 {
    public static final Companion Companion = new Companion();
    public final CommonBtnBasicInfoStructV2 LIZ;
    public final Long LIZIZ;

    public static final class Companion {
        public final KSerializer<CommonBtnInfoStructV2> serializer() {
            return C364860ECb.LIZ;
        }
    }

    public CommonBtnInfoStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public CommonBtnInfoStructV2(int i, CommonBtnBasicInfoStructV2 commonBtnBasicInfoStructV2, Long l) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364860ECb.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = commonBtnBasicInfoStructV2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
    }
}
