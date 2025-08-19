package com.ss.android.ugc.aweme.im.format.chatroom;

import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.RootLogic;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class FormatChatRoomRootLogic extends RootLogic {
    public final SessionInfo sessionInfo;

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        attach(new ALambdaS918S0100000_34(this, 702));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatChatRoomRootLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }
}
