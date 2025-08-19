package com.bytedance.kmp.aweme;

import X.C0EEP;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FriendWatchExtraInfoFriendWatchExtraInfoMention {
    public static final Companion Companion = new Companion();
    public final UserStructV2 LIZ;
    public final String LIZIZ;

    public static final class Companion {
        public final KSerializer<FriendWatchExtraInfoFriendWatchExtraInfoMention> serializer() {
            return C0EEP.LIZ;
        }
    }

    public FriendWatchExtraInfoFriendWatchExtraInfoMention() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public FriendWatchExtraInfoFriendWatchExtraInfoMention(int i, UserStructV2 userStructV2, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EEP.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = userStructV2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
    }
}
