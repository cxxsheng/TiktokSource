package com.bytedance.android.livesdk.vscore_api.paidlive;

import X.C1752106mq;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.chatroom.paidlive.PaidOuterService")
/* loaded from: classes34.dex */
public interface IPaidOuterService extends IService {
    public static final C1752106mq Companion = new Object() { // from class: X.06mq
    };

    void openPanelInRoom(Integer num);

    void startPaidPrivilegeFullPage(Context context, Bundle bundle);
}
