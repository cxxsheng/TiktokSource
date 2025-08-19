package com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.goods;

import X.C1736770vBg;
import X.C20453114tq;
import X.C20453214tr;
import X.C576640Mcl;
import X.C785220UkP;
import Y.AConsumerS106S0100000_19;
import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApi;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveChannelShareContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS242S0300000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class LiveChatChannelShareCardHandler extends AbsMessageCardRequestHandler {
    public final String LIZLLL = "ChatShareCardHandler";

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final C20453214tr LJIIJJI() {
        C20453214tr c20453214tr = new C20453214tr();
        c20453214tr.LJI(106);
        c20453214tr.LJII(1);
        c20453214tr.LJIIIZ(1);
        c20453214tr.LJIIIIZZ(60);
        c20453214tr.LJIIJ(0);
        return c20453214tr;
    }

    public static String LJIILL(Message message) {
        LiveChannelShareContent liveChannelShareContent;
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if (!(baseContentLIZ instanceof LiveChannelShareContent) || (liveChannelShareContent = (LiveChannelShareContent) baseContentLIZ) == null) {
            return null;
        }
        return liveChannelShareContent.getRoomId();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final boolean LIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getMsgType() == 106 && !TextUtils.isEmpty(LJIILL(message))) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final String LJFF(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        String strLJIILL = LJIILL(message);
        if (strLJIILL == null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return strLJIILL;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final List<Disposable> LJIIL(List<Message> messages) {
        Integer num;
        Intrinsics.checkNotNullParameter(messages, "messages");
        if (messages.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Message message : messages) {
            if (message.getMsgType() == 106) {
                num = 4;
            } else {
                num = null;
            }
            String strLJIILL = LJIILL(message);
            if (num != null && num.intValue() == 4 && !TextUtils.isEmpty(strLJIILL)) {
                arrayList.add(Long.valueOf(message.getMsgId()));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        long conversationShortId = messages.get(0).getConversationShortId();
        ChatRoomApi chatRoomApi = ChatRoomApiUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"message_id_list\":");
        sb.append(GsonUtil.LJIIJJI(arrayList));
        sb.append("}");
        Disposable disposableSubscribe = ChatRoomApiUtil.LIZ.getLiveChannelInviteCardInfo(conversationShortId, StringBuilderCache.release(sb)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS242S0300000_19(this, (LiveChatChannelShareCardHandler) messages, (List<Message>) arrayList3, (List<C20453114tq>) 19), 154), new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(this, (LiveChatChannelShareCardHandler) arrayList3, (List<C20453114tq>) 86), 154));
        Intrinsics.checkNotNull(disposableSubscribe);
        arrayList2.add(disposableSubscribe);
        return arrayList2;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final void LJIILIIL(Message message, Object obj) {
        LiveChannelShareContent liveChannelShareContent;
        Intrinsics.checkNotNullParameter(message, "message");
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if ((baseContentLIZ instanceof LiveChannelShareContent) && (liveChannelShareContent = (LiveChannelShareContent) baseContentLIZ) != null && (obj instanceof C785220UkP)) {
            C785220UkP c785220UkP = (C785220UkP) obj;
            if (liveChannelShareContent.getRoomStatus() != c785220UkP.LIZ()) {
                liveChannelShareContent.setRoomStatus(c785220UkP.LIZ());
                message.setContent(GsonUtil.LJIIJJI(liveChannelShareContent));
                UpdateMessageParam.LJIIIIZZ.getClass();
                C1736770vBg.LJJIFFI(message, UpdateMessageParam.LJIIJ);
            }
        }
    }
}
