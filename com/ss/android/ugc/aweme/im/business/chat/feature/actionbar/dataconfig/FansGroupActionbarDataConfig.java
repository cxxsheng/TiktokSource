package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dataconfig;

import X.C1720070ukk;
import X.C1721670unK;
import X.C1721850unc;
import X.C1723450uqC;
import X.C1724170urM;
import X.C966310b90;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.im.abtest.ABServiceAcbSceneUnify;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FansGroupActionbarDataConfig extends BaseActionbarDataConfig {
    public final Lazy LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FansGroupActionbarDataConfig(SessionInfo sessionInfo) {
        super(sessionInfo);
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(303));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dataconfig.BaseActionbarDataConfig
    public final int LIZJ(List<C1721850unc> showInfo) {
        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
        int size = showInfo.size();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.LIZ.getConversationId());
        if (conversationLJII != null && conversationLJII.getLastMessage() != null) {
            return showInfo.size() - size;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dataconfig.BaseActionbarDataConfig
    public final List<C1721670unK> LIZ(InputPanelParams params, C1720070ukk refreshActionbarConfigParam) {
        GroupSessionInfo groupSessionInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(refreshActionbarConfigParam, "refreshActionbarConfigParam");
        SessionInfo sessionInfo = this.LIZ;
        if ((sessionInfo instanceof GroupSessionInfo) && sessionInfo != null) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
            if (C966310b90.LIZ(conversationLJII) && ((conversationLJII != null && !ConversationExtKt.LLILL(conversationLJII)) || ABServiceAcbSceneUnify.LIZ())) {
                refreshActionbarConfigParam.LIZLLL = (C1724170urM) this.LIZLLL.getValue();
            }
        }
        List<C1721670unK> list = LIZIZ(params, refreshActionbarConfigParam).LIZIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (C1721670unK c1721670unK : list) {
            SessionInfo sessionInfo2 = this.LIZ;
            if ((sessionInfo2 instanceof GroupSessionInfo) && (groupSessionInfo = (GroupSessionInfo) sessionInfo2) != null) {
                int groupRole = groupSessionInfo.getGroupRole();
                GroupRole groupRole2 = GroupRole.OWNER;
                if (groupRole == groupRole2.getValue()) {
                    c1721670unK.LJIILJJIL = -400;
                } else if (groupSessionInfo.getGroupRole() != groupRole2.getValue()) {
                    c1721670unK.LJIILJJIL = -300;
                }
            }
            arrayList.add(c1721670unK);
        }
        return arrayList;
    }
}
