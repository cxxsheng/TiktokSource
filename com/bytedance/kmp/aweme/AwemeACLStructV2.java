package com.bytedance.kmp.aweme;

import X.C365210EDk;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AwemeACLStructV2 {
    public static final Companion Companion = new Companion();
    public final ACLCommonStructV2 LIZ;
    public final ACLCommonStructV2 LIZIZ;
    public final ACLCommonStructV2 LIZJ;

    public static final class Companion {
        public final KSerializer<AwemeACLStructV2> serializer() {
            return C365210EDk.LIZ;
        }
    }

    public AwemeACLStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public AwemeACLStructV2(int i, ACLCommonStructV2 aCLCommonStructV2, ACLCommonStructV2 aCLCommonStructV22, ACLCommonStructV2 aCLCommonStructV23) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365210EDk.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = aCLCommonStructV2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = aCLCommonStructV22;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = aCLCommonStructV23;
        }
    }
}
