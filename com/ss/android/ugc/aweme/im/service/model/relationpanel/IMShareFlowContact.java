package com.ss.android.ugc.aweme.im.service.model.relationpanel;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;

/* loaded from: classes18.dex */
public class IMShareFlowContact extends IMContact {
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

    public int hashCode() {
        int iHashCode;
        String nickName = getNickName();
        int iHashCode2 = 0;
        if (nickName != null) {
            iHashCode = nickName.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String userName = getUserName();
        if (userName != null) {
            iHashCode2 = userName.hashCode();
        }
        return ((i + iHashCode2) * 31) + toUidString().hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj || (obj instanceof IMShareFlowContact)) {
            return true;
        }
        return false;
    }
}
