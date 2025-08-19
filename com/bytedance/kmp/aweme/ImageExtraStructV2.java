package com.bytedance.kmp.aweme;

import X.C365590EEw;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class ImageExtraStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJ = {null, null, new ArrayListSerializer(StringSerializer.INSTANCE), null};
    public final String LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;
    public final NavigatorInfoStructV2 LIZLLL;

    public static final class Companion {
        public final KSerializer<ImageExtraStructV2> serializer() {
            return C365590EEw.LIZ;
        }
    }

    public ImageExtraStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public ImageExtraStructV2(int i, String str, String str2, List list, NavigatorInfoStructV2 navigatorInfoStructV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365590EEw.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = list;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = navigatorInfoStructV2;
        }
    }
}
