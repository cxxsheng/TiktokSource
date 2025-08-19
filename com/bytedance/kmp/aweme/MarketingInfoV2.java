package com.bytedance.kmp.aweme;

import X.C0EJO;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class MarketingInfoV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJ = {null, null, new ArrayListSerializer(StringSerializer.INSTANCE), null};
    public final LimitFreeStructV2 LIZ;
    public final MarketingHintV2 LIZIZ;
    public final List<String> LIZJ;
    public final ApplyCouponStructV2 LIZLLL;

    public static final class Companion {
        public final KSerializer<MarketingInfoV2> serializer() {
            return C0EJO.LIZ;
        }
    }

    public MarketingInfoV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public MarketingInfoV2(int i, LimitFreeStructV2 limitFreeStructV2, MarketingHintV2 marketingHintV2, List list, ApplyCouponStructV2 applyCouponStructV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EJO.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = limitFreeStructV2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = marketingHintV2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = list;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = applyCouponStructV2;
        }
    }
}
