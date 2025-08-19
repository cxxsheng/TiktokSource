package com.bytedance.kmp.aweme;

import X.C367560EMl;
import X.C367570EMm;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ZeroPostUserTask {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJ = {null, new ArrayListSerializer(C367570EMm.LIZ), null, null};
    public final Integer LIZ;
    public final List<TaskItem> LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public static final class Companion {
        public final KSerializer<ZeroPostUserTask> serializer() {
            return C367560EMl.LIZ;
        }
    }

    public ZeroPostUserTask() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public ZeroPostUserTask(int i, Integer num, String str, String str2, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367560EMl.LIZIZ);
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
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str2;
        }
    }
}
