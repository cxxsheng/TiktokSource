package com.bytedance.kmp.aweme;

import X.C364240E9r;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ItemWarnNotificationStructV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public static final class Companion {
        public final KSerializer<ItemWarnNotificationStructV2> serializer() {
            return C364240E9r.LIZ;
        }
    }

    public ItemWarnNotificationStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public ItemWarnNotificationStructV2(int i, Boolean bool, Integer num, String str, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364240E9r.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = bool;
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
