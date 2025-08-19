package com.ss.android.ugc.aweme.im.sdk.chat.model.plog;

/* loaded from: classes29.dex */
public final class PlogItemType {
    public static final PlogItemType INSTANCE = new PlogItemType();
    public static final String TEXT = "text";
    public static final String IMAGE = "image";
    public static final String TIPS = "tips";
    public static final String BULLET = "bullet";
    public static final String BLOCKQUOTE = "blockquote";
    public static final String INVALID = "invalid";
    public static final String THINK = "think";

    public final String getBLOCKQUOTE() {
        return BLOCKQUOTE;
    }

    public final String getBULLET() {
        return BULLET;
    }

    public final String getIMAGE() {
        return IMAGE;
    }

    public final String getINVALID() {
        return INVALID;
    }

    public final String getTEXT() {
        return TEXT;
    }

    public final String getTHINK() {
        return THINK;
    }

    public final String getTIPS() {
        return TIPS;
    }
}
