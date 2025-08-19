package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C0FF8;
import X.C1711330uWe;
import X.C1718730uia;
import X.C1719280ujT;
import X.C1754620veT;
import X.C1848800y6N;
import X.C1AK7;
import X.InterfaceC1728110uxi;
import android.content.Context;
import androidx.lifecycle.LiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.menu.InputMenuApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.StrangerCanSendPicComponent;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.AbsSingleServiceCombineLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.BaseChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes6.dex */
public final class SingleRoomServiceCombineLogic extends AbsSingleServiceCombineLogic {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ReadOnlyProperty c;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.ISingleServiceCombineLogic
    public final void checkConversation() {
        BaseChatBusinessServiceLogic baseChatBusinessServiceLogic = (BaseChatBusinessServiceLogic) this.c.getValue(this, f[0]);
        if (baseChatBusinessServiceLogic != null) {
            baseChatBusinessServiceLogic.LJIILLIIL(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.ISingleServiceCombineLogic
    public final C1AK7<IMUser> getUpdateUserRemoteLiveData() {
        AbsUserInfoServiceLogic absUserInfoServiceLogic = (AbsUserInfoServiceLogic) this.d.getValue(this, f[1]);
        if (absUserInfoServiceLogic != null) {
            return absUserInfoServiceLogic.LJIJ();
        }
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleRoomServiceCombineLogic.class, "businessServiceLogic", "getBusinessServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/BaseChatBusinessServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SingleRoomServiceCombineLogic.class, "userInfoServiceLogic", "getUserInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SingleRoomServiceCombineLogic.class, "inputMenuUI", "getInputMenuUI()Lcom/ss/android/ugc/aweme/im/business/chat/feature/menu/InputMenuApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.ISingleServiceCombineLogic
    public final boolean isInputMenuShow() {
        LiveData<C1718730uia> liveDataExposeState;
        C1718730uia value;
        Boolean bool;
        InputMenuApi inputMenuApi = (InputMenuApi) this.e.getValue(this, f[2]);
        if (inputMenuApi != null && (liveDataExposeState = inputMenuApi.exposeState()) != null && (value = liveDataExposeState.getValue()) != null && (bool = value.a) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleRoomServiceCombineLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJI(this, BaseChatBusinessServiceLogic.class, null);
        this.d = getInjectionAware().LJI(this, AbsUserInfoServiceLogic.class, null);
        this.e = getInjectionAware().LJI(this, InputMenuApi.class, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.ISingleServiceCombineLogic
    public final Boolean shouldMenuShowReport(Context context, boolean z) {
        BaseImComponent baseImComponentLJIILJJIL;
        Intrinsics.checkNotNullParameter(context, "context");
        C1719280ujT c1719280ujTLIZ = C1711330uWe.LIZ(context);
        String conversationId = null;
        if (c1719280ujTLIZ != null) {
            baseImComponentLJIILJJIL = c1719280ujTLIZ.LJIILJJIL(StrangerCanSendPicComponent.class);
        } else {
            baseImComponentLJIILJJIL = null;
        }
        StrangerCanSendPicComponent strangerCanSendPicComponent = (StrangerCanSendPicComponent) baseImComponentLJIILJJIL;
        if (strangerCanSendPicComponent == null) {
            return null;
        }
        Conversation conversation = strangerCanSendPicComponent.h;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        }
        long jLJ = C1754620veT.LJ(conversationId);
        String strLJIJ = ConversationExtKt.LJIJ(strangerCanSendPicComponent.h);
        C0FF8 c0ff8 = new C0FF8();
        String strValueOf = String.valueOf(jLJ);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = strValueOf;
        userRequestParam.LIZIZ = strLJIJ;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "StrangerCanSendPicComponent-shouldMenuShowReport";
        IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(userRequestParam2);
        boolean z2 = true;
        if ((iMUserLJJIFFI != null && iMUserLJJIFFI.getFollowStatus() == 2) || z) {
            z2 = false;
        }
        return Boolean.valueOf(z2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.ISingleServiceCombineLogic
    public final void onStrangerViewHolderAttach(Context context, Message message, boolean z) {
        BaseImComponent baseImComponentLJIILJJIL;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        C1719280ujT c1719280ujTLIZ = C1711330uWe.LIZ(context);
        String str = null;
        if (c1719280ujTLIZ != null) {
            baseImComponentLJIILJJIL = c1719280ujTLIZ.LJIILJJIL(StrangerCanSendPicComponent.class);
        } else {
            baseImComponentLJIILJJIL = null;
        }
        StrangerCanSendPicComponent strangerCanSendPicComponent = (StrangerCanSendPicComponent) baseImComponentLJIILJJIL;
        if (strangerCanSendPicComponent != null && !z) {
            if (strangerCanSendPicComponent.i == null && message.getMsgId() > 0) {
                strangerCanSendPicComponent.LJIJ(message.getMsgId());
            }
            long msgId = message.getMsgId();
            Long l = strangerCanSendPicComponent.i;
            if (l != null && msgId == l.longValue()) {
                Map<String, String> localExt = message.getLocalExt();
                if (localExt != null) {
                    str = localExt.get("msg_reported");
                }
                if (!Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                    String str2 = C1848800y6N.LIZ;
                    String conversationId = message.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                    C1848800y6N.LJZI(conversationId, "icon");
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.ISingleServiceCombineLogic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean showReportWarningIfShould(android.content.Context r9, com.bytedance.im.core.model.Message r10, android.view.View r11) {
        /*
            r8 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.Class<com.ss.android.ugc.aweme.im.business.chat.feature.stranger.StrangerCanSendPicComponent> r2 = com.ss.android.ugc.aweme.im.business.chat.feature.stranger.StrangerCanSendPicComponent.class
            X.0ujT r0 = X.C1711330uWe.LIZ(r9)
            r1 = 0
            if (r0 == 0) goto L70
            com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent r4 = r0.LJIILJJIL(r2)
        L17:
            com.ss.android.ugc.aweme.im.business.chat.feature.stranger.StrangerCanSendPicComponent r4 = (com.ss.android.ugc.aweme.im.business.chat.feature.stranger.StrangerCanSendPicComponent) r4
            if (r4 == 0) goto L66
            boolean r0 = com.bytedance.im.core.utils.MsgExtKt.LIZIZ(r10)
            r5 = 0
            if (r0 != 0) goto L62
            java.lang.Long r0 = r4.i
            if (r0 != 0) goto L2d
            long r2 = r10.getMsgId()
            r4.LJIJ(r2)
        L2d:
            long r6 = r10.getMsgId()
            java.lang.Long r0 = r4.i
            if (r0 == 0) goto L67
            long r2 = r0.longValue()
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 != 0) goto L67
            java.util.Map r2 = r10.getLocalExt()
            if (r2 == 0) goto L49
            java.lang.String r0 = "msg_reported"
            java.lang.Object r1 = r2.get(r0)
        L49:
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L67
            r2 = 1
            if (r11 == 0) goto L61
            r11.setVisibility(r5)
            Y.ACListenerS14S0300000_13 r1 = new Y.ACListenerS14S0300000_13
            r0 = 8
            r1.<init>(r10, r4, r11, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r11, r1)
        L61:
            r5 = r2
        L62:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r5)
        L66:
            return r1
        L67:
            r2 = 0
            if (r11 == 0) goto L61
            r0 = 8
            r11.setVisibility(r0)
            goto L61
        L70:
            r4 = r1
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.SingleRoomServiceCombineLogic.showReportWarningIfShould(android.content.Context, com.bytedance.im.core.model.Message, android.view.View):java.lang.Boolean");
    }
}
