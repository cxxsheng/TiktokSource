package com.ss.android.ugc.aweme.im.business.chat.root;

import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.SingleEnterpriseUserServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.SingleRoleNoticeServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant.SingleSmartAssistantServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.onlinestatus.SingleUserActiveServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.SingleClearStrangerServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomTopBannerServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.SingleCloneXServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.SingleConversationLabelServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.SingleObserveUserUpdateServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.SingleSendUserActionServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.SingleWidgetGuideDialogServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SingleChatRoomRootLogic2 extends ChatRoomRootLogic2 {
    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootLogic2, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        boolean z = false;
        if (getSessionInfo() instanceof SingleSessionInfo) {
            SessionInfo sessionInfo = getSessionInfo();
            Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
            IMUser fromUser = ((SingleSessionInfo) sessionInfo).getFromUser();
            if (fromUser != null && fromUser.isOverSeaUser() == 1) {
                z = true;
            }
        }
        if (!PlatformAbility.LIZIZ.getAccount().getCurUser().isOverseaNewUser() && !z) {
            attach(new ALambdaS918S0100000_34(this, 660));
        } else {
            attach(AFLambdaS392S0000000_34.get$arr$(195));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleChatRoomRootLogic2(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootLogic2
    public boolean serviceLogicCanOptInner(Class<? extends RipsServiceLogic> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (super.serviceLogicCanOptInner(clazz) || Intrinsics.areEqual(clazz, SingleUserActiveServiceLogic.class) || Intrinsics.areEqual(clazz, SingleClearStrangerServiceLogic.class) || Intrinsics.areEqual(clazz, SingleCloneXServiceLogic.class) || Intrinsics.areEqual(clazz, SingleConversationLabelServiceLogic.class) || Intrinsics.areEqual(clazz, SingleEnterpriseUserServiceLogic.class) || Intrinsics.areEqual(clazz, SingleObserveUserUpdateServiceLogic.class) || Intrinsics.areEqual(clazz, ChatRoomTopBannerServiceLogic.class) || Intrinsics.areEqual(clazz, SingleRoleNoticeServiceLogic.class) || Intrinsics.areEqual(clazz, SingleSendUserActionServiceLogic.class) || Intrinsics.areEqual(clazz, SingleSmartAssistantServiceLogic.class) || Intrinsics.areEqual(clazz, SingleWidgetGuideDialogServiceLogic.class)) {
            return true;
        }
        return false;
    }
}
