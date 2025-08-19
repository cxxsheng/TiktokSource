package com.bytedance.kmp.live.bean.live_tab.banner;

import X.C373910EeY;
import X.C375010EgK;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class OperationBanner {
    public static final Companion Companion = new Companion();
    public static final int LIZJ = 8;
    public static final KSerializer<Object>[] LIZLLL = {new ArrayListSerializer(C373910EeY.LIZ), null};
    public final List<OperationCard> LIZ;
    public final int LIZIZ;

    public static final class Companion {
        public final KSerializer<OperationBanner> serializer() {
            return C375010EgK.LIZ;
        }
    }

    public OperationBanner() {
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public OperationBanner(int i, List list, int i2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C375010EgK.LIZIZ);
        }
        this.LIZ = (i & 1) == 0 ? null : list;
        if ((i & 2) == 0) {
            this.LIZIZ = 0;
        } else {
            this.LIZIZ = i2;
        }
    }
}
