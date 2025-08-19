package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C1709040uSx;
import X.C1723450uqC;
import X.InterfaceC1728110uxi;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABFormatPublishExp;
import com.ss.android.ugc.aweme.im.sdk.chat.FormatChatInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class AICommonServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final SessionInfo c;
    public final Map<String, Boolean> d;
    public final ReadOnlyProperty e;
    public String f;
    public long g;
    public boolean h;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AICommonServiceLogic.class, "chatListApi", "getChatListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        i = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        long index;
        Message lastMessage;
        super.onCreate();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.c.getConversationId());
        if (conversationLJII != null && (lastMessage = conversationLJII.getLastMessage()) != null) {
            index = lastMessage.getIndex();
        } else {
            index = 0;
        }
        this.g = index;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
    
        if (((java.util.LinkedHashMap) com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.StreamRepository.LJ).get(r1) != null) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIZILJ() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r1 = r5.c
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo
            r2 = 0
            if (r0 == 0) goto L6d
            com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo r1 = (com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo) r1
        L9:
            r4 = 1
            r3 = 0
            if (r1 == 0) goto L6f
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r1.getFromUser()
            if (r0 == 0) goto L6f
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt.LJII(r0)
            if (r0 != r4) goto L6f
            kotlin.properties.ReadOnlyProperty r1 = r5.e
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.AICommonServiceLogic.i
            r0 = r0[r3]
            java.lang.Object r0 = r1.getValue(r5, r0)
            com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi) r0
            if (r0 == 0) goto L50
            java.util.List r0 = r0.getAdapterList()
            if (r0 == 0) goto L50
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.bytedance.im.core.model.Message r0 = (com.bytedance.im.core.model.Message) r0
            if (r0 == 0) goto L50
            boolean r0 = X.C1709040uSx.LIZJ(r0)
            if (r0 != r4) goto L50
        L3b:
            com.ss.android.ugc.aweme.rips.InjectionAware r1 = r5.getInjectionAware()
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.Object r2 = r1.get(r0, r2)
            android.content.Context r2 = (android.content.Context) r2
            r1 = 2131840323(0x7f114d43, float:1.9313923E38)
            r0 = 12
            X.C1745020vOz.LIZIZ(r2, r1, r3, r0)
            return r4
        L50:
            java.util.List<java.lang.String> r0 = com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.StreamRepository.LIZLLL
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r5.c
            java.lang.String r1 = r0.getConversationId()
            java.util.Map<java.lang.String, java.lang.String> r0 = com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.StreamRepository.LJFF
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r1 = r0.get(r1)
            if (r1 == 0) goto L6f
            java.util.Map<java.lang.String, X.0vRp> r0 = com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.StreamRepository.LJ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r1)
            if (r0 == 0) goto L6f
            goto L3b
        L6d:
            r1 = r2
            goto L9
        L6f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.AICommonServiceLogic.LJIIZILJ():boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICommonServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.d = new LinkedHashMap();
        this.e = getInjectionAware().LJI(this, ListLogicApi.class, null);
    }

    public final boolean LJIILLIIL(Message msg) {
        SingleSessionInfo singleSessionInfo;
        FormatChatInfo formatRoomInfo;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!ABFormatPublishExp.LIZ() || !C1709040uSx.LIZLLL(msg)) {
            return false;
        }
        SessionInfo sessionInfo = this.c;
        if ((sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo) != null && (formatRoomInfo = singleSessionInfo.getFormatRoomInfo()) != null && formatRoomInfo.getBlockFormatPost()) {
            IMLog2.LIZ(IMModuleTag.FORMAT_PUBLISH, "canShowPublishBtn blockFormatPost", null);
            return false;
        }
        if (msg.getIndex() <= this.g) {
            return false;
        }
        if (this.f == null) {
            this.f = msg.getUuid();
        }
        return Intrinsics.areEqual(this.f, msg.getUuid());
    }

    public final void LJIJ(String roundId, boolean z) {
        Intrinsics.checkNotNullParameter(roundId, "roundId");
        this.d.put(roundId, Boolean.valueOf(z));
    }
}
