package com.ss.android.ugc.aweme.im.sdk.chat.rips.list.consult;

import X.C558280LoF;
import X.InterfaceC1728110uxi;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListUI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ConsultChatListUI extends ChatListUI {
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public ChatListLogic provideLogic() {
        return new ConsultChatListLogic(getInjectionAware());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConsultChatListUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        myView.setBackgroundColor(C558280LoF.LIZIZ());
    }
}
