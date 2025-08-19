package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.onceSee;

import X.C1723450uqC;
import X.C1736770vBg;
import X.C1754050vdY;
import X.C539450Kyy;
import X.InterfaceC2060407vT;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media.IMOnceViewMsgHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TextOnceViewHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJFF(Message message) {
        IMOnceViewMsgHelper.LJII(message);
        if (C539450Kyy.LIZ(message)) {
            message.addLocalExt("a:once_group_msg_can_show", ProfileManager.VERSION);
            UpdateMessageParam.LJIIIIZZ.getClass();
            C1736770vBg.LJJIFFI(message, UpdateMessageParam.LJIIJJI);
        }
    }

    public static boolean LIZJ(String conversationId) {
        String str;
        Map<String, String> ext;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (conversationLJII != null && (ext = conversationLJII.getExt()) != null) {
            str = ext.get("a:send_button_choose_mock_message");
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, "3");
    }

    public static boolean LIZLLL(String conversationId) {
        String str;
        Map<String, String> ext;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (conversationLJII != null && (ext = conversationLJII.getExt()) != null) {
            str = ext.get("a:send_button_choose_mock_message");
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, "2");
    }

    public static void LJI(Message currentMessage) {
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        if (currentMessage.getLocalExtValue("a:once_view_done_time") == null) {
            Map<String, String> localExt = currentMessage.getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
            localExt.put("a:once_view_done_time", String.valueOf(System.currentTimeMillis()));
            UpdateMessageParam.LJIIIIZZ.getClass();
            C1736770vBg.LJJIFFI(currentMessage, UpdateMessageParam.LJIIJJI);
        }
    }

    public static void LIZ(SessionInfo sessionInfo, List messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Iterator it = messages.iterator();
        while (it.hasNext()) {
            LIZIZ((Message) it.next(), false, sessionInfo);
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0K4Z] */
    public static void LJIIIIZZ(List messages, boolean z) {
        int size;
        Intrinsics.checkNotNullParameter(messages, "messages");
        if (z) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = messages.iterator();
            while (it.hasNext()) {
                Message message = (Message) it.next();
                if (message.getMsgType() == 104 && message.getLocalExtValue("a:once_group_msg_can_show") == null && !message.isSelf()) {
                    arrayList.add(message);
                    arrayList2.add(Long.valueOf(message.getMsgId()));
                }
            }
            if (!arrayList2.isEmpty() && (size = (arrayList.size() - 1) / 50) >= 0) {
                int i = 0;
                while (true) {
                    int i2 = i * 50;
                    int i3 = i + 1;
                    int iMin = Math.min(arrayList.size(), i3 * 50);
                    if (i2 >= iMin) {
                        return;
                    }
                    final List textOnceMsgList = arrayList.subList(i2, iMin);
                    final List textOnceMsgIdList = arrayList2.subList(i2, iMin);
                    Intrinsics.checkNotNullParameter(textOnceMsgList, "textOnceMsgList");
                    Intrinsics.checkNotNullParameter(textOnceMsgIdList, "textOnceMsgIdList");
                    Lazy lazy = IMOnceViewMsgHelper.LIZ;
                    IMOnceViewMsgHelper.LIZ(textOnceMsgIdList, ((Message) textOnceMsgList.get(0)).getConversationShortId(), new InterfaceC2060407vT() { // from class: X.0K4Z
                        @Override // X.InterfaceC2060407vT
                        public final void LIZ(List<Boolean> list) {
                            String str;
                            Intrinsics.checkNotNullParameter(list, "list");
                            if (list.size() == textOnceMsgIdList.size()) {
                                int size2 = textOnceMsgList.size();
                                for (int i4 = 0; i4 < size2; i4++) {
                                    boolean zBooleanValue = list.get(i4).booleanValue();
                                    Message message2 = textOnceMsgList.get(i4);
                                    if (message2.getLocalExtValue("a:once_group_msg_can_show") == null) {
                                        if (zBooleanValue) {
                                            str = ProfileManager.VERSION;
                                        } else {
                                            str = "0";
                                        }
                                        message2.addLocalExt("a:once_group_msg_can_show", str);
                                        UpdateMessageParam.LJIIIIZZ.getClass();
                                        C1736770vBg.LJJIFFI(message2, UpdateMessageParam.LJIIJJI);
                                    }
                                }
                            }
                        }
                    });
                    if (i != size) {
                        i = i3;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.bytedance.im.core.model.Message r7, boolean r8, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r9) {
        /*
            int r0 = r7.getMsgType()
            r6 = 1
            if (r0 != r6) goto L82
            boolean r0 = r9.isSingleChat()
            if (r0 == 0) goto L82
            java.lang.Class<com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent> r1 = com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent.class
            r0 = 0
            java.lang.Object r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJJZ(r7, r1, r0)
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent) r0
            if (r0 == 0) goto L82
            int r1 = r0.getType()
            r0 = 113(0x71, float:1.58E-43)
            if (r1 != r0) goto L82
            if (r8 == 0) goto L85
            int r0 = X.C572140MPh.LIZ
            java.util.Map r1 = r7.getLocalExt()
            if (r1 == 0) goto L83
            java.lang.String r0 = "local_sys_msg_read_key"
            java.lang.Object r1 = r1.get(r0)
        L30:
            java.lang.String r0 = r9.getSessionPageId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L85
            r5 = 1
        L3b:
            long r3 = java.lang.System.currentTimeMillis()
            long r0 = r7.getCreatedAt()
            long r3 = r3 - r0
            int r0 = X.C572140MPh.LIZIZ
            long r1 = (long) r0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L4c
            r6 = 0
        L4c:
            if (r5 != 0) goto L50
            if (r6 == 0) goto L82
        L50:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "deleteScreenNoticeMsg "
            r2.append(r0)
            r2.append(r5)
            java.lang.String r0 = "  isShowOvertime "
            r2.append(r0)
            r2.append(r6)
            java.lang.String r0 = " onDestroy "
            r2.append(r0)
            r2.append(r8)
            java.lang.String r0 = ",msgid "
            r2.append(r0)
            long r0 = r7.getMsgId()
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            X.C1736770vBg.LIZIZ(r7)
        L82:
            return
        L83:
            r1 = 0
            goto L30
        L85:
            r5 = 0
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.onceSee.TextOnceViewHelper.LIZIZ(com.bytedance.im.core.model.Message, boolean, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo):void");
    }

    public static boolean LJ(String conversationId, IMUser iMUser, boolean z, boolean z2, SessionInfo sessionInfo) {
        Map<String, String> ext;
        String str;
        Map<String, String> ext2;
        String str2;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if ((!z && (iMUser == null || iMUser.getFollowStatus() != 2)) || CommonExtKt.LJJIFFI(sessionInfo)) {
            return true;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (z2) {
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            c1754050vdYLJ.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(conversationId);
            sb.append("key_send_button_choose_image_mode");
            Boolean boolValueOf = Boolean.valueOf(c1754050vdYLJ.LIZ.getBoolean(StringBuilderCache.release(sb), true));
            if (conversationLJII != null && (ext2 = conversationLJII.getExt()) != null && (str2 = ext2.get("a:once_view_btn_image")) != null) {
                if (Intrinsics.areEqual(str2, ProfileManager.VERSION)) {
                    return false;
                }
            } else {
                Intrinsics.checkNotNull(boolValueOf);
                return boolValueOf.booleanValue();
            }
        } else {
            C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
            c1754050vdYLJ2.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(conversationId);
            sb2.append("key_send_button_choose_mode");
            Boolean boolValueOf2 = Boolean.valueOf(c1754050vdYLJ2.LIZ.getBoolean(StringBuilderCache.release(sb2), true));
            if (conversationLJII != null && (ext = conversationLJII.getExt()) != null && (str = ext.get("a:once_view_btn")) != null) {
                if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                    return false;
                }
            } else {
                Intrinsics.checkNotNull(boolValueOf2);
                return boolValueOf2.booleanValue();
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(final com.bytedance.im.core.model.Message r18, final com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView r19, final X.C572130MPg r20, final com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent r21, final java.lang.Integer r22, final boolean r23, final boolean r24) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.onceSee.TextOnceViewHelper.LJII(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView, X.0MPg, com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent, java.lang.Integer, boolean, boolean):void");
    }
}
