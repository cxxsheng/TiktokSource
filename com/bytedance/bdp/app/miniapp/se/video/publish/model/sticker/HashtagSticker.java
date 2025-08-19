package com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes5.dex */
public final class HashtagSticker extends Sticker {

    @SerializedName("name")
    public String name;

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        this.name = str;
    }

    @Override // com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker.Sticker
    public boolean checkValid(int i) {
        String str;
        if (TextUtils.isEmpty(this.name) || (str = this.name) == null || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) " ", false, 2, (Object) null) || !super.checkValid(i)) {
            return false;
        }
        return true;
    }
}
