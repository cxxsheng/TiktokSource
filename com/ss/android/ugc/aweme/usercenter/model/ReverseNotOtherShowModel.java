package com.ss.android.ugc.aweme.usercenter.model;

import X.C379630Enm;
import X.C381570Equ;

/* loaded from: classes54.dex */
public final class ReverseNotOtherShowModel extends PrivacyModel {
    @Override // com.ss.android.ugc.aweme.usercenter.model.PrivacyModel, X.InterfaceC379220En7
    public C379630Enm transferUserRow() {
        C379630Enm c379630Enm = new C379630Enm();
        c379630Enm.LJIIL = this;
        return c379630Enm;
    }

    @Override // com.ss.android.ugc.aweme.usercenter.model.PrivacyIdlModel, com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel
    public String getPrimaryKey() {
        String decryptedUid = getDecryptedUid();
        if (decryptedUid == null) {
            String strLIZIZ = C381570Equ.LIZIZ.LIZIZ(getOriginUid());
            setDecryptedUid(strLIZIZ);
            return strLIZIZ;
        }
        return decryptedUid;
    }
}
