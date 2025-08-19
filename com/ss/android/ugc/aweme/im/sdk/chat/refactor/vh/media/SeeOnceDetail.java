package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SeeOnceDetail extends BaseResponse {
    public final String show_once_info;

    public final SeeOnceDetail copy(String str) {
        return new SeeOnceDetail(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SeeOnceDetail) && Intrinsics.areEqual(this.show_once_info, ((SeeOnceDetail) obj).show_once_info);
    }

    public int hashCode() {
        String str = this.show_once_info;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeeOnceDetail(show_once_info=");
        sb.append(this.show_once_info);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getShow_once_info() {
        return this.show_once_info;
    }

    public SeeOnceDetail() {
        this(null);
    }

    public SeeOnceDetail(String str) {
        this.show_once_info = str;
    }
}
