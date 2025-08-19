package com.bytedance.kmp.aweme;

import X.C366750EJi;
import X.C366860EJt;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class TalentTaskInfo {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL = {new ArrayListSerializer(C366750EJi.LIZ), null, null};
    public final List<TalentTaskTitle> LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public static final class Companion {
        public final KSerializer<TalentTaskInfo> serializer() {
            return C366860EJt.LIZ;
        }
    }

    public TalentTaskInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public TalentTaskInfo(int i, String str, String str2, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366860EJt.LIZIZ);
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
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str2;
        }
    }
}
