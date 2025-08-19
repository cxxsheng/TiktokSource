package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.ai.loading;

import X.C0MPA;
import X.C1705330uMy;
import X.C1708980uSr;
import X.C1709040uSx;
import X.C1717240ugB;
import X.C1754620veT;
import X.C20437114rG;
import X.InterfaceC1728110uxi;
import X.InterfaceC557060LmH;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading.BasicAIChatLoadingService;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading.LoadingScene;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.StreamRepository;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.AICommonServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbXHAIDoctorOpenExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAiConfigSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SingleAILoadingServiceLogic extends BasicAIChatLoadingService {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading.BasicAIChatLoadingService, com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        List<String> list = StreamRepository.LIZLLL;
        StreamRepository.LJI();
    }

    public final boolean LJJIIJZLJL() {
        SingleSessionInfo singleSessionInfo;
        IMUser fromUser;
        SessionInfo sessionInfoLJJI = LJJI();
        if ((sessionInfoLJJI instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfoLJJI) != null && (fromUser = singleSessionInfo.getFromUser()) != null && IMUserExtKt.LJII(fromUser)) {
            Lazy lazy = AbXHAIDoctorOpenExp.LIZ;
            if (((Boolean) AbXHAIDoctorOpenExp.LIZ.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading.BasicAIChatLoadingService
    public final Message LJIJ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("a:is_from_robot", ProfileManager.VERSION);
        String str = C1717240ugB.LIZ;
        linkedHashMap.put("a:is_ai_fake_msg", ProfileManager.VERSION);
        if (LJJIIJZLJL()) {
            linkedHashMap.put("a:robot_reply_scene", "6");
            linkedHashMap.put("a:robot_ability", ProfileManager.VERSION);
        } else {
            linkedHashMap.put("a:aidouble_uid", String.valueOf(C1754620veT.LJ(LJJI().getConversationId())));
            if (LJJI().isFormatChat()) {
                linkedHashMap.put("a:robot_ability", "3");
            } else {
                linkedHashMap.put("a:robot_ability", "8");
            }
        }
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
        builderLIZ.msgType(7);
        builderLIZ.content(GsonUtil.toJson(TextContent.obtain("...")));
        Message messageBuild = builderLIZ.build();
        messageBuild.setConversationId(LJJI().getConversationId());
        messageBuild.setMsgStatus(2);
        messageBuild.setSender(C1754620veT.LJ(LJJI().getConversationId()));
        messageBuild.setExt(linkedHashMap);
        return messageBuild;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleAILoadingServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading.BasicAIChatLoadingService
    public final boolean LJIJI(List<Message> list) {
        List<Message> messageList;
        if (list == null) {
            messageList = LJIL().getMessageList();
        } else {
            messageList = list;
        }
        Message message = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) messageList);
        if (message != null) {
            if (this.i) {
                return IMExtensionsKt.isNonNullOrEmpty(LJJIFFI(list));
            }
            return LJJIIZI(message);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading.BasicAIChatLoadingService
    public final void LJIJJ(List<Message> list) {
        Object next;
        if (!this.i) {
            return;
        }
        if (list == null) {
            list = LJIL().getMessageList();
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (!C1705330uMy.LJII((Message) next)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Message message = (Message) next;
        if (message != null) {
            if (C1709040uSx.LIZLLL(message)) {
                Set<String> set = this.j;
                String strLIZIZ = C1708980uSr.LIZIZ(message);
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                set.remove(strLIZIZ);
                return;
            }
            if (!message.isSelf()) {
                return;
            }
            this.j.clear();
        }
    }

    public final boolean LJJIIZI(Message message) {
        String str;
        if (!message.isSelf()) {
            return false;
        }
        if (LJJIIJZLJL()) {
            Map<String, String> ext = message.getExt();
            if (ext != null) {
                str = ext.get("a:ai_can_reply");
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                return false;
            }
        } else if (ConversationExtKt.LLJJJ(LJJI()) || C1709040uSx.LIZLLL(message) || !C1709040uSx.LJIILIIL(message)) {
            return false;
        }
        if ((message.getMsgStatus() != 2 && message.getMsgStatus() != 5) || message.isRecalled() || message.isDeleted() || LJJIIZ(this, message)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading.BasicAIChatLoadingService
    public final String LJJIFFI(List<Message> list) {
        Object next;
        if (!this.i) {
            return null;
        }
        if (list == null) {
            list = LJIL().getMessageList();
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (!C1705330uMy.LJII((Message) next)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Message message = (Message) next;
        if (message == null) {
            return null;
        }
        if (LJJIIZI(message)) {
            return String.valueOf(message.getMsgId());
        }
        if (!message.isSelf() && C1709040uSx.LIZLLL(message) && message.isSuccessOrNormal() && Intrinsics.areEqual(message.getExt().get("a:has_loading"), ProfileManager.VERSION) && !LJJIIZ(this, message) && C1708980uSr.LJIIJ(message)) {
            String strLIZIZ = C1708980uSr.LIZIZ(message);
            AICommonServiceLogic aICommonServiceLogicLJIJJLI = LJIJJLI();
            if (aICommonServiceLogicLJIJJLI != null && Intrinsics.areEqual(((LinkedHashMap) aICommonServiceLogicLJIJJLI.d).get(strLIZIZ), Boolean.FALSE)) {
                return null;
            }
            return strLIZIZ;
        }
        if (C1709040uSx.LIZLLL(message) && message.isSuccessOrNormal() && !C1708980uSr.LJIIJ(message) && !LJJIIZ(this, message)) {
            return null;
        }
        return (String) CollectionsKt___CollectionsKt.firstOrNull(this.j);
    }

    public static boolean LJJIIZ(SingleAILoadingServiceLogic singleAILoadingServiceLogic, Message message) {
        singleAILoadingServiceLogic.getClass();
        if (message.getCreatedAt() + (ImAiConfigSetting.LIZ().LJII() * 1000) < TimeUtils.getServerTimeMillis()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading.BasicAIChatLoadingService
    public final void LJJIIJ(String id, LoadingScene scene, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Message message = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) LJIL().getMessageList());
        if (message != null) {
            StreamRepository.LJI.put(String.valueOf(message.getMsgId()), Long.valueOf(System.currentTimeMillis()));
        }
        super.LJJIIJ(id, scene, z);
        if (scene != LoadingScene.MsgUpdate || !this.i) {
            List<String> list = StreamRepository.LIZLLL;
            StreamRepository.LIZIZ(0, LJJI().getConversationId(), null);
        }
    }
}
