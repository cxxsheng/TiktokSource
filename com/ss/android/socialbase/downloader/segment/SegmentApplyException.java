package com.ss.android.socialbase.downloader.segment;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.exception.BaseException;

/* loaded from: classes35.dex */
public class SegmentApplyException extends BaseException {
    public int applyCode;

    public int getSegmentApplyErrorCode() {
        return this.applyCode;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SegmentApplyException(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("applyCode=");
        sb.append(i);
        sb.append(", ");
        sb.append(str);
        super(1072, StringBuilderCache.release(sb));
        this.applyCode = i;
    }
}
