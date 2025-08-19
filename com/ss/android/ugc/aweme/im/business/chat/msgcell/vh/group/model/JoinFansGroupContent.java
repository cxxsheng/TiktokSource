package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.group.model;

import X.C1740710vI2;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;

/* loaded from: classes6.dex */
public final class JoinFansGroupContent extends BaseContent {
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgHint(boolean z, boolean z2, String str, int i, Message message) {
        if (getType() == 11000) {
            return "";
        }
        return C1740710vI2.LIZJ().getString(R.string.__res_0x7f1144ca);
    }
}
