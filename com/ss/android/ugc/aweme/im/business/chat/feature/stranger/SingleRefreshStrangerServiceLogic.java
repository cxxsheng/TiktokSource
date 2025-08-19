package com.ss.android.ugc.aweme.im.business.chat.feature.stranger;

import X.C1849320y7D;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C514620K0b;
import X.InterfaceC1728110uxi;
import Y.AObjectS171S0100000_34;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.BaseChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class SingleRefreshStrangerServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ReadOnlyProperty c;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;
    public final SessionInfo f;
    public final SingleSessionInfo g;
    public boolean h;
    public boolean i;
    public final ReadOnlyProperty j;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleRefreshStrangerServiceLogic.class, "conversationInfo", "getConversationInfo()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SingleRefreshStrangerServiceLogic.class, "userInfo", "getUserInfo()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SingleRefreshStrangerServiceLogic.class, "singleChatBusiness", "getSingleChatBusiness()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/BaseChatBusinessServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SingleRefreshStrangerServiceLogic.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public final void LJIILLIIL() {
        Integer numValueOf;
        if (Intrinsics.areEqual(this.f.isPeerStrange(), Boolean.TRUE) && !this.h && this.i) {
            this.h = true;
            new C1854550yFe();
            String strLJJIIJ = C1854550yFe.LJJIIJ(this.f);
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("previous_page", strLJJIIJ);
            c1849320y7D.LJJIFFI("second_previous_page", this.f.getSecondPreviousPage());
            c1849320y7D.LJJIFFI("conversation_id", this.f.getConversationId());
            c1849320y7D.LJJIFFI("to_user_id", this.f.getSingleChatFromUserId());
            IMUser fromUser = this.g.getFromUser();
            if (fromUser != null) {
                numValueOf = Integer.valueOf(fromUser.getFollowStatus());
            } else {
                numValueOf = null;
            }
            c1849320y7D.LJI(numValueOf, "follow_status");
            C1866710yZG.LJFF("stranger_enter_chat", c1849320y7D.builder());
        }
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        ReadOnlyProperty readOnlyProperty = this.d;
        KProperty<?>[] kPropertyArr = k;
        ((AbsUserInfoServiceLogic) readOnlyProperty.getValue(this, kPropertyArr[1])).LJIJ().LIZLLL((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 49));
        ((ConversationInfoServiceLogic) this.c.getValue(this, kPropertyArr[0])).i.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514620K0b(new ALambdaS918S0100000_34(this, 428)));
        ((ConversationInfoServiceLogic) this.c.getValue(this, kPropertyArr[0])).h.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514620K0b(new ALambdaS918S0100000_34(this, 429)));
        ((BaseChatBusinessServiceLogic) this.e.getValue(this, kPropertyArr[2])).LJIIZILJ().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514620K0b(new ALambdaS918S0100000_34(this, 430)));
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ() {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.stranger.SingleRefreshStrangerServiceLogic.LJIIZILJ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleRefreshStrangerServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJIIIZ(this, ConversationInfoServiceLogic.class, null);
        this.d = getInjectionAware().LJIIIZ(this, AbsUserInfoServiceLogic.class, null);
        this.e = getInjectionAware().LJIIIZ(this, BaseChatBusinessServiceLogic.class, null);
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.f = sessionInfo;
        Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
        this.g = (SingleSessionInfo) sessionInfo;
        this.j = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
    }
}
