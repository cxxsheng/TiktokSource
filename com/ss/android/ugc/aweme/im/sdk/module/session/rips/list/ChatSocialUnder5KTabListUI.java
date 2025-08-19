package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list;

import X.InterfaceC1728110uxi;
import X.InterfaceC2276871DxS;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ChatSocialUnder5KTabListUI extends ChatTabListUI implements InterfaceC2276871DxS {
    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ChatTabListUI, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ChatTabListUI, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, X.InterfaceC2276871DxS
    public String scopeName() {
        return "ChatSocialTabListUI";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ChatTabListUI, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public /* bridge */ /* synthetic */ BasicRipsLogic provideLogic() {
        return provideLogic();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ChatTabListUI, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public SessionListLogic provideLogic() {
        return new ChatTabListLogicUnder5K(getInjectionAware());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ChatTabListUI, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public /* bridge */ /* synthetic */ BaseSessionListLogic provideLogic() {
        return provideLogic();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatSocialUnder5KTabListUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
