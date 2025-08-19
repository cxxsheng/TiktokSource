package com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.incentivechat;

import X.C19900112mq;
import X.C20453214tr;
import X.C559630LqQ;
import X.C576640Mcl;
import Y.AConsumerS128S0100000_41;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonParseException;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApi;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatEntranceSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IncentiveContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IncentiveInviteCardHandler extends AbsMessageCardRequestHandler {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final C20453214tr LJIIJJI() {
        Integer num;
        C20453214tr c20453214tr = new C20453214tr();
        c20453214tr.LJI(138);
        if (Intrinsics.areEqual(IncentiveChatEntranceSetting.LIZ().LJIILJJIL(), Boolean.TRUE)) {
            num = 1;
        } else {
            num = 0;
        }
        c20453214tr.LJII(num);
        c20453214tr.LJIIIZ(1);
        c20453214tr.LJIIIIZZ(300);
        c20453214tr.LJIIJ(0);
        return c20453214tr;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final boolean LIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getMsgType() != 138 || message.getLocalExt().get("card_final_status") != null) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final String LJFF(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        String strValueOf = String.valueOf(message.getMsgId());
        if (strValueOf == null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return strValueOf;
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [X.14uP, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final List<Disposable> LJIIL(List<Message> messages) {
        String strLJIIJJI;
        IncentiveContent incentiveContent;
        Intrinsics.checkNotNullParameter(messages, "messages");
        Message message = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) messages);
        if (message != null) {
            int conversationType = message.getConversationType();
            Message message2 = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) messages);
            if (message2 != null) {
                long conversationShortId = message2.getConversationShortId();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it = messages.iterator();
                while (it.hasNext()) {
                    BaseContent baseContentLIZ = C576640Mcl.LIZ((Message) it.next());
                    if (baseContentLIZ instanceof IncentiveContent) {
                        incentiveContent = (IncentiveContent) baseContentLIZ;
                    } else {
                        incentiveContent = null;
                    }
                    if (incentiveContent != null) {
                        ?? r1 = new Object() { // from class: X.14uP

                            @SerializedName("relation_id")
                            public Long LIZ = 0L;

                            @SerializedName("biz_card_id")
                            public String LIZIZ = "";

                            @SerializedName("token")
                            public String LIZJ = "";

                            public final void LIZ(String str) {
                                this.LIZIZ = str;
                            }

                            public final void LIZIZ(Long l) {
                                this.LIZ = l;
                            }

                            public final void LIZJ(String str) {
                                this.LIZJ = str;
                            }
                        };
                        r1.LIZ(incentiveContent.getCardId());
                        r1.LIZIZ(incentiveContent.getRelationId());
                        r1.LIZJ(incentiveContent.getToken());
                        arrayList2.add(r1);
                    }
                }
                ChatRoomApi chatRoomApi = ChatRoomApiUtil.LIZ;
                try {
                    strLJIIJJI = GsonUtil.LJIIJJI(new C19900112mq(arrayList2));
                } catch (JsonParseException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.roomapi.cha6", "ginccari", "com/google/gson/JsonParseException", ProfileManager.VERSION);
                    C559630LqQ.LJ(e);
                    strLJIIJJI = "";
                }
                Disposable disposableSubscribe = ChatRoomApiUtil.LIZ.getIncentiveCardInfo(conversationShortId, conversationType, strLJIIJJI).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS486S0200000_13(this, (IncentiveInviteCardHandler) messages, (List<Message>) 46), 20), new AConsumerS128S0100000_41((Function1) AFLambdaS356S0000000_4.get$arr$(348), 20));
                Intrinsics.checkNotNull(disposableSubscribe);
                arrayList.add(disposableSubscribe);
                return arrayList;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(com.bytedance.im.core.model.Message r5, java.lang.Object r6) {
        /*
            r4 = this;
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = r6 instanceof X.C20456714uQ
            if (r0 == 0) goto L3e
            r0 = r6
            X.14uQ r0 = (X.C20456714uQ) r0
            if (r0 == 0) goto L3e
            java.lang.Boolean r0 = r0.LIZJ()
            if (r0 == 0) goto L3e
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L3e
            X.14uQ r6 = (X.C20456714uQ) r6
            java.lang.Integer r3 = r6.LIZIZ()
            java.lang.Integer r2 = r6.LIZ()
            if (r3 == 0) goto L57
            int r1 = r3.intValue()
            r0 = 4
            if (r1 != r0) goto L3f
            java.lang.String r1 = "6"
        L2f:
            java.lang.String r0 = "card_final_status"
            r5.addLocalExt(r0, r1)
            com.bytedance.im.core.model.UpdateMessageParam$Companion r0 = com.bytedance.im.core.model.UpdateMessageParam.LJIIIIZZ
            r0.getClass()
            com.bytedance.im.core.model.UpdateMessageParam r0 = com.bytedance.im.core.model.UpdateMessageParam.LJIIJJI
            X.C1736770vBg.LJJIFFI(r5, r0)
        L3e:
            return
        L3f:
            int r1 = r3.intValue()
            r0 = 3
            if (r1 != r0) goto L57
            com.ss.android.ugc.aweme.im.incentive_chat.api.model.IncentiveInvalidReason r0 = com.ss.android.ugc.aweme.im.incentive_chat.api.model.IncentiveInvalidReason.INVITE_CANCEL
            int r1 = r0.getKey()
            if (r2 == 0) goto L57
            int r0 = r2.intValue()
            if (r1 != r0) goto L57
            java.lang.String r1 = "7"
            goto L2f
        L57:
            java.lang.String r1 = "2"
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.incentivechat.IncentiveInviteCardHandler.LJIILIIL(com.bytedance.im.core.model.Message, java.lang.Object):void");
    }
}
