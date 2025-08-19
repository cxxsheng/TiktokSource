package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading;

import X.InterfaceC1728110uxi;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class BasicLoadingService extends RipsServiceLogic {
    public abstract void LJIILLIIL(List list, List list2);

    public abstract void LJIIZILJ(int i, List<Message> list, List<Message> list2);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicLoadingService(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
