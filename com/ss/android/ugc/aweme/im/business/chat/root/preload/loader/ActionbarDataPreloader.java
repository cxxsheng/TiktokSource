package com.ss.android.ugc.aweme.im.business.chat.root.preload.loader;

import X.AbstractC1712730uYu;
import X.C0FF8;
import X.C1715400udD;
import X.C1721670unK;
import X.C1723450uqC;
import X.C1754620veT;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.PreloadScene;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.ConversationCellSmartPredictHelper;
import com.ss.android.ugc.aweme.im.sdk.abtest.ConvCellSmartPredictConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.ChatEarlyPreloadParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS159S1100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ActionbarDataPreloader extends AbstractC1712730uYu {
    public static final ActionbarDataPreloader LIZIZ = new ActionbarDataPreloader();
    public static final Map<String, List<C1721670unK>> LIZJ = new LinkedHashMap();

    @Override // X.AbstractC1712730uYu
    public final void LIZJ() {
        super.LIZJ();
        ((LinkedHashMap) LIZJ).clear();
    }

    @Override // X.AbstractC1712730uYu
    public final boolean LJIIIIZZ() {
        return ((C1715400udD) ConvCellSmartPredictConfig.LIZIZ.getValue()).LIZIZ();
    }

    @Override // X.AbstractC1712730uYu
    public final void LJI(int i, String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        super.LJI(i, cid);
        LIZJ.remove(cid);
    }

    @Override // X.AbstractC1712730uYu
    public final boolean LIZ(String cid, PreloadScene preloadScene) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(preloadScene, "preloadScene");
        if (ConversationCellSmartPredictHelper.LIZ(cid)) {
            LIZJ.remove(cid);
            return true;
        }
        super.LIZ(cid, preloadScene);
        return false;
    }

    @Override // X.AbstractC1712730uYu
    public final void LIZLLL(ChatEarlyPreloadParam p, PreloadScene preloadScene) {
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(preloadScene, "preloadScene");
        LJIIIZ(p.getSessionId(), p.getChatType(), p.getImUser(), preloadScene);
    }

    @Override // X.AbstractC1712730uYu
    public final void LJFF(SessionInfo sessionInfo, PreloadScene preloadScene) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(preloadScene, "preloadScene");
        LJIIIZ(sessionInfo.getConversationId(), sessionInfo.getChatType(), sessionInfo.getSingleChatFromUser(), preloadScene);
    }

    public final void LJIIIZ(String str, int i, IMUser iMUser, PreloadScene preloadScene) {
        if (str == null || LIZJ.containsKey(str)) {
            return;
        }
        long jLJ = C1754620veT.LJ(str);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null && conversationLJII.isSingleChat()) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = String.valueOf(jLJ);
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "ActionbarDataPreloader-preload";
            IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS159S1100000_34(conversationLJII, str, 6));
        }
    }
}
