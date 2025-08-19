package com.bytedance.kmp.aweme;

import X.C367430ELy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ExpandCardInfo {
    public static final Companion Companion = new Companion();
    public final CardEntriesInfoV3 LIZ;
    public final CardEntriesInfoV3 LIZIZ;
    public final CardEntryStruct LIZJ;
    public final Integer LIZLLL;

    public static final class Companion {
        public final KSerializer<ExpandCardInfo> serializer() {
            return C367430ELy.LIZ;
        }
    }

    public ExpandCardInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public ExpandCardInfo(int i, CardEntriesInfoV3 cardEntriesInfoV3, CardEntriesInfoV3 cardEntriesInfoV32, CardEntryStruct cardEntryStruct, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367430ELy.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = cardEntriesInfoV3;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = cardEntriesInfoV32;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = cardEntryStruct;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = num;
        }
    }
}
