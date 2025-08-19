package com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;

/* loaded from: classes5.dex */
public final class CustomSticker extends Sticker {

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public String path = "";

    public final String getPath() {
        return this.path;
    }

    public final void setPath(String str) {
        this.path = str;
    }

    @Override // com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker.Sticker
    public boolean checkValid(int i) {
        if (!TextUtils.isEmpty(this.path) && super.checkValid(i)) {
            return true;
        }
        return false;
    }
}
