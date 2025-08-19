package com.bytedance.kmp.shopping.live.model;

import X.C367850ENo;
import com.bytedance.kmp.shopping.live.api.pop_card.model.ECUrlModel;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ECAuctionCurrentUserInfo {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final ECUrlModel LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;

    public static final class Companion {
        public final KSerializer<ECAuctionCurrentUserInfo> serializer() {
            return C367850ENo.LIZ;
        }
    }

    public ECAuctionCurrentUserInfo() {
    }

    public ECAuctionCurrentUserInfo(int i, String str, ECUrlModel eCUrlModel, long j, boolean z) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367850ENo.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = eCUrlModel;
        }
        if ((i & 4) == 0) {
            this.LIZJ = 0L;
        } else {
            this.LIZJ = j;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = false;
        } else {
            this.LIZLLL = z;
        }
    }
}
