package com.ss.android.ugc.aweme.im.format.chatroom.single;

import X.C1708080uRP;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.format.rips.title.FormatHalfTitleLogical;
import com.ss.android.ugc.aweme.im.format.rips.title.FormatHalfTitleUI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class HalfFormatSingleChatRoomRootUI extends FormatSingleChatRoomRootUI {
    @Override // com.ss.android.ugc.aweme.im.format.chatroom.single.FormatSingleChatRoomRootUI, com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootUI, com.ss.android.ugc.aweme.rips.RootUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.format.chatroom.single.FormatSingleChatRoomRootUI, com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootUI
    public void bindTitle() {
        FormatHalfTitleUI formatHalfTitleUI = new FormatHalfTitleUI(getRipsContext());
        linkToParent(formatHalfTitleUI);
        getRipsContext().bindInternal(formatHalfTitleUI, R.id.dgz, FormatHalfTitleUI.class, FormatHalfTitleLogical.class, C1708080uRP.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HalfFormatSingleChatRoomRootUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
