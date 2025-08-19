package com.ss.android.ugc.aweme.im.business.mediaselectpage.preview.model;

import X.C560600Lrz;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MediaPreviewSettings implements Serializable {
    public static final C560600Lrz Companion = new Object() { // from class: X.0Lrz
    };
    public static final MediaPreviewSettings DEFAULT = new MediaPreviewSettings(3, null, 1, false, true, null);
    public String conversationId;
    public String enterMethod;
    public final String fromConversationId;
    public final boolean hasEdit;
    public final Integer maxCount;
    public final int mode;
    public final int scene;
    public final boolean sendRaw;
    public long startClickTime;

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getFromConversationId() {
        return this.fromConversationId;
    }

    public final boolean getHasEdit() {
        return this.hasEdit;
    }

    public final Integer getMaxCount() {
        return this.maxCount;
    }

    public final int getMode() {
        return this.mode;
    }

    public final int getScene() {
        return this.scene;
    }

    public final boolean getSendRaw() {
        return this.sendRaw;
    }

    public final long getStartClickTime() {
        return this.startClickTime;
    }

    public static final MediaPreviewSettings getDEFAULT() {
        Companion.getClass();
        return DEFAULT;
    }

    public final boolean isChooseMode() {
        if (this.mode == 1) {
            return true;
        }
        return false;
    }

    public MediaPreviewSettings() {
        this(3, null, 1, false, true, null);
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setStartClickTime(long j) {
        this.startClickTime = j;
    }

    public final void setConversationId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.conversationId = str;
    }

    public MediaPreviewSettings(int i, String str, int i2, boolean z, boolean z2, Integer num) {
        this.scene = i;
        this.fromConversationId = str;
        this.mode = i2;
        this.sendRaw = z;
        this.hasEdit = z2;
        this.maxCount = num;
        this.conversationId = "";
    }
}
