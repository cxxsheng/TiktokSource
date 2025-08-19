package com.ss.android.ugc.aweme.im.share.sharelist.contacts;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class IMShareFakeRecentContact extends IMContact {
    public final List<IMContact> recentList;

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
    public String getSingleId() {
        return "share_fake_recent";
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getUserName() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String toUidString() {
        return "";
    }

    public final List<IMContact> getRecentList() {
        return this.recentList;
    }

    public int hashCode() {
        return this.recentList.hashCode();
    }

    public final IMShareFakeRecentContact copy() {
        return new IMShareFakeRecentContact(CollectionsKt___CollectionsKt.toMutableList((Collection) this.recentList));
    }

    public IMShareFakeRecentContact(List<IMContact> recentList) {
        Intrinsics.checkNotNullParameter(recentList, "recentList");
        this.recentList = recentList;
    }

    public boolean equals(Object obj) {
        if (obj instanceof IMShareFakeRecentContact) {
            return Intrinsics.areEqual(this.recentList, ((IMShareFakeRecentContact) obj).recentList);
        }
        return false;
    }
}
