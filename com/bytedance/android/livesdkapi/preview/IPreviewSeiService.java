package com.bytedance.android.livesdkapi.preview;

import X.InterfaceC15814060z;
import X.InterfaceC21043117Gg;
import X.InterfaceC908850ZeK;
import X.InterfaceC909070Zeg;
import X.InterfaceC909090Zei;
import X.InterfaceC909140Zen;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.MessageHub;

@ServiceLookup("com.bytedance.android.livesdk.service.LivePreviewSeiService")
/* loaded from: classes16.dex */
public interface IPreviewSeiService extends IService {
    InterfaceC15814060z createBackupSeiGuestManager(IRoom iRoom, int i, ILivePlayerClient iLivePlayerClient, MessageHub messageHub, InterfaceC909090Zei interfaceC909090Zei);

    InterfaceC908850ZeK createLiveSeiHelper(InterfaceC909140Zen interfaceC909140Zen, InterfaceC909070Zeg interfaceC909070Zeg, InterfaceC21043117Gg interfaceC21043117Gg);

    boolean isEnableLiveBackupSei(IRoom iRoom, boolean z);
}
