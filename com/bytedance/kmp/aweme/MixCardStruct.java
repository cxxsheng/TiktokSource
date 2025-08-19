package com.bytedance.kmp.aweme;

import X.C366510EIk;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class MixCardStruct {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final AwemeStructV2 LIZIZ;
    public final RoomStructV2 LIZJ;
    public final String LIZLLL;

    public static final class Companion {
        public final KSerializer<MixCardStruct> serializer() {
            return C366510EIk.LIZ;
        }
    }

    public MixCardStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public MixCardStruct(int i, Integer num, AwemeStructV2 awemeStructV2, RoomStructV2 roomStructV2, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366510EIk.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = awemeStructV2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = roomStructV2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str;
        }
    }
}
