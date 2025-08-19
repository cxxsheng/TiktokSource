package com.bytedance.kmp.aweme;

import X.C0EFU;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class DormerGroupStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {new ArrayListSerializer(StringSerializer.INSTANCE), null};
    public final List<String> LIZ;
    public final StoryGroupStructV2 LIZIZ;

    public static final class Companion {
        public final KSerializer<DormerGroupStruct> serializer() {
            return C0EFU.LIZ;
        }
    }

    public DormerGroupStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public DormerGroupStruct(int i, List list, StoryGroupStructV2 storyGroupStructV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EFU.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = storyGroupStructV2;
        }
    }
}
