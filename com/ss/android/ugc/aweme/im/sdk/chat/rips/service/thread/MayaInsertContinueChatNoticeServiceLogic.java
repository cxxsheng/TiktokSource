package com.ss.android.ugc.aweme.im.sdk.chat.rips.service.thread;

import X.C0MPA;
import X.C1723450uqC;
import X.C1737530vCu;
import X.C1750190vXK;
import X.C1750630vY2;
import X.C1754270vdu;
import X.C20437114rG;
import X.C20553215Nv;
import X.InterfaceC1728110uxi;
import X.InterfaceC1750670vY6;
import X.InterfaceC557060LmH;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.IIMFlavorService;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class MayaInsertContinueChatNoticeServiceLogic extends RipsServiceLogic {
    public final SessionInfo c;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        IIMFlavorService iIMFlavorServiceLIZIZ = DefaultFlavorService.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("maya_insert_continue_chat_notice_");
        sb.append(this.c.getConversationId());
        iIMFlavorServiceLIZIZ.LJJIL(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0vXu] */
    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        if (C1754270vdu.LIZ().LJFF()) {
            LJIILLIIL();
            return;
        }
        IIMFlavorService iIMFlavorServiceLIZIZ = DefaultFlavorService.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("maya_insert_continue_chat_notice_");
        sb.append(this.c.getConversationId());
        iIMFlavorServiceLIZIZ.LJJL(StringBuilderCache.release(sb), new InterfaceC1750670vY6() { // from class: X.0vXu
            @Override // X.InterfaceC1750670vY6
            public final void LIZ() {
                this.LIZ.LJIILLIIL();
            }
        });
    }

    public final void LJIILLIIL() {
        if (!((Boolean) IMEnableMayaRelightStreakNoticeInsertSettings.LIZ.getValue()).booleanValue()) {
            IMLog2.LJIIJ(IMModuleTag.GuideMaya, "MayaInsertContinueChatNoticeServiceLogic: disabled", null);
            return;
        }
        String conversationId = this.c.getConversationId();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (conversationLJII == null) {
            IMLog2.LIZJ(IMModuleTag.GuideMaya, "MayaInsertContinueChatNoticeServiceLogic: conversation is null");
            return;
        }
        if (!((Boolean) IMMayaSendGuideToMayaMessageContentInGroupSettings.LIZ.getValue()).booleanValue() && !this.c.isSingleChat()) {
            IMLog2.LIZJ(IMModuleTag.GuideMaya, "MayaInsertContinueChatNoticeServiceLogic: not single chat");
            return;
        }
        IMKevaConfig.Companion.getClass();
        long mayaStreakRelightNoticeLastInsertTimeS = C1750190vXK.LIZ().getMayaStreakRelightNoticeLastInsertTimeS(conversationId);
        long j = 60;
        long j2 = 24;
        long j3 = ((mayaStreakRelightNoticeLastInsertTimeS / j) / j) / j2;
        long jLIZJ = C1737530vCu.LIZJ();
        if (j3 == ((jLIZJ / j) / j) / j2) {
            IMLog2.LJIIJ(IMModuleTag.GuideMaya, "MayaInsertContinueChatNoticeServiceLogic: same date, no need to insert", null);
            return;
        }
        if (jLIZJ - mayaStreakRelightNoticeLastInsertTimeS < ((Number) IMMayaSendGuideToMayaMessageContentTimeIntervalSettings.LIZ.getValue()).longValue()) {
            IMLog2.LJIIJ(IMModuleTag.GuideMaya, "MayaInsertContinueChatNoticeServiceLogic: too close, no need to insert", null);
            return;
        }
        if (C20553215Nv.LIZIZ.LJIJJ(conversationId) == StreakState.RECOVER) {
            C1750190vXK.LIZ().setMayaStreakRelightNoticeLastInsertTimeS(conversationId, C1737530vCu.LIZJ());
            InterfaceC557060LmH.LIZ.getClass();
            C0MPA.LIZ();
            Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
            builderLIZ.conversation(conversationLJII);
            builderLIZ.msgType(1);
            SystemContent systemContent = new SystemContent();
            systemContent.setType(266);
            Lazy lazy = IMMayaSendGuideToMayaMessageContentSettings.LIZIZ;
            systemContent.setTips(((C1750630vY2) lazy.getValue()).LIZIZ());
            SystemContent.Key key = new SystemContent.Key();
            key.setKey("0");
            key.setName(((C1750630vY2) lazy.getValue()).LIZ());
            key.setAction(6);
            StringBuilder sb = new StringBuilder("aweme://im/send_light_interaction?name=续火花&");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("conversation_id=");
            sb2.append(conversationId);
            sb2.append('&');
            sb.append(StringBuilderCache.release(sb2));
            sb.append("enter_method=notice");
            key.setLink(sb.toString());
            systemContent.setTemplate(new SystemContent.Key[]{key});
            systemContent.setScene("rekindle_now_notice");
            builderLIZ.content(GsonUtil.LJIIJJI(systemContent));
            Message messageBuild = builderLIZ.build();
            messageBuild.setMsgStatus(5);
            CommonExtKt.addMessage(messageBuild, null);
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.GuideMaya, "MayaInsertContinueChatNoticeServiceLogic: not recover, no need to insert", null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MayaInsertContinueChatNoticeServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }
}
