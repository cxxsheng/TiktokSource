package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate;

import X.C0MYI;
import X.C1705470uNC;
import X.C1706890uPU;
import X.C539450Kyy;
import X.InterfaceC1702310uI6;
import X.InterfaceC1706870uPS;
import X.InterfaceC2170808Vr;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.BaseReadSendStatusService;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.ReadSendStatusManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ReadStateUIService extends BaseReadSendStatusService {
    public final Lazy LJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReadStateUIService(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(fragmentActivity, 502));
    }

    @Override // X.InterfaceC1702120uHn
    public final void LIZ(BasicViewHolder<?> vh, Message msg) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ReadSendStatusManager.LazyBlock lazyBlock = (ReadSendStatusManager.LazyBlock) ((LinkedHashMap) this.LIZLLL).get(vh);
        if (lazyBlock == null) {
            return;
        }
        C0MYI c0myi = (C0MYI) lazyBlock.LIZ();
        if (c0myi != null) {
            c0myi.detach();
        }
        C1706890uPU c1706890uPU = C1705470uNC.LIZ(this.LIZ).a;
        Object objLIZ = lazyBlock.LIZ();
        Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate.SelfMsgObsever");
        c1706890uPU.LIZJ(msg, (InterfaceC1706870uPS) objLIZ);
    }

    @Override // X.InterfaceC1702120uHn
    public final InterfaceC2170808Vr LIZIZ(BasicViewHolder<?> vh, Message message, InterfaceC1702310uI6 provider) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (message.isSelf() && !message.isRecalled() && !message.isDeleted() && message.isSuccessOrNormal()) {
            IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bind msg ");
            sb.append(message.getMsgId());
            sb.append(' ');
            sb.append(message.getMsgType());
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
            ReadSendStatusManager.LazyBlock lazyBlock = (ReadSendStatusManager.LazyBlock) ((LinkedHashMap) this.LIZLLL).get(vh);
            if (lazyBlock == null) {
                return null;
            }
            C0MYI c0myi = (C0MYI) lazyBlock.LIZ();
            if (c0myi != null) {
                c0myi.LIZ(message, LIZLLL(message, provider).LIZ());
            }
            if (!C539450Kyy.LIZLLL(message)) {
                C1706890uPU c1706890uPU = C1705470uNC.LIZ(this.LIZ).a;
                LifecycleOwner lifecycleOwner = (LifecycleOwner) this.LJ.getValue();
                Intrinsics.checkNotNullExpressionValue(lifecycleOwner, "<get-lifeCycleOwner>(...)");
                Object objLIZ = lazyBlock.LIZ();
                Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate.SelfMsgObsever");
                c1706890uPU.LIZ(lifecycleOwner, message, (InterfaceC1706870uPS) objLIZ);
            }
            return null;
        }
        this.LIZJ.remove(message.getUuid());
        LIZ(vh, message);
        return null;
    }
}
