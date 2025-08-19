package com.ss.android.ugc.aweme.im.business.chat.root;

import X.C1719010uj2;
import X.C1719280ujT;
import X.InterfaceC1728110uxi;
import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.StrangerCanSendPicComponent;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatPushLoadingExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.components.common.MarkReadComponent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class SingleChatRoomRootUI2 extends ChatRoomRootUI2 {
    public static final C1719010uj2 Companion = new Object() { // from class: X.0uj2
    };

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUI2, com.ss.android.ugc.aweme.rips.RootUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUI2, com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public ChatRoomRootLogic2 provideLogic() {
        return new SingleChatRoomRootLogic2(getInjectionAware());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUI2
    public C1719280ujT buildRootComponentWrapper() {
        SingleSessionInfo singleSessionInfo;
        IMUser fromUser;
        C1719280ujT c1719280ujTBuildRootComponentWrapper = super.buildRootComponentWrapper();
        Object obj = c1719280ujTBuildRootComponentWrapper.getInjectionAware().get(SessionInfo.class, null);
        if ((obj instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) obj) != null && ((fromUser = singleSessionInfo.getFromUser()) == null || fromUser.getFollowStatus() != 2)) {
            c1719280ujTBuildRootComponentWrapper.LJIIL(new StrangerCanSendPicComponent(singleSessionInfo));
        }
        c1719280ujTBuildRootComponentWrapper.LJIIL(new MarkReadComponent(getSessionInfo().getConversationId()));
        return c1719280ujTBuildRootComponentWrapper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleChatRoomRootUI2(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUI2, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        CardView cardView;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        if (getSessionInfo().getPreloadMsgSerialId() > 0 && ImEnterChatPushLoadingExp.LIZ() && (cardView = (CardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._0v9_res_0x7f0aaef5)) != null) {
            cardView.setCardBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(myView.getContext(), R.color.transparent));
            IMExtKt.setLeftMargin(cardView, 0);
            IMExtKt.LJIILJJIL(cardView, 0);
            IMExtKt.LJIILL(cardView, 0);
            cardView.setCardElevation(0.0f);
            cardView.setRadius(0.0f);
        }
    }
}
