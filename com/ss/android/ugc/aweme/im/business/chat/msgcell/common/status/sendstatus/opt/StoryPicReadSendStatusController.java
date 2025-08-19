package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt;

import X.C1744370vNw;
import X.C558620Lon;
import X.C579720Mhj;
import X.InterfaceC1702260uI1;
import X.InterfaceC558330LoK;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.VideoMsgSender;
import kotlin.jvm.internal.ALambdaS1S0000010_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StoryPicReadSendStatusController extends ReadSendStatusController implements InterfaceC558330LoK {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryPicReadSendStatusController(InterfaceC1702260uI1 service) {
        super(service);
        Intrinsics.checkNotNullParameter(service, "service");
    }

    @Override // X.InterfaceC558370LoO
    public final void LIZIZ(double d) {
        LJIJJ(ReadSendStateKey.PENDING, "upload", new ALambdaS1S0000010_34(d, 1));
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
            C1744370vNw.LJII().LJ(message, new C579720Mhj(this));
        }
    }

    @Override // X.InterfaceC558330LoK
    public final void LJIILL(UrlModel urlModel, String str, boolean z) {
        LJIJJ(ReadSendStateKey.SENDING, "upload", null);
        VideoMsgSender.LJFF.LJIIIIZZ(this.b);
    }
}
