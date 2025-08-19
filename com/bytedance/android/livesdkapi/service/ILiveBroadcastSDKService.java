package com.bytedance.android.livesdkapi.service;

import X.AbstractC15943065y;
import X.InterfaceC15942065x;
import X.InterfaceC819210Vy8;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.ies.sdk.widgets.Widget;

@ServiceLookup("com.bytedance.android.livesdk.chatroom.broadcast.BroadcastSDKServiceImpl")
/* loaded from: classes34.dex */
public interface ILiveBroadcastSDKService extends IService {
    InterfaceC819210Vy8 createBgBroadcastFragment(Bundle bundle);

    Fragment createLiveBroadcastFragment(InterfaceC15942065x interfaceC15942065x, Bundle bundle);

    Fragment createLiveSubBroadcastFragment(InterfaceC15942065x interfaceC15942065x, Bundle bundle);

    Class<? extends Widget> getAnchorRoomManageWidget();

    AbstractC15943065y getBroadcastMediaElementFilter();

    Class<? extends Widget> getStartZoomWidget();

    void showMediaIntroDialog(Context context);
}
