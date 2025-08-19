package com.bytedance.android.livesdk.service;

import X.C061P;
import X.C0C6V;
import X.InterfaceC15814060z;
import X.InterfaceC21043117Gg;
import X.InterfaceC908850ZeK;
import X.InterfaceC909070Zeg;
import X.InterfaceC909090Zei;
import X.InterfaceC909120Zel;
import X.InterfaceC909130Zem;
import X.InterfaceC909140Zen;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.preview.IPreviewSeiService;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.MessageHub;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class LivePreviewSeiService implements IPreviewSeiService {
    @Override // com.bytedance.android.livesdkapi.preview.IPreviewSeiService
    public boolean isEnableLiveBackupSei(IRoom room, boolean z) {
        Intrinsics.checkNotNullParameter(room, "room");
        return C0C6V.LIZ(room, z);
    }

    @Override // com.bytedance.android.livesdkapi.preview.IPreviewSeiService
    public InterfaceC908850ZeK createLiveSeiHelper(InterfaceC909140Zen interfaceC909140Zen, InterfaceC909070Zeg interfaceC909070Zeg, InterfaceC21043117Gg interfaceC21043117Gg) {
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            return iInteractService.createLiveSeiHelper(interfaceC909140Zen, interfaceC909070Zeg, interfaceC21043117Gg);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.preview.IPreviewSeiService
    public InterfaceC15814060z createBackupSeiGuestManager(IRoom room, int i, ILivePlayerClient livePlayerClient, final MessageHub messageHub, final InterfaceC909090Zei listener) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(livePlayerClient, "livePlayerClient");
        Intrinsics.checkNotNullParameter(messageHub, "messageHub");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return C061P.LIZ(room, i, livePlayerClient, new InterfaceC909130Zem() { // from class: X.0Zek
            @Override // X.InterfaceC909130Zem
            public final void LIZ(int i2, C936680aND listener2) {
                Intrinsics.checkNotNullParameter(listener2, "listener");
                messageHub.removeMessageListener(i2, listener2);
            }

            @Override // X.InterfaceC909130Zem
            public final void LIZIZ(int i2, C936680aND listener2) {
                Intrinsics.checkNotNullParameter(listener2, "listener");
                messageHub.addMessageListener(i2, listener2);
            }
        }, new InterfaceC909120Zel() { // from class: X.0Zej
            @Override // X.InterfaceC909120Zel
            public final void onSei(String seiStr, C0C61 backupSeiInfo) {
                Intrinsics.checkNotNullParameter(seiStr, "seiStr");
                Intrinsics.checkNotNullParameter(backupSeiInfo, "backupSeiInfo");
                listener.onSei(seiStr, backupSeiInfo);
            }
        });
    }
}
