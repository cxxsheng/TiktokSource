package com.bytedance.kmp.aweme;

import X.C364890ECe;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class GrouponLargeCard {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final LargeCardRoomInfo LIZIZ;

    public static final class Companion {
        public final KSerializer<GrouponLargeCard> serializer() {
            return C364890ECe.LIZ;
        }
    }

    public GrouponLargeCard() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public GrouponLargeCard(int i, Integer num, LargeCardRoomInfo largeCardRoomInfo) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364890ECe.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = largeCardRoomInfo;
        }
    }
}
