package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;

/* loaded from: classes22.dex */
public abstract class AbsTitleConfig {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 149));

    public abstract int LIZ();

    public abstract String LIZJ();

    public final String LIZIZ(CharSequence charSequence) {
        int length;
        if (charSequence == null) {
            length = 0;
        } else if (charSequence.length() > LIZ()) {
            length = LIZ();
        } else {
            length = charSequence.length();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(length);
        sb.append('/');
        sb.append(LIZ());
        return StringBuilderCache.release(sb);
    }
}
