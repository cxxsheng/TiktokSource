package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.send;

import X.C558620Lon;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes5.dex */
public final class UploadImageFailException extends RuntimeException {
    /* JADX WARN: Illegal instructions before constructor call */
    public UploadImageFailException(C558620Lon c558620Lon) {
        Long l;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upload image fail ");
        if (c558620Lon != null) {
            l = c558620Lon.LIZIZ;
        } else {
            l = null;
        }
        sb.append(l);
        super(StringBuilderCache.release(sb));
    }
}
