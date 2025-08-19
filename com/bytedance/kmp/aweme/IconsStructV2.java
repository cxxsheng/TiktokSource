package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0EEC;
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
public final class IconsStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZIZ = {new ArrayListSerializer(new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), C0E83.LIZLLL, new KSerializer[0]))};
    public final List<UrlModel> LIZ;

    public static final class Companion {
        public final KSerializer<IconsStructV2> serializer() {
            return C0EEC.LIZ;
        }
    }

    public IconsStructV2() {
        this.LIZ = null;
    }

    public IconsStructV2(int i, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EEC.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
    }
}
