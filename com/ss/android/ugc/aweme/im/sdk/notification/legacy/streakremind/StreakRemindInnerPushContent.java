package com.ss.android.ugc.aweme.im.sdk.notification.legacy.streakremind;

import X.C2245281Cnb;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;

/* loaded from: classes44.dex */
public final class StreakRemindInnerPushContent extends BannerInfo {
    public static final C2245281Cnb Companion = new Object() { // from class: X.1Cnb
    };
    public String avatarUrl;
    public InnerPushMessage pushMessage;
    public String schema;
    public String title = "";
    public CharSequence text = "";
    public String businessType = "";

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getBusinessType() {
        return this.businessType;
    }

    public final InnerPushMessage getPushMessage() {
        return this.pushMessage;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final CharSequence getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public final void setBusinessType(String str) {
        this.businessType = str;
    }

    public final void setPushMessage(InnerPushMessage innerPushMessage) {
        this.pushMessage = innerPushMessage;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setText(CharSequence charSequence) {
        this.text = charSequence;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
