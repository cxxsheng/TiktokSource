package com.ss.android.ugc.aweme.im.sdk.utils.report.biz;

import X.C0FF8;
import X.C1711890uXY;
import X.C1754270vdu;
import X.C1854550yFe;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class EnterPersonalDetailEvent extends IMMobEvent {
    public final String LJI;

    @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent
    public final List<String> LJFF() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"click_chat_head", "click_business_head", "click_top_head", "click_member_cell_head", "click_member_page_head", "click_message_read_user_list_head", "click_send_fast_emoji_head", "click_emoji_list_head", "click_cell_head", "click_profile_head", "click_profile_button"});
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent, X.InterfaceC1727580uwr
    public final void report() {
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = this.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Logger-enterPersonalDetail-enterFrom");
        sb.append(this.LIZIZ);
        sb.append("enterMethod");
        sb.append(this.LIZJ);
        c0ff8.LIZJ(StringBuilderCache.release(sb));
        IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS892S0100000_8(this, 296));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterPersonalDetailEvent(String toUserId) {
        super("enter_personal_detail", "", "");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        this.LJI = toUserId;
    }

    public final void LJII(String cid, String enterMethod) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        C1711890uXY c1711890uXYLJFF = C1754270vdu.LIZIZ().LJFF(cid);
        c1711890uXYLJFF.LIZLLL = true;
        LJ(c1711890uXYLJFF);
        this.LIZJ = enterMethod;
    }

    public final void LJIIIIZZ(Message msg, String enterMethod) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        String conversationId = msg.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        LJII(conversationId, enterMethod);
        LJ(C1754270vdu.LIZIZ().LJJLIIIIJ(msg));
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        String conversationId2 = msg.getConversationId();
        if (conversationId2 == null) {
            conversationId2 = "";
        }
        long sender = msg.getSender();
        msg.getSecSender();
        LIZJ("fans_tag", C1854550yFe.LJJI(GroupMemberManager.LJI(sender, conversationId2, "enterPersonalDetail-getFansTag")));
    }
}
