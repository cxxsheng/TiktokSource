package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.file;

import X.C0MYI;
import X.C2171008Vt;
import X.InterfaceC2170908Vs;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.SendCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.FileReadSendStatusController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.UploadReadSendStatusUI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FileReadSendStatusCellUI extends SendCellUI {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.SendCellUI
    public InterfaceC2170908Vs provideController() {
        return new FileReadSendStatusController(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.SendCellUI
    public C0MYI provideUI(C2171008Vt stateContext) {
        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
        return new UploadReadSendStatusUI(this, stateContext);
    }
}
