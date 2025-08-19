package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.handler;

import X.C0MPV;
import X.C1714980ucX;
import X.C1723450uqC;
import X.C1729600v07;
import X.C1736010vAS;
import X.C1736020vAT;
import X.C1736030vAU;
import X.C20456814uR;
import X.C2119008Bt;
import X.C395410FVo;
import X.C568800MCl;
import X.C574440MYd;
import Y.ACallableS2S1110000_34;
import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.StrangeGreetEmojiViewModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.BaseOfflineNotificationManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellAdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.OfflineNotificationServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.viewmodel.KeyWordAnimateViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.resource.IMResourceManager;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS14S0600000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class StepTaskUtil {
    public static final Message LIZ = new Message();

    public static boolean LIZ(com.bytedance.im.core.model.Message message) {
        Conversation conversationLJII;
        GroupNoticeContent groupNoticeContent;
        if (message == null || message.getMsgType() != 1001 || (conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId())) == null || !conversationLJII.isGroupChat() || (ConversationExtKt.LJJJLZIJ(conversationLJII) != LiveAudienceAvatarConfig.DEFAULT && ConversationExtKt.LJJJLZIJ(conversationLJII) != "face_to_face")) {
            return false;
        }
        String content = message.getContent();
        Intrinsics.checkNotNullExpressionValue(content, "getContent(...)");
        try {
            groupNoticeContent = (GroupNoticeContent) GsonUtil.LJ(GroupNoticeContent.class, content);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.chatlist.ref.bu.ha.ste1", "gsutipagrnotcon2", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (groupNoticeContent == null || ((groupNoticeContent.getType() != 100100 && groupNoticeContent.getType() != 100113) || !groupNoticeContent.isFirstInvite())) {
            return false;
        }
        return true;
    }

    public static int LJIIIIZZ(List messages, com.bytedance.im.core.model.Message emojiMessage) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(emojiMessage, "emojiMessage");
        int i = 0;
        while (i < messages.size() && emojiMessage.getOrderIndex() <= ((com.bytedance.im.core.model.Message) messages.get(i)).getOrderIndex()) {
            i++;
        }
        return i;
    }

    public static void LJIIJ(List messages, OfflineNotificationServiceLogic offlineNotificationServiceLogic) {
        boolean z;
        BaseOfflineNotificationManager baseOfflineNotificationManager;
        Intrinsics.checkNotNullParameter(messages, "messages");
        long jLIZLLL = C568800MCl.LIZLLL();
        int i = 0;
        for (Object obj : messages) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            com.bytedance.im.core.model.Message message = (com.bytedance.im.core.model.Message) obj;
            if (jLIZLLL == message.getSender()) {
                z = true;
            } else {
                z = false;
            }
            if (offlineNotificationServiceLogic != null && (baseOfflineNotificationManager = offlineNotificationServiceLogic.c) != null) {
                baseOfflineNotificationManager.LJIIIZ(message, z);
            }
            i = i2;
        }
        if (offlineNotificationServiceLogic != null) {
            offlineNotificationServiceLogic.LJIILLIIL(1666L);
        }
    }

    public static void LIZIZ(Context context, List messageList) {
        StrangeGreetEmojiViewModel strangeGreetEmojiViewModelLIZ;
        MutableLiveData<Boolean> mutableLiveDataYk1;
        Intrinsics.checkNotNullParameter(messageList, "messageList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : messageList) {
            com.bytedance.im.core.model.Message message = (com.bytedance.im.core.model.Message) obj;
            if (message.isSelf() && message.getMsgType() != 1 && message.getMsgType() != 1006) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty() && (strangeGreetEmojiViewModelLIZ = C2119008Bt.LIZ(context)) != null && (mutableLiveDataYk1 = strangeGreetEmojiViewModelLIZ.Yk1()) != null) {
            mutableLiveDataYk1.postValue(Boolean.TRUE);
        }
    }

    public static void LIZJ(com.bytedance.im.core.model.Message message, Context context) {
        BaseContent baseContent;
        Integer numValueOf;
        StrangeGreetEmojiViewModel strangeGreetEmojiViewModelLIZ;
        MutableLiveData<Boolean> mutableLiveDataYk1;
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getMsgType() == 1) {
            if (message.getContentObj() == null) {
                message.setContentObj(C574440MYd.LIZ(message, null));
            }
            Object contentObj = message.getContentObj();
            if ((contentObj instanceof BaseContent) && (baseContent = (BaseContent) contentObj) != null && (numValueOf = Integer.valueOf(baseContent.getType())) != null) {
                if ((numValueOf.intValue() == 115 || numValueOf.intValue() == 203) && (strangeGreetEmojiViewModelLIZ = C2119008Bt.LIZ(context)) != null && (mutableLiveDataYk1 = strangeGreetEmojiViewModelLIZ.Yk1()) != null) {
                    mutableLiveDataYk1.postValue(Boolean.TRUE);
                }
            }
        }
    }

    public static void LIZLLL(SessionInfo sessionInfo, List list, IMUser iMUser) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(list, "list");
        if (C395410FVo.LIZIZ(sessionInfo.getSingleChatFromUser(), iMUser)) {
            C395410FVo.LIZ(sessionInfo.getSingleChatFromUser(), sessionInfo.getConversationId(), list);
        }
    }

    public static void LJ(AdapterController adapterController, SessionInfo sessionInfo, MutableLiveData lastMessageLiveData) {
        com.bytedance.im.core.model.Message lastMessage;
        Intrinsics.checkNotNullParameter(adapterController, "adapterController");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(lastMessageLiveData, "lastMessageLiveData");
        if (adapterController.LJIJI(AdapterController.TypeEnum.IN_MEMORY) >= 1) {
            lastMessage = adapterController.LJIILL(0, AdapterController.TypeEnum.IN_MEMORY);
        } else {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
            if (conversationLJII != null) {
                lastMessage = conversationLJII.getLastMessage();
            } else {
                lastMessage = null;
            }
        }
        lastMessageLiveData.postValue(lastMessage);
    }

    public static Pair LJII(Context viewContext, com.bytedance.im.core.model.Message message, SessionInfo sessionInfo, InjectionAware injection) {
        Intrinsics.checkNotNullParameter(viewContext, "viewContext");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(injection, "injection");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        C0MPV.LIZ("CellPerf/createInteractIfNeed", "", new ALambdaS14S0600000_34(viewContext, (Context) message, (com.bytedance.im.core.model.Message) sessionInfo, (SessionInfo) injection, (InjectionAware) booleanRef, (Ref.BooleanRef) objectRef, (Ref.ObjectRef<CellInteract>) 0));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create interact = ");
        sb.append(objectRef.element);
        sb.append(", thread=");
        sb.append(ThreadMethodProxy.currentThread().getName());
        IMLog.i("Cell/FindNotMatchCrash", StringBuilderCache.release(sb));
        return new Pair(objectRef.element, Boolean.valueOf(booleanRef.element));
    }

    public static void LJIIIZ(com.bytedance.im.core.model.Message msg, int i, int i2, int i3) throws JSONException {
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("flag=", 2);
            jSONObject.put("position=", i);
            jSONObject.put("size=", i2);
            jSONObject.put("item", GsonUtil.LJIIJJI(msg));
            jSONObject.put("chatType", i3);
            HashMap map = new HashMap();
            map.put("error_stack", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            C568800MCl.LJIIJ("im_same_msg_in_list", map);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.chatlist.ref.bu.ha.ste1", "lsammeinli", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static void LJFF(com.bytedance.im.core.model.Message message, boolean z, SessionInfo sessionInfo, IMUser iMUser, Context context) {
        String msgText;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (message == null || !C1736020vAT.LIZIZ(sessionInfo, iMUser)) {
            return;
        }
        if (!IMResourceManager.LJII() && !IMResourceManager.LJIIIZ()) {
            return;
        }
        if (message.getMsgType() != 104 && message.getMsgType() != 7) {
            msgText = null;
        } else if (message.getContentObj() instanceof TextContent) {
            Object contentObj = message.getContentObj();
            Intrinsics.checkNotNull(contentObj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent");
            msgText = ((TextContent) contentObj).getText();
        } else {
            msgText = C1729600v07.LIZJ(message);
        }
        if (TextUtils.isEmpty(msgText)) {
            return;
        }
        if (z) {
            Pattern pattern = C1736030vAU.LIZ;
            boolean zLIZIZ = C20456814uR.LIZIZ(message);
            Intrinsics.checkNotNull(msgText);
            C1736010vAS.LIZJ(msgText, zLIZIZ);
        }
        try {
            KeyWordAnimateViewModel keyWordAnimateViewModelLIZ = C1714980ucX.LIZ(context);
            if (keyWordAnimateViewModelLIZ != null) {
                Intrinsics.checkNotNull(msgText);
                boolean zIsSelf = message.isSelf();
                Intrinsics.checkNotNullParameter(msgText, "msgText");
                if (!KeyWordAnimateViewModel.b) {
                    KeyWordAnimateViewModel.b = true;
                    ImTask.callInBackground("KeyWordAnimateViewModel_checkShowKeyWordAnimation", new ACallableS2S1110000_34(keyWordAnimateViewModelLIZ, msgText, zIsSelf, 2));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.chatlist.ref.bu.ha.ste1", "chskwoani", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJI(com.bytedance.im.core.model.Message message, boolean z, BaseContent content, SessionInfo sessionInfo, IMUser iMUser, Context context) {
        String text;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (message == null || !C1736020vAT.LIZIZ(sessionInfo, iMUser)) {
            return;
        }
        if (!IMResourceManager.LJII() && !IMResourceManager.LJIIIZ()) {
            return;
        }
        if (!(content instanceof TextContent) || (text = ((TextContent) content).getText()) == null) {
            text = "";
        }
        if (TextUtils.isEmpty(text)) {
            return;
        }
        if (z) {
            Pattern pattern = C1736030vAU.LIZ;
            C1736010vAS.LIZJ(text, C20456814uR.LIZIZ(message));
        }
        KeyWordAnimateViewModel keyWordAnimateViewModelLIZ = C1714980ucX.LIZ(context);
        if (keyWordAnimateViewModelLIZ != null) {
            boolean zIsSelf = message.isSelf();
            if (!KeyWordAnimateViewModel.b) {
                KeyWordAnimateViewModel.b = true;
                ImTask.callInBackground("KeyWordAnimateViewModel_checkShowKeyWordAnimation", new ACallableS2S1110000_34(keyWordAnimateViewModelLIZ, text, zIsSelf, 2));
            }
        }
    }

    public static boolean LJIIJJI(int i, int i2, int i3, String from, CellAdapterController adapterController, List needUpdateList, List currentAllList, Boolean bool) {
        Pair pair;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(adapterController, "adapterController");
        Intrinsics.checkNotNullParameter(needUpdateList, "needUpdateList");
        Intrinsics.checkNotNullParameter(currentAllList, "currentAllList");
        if (i < i3 && i2 >= 1) {
            if (i < 0) {
                i = 0;
            }
            int i4 = i3 - i;
            if (i2 > i4) {
                i2 = i4;
            }
            pair = new Pair(Integer.valueOf(i), Integer.valueOf(i2));
        } else {
            pair = new Pair(-1, -1);
        }
        if (((Number) pair.getFirst()).intValue() <= 0 || ((Number) pair.getSecond()).intValue() <= 0) {
            return false;
        }
        adapterController.LJJIFFI(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), from, needUpdateList, currentAllList, bool);
        return true;
    }
}
