package com.ss.android.ugc.aweme.im.sdk.chat.rips.root.thread;

import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootLogic2;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUI2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ThreadRootUI2 extends ChatRoomRootUI2 {
    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUI2
    public boolean checkMultiChat() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUI2, com.ss.android.ugc.aweme.rips.RootUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUI2
    public boolean supportSleepNotice() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public ChatRoomRootLogic2 provideLogic() {
        return new ThreadRootLogic2(getInjectionAware());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadRootUI2(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
