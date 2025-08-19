package com.bytedance.kmp.live.bean.live_tab.banner;

import X.C373910EeY;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class OperationCard {
    public static final Companion Companion = new Companion();
    public static final int LIZLLL = 8;
    public final Integer LIZ;
    public final String LIZIZ;
    public final OperationSingleRoom LIZJ;

    public static final class Companion {
        public final KSerializer<OperationCard> serializer() {
            return C373910EeY.LIZ;
        }
    }

    public OperationCard() {
        this.LIZ = 0;
        this.LIZIZ = "";
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public OperationCard(int i, Integer num, String str, OperationSingleRoom operationSingleRoom) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C373910EeY.LIZIZ);
        }
        this.LIZ = (i & 1) == 0 ? 0 : num;
        if ((i & 2) == 0) {
            this.LIZIZ = "";
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = operationSingleRoom;
        }
    }
}
