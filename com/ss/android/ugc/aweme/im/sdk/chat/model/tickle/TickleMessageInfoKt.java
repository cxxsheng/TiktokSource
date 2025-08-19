package com.ss.android.ugc.aweme.im.sdk.chat.model.tickle;

import X.C1754270vdu;
import X.C1754620veT;
import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes29.dex */
public final class TickleMessageInfoKt {
    public static final Set<Integer> tickleAweTypeSet = SetsKt__SetsKt.mutableSetOf(292, 10003, 10004);

    public static final long getTickleLastUnreadIndex(Conversation conversation) {
        Map<String, String> localKV;
        String str;
        Long longOrNull;
        if (conversation != null && (localKV = conversation.getLocalKV()) != null && (str = localKV.get("a:tickle_read_index")) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            return longOrNull.longValue();
        }
        return 0L;
    }

    public static final String tickleType(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        String str = message.getExt().get("a:tickle_type");
        if (str == null) {
            return "0";
        }
        return str;
    }

    public static final boolean isTickleCategoryNotice(Message message) {
        if (message == null || message.getMsgType() != 1) {
            return false;
        }
        Object contentObj = message.getContentObj();
        if (contentObj == null) {
            contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
        }
        Integer numValueOf = null;
        if (!(contentObj instanceof SystemContent)) {
            contentObj = null;
        }
        BaseContent baseContent = (BaseContent) contentObj;
        Set<Integer> set = tickleAweTypeSet;
        if (baseContent != null) {
            numValueOf = Integer.valueOf(baseContent.getType());
        }
        return CollectionsKt___CollectionsKt.contains(set, numValueOf);
    }

    public static final boolean isTickleGuideNotice(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getMsgType() == 1) {
            Object contentObj = message.getContentObj();
            if (contentObj == null) {
                contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
            }
            if (!(contentObj instanceof SystemContent)) {
                contentObj = null;
            }
            BaseContent baseContent = (BaseContent) contentObj;
            if (baseContent != null && baseContent.getType() == 10003) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean isTickleNotice(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getMsgType() == 1) {
            Object contentObj = message.getContentObj();
            if (contentObj == null) {
                contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
            }
            if (!(contentObj instanceof SystemContent)) {
                contentObj = null;
            }
            BaseContent baseContent = (BaseContent) contentObj;
            if (baseContent != null && baseContent.getType() == 292) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean isTicklePetAINotice(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (!isTickleNotice(message)) {
            return false;
        }
        String str = message.getExt().get("a:tickle_type");
        if (!Intrinsics.areEqual(str, ProfileManager.VERSION) && !Intrinsics.areEqual(str, "2")) {
            return false;
        }
        return true;
    }

    public static final TickleMessageInfo tickleInfo(Message message) {
        String str;
        Intrinsics.checkNotNullParameter(message, "<this>");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.tickle.TickleMessageInfoKt", "tickleInfo", "java/lang/Exception", ProfileManager.VERSION);
            IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tickleInfo parse error: ");
            sb.append(e.getMessage());
            IMLog2.LIZLLL(iMModuleTag, StringBuilderCache.release(sb), e);
            C559630LqQ.LJI(e, false, false, 14);
        }
        if (isTickleNotice(message)) {
            str = message.getExt().get("a:tickle_info");
        } else {
            if (isTickleGuideNotice(message)) {
                str = message.getLocalExt().get("a:tickle_info");
            }
            return null;
        }
        if (str != null && str.length() != 0) {
            return (TickleMessageInfo) GsonUtil.LIZ(str, TickleMessageInfo.class);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent tryAddRecallBtn(com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent r6) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent$Key[] r5 = r6.getTemplate()
            r4 = 40
            r3 = 0
            if (r5 == 0) goto L1d
            int r2 = r5.length
            r1 = 0
        L10:
            if (r1 >= r2) goto L1d
            r0 = r5[r1]
            int r0 = r0.getAction()
            if (r0 == r4) goto L67
            int r1 = r1 + 1
            goto L10
        L1d:
            com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent$Key[] r0 = r6.getTemplate()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            if (r0 == 0) goto L2b
            kotlin.collections.CollectionsKt.addAll(r2, r0)
        L2b:
            com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent$Key r1 = new com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent$Key
            r1.<init>()
            r1.setAction(r4)
            java.lang.String r0 = "tickle_recall"
            r1.setKey(r0)
            r0 = 2131838755(0x7f114723, float:1.9310742E38)
            java.lang.String r0 = X.C0FEA.LIZ(r0)
            r1.setName(r0)
            r2.add(r1)
            com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent$Key[] r0 = new com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent.Key[r3]
            java.lang.Object[] r2 = r2.toArray(r0)
            com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent$Key[] r2 = (com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent.Key[]) r2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r6.getTips()
            r1.append(r0)
            java.lang.String r0 = " {{tickle_recall}}"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6.setTips(r0)
            r6.setTemplate(r2)
        L67:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.model.tickle.TickleMessageInfoKt.tryAddRecallBtn(com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent):com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent");
    }

    public static final SystemContent tryRemoveRecallBtn(SystemContent systemContent) {
        String strReplace$default;
        List mutableList;
        Intrinsics.checkNotNullParameter(systemContent, "<this>");
        SystemContent.Key[] template = systemContent.getTemplate();
        SystemContent.Key[] keyArr = null;
        if (template != null) {
            int length = template.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (template[i].getAction() == 40) {
                    String tips = systemContent.getTips();
                    if (tips != null) {
                        strReplace$default = StringsKt__StringsJVMKt.replace$default(tips, " {{tickle_recall}}", "", false, 4, (Object) null);
                    } else {
                        strReplace$default = null;
                    }
                    systemContent.setTips(strReplace$default);
                    SystemContent.Key[] template2 = systemContent.getTemplate();
                    if (template2 != null && (mutableList = ArraysKt___ArraysKt.toMutableList(template2)) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : mutableList) {
                            if (((SystemContent.Key) obj).getAction() != 40) {
                                arrayList.add(obj);
                            }
                        }
                        keyArr = (SystemContent.Key[]) arrayList.toArray(new SystemContent.Key[0]);
                    }
                    systemContent.setTemplate(keyArr);
                } else {
                    i++;
                }
            }
        }
        return systemContent;
    }

    public static final boolean isTickleUnread(Conversation conversation, long j) {
        if (j > getTickleLastUnreadIndex(conversation)) {
            return true;
        }
        return false;
    }

    public static final void tryUpdateTickleLastReadIndex(Conversation conversation, long j) {
        String conversationId;
        if (conversation != null && (conversationId = conversation.getConversationId()) != null && j > getTickleLastUnreadIndex(conversation)) {
            C1754620veT.LIZ(conversationId).LJIJI("a:tickle_read_index", String.valueOf(j));
        }
    }

    public static final void copyTickleInfo(Message message, Message srcMessage) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        Intrinsics.checkNotNullParameter(srcMessage, "srcMessage");
        Map<String, String> localExt = message.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
        localExt.put("a:tickle_info", srcMessage.getExt().get("a:tickle_info"));
    }
}
