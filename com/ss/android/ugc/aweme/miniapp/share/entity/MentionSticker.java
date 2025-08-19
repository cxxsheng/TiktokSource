package com.ss.android.ugc.aweme.miniapp.share.entity;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.social.composer.slabs.User;

/* loaded from: classes5.dex */
public class MentionSticker extends Sticker {
    public User LJ;

    @SerializedName("openId")
    public String LJFF;

    @Override // com.ss.android.ugc.aweme.miniapp.share.entity.Sticker
    public final boolean LIZ() {
        if (TextUtils.isEmpty(this.LJFF)) {
            return false;
        }
        super.LIZ();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.miniapp.share.entity.Sticker
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MentionSticker{openId='");
        sb.append(this.LJFF);
        sb.append('\'');
        sb.append(", checkInvalid=");
        sb.append(LIZ());
        sb.append("} ");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }
}
