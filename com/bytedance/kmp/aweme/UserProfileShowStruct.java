package com.bytedance.kmp.aweme;

import X.C0ER9;
import X.C0ERA;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class UserProfileShowStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {new ArrayListSerializer(C0ER9.LIZ), null};
    public final List<IdentifyAuthInfo> LIZ;
    public final IdentifyAuthInfo LIZIZ;

    public static final class Companion {
        public final KSerializer<UserProfileShowStruct> serializer() {
            return C0ERA.LIZ;
        }
    }

    public UserProfileShowStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public UserProfileShowStruct(int i, List list, IdentifyAuthInfo identifyAuthInfo) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ERA.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = identifyAuthInfo;
        }
    }
}
