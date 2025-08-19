package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C570240MHz;
import X.InterfaceC1714660uc1;
import X.InterfaceC1728110uxi;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ChatMobServiceLogic extends RipsServiceLogic {
    public final Lazy c;

    public final C570240MHz LJIILLIIL() {
        return (C570240MHz) this.c.getValue();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        C570240MHz c570240MHzLJIILLIIL = LJIILLIIL();
        if (c570240MHzLJIILLIIL != null) {
            ((LinkedHashMap) c570240MHzLJIILLIIL.b).clear();
            ((LinkedHashMap) c570240MHzLJIILLIIL.c).clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        ListLogicApi listLogicApi;
        super.onCreate();
        final C570240MHz c570240MHzLJIILLIIL = LJIILLIIL();
        if (c570240MHzLJIILLIIL != null && (listLogicApi = (ListLogicApi) c570240MHzLJIILLIIL.e.getValue(c570240MHzLJIILLIIL, C570240MHz.f[0])) != null) {
            listLogicApi.registerMessageListener(new InterfaceC1714660uc1() { // from class: X.0MHy
                @Override // X.InterfaceC1714660uc1
                public final /* synthetic */ void onDelMessage(Message message) {
                }

                @Override // X.InterfaceC1714660uc1
                public final /* synthetic */ void onLoadOlderMessage(List list) {
                }

                @Override // X.InterfaceC1714660uc1
                public final /* synthetic */ void onLoading() {
                }

                @Override // X.InterfaceC1714660uc1
                public final /* synthetic */ void onRecallMessage(Message message) {
                }

                @Override // X.InterfaceC1714660uc1
                public final /* synthetic */ void onSendMessage(Message message) {
                }

                @Override // X.InterfaceC1714660uc1
                public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
                }

                @Override // X.InterfaceC1714660uc1
                public final /* synthetic */ void queryMessage(List list, String str) {
                }

                @Override // X.InterfaceC1714660uc1
                public final void onUpdateMessage(List<Message> list) {
                    List<Message> listDistinct;
                    if (list != null && (listDistinct = CollectionsKt___CollectionsKt.distinct(list)) != null) {
                        C570240MHz c570240MHz = c570240MHzLJIILLIIL;
                        for (Message message : listDistinct) {
                            if (message.getMsgType() == 141 || message.getMsgType() == 153) {
                                c570240MHz.LIZJ(message);
                            }
                        }
                    }
                }

                @Override // X.InterfaceC1714660uc1
                public final void newMessageArrive(List<Message> list, int i) {
                    List<Message> listDistinct;
                    BaseContent baseContent;
                    if (list != null && (listDistinct = CollectionsKt___CollectionsKt.distinct(list)) != null) {
                        C570240MHz c570240MHz = c570240MHzLJIILLIIL;
                        for (final Message message : listDistinct) {
                            if (message.getMsgType() != 141 && message.getMsgType() != 153) {
                                if (message.getMsgType() == 1 && (baseContent = (BaseContent) CommonExtKt.LJJJZ(message, SystemContent.class, true)) != null && baseContent.getType() == 196) {
                                    c570240MHz.getClass();
                                    ImTask.postWorkHandlerDelay(new Runnable() { // from class: X.0M5p
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            String schema;
                                            try {
                                                Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
                                                if (conversationLJII == null) {
                                                    return;
                                                }
                                                SystemContent systemContent = (SystemContent) CommonExtKt.LJJJZ(message, SystemContent.class, true);
                                                if (systemContent != null) {
                                                    schema = systemContent.getSchema();
                                                } else {
                                                    schema = null;
                                                }
                                                Uri uri = Uri.parse(schema);
                                                uri.getQueryParameter("cid");
                                                final String queryParameter = uri.getQueryParameter("message_id");
                                                if (queryParameter == null) {
                                                    return;
                                                }
                                                C1745320vPT.LIZ().LJFF(Long.parseLong(queryParameter), conversationLJII, new IRequestListener<Message>() { // from class: X.0M5q
                                                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                                                    public final void onFailure(IMError iMError) {
                                                    }

                                                    /* JADX WARN: Removed duplicated region for block: B:32:0x007f  */
                                                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                                                    /*
                                                        Code decompiled incorrectly, please refer to instructions dump.
                                                        To view partially-correct add '--show-bad-code' argument
                                                    */
                                                    public final void onSuccess(com.bytedance.im.core.model.Message r6) {
                                                        /*
                                                            r5 = this;
                                                            com.bytedance.im.core.model.Message r6 = (com.bytedance.im.core.model.Message) r6
                                                            if (r6 == 0) goto L7b
                                                            int r1 = r6.getMsgType()
                                                            r0 = 141(0x8d, float:1.98E-43)
                                                            if (r1 == r0) goto L14
                                                            int r1 = r6.getMsgType()
                                                            r0 = 153(0x99, float:2.14E-43)
                                                            if (r1 != r0) goto L7b
                                                        L14:
                                                            java.lang.Class<com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent> r1 = com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent.class
                                                            r0 = 1
                                                            java.lang.Object r4 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJJZ(r6, r1, r0)
                                                            com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent r4 = (com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent) r4
                                                            r3 = 0
                                                            if (r4 == 0) goto L86
                                                            com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent$Companion r0 = com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent.Companion
                                                            r0.parseContentFromMsg(r6, r4)
                                                        L25:
                                                            X.0LpS r2 = X.C1866710yZG.LIZLLL()
                                                            java.lang.String r1 = r1
                                                            X.0y7D r2 = (X.C1849320y7D) r2
                                                            java.lang.String r0 = "server_msg_id"
                                                            r2.LJJIFFI(r0, r1)
                                                            if (r4 == 0) goto L84
                                                            java.lang.Integer r1 = r4.getPlayProgressNumerator()
                                                        L38:
                                                            java.lang.String r0 = "play_progress_numerator"
                                                            r2.LJI(r1, r0)
                                                            if (r4 == 0) goto L82
                                                            java.lang.Integer r1 = r4.getPlayProgressDenominator()
                                                        L43:
                                                            java.lang.String r0 = "play_progress_denominator"
                                                            r2.LJI(r1, r0)
                                                            if (r4 == 0) goto L7f
                                                            java.lang.Integer r0 = r4.getPlayProgressNumerator()
                                                            if (r0 == 0) goto L7f
                                                            if (r4 == 0) goto L7c
                                                            java.lang.Integer r1 = r4.getPlayProgressNumerator()
                                                            java.lang.Integer r0 = r4.getPlayProgressDenominator()
                                                        L5a:
                                                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                                                            if (r0 == 0) goto L7f
                                                            java.lang.String r1 = "1"
                                                        L62:
                                                            java.lang.String r0 = "play_progress_complete"
                                                            r2.LJJIFFI(r0, r1)
                                                            if (r4 == 0) goto L6d
                                                            java.lang.Integer r3 = r4.getMixPhotosStatus()
                                                        L6d:
                                                            java.lang.String r0 = "mix_photos_status"
                                                            r2.LJI(r3, r0)
                                                            java.util.Map r1 = r2.builder()
                                                            java.lang.String r0 = "im_ai_shoot_together_complete_card_status"
                                                            X.C1866710yZG.LJFF(r0, r1)
                                                        L7b:
                                                            return
                                                        L7c:
                                                            r1 = r3
                                                            r0 = r3
                                                            goto L5a
                                                        L7f:
                                                            java.lang.String r1 = "0"
                                                            goto L62
                                                        L82:
                                                            r1 = r3
                                                            goto L43
                                                        L84:
                                                            r1 = r3
                                                            goto L38
                                                        L86:
                                                            r4 = r3
                                                            goto L25
                                                        */
                                                        throw new UnsupportedOperationException("Method not decompiled: X.C567030M5q.onSuccess(java.lang.Object):void");
                                                    }
                                                });
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.rep1.ShootTogetherTimeCostMobManager$receiveAIShootTogetherCompleteNotice$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                                IMLog2.LIZJ(IMModuleTag.SHOOT_TOGETHER, e.toString());
                                            }
                                        }
                                    }, 500L);
                                }
                            } else {
                                c570240MHz.LIZJ(message);
                            }
                        }
                    }
                }
            }, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatMobServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 438));
    }
}
