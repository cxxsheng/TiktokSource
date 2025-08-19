package com.dragon.reader.lib.model;

import X.C20350314dG;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes37.dex */
public final class PageModeConfig {
    public final SimulationType LIZ;
    public final int[] LIZIZ;

    public enum SimulationType {
        DEFAULT(0),
        VIEW(1);

        public static final C20350314dG Companion = new Object() { // from class: X.14dG
        };
        public final int value;

        public final int getValue() {
            return this.value;
        }

        SimulationType(int i) {
            this.value = i;
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageModeConfig(type=");
        sb.append(this.LIZ);
        sb.append(", openLayer=");
        sb.append(ArraysKt___ArraysKt.joinToString$default(this.LIZIZ, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) "[", (CharSequence) "]", 0, (CharSequence) null, (Function1) null, 56, (Object) null));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public PageModeConfig(SimulationType simulationType, int[] iArr) {
        this.LIZ = simulationType;
        this.LIZIZ = iArr;
    }
}
