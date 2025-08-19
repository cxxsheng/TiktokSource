package com.ss.android.ugc.aweme.miniapp.share.entity;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.social.composer.slabs.User;

/* loaded from: classes5.dex */
public class MentionTitleMarker extends PublishTitleMarker {

    @SerializedName("openId")
    public String LIZIZ;
    public User LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public int LJFF;
    public int LJI;

    @Override // com.ss.android.ugc.aweme.miniapp.share.entity.PublishTitleMarker
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MentionTitleMarker{openId='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", distanceOfEnd=");
        sb.append(this.LIZLLL);
        sb.append(", isInsertTitle=");
        sb.append(this.LJ);
        sb.append(", finalStart=");
        sb.append(this.LJFF);
        sb.append(", finalEnd=");
        sb.append(this.LJI);
        sb.append(", start=");
        sb.append(this.LIZ);
        sb.append("} ");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ(int i) {
        if (TextUtils.isEmpty(this.LIZIZ)) {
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
