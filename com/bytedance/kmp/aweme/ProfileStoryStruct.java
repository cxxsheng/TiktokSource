package com.bytedance.kmp.aweme;

import X.C0EFV;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class ProfileStoryStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {new ArrayListSerializer(StringSerializer.INSTANCE), null};
    public final List<String> LIZ;
    public final Integer LIZIZ;

    public static final class Companion {
        public final KSerializer<ProfileStoryStruct> serializer() {
            return C0EFV.LIZ;
        }
    }

    public ProfileStoryStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public ProfileStoryStruct(int i, Integer num, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EFV.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
    }
}
