package com.ss.android.ugc.aweme.miniapp.share.entity;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes5.dex */
public class HashtagSticker extends Sticker {

    @SerializedName("name")
    public String LJ;

    @Override // com.ss.android.ugc.aweme.miniapp.share.entity.Sticker
    public final boolean LIZ() {
        if (!TextUtils.isEmpty(this.LJ) && !this.LJ.contains(" ")) {
            super.LIZ();
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.miniapp.share.entity.Sticker
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HashtagSticker{name='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append(", checkInvalid=");
        sb.append(LIZ());
        sb.append("} ");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }
}
