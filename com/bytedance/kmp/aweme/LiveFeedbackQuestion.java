package com.bytedance.kmp.aweme;

import X.C364260E9t;
import X.C364340EAb;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LiveFeedbackQuestion {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJFF = {null, null, null, new ArrayListSerializer(C364260E9t.LIZ), null};
    public final String LIZ;
    public final String LIZIZ;
    public final Long LIZJ;
    public final List<LiveFeedbackOption> LIZLLL;
    public final Long LJ;

    public static final class Companion {
        public final KSerializer<LiveFeedbackQuestion> serializer() {
            return C364340EAb.LIZ;
        }
    }

    public LiveFeedbackQuestion() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public LiveFeedbackQuestion(int i, String str, String str2, Long l, List list, Long l2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364340EAb.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = l;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = list;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = l2;
        }
    }
}
