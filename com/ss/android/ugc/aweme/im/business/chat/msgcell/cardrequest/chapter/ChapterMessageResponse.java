package com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.chapter;

import X.AnonymousClass0847;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ChapterMessageResponse extends BaseResponse {

    @SerializedName("chapter_share_info_resp")
    public final AnonymousClass0847 a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChapterMessageResponse) && Intrinsics.areEqual(this.a, ((ChapterMessageResponse) obj).a);
    }

    public final int hashCode() {
        AnonymousClass0847 anonymousClass0847 = this.a;
        if (anonymousClass0847 == null) {
            return 0;
        }
        return anonymousClass0847.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChapterMessageResponse(chapterResp=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AnonymousClass0847 LJJLIIIJLJLI() {
        return this.a;
    }

    public ChapterMessageResponse() {
        this(null);
    }

    public ChapterMessageResponse(AnonymousClass0847 anonymousClass0847) {
        this.a = anonymousClass0847;
    }
}
