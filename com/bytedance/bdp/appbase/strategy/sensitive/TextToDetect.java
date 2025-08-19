package com.bytedance.bdp.appbase.strategy.sensitive;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class TextToDetect {
    public final SensitiveTextFrom LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TextToDetect) {
            return CheckNpe.checkEqual(((TextToDetect) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TextToDetect:%s,%s", LIZ());
    }

    public final String getText() {
        return this.LIZIZ;
    }

    public final SensitiveTextFrom getTextFrom() {
        return this.LIZ;
    }

    public TextToDetect(SensitiveTextFrom textFrom, String text) {
        Intrinsics.checkNotNullParameter(textFrom, "textFrom");
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = textFrom;
        this.LIZIZ = text;
    }
}
