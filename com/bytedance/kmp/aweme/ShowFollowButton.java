package com.bytedance.kmp.aweme;

import X.C364930ECi;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ShowFollowButton {
    public static final Companion Companion = new Companion();
    public final Boolean LIZ;
    public final Integer LIZIZ;

    public static final class Companion {
        public final KSerializer<ShowFollowButton> serializer() {
            return C364930ECi.LIZ;
        }
    }

    public ShowFollowButton() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public ShowFollowButton(int i, Boolean bool, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364930ECi.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
    }
}
