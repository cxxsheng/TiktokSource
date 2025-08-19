package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.step.filter;

import X.AbstractC1714170ubE;
import X.C1709040uSx;
import X.C1713620uaL;
import X.C1713660uaP;
import X.C1723450uqC;
import X.C1736770vBg;
import X.C568800MCl;
import X.C574440MYd;
import X.C575770MbM;
import X.C582190Mli;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ABIMMedicalConvMsgDelSetting;
import com.ss.android.ugc.aweme.im.abtest.ABIMMedicalConvMsgLimitSetting;
import com.ss.android.ugc.aweme.im.abtest.ImAILoadingRefreshSettings;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.handler.ChatListHandlerContext;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.handler.StepTaskUtil;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading.BasicLoadingService;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes29.dex */
public final class FilterSingleChatFullyUpdateStep extends AbstractC1714170ubE<C1713660uaP> {
    public final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 205));

    @Override // X.AbstractC1714550ubq
    public final boolean LJIIIZ() {
        return LJIILL().isSingleChat();
    }

    @Override // X.AbstractC1714550ubq
    public final C1713620uaL<C1713660uaP> LJIIJ() throws JSONException {
        Boolean boolValueOf;
        BaseContent baseContent;
        Integer numValueOf;
        boolean z;
        List<Long> roleIds;
        Conversation conversationLJII;
        SystemContent systemContent;
        SystemContent.Key[] template;
        String str;
        List<Message> list = LJII().LIZ;
        LJI().getClass();
        long jLIZLLL = C568800MCl.LIZLLL();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Message message = (Message) obj;
            if (jLIZLLL == message.getSender()) {
                if (!LJI().H0) {
                    if (C575770MbM.LIZ() && message.getMsgType() == 1 && (systemContent = (SystemContent) CommonExtKt.LJJJZ(message, SystemContent.class, true)) != null && (template = systemContent.getTemplate()) != null) {
                        for (SystemContent.Key key : template) {
                            Map<String, String> extra = key.getExtra();
                            if (extra != null) {
                                str = extra.get("single_chat_ignore_for_sender");
                            } else {
                                str = null;
                            }
                            if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                                break;
                            }
                        }
                        LJI().H0 = true;
                    } else {
                        LJI().H0 = true;
                    }
                }
                if (!LJI().L0) {
                    LJI().L0 = true;
                }
            }
            if (!C1736770vBg.LJIIZILJ(message, LJIILL())) {
                if (arrayList.contains(message)) {
                    android.os.Message message2 = StepTaskUtil.LIZ;
                    StepTaskUtil.LJIIIZ(message, i, list.size(), LJIILL().getChatType());
                } else {
                    IMUser iMUserLJIILLIIL = LJIILLIIL();
                    if (9987 == message.getMsgType() && ((conversationLJII = C1723450uqC.LIZ().LJII(LJIILL().getConversationId())) == null || (!ConversationExtKt.LLJJIJI(conversationLJII)))) {
                        IMModuleTag iMModuleTag = IMModuleTag.REFRESH;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("position=");
                        sb.append(i);
                        sb.append("Not_need_show_on_screen");
                        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    } else {
                        if (110 == message.getMsgType()) {
                            ArrayList arrayList2 = (ArrayList) ABIMMedicalConvMsgLimitSetting.LIZIZ.getValue();
                            if (arrayList2 != null) {
                                if (!arrayList2.isEmpty()) {
                                    Iterator it = arrayList2.iterator();
                                    while (it.hasNext()) {
                                        int iIntValue = ((Number) it.next()).intValue();
                                        if (iMUserLJIILLIIL != null && (roleIds = iMUserLJIILLIIL.getRoleIds()) != null && roleIds.contains(Long.valueOf(iIntValue))) {
                                            z = true;
                                            break;
                                        }
                                    }
                                    z = false;
                                    boolValueOf = Boolean.valueOf(z);
                                } else {
                                    z = false;
                                    boolValueOf = Boolean.valueOf(z);
                                }
                            } else {
                                boolValueOf = null;
                            }
                            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                                if (message.getContentObj() == null) {
                                    message.setContentObj(C574440MYd.LIZ(message, null));
                                }
                                Object contentObj = message.getContentObj();
                                if ((contentObj instanceof BaseContent) && (baseContent = (BaseContent) contentObj) != null && (numValueOf = Integer.valueOf(baseContent.getType())) != null && numValueOf.intValue() == 1102000) {
                                    IMModuleTag iMModuleTag2 = IMModuleTag.CHAT_ROOM;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("medical conv filter bullet card  todel:");
                                    sb2.append(ABIMMedicalConvMsgDelSetting.LIZ());
                                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                                    if (ABIMMedicalConvMsgDelSetting.LIZ()) {
                                        NoticeSessionUtilsKt.LJ(200L, new ALambdaS865S0100000_34(message, 204));
                                    }
                                    IMModuleTag iMModuleTag3 = IMModuleTag.REFRESH;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("position=");
                                    sb3.append(i);
                                    sb3.append("Not_need_show_on_screen");
                                    IMLog2.LIZJ(iMModuleTag3, StringBuilderCache.release(sb3));
                                }
                            }
                        }
                        if (ImAILoadingRefreshSettings.LIZ() && C1709040uSx.LIZJ(message)) {
                            ChatListHandlerContext chatListHandlerContextLJI = LJI();
                            BasicLoadingService basicLoadingService = (BasicLoadingService) chatListHandlerContextLJI.A.getValue(chatListHandlerContextLJI, ChatListHandlerContext.C3[12]);
                            if (basicLoadingService != null) {
                                LJII();
                                basicLoadingService.LJIILLIIL(LJII().LIZ, LJII().LJ);
                            }
                            IMLog2.LIZJ(IMModuleTag.REFRESH, "清理已有的AI loading消息");
                        } else {
                            arrayList.add(message);
                        }
                    }
                }
            }
            i = i2;
        }
        C582190Mli c582190Mli = (C582190Mli) this.LJIIL.getValue();
        if (c582190Mli != null) {
            int size = list.size() - arrayList.size();
            synchronized (c582190Mli) {
                c582190Mli.f = size;
            }
        }
        list.clear();
        list.addAll(arrayList);
        return new C1713620uaL<>(null, false, 3);
    }
}
