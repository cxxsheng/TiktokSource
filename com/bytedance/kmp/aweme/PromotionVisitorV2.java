package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0ECO;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PromotionVisitorV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {new ArrayListSerializer(new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), C0E83.LIZLLL, new KSerializer[0])), null};
    public final List<UrlModel> LIZ;
    public final Long LIZIZ;

    public static final class Companion {
        public final KSerializer<PromotionVisitorV2> serializer() {
            return C0ECO.LIZ;
        }
    }

    public PromotionVisitorV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public PromotionVisitorV2(int i, Long l, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ECO.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
    }
}
