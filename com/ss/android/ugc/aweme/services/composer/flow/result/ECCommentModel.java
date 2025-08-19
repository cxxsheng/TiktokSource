package com.ss.android.ugc.aweme.services.composer.flow.result;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ECCommentModel implements ComposerPassData {
    public final boolean adjustCommentBtnText;
    public final boolean albumBgWhite;

    @SerializedName("hint_info")
    public final String hintInfo;
    public final List<ECCommentMotivateStruct> motivates;

    public final ECCommentModel copy(List<ECCommentMotivateStruct> list, boolean z, boolean z2, String str) {
        return new ECCommentModel(list, z, z2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECCommentModel)) {
            return false;
        }
        ECCommentModel eCCommentModel = (ECCommentModel) obj;
        return Intrinsics.areEqual(this.motivates, eCCommentModel.motivates) && this.adjustCommentBtnText == eCCommentModel.adjustCommentBtnText && this.albumBgWhite == eCCommentModel.albumBgWhite && Intrinsics.areEqual(this.hintInfo, eCCommentModel.hintInfo);
    }

    public int hashCode() {
        List<ECCommentMotivateStruct> list = this.motivates;
        int iHashCode = (((((list == null ? 0 : list.hashCode()) * 31) + (this.adjustCommentBtnText ? 1231 : 1237)) * 31) + (this.albumBgWhite ? 1231 : 1237)) * 31;
        String str = this.hintInfo;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECCommentModel(motivates=");
        sb.append(this.motivates);
        sb.append(", adjustCommentBtnText=");
        sb.append(this.adjustCommentBtnText);
        sb.append(", albumBgWhite=");
        sb.append(this.albumBgWhite);
        sb.append(", hintInfo=");
        sb.append(this.hintInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getAdjustCommentBtnText() {
        return this.adjustCommentBtnText;
    }

    public final boolean getAlbumBgWhite() {
        return this.albumBgWhite;
    }

    public final String getHintInfo() {
        return this.hintInfo;
    }

    public final List<ECCommentMotivateStruct> getMotivates() {
        return this.motivates;
    }

    public ECCommentModel() {
        this(null, false, false, null);
    }

    public ECCommentModel(List<ECCommentMotivateStruct> list, boolean z, boolean z2, String str) {
        this.motivates = list;
        this.adjustCommentBtnText = z;
        this.albumBgWhite = z2;
        this.hintInfo = str;
    }
}
