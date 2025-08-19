package com.ss.android.ugc.aweme.im.business.chat.feature.input.old;

import X.C0FQE;
import X.C1713370uZw;
import X.C1717200ug7;
import X.C1717210ug8;
import X.C1717220ug9;
import X.C1724700usD;
import android.content.Context;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIMsgAtUtil;
import com.ss.android.ugc.aweme.im.sdk.aidouble.SingleAIDoubleHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.ComponentInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.RecommendQuickReply;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import com.ss.android.ugc.aweme.im.service.event.ChatRoomEvent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

@Deprecated(message = "参见InputDrawerUI，重构实验中，本类为对照组，预期废弃，变动更改请同步至实验组代码")
/* loaded from: classes29.dex */
public class SingleInputLogic extends InputLogic {
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic
    public String getAiExt() {
        return SingleAIDoubleHelper.LIZ(getMSessionInfo().getConversationId(), super.getAiExt());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleInputLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic
    public void sendComponentInfoMessage(Context context, C1717200ug7 c1717200ug7) {
        ComponentInfo componentInfoLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (c1717200ug7 != null && (componentInfoLIZ = c1717200ug7.LIZ()) != null) {
            C1713370uZw.LJFF(context, getMSessionInfo().getConversationId(), componentInfoLIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic
    public void onSendMsgResponse(Conversation conversation, Message msg) throws JSONException {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (getMSessionInfo() instanceof SingleSessionInfo) {
            SessionInfo mSessionInfo = getMSessionInfo();
            Intrinsics.checkNotNull(mSessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
            C1724700usD.LIZLLL(((SingleSessionInfo) mSessionInfo).getImAdLog());
            if (getMSessionInfo().getScene() == 24) {
                ChatRoomEvent chatRoomEvent = new ChatRoomEvent();
                chatRoomEvent.LIZ = "event_message";
                EventBusWrapper.post(chatRoomEvent);
            }
        }
        PetAIMsgAtUtil.LJFF(conversation, msg, getMSessionInfo());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic
    public void addSmartAssistantMessageExt(Map<String, String> ext, C1717210ug8 c1717210ug8, C1717220ug9 c1717220ug9) {
        SuggestMsg suggestMsgLIZJ;
        Long lLIZIZ;
        Intrinsics.checkNotNullParameter(ext, "ext");
        RecommendQuickReply recommendQuickReplyLIZ = null;
        if (c1717210ug8 != null) {
            suggestMsgLIZJ = c1717210ug8.LIZJ();
            lLIZIZ = c1717210ug8.LIZIZ();
        } else {
            suggestMsgLIZJ = null;
            lLIZIZ = null;
        }
        if (c1717220ug9 != null) {
            recommendQuickReplyLIZ = c1717220ug9.LIZ();
        }
        C1713370uZw.LIZ(ext, suggestMsgLIZJ, lLIZIZ, recommendQuickReplyLIZ, "quote", C0FQE.LIZ(), getMSessionInfo().getSingleChatFromUserId());
    }
}
