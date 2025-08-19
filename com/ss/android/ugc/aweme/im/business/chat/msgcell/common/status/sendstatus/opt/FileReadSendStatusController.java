package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt;

import X.C525110Kbq;
import X.InterfaceC1702260uI1;
import X.InterfaceC525100Kbp;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS1S0000010_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FileReadSendStatusController extends ReadSendStatusController implements InterfaceC525100Kbp {
    @Override // X.InterfaceC525100Kbp
    public final void LIZLLL() {
        LJIJJ(ReadSendStateKey.SEND_FAIL, "upload", null);
        FileMessageSender fileMessageSender = FileMessageSender.LIZ;
        Message message = this.b;
        fileMessageSender.getClass();
        FileMessageSender.LJI(message);
    }

    @Override // X.InterfaceC525100Kbp
    public final void onComplete() {
        LJIJJ(ReadSendStateKey.SENDING, "upload", null);
        FileMessageSender fileMessageSender = FileMessageSender.LIZ;
        Message message = this.b;
        fileMessageSender.getClass();
        FileMessageSender.LJI(message);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileReadSendStatusController(InterfaceC1702260uI1 service) {
        super(service);
        Intrinsics.checkNotNullParameter(service, "service");
    }

    @Override // X.InterfaceC525100Kbp
    public final void LIZIZ(double d) {
        LJIJJ(ReadSendStateKey.PENDING, "upload", new ALambdaS1S0000010_34(d, 0));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.ReadSendStatusController
    public final void LJIL(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        FileMessageSender.LIZ.getClass();
        FileMessageSender.LJI(message);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.ReadSendStatusController
    public final void LJIJJLI(Message message, ReadSendStateKey readSendStateKey) {
        String originMD5;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(readSendStateKey, "readSendStateKey");
        if (readSendStateKey == ReadSendStateKey.PENDING) {
            FileMessageSender fileMessageSender = FileMessageSender.LIZ;
            C525110Kbq c525110Kbq = new C525110Kbq(this);
            fileMessageSender.getClass();
            FileContent fileContent = (FileContent) GsonUtil.LJII(FileContent.class, message.getContent());
            if (fileContent != null && (originMD5 = fileContent.getOriginMD5()) != null) {
                Map<String, FileMessageSender.Uploader> map = FileMessageSender.LIZIZ;
                synchronized (map) {
                    FileMessageSender.Uploader uploader = (FileMessageSender.Uploader) ((LinkedHashMap) map).get(originMD5);
                    if (uploader != null) {
                        uploader.LJIILIIL(message, c525110Kbq);
                    }
                }
            }
        }
    }
}
