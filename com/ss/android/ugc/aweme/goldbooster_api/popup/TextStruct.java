package com.ss.android.ugc.aweme.goldbooster_api.popup;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class TextStruct implements Serializable {

    @SerializedName("left_text")
    public final String leftText;

    @SerializedName("right_text")
    public final String rightText;

    public final String getLeftText() {
        return this.leftText;
    }

    public final String getRightText() {
        return this.rightText;
    }

    public TextStruct() {
        this(null, null);
    }

    public final String combine() {
        String strRelease = "";
        if (!TextUtils.isEmpty(this.leftText)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(this.leftText);
            strRelease = StringBuilderCache.release(sb);
        }
        if (!TextUtils.isEmpty(this.rightText)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(this.rightText);
            return StringBuilderCache.release(sb2);
        }
        return strRelease;
    }

    public TextStruct(String str, String str2) {
        this.leftText = str;
        this.rightText = str2;
    }
}
