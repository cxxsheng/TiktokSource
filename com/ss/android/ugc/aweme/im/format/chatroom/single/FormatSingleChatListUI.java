package com.ss.android.ugc.aweme.im.format.chatroom.single;

import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.SingleChatListUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FormatSingleChatListUI extends SingleChatListUI {
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.SingleChatListUI, com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.SingleChatListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public /* bridge */ /* synthetic */ BasicRipsLogic provideLogic() {
        return provideLogic();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.SingleChatListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public ChatListLogic provideLogic() {
        return new FormatSingleChatListLogic(getInjectionAware());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatSingleChatListUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
