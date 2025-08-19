package com.bytedance.kmp.aweme;

import X.C0EJM;
import X.C365900EGb;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class IconText {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {null, new ArrayListSerializer(C365900EGb.LIZ)};
    public final String LIZ;
    public final List<CommonText> LIZIZ;

    public static final class Companion {
        public final KSerializer<IconText> serializer() {
            return C0EJM.LIZ;
        }
    }

    public IconText() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public IconText(int i, String str, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EJM.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list;
        }
    }
}
