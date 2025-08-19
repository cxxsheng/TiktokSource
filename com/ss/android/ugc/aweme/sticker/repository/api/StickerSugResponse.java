package com.ss.android.ugc.aweme.sticker.repository.api;

import X.C086I;
import X.C086O;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class StickerSugResponse {

    @SerializedName("sug_list")
    public List<Object> LIZ;

    @SerializedName("log_pb")
    public C086I LIZIZ;

    @SerializedName("words_query_record")
    public C086O LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StickerSugResponse)) {
            return false;
        }
        StickerSugResponse stickerSugResponse = (StickerSugResponse) obj;
        return Intrinsics.areEqual(this.LIZ, stickerSugResponse.LIZ) && Intrinsics.areEqual(this.LIZIZ, stickerSugResponse.LIZIZ) && Intrinsics.areEqual(this.LIZJ, stickerSugResponse.LIZJ);
    }

    public final int hashCode() {
        List<Object> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C086I c086i = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c086i == null ? 0 : c086i.hashCode())) * 31;
        C086O c086o = this.LIZJ;
        return iHashCode2 + (c086o != null ? c086o.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerSugResponse(stickerSugList=");
        sb.append(this.LIZ);
        sb.append(", logPb=");
        sb.append(this.LIZIZ);
        sb.append(", wordsQueryRecord=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Object> LIZ() {
        return this.LIZ;
    }

    public final C086O LIZIZ() {
        return this.LIZJ;
    }

    public StickerSugResponse() {
        this(null, null, null);
    }

    public StickerSugResponse(List<Object> list, C086I c086i, C086O c086o) {
        this.LIZ = list;
        this.LIZIZ = c086i;
        this.LIZJ = c086o;
    }
}
