package com.ss.android.ugc.aweme.im.sdk.chat.rips.service;

import X.InterfaceC1728110uxi;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatBusinessServiceLogic;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class BaseChatBusinessServiceLogic extends ChatBusinessServiceLogic {
    public static final /* synthetic */ int d = 0;

    public abstract void LJIILLIIL(int i);

    public abstract MutableLiveData<Conversation> LJIIZILJ();

    public abstract MutableLiveData<Conversation> LJIJ();

    public abstract Map<String, String> LJIJI();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseChatBusinessServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
