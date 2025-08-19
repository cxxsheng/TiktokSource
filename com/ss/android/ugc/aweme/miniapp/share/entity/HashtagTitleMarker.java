package com.ss.android.ugc.aweme.miniapp.share.entity;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes5.dex */
public class HashtagTitleMarker extends PublishTitleMarker {

    @SerializedName("hashtag")
    public String LIZIZ = "";

    @Override // com.ss.android.ugc.aweme.miniapp.share.entity.PublishTitleMarker
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HashtagTitleMarker{name='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", start=");
        sb.append(this.LIZ);
        sb.append("} ");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ(int i) {
        if (TextUtils.isEmpty(this.LIZIZ) || this.LIZIZ.contains(" ")) {
            return false;
        }
        int i2 = this.LIZ;
        if (i2 < 0) {
            this.LIZ = 0;
        } else if (i2 > i) {
            this.LIZ = i;
        }
        return true;
    }
}
