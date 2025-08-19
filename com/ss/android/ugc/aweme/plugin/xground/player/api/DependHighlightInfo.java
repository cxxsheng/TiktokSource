package com.ss.android.ugc.aweme.plugin.xground.player.api;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes5.dex */
public final class DependHighlightInfo {
    public String[] LIZ;
    public String[] LIZIZ;
    public String LIZJ;
    public Extra LIZLLL;

    public static final class Extra {

        @SerializedName("anchor")
        public DependHighlightAnchorInfo LIZ;

        @SerializedName("textInfo")
        public DependHighlightTextInfo LIZIZ;

        public final DependHighlightAnchorInfo getAnchor() {
            return this.LIZ;
        }

        public final DependHighlightTextInfo getTextInfo() {
            return this.LIZIZ;
        }
    }

    public final String[] getPictureUrls() {
        return this.LIZ;
    }

    public final String getRecordId() {
        return this.LIZJ;
    }

    public final String[] getVideoUrls() {
        return this.LIZIZ;
    }

    public final void setExtra(Extra extra) {
        this.LIZLLL = extra;
    }

    public final void setPictureUrls(String[] strArr) {
        this.LIZ = strArr;
    }

    public final void setRecordId(String str) {
        this.LIZJ = str;
    }

    public final void setVideoUrls(String[] strArr) {
        this.LIZIZ = strArr;
    }
}
