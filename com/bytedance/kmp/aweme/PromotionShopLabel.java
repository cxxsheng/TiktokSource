package com.bytedance.kmp.aweme;

import X.C365950EGg;
import X.C367200ELb;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PromotionShopLabel {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL = {null, null, new ArrayListSerializer(C365950EGg.LIZ)};
    public final String LIZ;
    public final Long LIZIZ;
    public final List<PromotionShopInfo> LIZJ;

    public static final class Companion {
        public final KSerializer<PromotionShopLabel> serializer() {
            return C367200ELb.LIZ;
        }
    }

    public PromotionShopLabel() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public PromotionShopLabel(int i, Long l, String str, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367200ELb.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = list;
        }
    }
}
