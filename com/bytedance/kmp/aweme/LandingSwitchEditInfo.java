package com.bytedance.kmp.aweme;

import X.C0EL3;
import X.C367040EKl;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LandingSwitchEditInfo {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {null, new ArrayListSerializer(C367040EKl.LIZ)};
    public final Integer LIZ;
    public final List<LandingSwitchEditStruct> LIZIZ;

    public static final class Companion {
        public final KSerializer<LandingSwitchEditInfo> serializer() {
            return C0EL3.LIZ;
        }
    }

    public LandingSwitchEditInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public LandingSwitchEditInfo(int i, Integer num, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EL3.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list;
        }
    }
}
