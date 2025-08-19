package com.bytedance.kmp.live.bean;

import X.C372930Ecy;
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
public final class UrlModel {
    public static final Companion Companion = new Companion();
    public static final int LIZJ = 8;
    public static final KSerializer<Object>[] LIZLLL = {null, new ArrayListSerializer(StringSerializer.INSTANCE)};
    public String LIZ;
    public List<String> LIZIZ;

    public static final class Companion {
        public final KSerializer<UrlModel> serializer() {
            return C372930Ecy.LIZ;
        }
    }

    public UrlModel() {
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public UrlModel(int i, String str, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C372930Ecy.LIZIZ);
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
