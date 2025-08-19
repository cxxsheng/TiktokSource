package com.ss.android.ugc.aweme.miniapp.share.entity;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;

/* loaded from: classes5.dex */
public class CustomSticker extends Sticker {

    @SerializedName("startTime")
    public int LJFF;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public String LJ = "";

    @SerializedName("endTime")
    public int LJI = 2147483646;

    @Override // com.ss.android.ugc.aweme.miniapp.share.entity.Sticker
    public final boolean LIZ() {
        if (TextUtils.isEmpty(this.LJ)) {
            return false;
        }
        super.LIZ();
        if (this.LJFF < 0) {
            this.LJFF = 0;
        }
        if (this.LJI < 0) {
            this.LJI = 2147483646;
        }
        if (this.LJFF >= this.LJI) {
            this.LJFF = 0;
            this.LJI = 2147483646;
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.miniapp.share.entity.Sticker
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomSticker{path='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append(", startTime=");
        sb.append(this.LJFF);
        sb.append(", endTime=");
        sb.append(this.LJI);
        sb.append("} ");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }
}
