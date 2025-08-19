package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.list;

import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;

/* loaded from: classes54.dex */
public final class IMRemoveMemberItem extends IMMember {
    public String cId;

    public final String getCId() {
        return this.cId;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember
    public String getConversationId() {
        return this.cId;
    }

    public final void setCId(String str) {
        this.cId = str;
    }
}
