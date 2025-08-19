package com.ss.android.ugc.aweme.im.sdk.chat.rips.service;

import X.InterfaceC1728110uxi;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.EnterChatResponse;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class AbsEnterChatRequestServiceLogic extends RipsServiceLogic {
    public abstract Map<Integer, EnterChatResponse> LJIILLIIL();

    public abstract void LJIIZILJ(LifecycleOwner lifecycleOwner, Observer<EnterChatResponse> observer);

    public abstract Map<String, String> LJIJ();

    public abstract void LJIJI(Conversation conversation, int i, Map<String, String> map, IMUser iMUser, Message message, Long l, Boolean bool);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsEnterChatRequestServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
