package com.bytedance.bdp.app.miniapp.se.video.publish.model.titlemarker;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes5.dex */
public final class HashtagTitleMarker extends TitleMarker {

    @SerializedName("hashtag")
    public String hashtag = "";

    public final String getHashtag() {
        return this.hashtag;
    }

    public final void setHashtag(String str) {
        this.hashtag = str;
    }

    @Override // com.bytedance.bdp.app.miniapp.se.video.publish.model.titlemarker.TitleMarker
    public boolean checkValid(int i) {
        String str;
        if (TextUtils.isEmpty(this.hashtag) || (str = this.hashtag) == null || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) " ", false, 2, (Object) null) || !super.checkValid(i)) {
            return false;
        }
        return true;
    }
}
