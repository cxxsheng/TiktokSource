package com.bytedance.kmp.live.bean;

import X.C384810Ew8;
import com.bytedance.kmp.live.bean.base.ImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LabelInfo {
    public static final Companion Companion = new Companion();
    public final ImageModel LIZ;
    public final SpliceLabel LIZIZ;
    public final long LIZJ;

    public static final class Companion {
        public final KSerializer<LabelInfo> serializer() {
            return C384810Ew8.LIZ;
        }
    }

    public LabelInfo() {
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LabelInfo(labelType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public LabelInfo(int i, ImageModel imageModel, SpliceLabel spliceLabel, long j) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C384810Ew8.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = imageModel;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = spliceLabel;
        }
        if ((i & 4) == 0) {
            this.LIZJ = 0L;
        } else {
            this.LIZJ = j;
        }
    }
}
