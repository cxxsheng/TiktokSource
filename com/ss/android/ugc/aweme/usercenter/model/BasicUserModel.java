package com.ss.android.ugc.aweme.usercenter.model;

import X.C379630Enm;
import X.InterfaceC379220En7;

/* loaded from: classes54.dex */
public final class BasicUserModel extends BasicUserIdlModel implements InterfaceC379220En7 {
    @Override // X.InterfaceC379220En7
    public C379630Enm transferUserRow() {
        C379630Enm c379630Enm = new C379630Enm();
        c379630Enm.LIZJ = this;
        return c379630Enm;
    }

    @Override // com.ss.android.ugc.aweme.usercenter.model.BasicUserIdlModel, com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel
    public String getPrimaryKey() {
        String uid = getUid();
        if (uid == null) {
            return "";
        }
        return uid;
    }
}
