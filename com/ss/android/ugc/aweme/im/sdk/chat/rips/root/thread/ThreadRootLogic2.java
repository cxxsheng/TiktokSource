package com.ss.android.ugc.aweme.im.sdk.chat.rips.root.thread;

import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootLogic2;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ThreadRootLogic2 extends ChatRoomRootLogic2 {
    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootLogic2, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        attach(new ALambdaS918S0100000_34(this, 816));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadRootLogic2(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }
}
