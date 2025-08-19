package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor;

import X.AbstractC1744630vOM;
import X.C1744610vOK;
import X.C1744670vOQ;
import X.C1744680vOR;
import X.InterfaceC1745080vP5;
import X.InterfaceC1745090vP6;
import X.InterfaceC558370LoO;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.action.VideoMessageSenderAction;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class VideoConcurrentMediaUploadSendMessage extends AbstractC1744630vOM {
    public final VideoMessageSenderAction LIZLLL;

    @Override // X.AbstractC1744630vOM
    public final InterfaceC558370LoO LJFF() {
        return new C1744680vOR(this);
    }

    @Override // X.InterfaceC1745050vP2
    public final InterfaceC1745080vP5 getAction() {
        IMLog2.LJIIJ(IMModuleTag.NEW_IM_MEDIA_SEND, "getAction start", null);
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1745050vP2
    public final InterfaceC1745090vP6 LIZ() {
        IMLog2.LJIIJ(IMModuleTag.NEW_IM_MEDIA_SEND, "getFileUpLoader start", null);
        C1744670vOQ c1744670vOQ = new C1744670vOQ();
        c1744670vOQ.LIZ = new ALambdaS918S0100000_34(this, 690);
        return c1744670vOQ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoConcurrentMediaUploadSendMessage(C1744610vOK uploadContext) {
        super(uploadContext);
        Intrinsics.checkNotNullParameter(uploadContext, "uploadContext");
        this.LIZLLL = new VideoMessageSenderAction(new ALambdaS918S0100000_34(this, 691));
    }
}
