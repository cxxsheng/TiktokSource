package com.ss.android.ugc.aweme.im.sdk.chat.group.model;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;

/* loaded from: classes29.dex */
public final class SingleChatAIMember extends IMMember {
    public UrlModel avatar;
    public String title;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember
    public boolean isAI() {
        return true;
    }

    public final UrlModel getAvatar() {
        return this.avatar;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember, com.ss.android.ugc.aweme.im.service.model.IMContact
    public UrlModel getDisplayAvatar() {
        UrlModel urlModel = this.avatar;
        if (urlModel == null) {
            IMUser imUser = getImUser();
            if (imUser != null) {
                return imUser.getDisplayAvatar();
            }
            return null;
        }
        return urlModel;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember
    public String getMemberDisplayName() {
        String str = this.title;
        if (str == null) {
            IMUser imUser = getImUser();
            if (imUser != null) {
                return imUser.getDisplayName();
            }
            return null;
        }
        return str;
    }

    public final void setAvatar(UrlModel urlModel) {
        this.avatar = urlModel;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
