package com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.model;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class HotSoonRelationNotice extends IMContact {
    public final String notice;

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public UrlModel getDisplayAvatar() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getDisplayName() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getNickName() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getSecUid() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getUserName() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String toUidString() {
        return "";
    }

    public final String getNotice() {
        return this.notice;
    }

    public HotSoonRelationNotice(String notice) {
        Intrinsics.checkNotNullParameter(notice, "notice");
        this.notice = notice;
    }
}
