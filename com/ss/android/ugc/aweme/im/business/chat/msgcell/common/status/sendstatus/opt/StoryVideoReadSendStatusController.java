package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt;

import X.C558620Lon;
import X.C579710Mhi;
import X.InterfaceC1702260uI1;
import X.InterfaceC579730Mhk;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.VideoMsgSender;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import kotlin.jvm.internal.ALambdaS1S0000010_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StoryVideoReadSendStatusController extends ReadSendStatusController implements InterfaceC579730Mhk {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryVideoReadSendStatusController(InterfaceC1702260uI1 service) {
        super(service);
        Intrinsics.checkNotNullParameter(service, "service");
    }

    @Override // X.InterfaceC558370LoO
    public final void LIZIZ(double d) {
        LJIJJ(ReadSendStateKey.PENDING, "upload", new ALambdaS1S0000010_34(d, 2));
    }

    @Override // X.InterfaceC558370LoO
    public final void LIZJ(C558620Lon c558620Lon) {
        LJIJJ(ReadSendStateKey.SEND_FAIL, "upload", null);
        VideoMsgSender.LJFF.LJIIIIZZ(this.b);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.ReadSendStatusController
    public final void LJIL(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        VideoMsgSender.LJFF.LJIIIIZZ(message);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.ReadSendStatusController
    public final void LJIJJLI(Message message, ReadSendStateKey readSendStateKey) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(readSendStateKey, "readSendStateKey");
        if (readSendStateKey == ReadSendStateKey.PENDING) {
            VideoMsgSender.LJFF.LJ(message, new C579710Mhi(this));
        }
    }

    @Override // X.InterfaceC579730Mhk
    public final void LJIIJ(EncryptUrlModel encryptUrlModel, EncryptedVideoContent encryptedVideoContent, String str, boolean z) {
        LJIJJ(ReadSendStateKey.SENDING, "upload", null);
        VideoMsgSender.LJFF.LJIIIIZZ(this.b);
    }
}
