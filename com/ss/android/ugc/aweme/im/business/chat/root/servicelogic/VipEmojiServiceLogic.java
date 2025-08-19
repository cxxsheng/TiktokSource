package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.InterfaceC1728110uxi;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class VipEmojiServiceLogic extends RipsServiceLogic {
    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        EmojiServiceProxy.get().LJJIIZI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipEmojiServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
