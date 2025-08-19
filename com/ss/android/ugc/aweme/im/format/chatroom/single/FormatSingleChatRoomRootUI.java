package com.ss.android.ugc.aweme.im.format.chatroom.single;

import X.C1708080uRP;
import X.C969850bEi;
import X.InterfaceC1728110uxi;
import android.app.Activity;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootUI;
import com.ss.android.ugc.aweme.im.format.rips.title.FormatTitleLogical;
import com.ss.android.ugc.aweme.im.format.rips.title.FormatTitleUI;
import com.ss.android.ugc.aweme.im.format.rips.topbar.FormatSingleChatTopbarLogic;
import com.ss.android.ugc.aweme.im.format.rips.topbar.FormatSingleChatTopbarUI;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class FormatSingleChatRoomRootUI extends FormatChatRoomRootUI {
    @Override // com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootUI, com.ss.android.ugc.aweme.rips.RootUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootUI, com.ss.android.ugc.aweme.rips.RipsUI
    public /* bridge */ /* synthetic */ BasicRipsLogic provideLogic() {
        return provideLogic();
    }

    @Override // com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootUI, com.ss.android.ugc.aweme.rips.RipsUI
    public FormatChatRoomRootLogic provideLogic() {
        return new FormatSingleChatRoomRootLogic(getInjectionAware());
    }

    @Override // com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootUI
    public void bindLoadingView() {
        FormatLoadingUI formatLoadingUI = new FormatLoadingUI(getRipsContext());
        linkToParent(formatLoadingUI);
        getRipsContext().bindInternal(formatLoadingUI, R.id.loading_view, FormatLoadingUI.class, FormatLoadingLogical.class, C1708080uRP.class);
    }

    @Override // com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootUI
    public void bindMessageList() {
        FormatSingleChatListUI formatSingleChatListUI = new FormatSingleChatListUI(getRipsContext());
        linkToParent(formatSingleChatListUI);
        getRipsContext().bindInternal(formatSingleChatListUI, R.id.dfz, FormatSingleChatListUI.class, ChatListLogic.class, C1708080uRP.class);
    }

    @Override // com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootUI
    public void bindTitle() {
        FormatTitleUI formatTitleUI = new FormatTitleUI(getRipsContext());
        linkToParent(formatTitleUI);
        getRipsContext().bindInternal(formatTitleUI, R.id.dgz, FormatTitleUI.class, FormatTitleLogical.class, C1708080uRP.class);
    }

    @Override // com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootUI
    public void bindTopTips() {
        FormatSingleChatTopbarUI formatSingleChatTopbarUI = new FormatSingleChatTopbarUI(getRipsContext());
        linkToParent(formatSingleChatTopbarUI);
        getRipsContext().bindInternal(formatSingleChatTopbarUI, R.id.xof, FormatSingleChatTopbarUI.class, FormatSingleChatTopbarLogic.class, C969850bEi.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatSingleChatRoomRootUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Activity activity;
        Window window;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        if (ABIMExperienceOptPart1.LJIILJJIL() && (activity = (Activity) getInjectionAware().get(Activity.class, null)) != null && (window = activity.getWindow()) != null && window.getStatusBarColor() != 0) {
            window.setStatusBarColor(0);
        }
    }
}
