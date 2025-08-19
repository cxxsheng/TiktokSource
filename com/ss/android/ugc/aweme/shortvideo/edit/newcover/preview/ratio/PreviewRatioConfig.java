package com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.ratio;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PreviewRatioConfig implements Serializable {
    public final AspectRatio previewRatio;

    public final AspectRatio getPreviewRatio() {
        return this.previewRatio;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewRatioConfig(ratio=");
        sb.append(this.previewRatio);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public PreviewRatioConfig(AspectRatio previewRatio) {
        Intrinsics.checkNotNullParameter(previewRatio, "previewRatio");
        this.previewRatio = previewRatio;
    }
}
