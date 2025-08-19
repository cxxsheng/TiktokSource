package com.bytedance.kmp.shopping.live.api.pop_card.model;

import X.C368830ERi;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PopRoomInfo {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final InstantUserAddressInfo LIZIZ;

    public static final class Companion {
        public final KSerializer<PopRoomInfo> serializer() {
            return C368830ERi.LIZ;
        }
    }

    public PopRoomInfo() {
    }

    public PopRoomInfo(int i, Long l, InstantUserAddressInfo instantUserAddressInfo) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368830ERi.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = instantUserAddressInfo;
        }
    }
}
