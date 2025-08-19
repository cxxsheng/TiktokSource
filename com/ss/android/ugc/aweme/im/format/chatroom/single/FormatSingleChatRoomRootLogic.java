package com.ss.android.ugc.aweme.im.format.chatroom.single;

import com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FormatSingleChatRoomRootLogic extends FormatChatRoomRootLogic {
    @Override // com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        attach(AFLambdaS392S0000000_34.get$arr$(204));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatSingleChatRoomRootLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }
}
