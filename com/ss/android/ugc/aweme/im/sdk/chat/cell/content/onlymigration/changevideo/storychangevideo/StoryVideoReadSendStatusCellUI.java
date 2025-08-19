package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.changevideo.storychangevideo;

import X.C0MYI;
import X.C2171008Vt;
import X.InterfaceC2170908Vs;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.SendCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.StoryVideoReadSendStatusController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.UploadReadSendStatusUI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StoryVideoReadSendStatusCellUI extends SendCellUI {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.SendCellUI
    public InterfaceC2170908Vs provideController() {
        return new StoryVideoReadSendStatusController(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.SendCellUI
    public C0MYI provideUI(C2171008Vt stateContext) {
        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
        return new UploadReadSendStatusUI(this, stateContext);
    }
}
