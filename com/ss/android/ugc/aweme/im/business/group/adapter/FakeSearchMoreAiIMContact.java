package com.ss.android.ugc.aweme.im.business.group.adapter;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class FakeSearchMoreAiIMContact extends IMContact {
    public final GroupAtMemberListViewModel.GroupAtType atType;

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public UrlModel getDisplayAvatar() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getDisplayName() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getNickName() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getSecUid() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getUserName() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String toUidString() {
        return "";
    }

    public final GroupAtMemberListViewModel.GroupAtType getAtType() {
        return this.atType;
    }

    public FakeSearchMoreAiIMContact(GroupAtMemberListViewModel.GroupAtType atType) {
        Intrinsics.checkNotNullParameter(atType, "atType");
        this.atType = atType;
    }
}
