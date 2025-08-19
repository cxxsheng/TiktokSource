package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.utils;

import X.C0FEA;
import X.C0MPA;
import X.C1723450uqC;
import X.C1754050vdY;
import X.C20437114rG;
import X.InterfaceC557060LmH;
import Y.AConsumerS100S0100000_13;
import Y.AOSubscribeS763S0100000_12;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SystemContentExtKt {
    public static final void LIZ(Message currentMessage) {
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(currentMessage.getConversationId());
        if (C1754050vdY.LJ().LIZ.getInt("key_disable_shaore_notice", 0) < 3) {
            if (System.currentTimeMillis() - C1754050vdY.LJ().LIZ.getLong("key_disable_share_notice_time", 0L) > 604800000) {
                GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
                if (GroupConfigsManager.LJLZ(conversationLJII)) {
                    Keva keva = C1754050vdY.LJ().LIZ;
                    keva.storeInt("key_disable_shaore_notice", keva.getInt("key_disable_shaore_notice", 0) + 1);
                    C1754050vdY.LJ().LIZ.storeLong("key_disable_share_notice_time", System.currentTimeMillis());
                    IMLog.i("canShowDisableShareNotice");
                    Observable.create(new AOSubscribeS763S0100000_12(conversationLJII, 11)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) AFLambdaS367S0000000_13.get$arr$(116), 47), new AConsumerS100S0100000_13((Function1) AFLambdaS367S0000000_13.get$arr$(117), 47));
                }
            }
        }
    }

    public static final Message LIZIZ(Conversation conversation) {
        String conversationId;
        SystemContent systemContent = new SystemContent();
        systemContent.setType(100124);
        systemContent.setTips(C0FEA.LIZ(R.string.__res_0x7f113f3f));
        SystemContent.Key[] keyArr = new SystemContent.Key[1];
        SystemContent.Key key = new SystemContent.Key();
        key.setAction(4);
        key.setLink("aweme://chat/group_managment");
        key.setKey(ProfileManager.VERSION);
        key.setName(C0FEA.LIZ(R.string.__res_0x7f113f40));
        Pair[] pairArr = new Pair[2];
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        pairArr[0] = new Pair("conversation_id", conversationId);
        pairArr[1] = new Pair("enter_from", "chat");
        key.setExtra(MapsKt__MapsKt.mapOf(pairArr));
        keyArr[0] = key;
        systemContent.setTemplate(keyArr);
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
        builderLIZ.conversation(conversation);
        builderLIZ.content(GsonUtil.LJIIJJI(systemContent));
        builderLIZ.msgType(1);
        Message messageBuild = builderLIZ.build();
        messageBuild.setMsgStatus(5);
        messageBuild.putLocalCache(-1, Boolean.TRUE);
        return messageBuild;
    }
}
