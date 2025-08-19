package com.ss.android.ugc.aweme.im.business.chat.feature.title.component;

import X.C1721370umq;
import X.C1750140vXF;
import com.ss.android.ugc.aweme.im.abtest.ABTestTitleBarActiveLocationOpt;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.List;
import kotlin.jvm.internal.ALambdaS41S0010000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class ChatAvatarLogical extends BasicRipsLogic<C1721370umq> implements ChatAvatarApi {
    public void initActiveView() {
    }

    public void performClick() {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatAvatarApi
    public boolean isOnlineDotShowing() {
        C1721370umq state = getState();
        if (state == null || !state.e) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatAvatarLogical(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatAvatarApi
    public void updateActiveView(boolean z, SessionInfo sessionInfo) {
        List<Long> roleIds;
        IMUser singleChatFromUser;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        IMUser singleChatFromUser2 = sessionInfo.getSingleChatFromUser();
        if (singleChatFromUser2 != null) {
            roleIds = singleChatFromUser2.getRoleIds();
        } else {
            roleIds = null;
        }
        C1750140vXF c1750140vXF = C1750140vXF.LIZ;
        if (C1750140vXF.LIZJ(roleIds)) {
            setState(new ALambdaS41S0010000_34(z, 10));
            return;
        }
        if (!ABTestTitleBarActiveLocationOpt.LIZ()) {
            return;
        }
        if ((!(sessionInfo instanceof SingleSessionInfo) || (singleChatFromUser = sessionInfo.getSingleChatFromUser()) == null || singleChatFromUser.getFollowStatus() != 2) && !(sessionInfo instanceof GroupSessionInfo)) {
            return;
        }
        setState(new ALambdaS41S0010000_34(z, 11));
    }
}
