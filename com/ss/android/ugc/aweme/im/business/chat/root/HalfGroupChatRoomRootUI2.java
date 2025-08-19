package com.ss.android.ugc.aweme.im.business.chat.root;

import X.InterfaceC1728110uxi;
import android.app.Activity;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class HalfGroupChatRoomRootUI2 extends GroupChatRoomRootUI2 {
    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUI2, com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d17fd;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.GroupChatRoomRootUI2, com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUI2, com.ss.android.ugc.aweme.rips.RootUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUI2
    public Window getKeyboardHelperWindow() {
        return ((Activity) getInjectionAware().get(FragmentActivity.class, null)).getWindow();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HalfGroupChatRoomRootUI2(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
