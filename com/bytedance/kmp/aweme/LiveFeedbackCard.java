package com.bytedance.kmp.aweme;

import X.C0E9E;
import X.C364340EAb;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LiveFeedbackCard {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJI = {null, null, null, new ArrayListSerializer(C364340EAb.LIZ), null, null};
    public final String LIZ;
    public final Long LIZIZ;
    public final Integer LIZJ;
    public final List<LiveFeedbackQuestion> LIZLLL;
    public final LiveFeedbackCondition LJ;
    public final String LJFF;

    public static final class Companion {
        public final KSerializer<LiveFeedbackCard> serializer() {
            return C0E9E.LIZ;
        }
    }

    public LiveFeedbackCard() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    public LiveFeedbackCard(int i, String str, Long l, Integer num, List list, LiveFeedbackCondition liveFeedbackCondition, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E9E.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = list;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = liveFeedbackCondition;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str2;
        }
    }
}
