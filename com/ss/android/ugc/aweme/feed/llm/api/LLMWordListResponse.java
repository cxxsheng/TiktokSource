package com.ss.android.ugc.aweme.feed.llm.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.ugc.aweme.RecWord;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LLMWordListResponse extends BaseResponse {

    @SerializedName("session_id")
    public final String a;

    @SerializedName("user_msg")
    public String b;

    @SerializedName("word_list")
    public final List<RecWord> c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LLMWordListResponse)) {
            return false;
        }
        LLMWordListResponse lLMWordListResponse = (LLMWordListResponse) obj;
        return Intrinsics.areEqual(this.a, lLMWordListResponse.a) && Intrinsics.areEqual(this.b, lLMWordListResponse.b) && Intrinsics.areEqual(this.c, lLMWordListResponse.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<RecWord> list = this.c;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LLMWordListResponse(sessionId=");
        sb.append(this.a);
        sb.append(", userMsg=");
        sb.append(this.b);
        sb.append(", wordList=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LJJLIIIJLJLI() {
        return this.a;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    public final List<RecWord> getWordList() {
        return this.c;
    }

    public LLMWordListResponse() {
        this(null, null, CollectionsKt__CollectionsKt.emptyList());
    }

    public LLMWordListResponse(String str, String str2, List<RecWord> list) {
        this.a = str;
        this.b = str2;
        this.c = list;
    }
}
