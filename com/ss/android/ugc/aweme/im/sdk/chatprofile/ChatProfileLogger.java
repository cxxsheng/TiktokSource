package com.ss.android.ugc.aweme.im.sdk.chatprofile;

import X.C0FQE;
import X.C1849320y7D;
import X.C1866710yZG;
import X.InterfaceC559030LpS;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes54.dex */
public final class ChatProfileLogger {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZLLL(Conversation conversation) {
        if (conversation == null) {
            return "";
        }
        return LJ(conversation.getMember());
    }

    public static String LJ(Member member) {
        Integer numValueOf;
        if (member != null) {
            numValueOf = Integer.valueOf(member.getRole());
        } else {
            numValueOf = null;
        }
        int value = GroupRole.OWNER.getValue();
        if (numValueOf != null && numValueOf.intValue() == value) {
            return "owner";
        }
        int value2 = GroupRole.MANAGER.getValue();
        if (numValueOf != null && numValueOf.intValue() == value2) {
            return "admin";
        }
        return "user";
    }

    public static void LJFF(Conversation conversation) {
        final String conversationId;
        if (ImAbNewReportV2Experiment.LIZ()) {
            if (conversation == null || (conversationId = conversation.getConversationId()) == null) {
                conversationId = "";
            }
            new IMMobEvent(conversationId) { // from class: X.0FYo
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("chat_detail_history_click", "chat_setting", "click_setting_page_cell");
                    Intrinsics.checkNotNullParameter(conversationId, "cid");
                    LJ(C1754270vdu.LIZIZ().LJFF(conversationId));
                }
            }.report();
            return;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) LIZJ(conversation);
        c1849320y7D.LJJIFFI("enter_from", "chat_setting");
        C1866710yZG.LJFF("chat_detail_history_click", c1849320y7D.builder());
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.InterfaceC559030LpS LIZJ(com.bytedance.im.core.model.Conversation r5) {
        /*
            X.0LpS r3 = X.C1866710yZG.LIZLLL()
            r4 = 1
            if (r5 == 0) goto L6a
            int r1 = r5.getConversationType()
            int r0 = com.bytedance.im.core.client.IMEnum.ConversationType.SINGLE_CHAT
            if (r1 != r0) goto L3b
            java.lang.String r1 = "private"
        L11:
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLJILJIL(r5, r4)
            if (r0 == 0) goto L19
            java.lang.String r1 = "ai_private"
        L19:
            X.0y7D r3 = (X.C1849320y7D) r3
            java.lang.String r0 = "chat_type"
            r3.LJJIFFI(r0, r1)
            if (r5 == 0) goto L39
            java.lang.String r1 = r5.getConversationId()
        L26:
            java.lang.String r0 = "conversation_id"
            r3.LJJIFFI(r0, r1)
            java.lang.String r1 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJIJIIJIL(r5)
            if (r1 != 0) goto L33
            java.lang.String r1 = "0"
        L33:
            java.lang.String r0 = "group_create_type"
            r3.LJJIFFI(r0, r1)
            return r3
        L39:
            r1 = 0
            goto L26
        L3b:
            int r1 = r5.getConversationType()
            int r0 = com.bytedance.im.core.client.IMEnum.ConversationType.GROUP_CHAT
            if (r1 != r0) goto L6a
            java.lang.String r1 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJJLZIJ(r5)
            r2 = r3
            X.0y7D r2 = (X.C1849320y7D) r2
            java.lang.String r0 = "group_type"
            r2.LJJIFFI(r0, r1)
            java.lang.String r1 = LIZLLL(r5)
            java.lang.String r0 = "user_role"
            r2.LJJIFFI(r0, r1)
            if (r5 == 0) goto L67
            java.lang.String r0 = X.C1848800y6N.LIZ
            java.lang.String r1 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJJI(r5)
            if (r1 == 0) goto L67
            java.lang.String r0 = "group_category"
            r2.LJJIFFI(r0, r1)
        L67:
            java.lang.String r1 = "group"
            goto L11
        L6a:
            java.lang.String r1 = ""
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger.LIZJ(com.bytedance.im.core.model.Conversation):X.0LpS");
    }

    public static void LIZIZ(Conversation conversation, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (conversation == null) {
            return;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) LIZJ(conversation);
        c1849320y7D.LJJIFFI("enter_from", enterFrom);
        C1866710yZG.LJFF("group_qr_code_click", c1849320y7D.builder());
    }

    public static void LJII(Conversation conversation, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1849320y7D c1849320y7D = (C1849320y7D) LIZJ(conversation);
        c1849320y7D.LJJIFFI("enter_from", enterFrom);
        TextUtils.isEmpty("");
        c1849320y7D.LJJIFFI("previous_page", "");
        C1866710yZG.LJFF("im_group_invite_click", c1849320y7D.builder());
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(com.bytedance.im.core.model.Message r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "enterMethod"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r2 = r6.getMsgType()
            java.util.List<java.lang.Integer> r1 = X.C575280MaZ.LIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L64
            java.lang.String r5 = "share_video"
        L1c:
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r6.getConversationId()
            com.bytedance.im.core.model.Conversation r4 = r1.LJII(r0)
            if (r4 == 0) goto L62
            boolean r0 = r4.isGroupChat()
            r3 = 1
            if (r0 != r3) goto L62
        L31:
            X.0LpS r2 = X.C1866710yZG.LIZLLL()
            X.0y7D r2 = (X.C1849320y7D) r2
            java.lang.String r0 = "enter_method"
            r2.LJJIFFI(r0, r7)
            java.lang.String r0 = "material_type"
            r2.LJJIFFI(r0, r5)
            if (r3 == 0) goto L5f
            java.lang.String r1 = "group"
        L45:
            java.lang.String r0 = "chat_type"
            r2.LJJIFFI(r0, r1)
            if (r3 == 0) goto L55
            java.lang.String r1 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJJLZIJ(r4)
            java.lang.String r0 = "group_type"
            r2.LJJIFFI(r0, r1)
        L55:
            java.util.Map r1 = r2.builder()
            java.lang.String r0 = "share_or_album_content_click"
            X.C1866710yZG.LJFF(r0, r1)
            return
        L5f:
            java.lang.String r1 = "private"
            goto L45
        L62:
            r3 = 0
            goto L31
        L64:
            r0 = 27
            if (r2 == r0) goto L85
            r0 = 2
            if (r2 == r0) goto L85
            r0 = 111(0x6f, float:1.56E-43)
            if (r2 == r0) goto L85
            r0 = 153(0x99, float:2.14E-43)
            if (r2 == r0) goto L85
            r0 = 141(0x8d, float:1.98E-43)
            if (r2 == r0) goto L85
            r0 = 30
            if (r2 == r0) goto L82
            r0 = 116(0x74, float:1.63E-43)
            if (r2 == r0) goto L82
            java.lang.String r5 = ""
            goto L1c
        L82:
            java.lang.String r5 = "video"
            goto L1c
        L85:
            java.lang.String r5 = "pic"
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger.LJIIIIZZ(com.bytedance.im.core.model.Message, java.lang.String):void");
    }

    public static void LJIIJ(Conversation conversation, boolean z, Boolean bool) {
        String str;
        C1849320y7D c1849320y7D = (C1849320y7D) LIZJ(conversation);
        c1849320y7D.LJJIFFI("enter_from", "chat_setting");
        c1849320y7D.LJI(Boolean.valueOf(z), "is_success");
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c1849320y7D.LJJIFFI("is_chat_history_visible", str);
        C1866710yZG.LJFF("chat_disband_confirm", c1849320y7D.builder());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(Conversation conversation, String str, String str2) {
        Member member;
        if (conversation != null) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            GroupMemberManager.LJIIL(conversationId, new Function1<List<? extends IMMember>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger$chatAvatarChangeSubmit$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends IMMember> list) {
                    List<? extends IMMember> list2 = list;
                    if (list2 != null) {
                        Iterator<T> it = list2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            ?? next = it.next();
                            if (Intrinsics.areEqual(String.valueOf(((IMMember) next).getUid()), C0FQE.LIZIZ().getUid())) {
                                if (next != 0) {
                                    objectRef.element = next;
                                }
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("conversation_id", conversation.getConversationId());
            c1849320y7D.LJJIFFI("image_source", str);
            c1849320y7D.LJJIFFI("chat_type", "group");
            c1849320y7D.LJJIFFI("group_type", ConversationExtKt.LJJJLZIJ(conversation));
            IMMember iMMember = (IMMember) objectRef.element;
            if (iMMember != null) {
                member = iMMember.getMember();
            } else {
                member = null;
            }
            c1849320y7D.LJJIFFI("user_role", LJ(member));
            c1849320y7D.LJJIFFI("enter_from", str2);
            C1866710yZG.LJFF("chat_logo_replace_submit", c1849320y7D.builder());
        }
    }

    public static void LJI(Conversation conversation, String from, boolean z) {
        boolean z2;
        String str;
        Integer numValueOf;
        String str2;
        Intrinsics.checkNotNullParameter(from, "from");
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (conversation != null && conversation.getConversationType() == IMEnum.ConversationType.SINGLE_CHAT) {
            z2 = true;
        } else {
            z2 = false;
        }
        String conversationId = null;
        if (z2) {
            str = "private";
        } else if (conversation != null && conversation.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI("group_type", ConversationExtKt.LJJJLZIJ(conversation));
            Member member = conversation.getMember();
            if (member != null) {
                numValueOf = Integer.valueOf(member.getRole());
            } else {
                numValueOf = null;
            }
            int value = GroupRole.OWNER.getValue();
            if (numValueOf != null && numValueOf.intValue() == value) {
                str2 = "owner";
            } else {
                int value2 = GroupRole.MANAGER.getValue();
                if (numValueOf != null && numValueOf.intValue() == value2) {
                    str2 = "admin";
                } else {
                    str2 = "user";
                }
            }
            c1849320y7D.LJJIFFI("user_role", str2);
            str = "group";
        } else {
            str = "";
        }
        C1849320y7D c1849320y7D2 = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D2.LJJIFFI("chat_type", str);
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        }
        c1849320y7D2.LJJIFFI("conversation_id", conversationId);
        c1849320y7D2.LJJIFFI("enter_from", from);
        c1849320y7D2.LJI(Boolean.valueOf(z), "is_success");
        C1866710yZG.LJFF("quit_group", c1849320y7D2.builder());
    }

    public static void LJIIIZ(Conversation conversation, String str, HashMap map, int i) {
        if ((i & 2) != 0) {
            str = "chat_more_setting";
        }
        if ((i & 4) != 0) {
            map = null;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) LIZJ(conversation);
        c1849320y7D.LJJIFFI("enter_from", str);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                c1849320y7D.LJJIFFI((String) entry.getKey(), (String) entry.getValue());
            }
        }
        C1866710yZG.LJFF("chat_report_click", c1849320y7D.builder());
    }
}
