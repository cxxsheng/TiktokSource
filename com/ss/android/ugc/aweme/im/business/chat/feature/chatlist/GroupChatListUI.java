package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist;

import X.InterfaceC1709380uTV;
import X.InterfaceC1715960ue7;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListUI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupChatListUI extends ChatListUI {
    public final InterfaceC1715960ue7 actionParam;

    /* renamed from: getActionParam, reason: collision with other method in class */
    public InterfaceC1715960ue7 m859getActionParam() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public /* bridge */ /* synthetic */ InterfaceC1709380uTV getActionParam() {
        m859getActionParam();
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public ChatListLogic provideLogic() {
        return new GroupChatListLogic(getInjectionAware());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GroupChatListUI(InterfaceC1728110uxi ripsContext) {
        this(ripsContext, null);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupChatListUI(InterfaceC1728110uxi ripsContext, InterfaceC1715960ue7 interfaceC1715960ue7) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
