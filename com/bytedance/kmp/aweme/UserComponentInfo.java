package com.bytedance.kmp.aweme;

import X.C0EH0;
import X.C366140EGz;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class UserComponentInfo {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZIZ = {new ArrayListSerializer(C0EH0.LIZ)};
    public final List<ComponentPunishInfo> LIZ;

    public static final class Companion {
        public final KSerializer<UserComponentInfo> serializer() {
            return C366140EGz.LIZ;
        }
    }

    public UserComponentInfo() {
        this.LIZ = null;
    }

    public UserComponentInfo(int i, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366140EGz.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
    }
}
