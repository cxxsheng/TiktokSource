package com.bytedance.kmp.aweme;

import X.C0EFM;
import X.C365620EEz;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LifeRoomProductInfo {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {new ArrayListSerializer(C0EFM.LIZ), null};
    public final List<RoomProductCardStruct> LIZ;
    public final String LIZIZ;

    public static final class Companion {
        public final KSerializer<LifeRoomProductInfo> serializer() {
            return C365620EEz.LIZ;
        }
    }

    public LifeRoomProductInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public LifeRoomProductInfo(int i, String str, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365620EEz.LIZIZ);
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
    }
}
