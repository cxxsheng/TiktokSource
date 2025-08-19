package com.bytedance.kmp.aweme;

import X.C0ENI;
import X.C368600EQl;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class MarketingTool {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL;
    public final List<MktCouponInfo> LIZ;
    public final List<MktCouponInfo> LIZIZ;
    public final List<MktCouponInfo> LIZJ;

    public static final class Companion {
        public final KSerializer<MarketingTool> serializer() {
            return C0ENI.LIZ;
        }
    }

    public MarketingTool() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    static {
        C368600EQl c368600EQl = C368600EQl.LIZ;
        LIZLLL = new KSerializer[]{new ArrayListSerializer(c368600EQl), new ArrayListSerializer(c368600EQl), new ArrayListSerializer(c368600EQl)};
    }

    public MarketingTool(int i, List list, List list2, List list3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ENI.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = list3;
        }
    }
}
