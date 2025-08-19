package com.ss.android.ugc.aweme.im.sdk.chat;

import X.C0K4F;
import X.C0LKR;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1754270vdu;
import android.content.Context;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.picker.ActionChain;
import com.ss.android.ugc.aweme.im.picker.ChainAction;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class EnterChatAction extends ChainAction {
    public final Context LIZLLL;
    public final ChatEnterParams LJ;

    @Override // com.ss.android.ugc.aweme.im.picker.ChainAction
    public final void LIZ(int i, Map<String, String> formalChainParams) {
        CheckMsgInfo checkMsgInfo;
        ChatRoomEnterType chatRoomEnterType;
        String str;
        String str2;
        boolean z;
        boolean z2;
        Map<String, String> mobParams;
        Map<String, String> mobParams2;
        Map<String, String> mobParams3;
        Integer statusCode;
        Intrinsics.checkNotNullParameter(formalChainParams, "formalChainParams");
        this.LIZIZ = i;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(formalChainParams);
        String str3 = formalChainParams.get("cid");
        String str4 = formalChainParams.get("check_msg");
        boolean z3 = true;
        if (str4 == null || (checkMsgInfo = (CheckMsgInfo) C0K4F.LIZIZ(CheckMsgInfo.class, str4)) == null || ((statusCode = checkMsgInfo.getStatusCode()) != null && statusCode.intValue() == 0)) {
            checkMsgInfo = null;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str3);
        if (conversationLJII != null && conversationLJII.isSingleChat()) {
            chatRoomEnterType = ChatRoomEnterType.TypeFriend;
        } else {
            chatRoomEnterType = ChatRoomEnterType.TypeGroup;
        }
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        Context contextLIZJ = this.LIZLLL;
        if (contextLIZJ == null) {
            contextLIZJ = C1740710vI2.LIZJ();
        }
        C0LKR c0lkr = new C0LKR(chatRoomEnterType.getIntValue());
        c0lkr.LIZLLL = str3;
        ChatEnterParams chatEnterParams = this.LJ;
        if (chatEnterParams == null || (mobParams3 = chatEnterParams.getMobParams()) == null || (str = mobParams3.get("enter_from")) == null) {
            str = "message";
        }
        c0lkr.LJI = str;
        ChatEnterParams chatEnterParams2 = this.LJ;
        if (chatEnterParams2 == null || (mobParams2 = chatEnterParams2.getMobParams()) == null || (str2 = mobParams2.get("enter_method")) == null) {
            str2 = "create_group";
        }
        c0lkr.LJII = str2;
        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        ChatEnterParams chatEnterParams3 = this.LJ;
        if (chatEnterParams3 != null && chatEnterParams3.getEnterChatWithFloatMode()) {
            z = true;
        } else {
            z = false;
        }
        businessExtra.setNeedHalfScreen(z);
        businessExtra.setEnterFromEnum(9);
        businessExtra.setGroupCheckMsg(checkMsgInfo);
        ChatEnterParams chatEnterParams4 = this.LJ;
        if (chatEnterParams4 != null && chatEnterParams4.getAutoFocus()) {
            z2 = true;
        } else {
            z2 = false;
        }
        businessExtra.setAutoFocus(z2);
        ChatEnterParams chatEnterParams5 = this.LJ;
        if (chatEnterParams5 == null || !chatEnterParams5.getWithFastEmoji()) {
            z3 = false;
        }
        businessExtra.setWithFastEmoji(z3);
        c0lkr.LJIIIIZZ = businessExtra;
        ChatEnterParams chatEnterParams6 = this.LJ;
        if (chatEnterParams6 != null && (mobParams = chatEnterParams6.getMobParams()) != null) {
            c0lkr.LIZIZ(mobParams);
        }
        iChatRoomServiceLIZIZ.LJJLIIIJJI(contextLIZJ, c0lkr.LIZ(), AFLambdaS365S0000000_12.get$arr$(387));
        this.LIZJ.invoke(linkedHashMap, Boolean.FALSE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterChatAction(Context context, ActionChain chain, ChatEnterParams chatEnterParams, Long l) {
        super(chain, l);
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.LIZLLL = context;
        this.LJ = chatEnterParams;
    }
}
