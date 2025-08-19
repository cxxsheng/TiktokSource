package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble;

import X.C1723450uqC;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.group.api.ability.AIDoubleShowModel;
import com.ss.android.ugc.aweme.im.sdk.common.ListViewModel;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS231S0300000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class AddedAIDoubleViewModel extends ListViewModel<AIDoubleShowModel> {
    public AddedAIDoubleViewModel() {
        if (Yk1().getValue() == null) {
            Yk1().setValue(new ArrayList());
        }
    }

    public final void kl1(String conversationId, Function1<? super List<AIDoubleShowModel>, Unit> callback) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        ConversationExtKt.LJJII(conversationLJII, Boolean.TRUE, new ALambdaS231S0300000_8(this, (AddedAIDoubleViewModel) callback, (Function1<? super List<AIDoubleShowModel>, Unit>) conversationLJII, (Conversation) 24));
    }
}
