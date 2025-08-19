package com.bytedance.kmp.aweme;

import X.C0EEG;
import X.C364160E9j;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FollowListInformationStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZIZ = {new ArrayListSerializer(C364160E9j.LIZ)};
    public final List<UserInfoFollowLabelStruct> LIZ;

    public static final class Companion {
        public final KSerializer<FollowListInformationStruct> serializer() {
            return C0EEG.LIZ;
        }
    }

    public FollowListInformationStruct() {
        this.LIZ = null;
    }

    public FollowListInformationStruct(int i, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EEG.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
    }
}
