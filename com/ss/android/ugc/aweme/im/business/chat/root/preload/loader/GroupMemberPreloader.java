package com.ss.android.ugc.aweme.im.business.chat.root.preload.loader;

import X.AbstractC1712730uYu;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.PreloadScene;
import com.ss.android.ugc.aweme.im.sdk.abtest.ConvCellSmartPredictConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.service.model.ChatEarlyPreloadParam;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupMemberPreloader extends AbstractC1712730uYu {
    public static final GroupMemberPreloader LIZIZ = new GroupMemberPreloader();

    @Override // X.AbstractC1712730uYu
    public final boolean LJIIIIZZ() {
        return ConvCellSmartPredictConfig.LIZIZ();
    }

    @Override // X.AbstractC1712730uYu
    public final void LIZLLL(ChatEarlyPreloadParam p, PreloadScene preloadScene) {
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(preloadScene, "preloadScene");
        String sessionId = p.getSessionId();
        int chatType = p.getChatType();
        if (sessionId != null && chatType == 3) {
            GroupMemberManager.LJIIJ(sessionId);
        }
    }

    @Override // X.AbstractC1712730uYu
    public final void LJFF(SessionInfo sessionInfo, PreloadScene preloadScene) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(preloadScene, "preloadScene");
        String conversationId = sessionInfo.getConversationId();
        int chatType = sessionInfo.getChatType();
        if (conversationId != null && chatType == 3) {
            GroupMemberManager.LJIIJ(conversationId);
        }
    }

    @Override // X.AbstractC1712730uYu
    public final void LJ(SessionInfo sessionInfo, List<Message> list) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (list != null) {
            for (Message message : list) {
                GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                GroupMemberManager.LJII(message.getSender(), sessionInfo.getConversationId(), "GroupMemberPreloader", AFLambdaS392S0000000_34.get$arr$(197));
            }
        }
    }
}
