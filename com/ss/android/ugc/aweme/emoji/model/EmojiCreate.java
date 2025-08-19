package com.ss.android.ugc.aweme.emoji.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public class EmojiCreate implements Serializable {

    @SerializedName("animate_type")
    public String animateType;

    @SerializedName("animate_uri")
    public String animateUrl;

    @SerializedName("height")
    public int height;

    @SerializedName("static_type")
    public String staticType;

    @SerializedName("static_uri")
    public String staticUrl;

    @SerializedName("width")
    public int width;

    public String getAnimateType() {
        return this.animateType;
    }

    public String getAnimateUrl() {
        return this.animateUrl;
    }

    public int getHeight() {
        return this.height;
    }

    public String getStaticType() {
        return this.staticType;
    }

    public String getStaticUrl() {
        return this.staticUrl;
    }

    public int getWidth() {
        return this.width;
    }

    public void setAnimateType(String str) {
        this.animateType = str;
    }

    public void setAnimateUrl(String str) {
        this.animateUrl = str;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setStaticType(String str) {
        this.staticType = str;
    }

    public void setStaticUrl(String str) {
        this.staticUrl = str;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public static EmojiCreate obtain(String str, int i, int i2, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        EmojiCreate emojiCreate = new EmojiCreate();
        emojiCreate.animateUrl = str;
        emojiCreate.staticUrl = str;
        emojiCreate.height = i2;
        emojiCreate.width = i;
        if (str2 == "") {
            emojiCreate.animateType = "jpeg";
            emojiCreate.staticType = "jpeg";
            return emojiCreate;
        }
        emojiCreate.animateType = str2;
        emojiCreate.staticType = str2;
        return emojiCreate;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b5, code lost:
    
        if (X.C0HQ7.LIZ(new java.io.File(r10)) != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00dc, code lost:
    
        if ("image/awebp".equals(r1) == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f6, code lost:
    
        r7.animateType = "jpeg";
        r7.staticType = "jpeg";
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00fc, code lost:
    
        return r7;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0073 A[EXC_TOP_SPLITTER, PHI: r2
      0x0073: PHI (r2v4 java.io.InputStream) = (r2v2 java.io.InputStream), (r2v5 java.io.InputStream) binds: [B:28:0x0071, B:23:0x0064] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.emoji.model.EmojiCreate obtain(java.lang.String r10, java.lang.String r11, int r12, int r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.emoji.model.EmojiCreate.obtain(java.lang.String, java.lang.String, int, int, java.lang.String):com.ss.android.ugc.aweme.emoji.model.EmojiCreate");
    }
}
