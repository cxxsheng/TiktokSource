package com.bytedance.kmp.live.ug.reflow.data;

import X.C373700EeD;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class BackPackData {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJ = {new ArrayListSerializer(StringSerializer.INSTANCE), null, null, null};
    public final List<String> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    public static final class Companion {
        public final KSerializer<BackPackData> serializer() {
            return C373700EeD.LIZ;
        }
    }

    public BackPackData() {
        this.LIZ = new ArrayList();
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public BackPackData(int i, List list, String str, String str2, int i2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C373700EeD.LIZIZ);
        }
        this.LIZ = (i & 1) == 0 ? new ArrayList() : list;
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = 0;
        } else {
            this.LIZLLL = i2;
        }
    }
}
