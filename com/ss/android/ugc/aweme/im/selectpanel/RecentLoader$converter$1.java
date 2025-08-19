package com.ss.android.ugc.aweme.im.selectpanel;

import X.C1754270vdu;
import X.C1754620veT;
import X.C1838840xqJ;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public /* synthetic */ class RecentLoader$converter$1 extends FunctionReferenceImpl implements Function1<Conversation, IMContact> {
    public RecentLoader$converter$1(Object obj) {
        super(1, obj, RecentLoader.class, "convert", "convert(Lcom/bytedance/im/core/model/Conversation;)Lcom/ss/android/ugc/aweme/im/service/model/IMContact;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final IMContact invoke(Conversation p0) {
        ConversationCoreInfo coreInfo;
        String name;
        List<String> listInvoke;
        IMUser iMUserLJIJJLI;
        List<String> listInvoke2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        RecentLoader recentLoader = (RecentLoader) this.receiver;
        recentLoader.getClass();
        if (Intrinsics.areEqual(p0.getConversationId(), "flow_conv_id")) {
            return PlatformAbility.LIZIZ.getFlowBiz().LJFF();
        }
        if (p0.isSingleChat()) {
            long jLJ = C1754620veT.LJ(p0.getConversationId());
            long jMax = 0;
            if (jLJ <= 0) {
                return null;
            }
            Function0<? extends List<String>> function0 = recentLoader.LJIIIZ;
            if ((function0 != null && (listInvoke2 = function0.invoke()) != null && listInvoke2.contains(String.valueOf(jLJ))) || (iMUserLJIJJLI = ConversationExtKt.LJIJJLI(p0, recentLoader.LJIIIIZZ)) == null) {
                return null;
            }
            iMUserLJIJJLI.setStickTop(p0.isStickTop());
            iMUserLJIJJLI.setType(1);
            Message lastMessage = p0.getLastMessage();
            if (lastMessage != null) {
                jMax = lastMessage.getCreatedAt();
            }
            if (p0.isStickTop()) {
                jMax = Math.max(jMax, p0.getUpdatedTime());
            }
            iMUserLJIJJLI.setFriendRecTime(jMax);
            iMUserLJIJJLI.setRecentContact(1);
            return iMUserLJIJJLI;
        }
        Function0<? extends List<String>> function02 = recentLoader.LJIIIZ;
        if ((function02 != null && (listInvoke = function02.invoke()) != null && listInvoke.contains(p0.getConversationId())) || C1838840xqJ.LIZIZ.LIZJ().LJIIJ(p0) || (coreInfo = p0.getCoreInfo()) == null || (name = coreInfo.getName()) == null || name.length() == 0) {
            return null;
        }
        IMConversation iMConversation = new IMConversation();
        iMConversation.setConversationId(p0.getConversationId());
        iMConversation.setConversationShortId(p0.getConversationShortId());
        iMConversation.setConversationType(p0.getConversationType());
        iMConversation.setConversationMemberCount(p0.getMemberCount());
        iMConversation.setStickTop(p0.isStickTop());
        iMConversation.setMember(p0.isMember());
        UrlModel urlModelLJJII = C1754270vdu.LIZLLL().LJJII(p0);
        if (urlModelLJJII != null) {
            iMConversation.setConversationAvatar(urlModelLJJII);
        }
        iMConversation.setConversationName(p0.getCoreInfo().getName());
        iMConversation.setType(1);
        iMConversation.setFansGroup(ConversationExtKt.LLD(p0));
        iMConversation.setGroupType(Integer.parseInt(ConversationExtKt.LJJJJ(p0)));
        iMConversation.setNewGroupType(ConversationExtKt.LJJLIIIJLLLLLLLZ(p0));
        iMConversation.setGroupTypeMob(ConversationExtKt.LJJJLZIJ(p0));
        iMConversation.setNormalGroup(ConversationExtKt.LLIL(p0));
        return iMConversation;
    }
}
