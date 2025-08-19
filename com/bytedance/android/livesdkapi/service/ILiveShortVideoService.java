package com.bytedance.android.livesdkapi.service;

import X.C2388541IVl;
import X.C2388581IVp;
import X.InterfaceC2388561IVn;
import X.InterfaceC2388571IVo;
import android.os.Bundle;
import com.bytedance.android.live.base.IService;

/* loaded from: classes50.dex */
public interface ILiveShortVideoService extends IService {
    InterfaceC2388561IVn createBroadcastComponent(Bundle bundle);

    InterfaceC2388571IVo createGuestComponent(Bundle bundle);

    void notifyChatRoomEvent(C2388581IVp c2388581IVp);

    void setInviteCallingStatus(C2388541IVl c2388541IVl);
}
