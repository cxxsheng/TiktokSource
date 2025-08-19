package com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean;

import X.C0EQC;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.ReferenceArraySerializer;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class ServerTimeExtra {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL = {null, null, new ReferenceArraySerializer(Reflection.getOrCreateKotlinClass(String.class), StringSerializer.INSTANCE)};
    public final long LIZ;
    public final String LIZIZ;
    public final String[] LIZJ;

    public static final class Companion {
        public final KSerializer<ServerTimeExtra> serializer() {
            return C0EQC.LIZ;
        }
    }

    public ServerTimeExtra() {
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{now=");
        sb.append(this.LIZ);
        sb.append(", logid='");
        sb.append(this.LIZIZ);
        sb.append("'}");
        return StringBuilderCache.release(sb);
    }

    public ServerTimeExtra(int i, long j, String str, String[] strArr) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EQC.LIZIZ);
        }
        this.LIZ = (i & 1) == 0 ? 0L : j;
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = strArr;
        }
    }
}
