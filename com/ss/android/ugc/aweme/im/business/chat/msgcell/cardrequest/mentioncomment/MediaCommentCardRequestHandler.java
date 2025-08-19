package com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.mentioncomment;

import X.C1733290v64;
import X.C1733300v65;
import X.C1736770vBg;
import X.C1748690vUu;
import X.C20453214tr;
import Y.AConsumerS121S0100000_34;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LightInteractiveReplyContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class MediaCommentCardRequestHandler extends AbsMessageCardRequestHandler {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final C20453214tr LJIIJJI() {
        C20453214tr c20453214tr = new C20453214tr();
        c20453214tr.LJI(100027);
        c20453214tr.LJIIIIZZ(300);
        c20453214tr.LJI = 50;
        c20453214tr.LJII(1);
        return c20453214tr;
    }

    public static String LJIILL(Message message) {
        LightInteractiveReplyContent lightInteractiveReplyContent;
        String commentId;
        if (message.getMsgType() != 114 || (lightInteractiveReplyContent = (LightInteractiveReplyContent) CommonExtKt.LJJJZ(message, LightInteractiveReplyContent.class, true)) == null || (commentId = lightInteractiveReplyContent.getCommentId()) == null) {
            return "";
        }
        return commentId;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final boolean LIZ(Message message) {
        LightInteractiveReplyContent lightInteractiveReplyContent;
        Integer commentType;
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getMsgType() != 114 || (lightInteractiveReplyContent = (LightInteractiveReplyContent) CommonExtKt.LJJJZ(message, LightInteractiveReplyContent.class, true)) == null || !C1748690vUu.LIZ(lightInteractiveReplyContent.getCommentId())) {
            return false;
        }
        if (!C1748690vUu.LIZ(lightInteractiveReplyContent.getCommentContent()) && (commentType = lightInteractiveReplyContent.getCommentType()) != null && commentType.intValue() == 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final String LJFF(Message message) {
        String commentId;
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getMsgType() == 114) {
            LightInteractiveReplyContent lightInteractiveReplyContent = (LightInteractiveReplyContent) CommonExtKt.LJJJZ(message, LightInteractiveReplyContent.class, true);
            if (lightInteractiveReplyContent == null || (commentId = lightInteractiveReplyContent.getCommentId()) == null) {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
            return commentId;
        }
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final List<Disposable> LJIIL(List<Message> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(messages, 10));
        Iterator<T> it = messages.iterator();
        while (it.hasNext()) {
            arrayList.add(LJIILL((Message) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (C1748690vUu.LIZ((String) next)) {
                arrayList2.add(next);
            }
        }
        List<String> list = CollectionsKt___CollectionsKt.toList(CollectionsKt___CollectionsKt.toMutableSet(arrayList2));
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestUpdateMessage ");
            sb.append(list);
            IMLog.LIZ(StringBuilderCache.release(sb));
            long conversationShortId = messages.get(0).getConversationShortId();
            C1733290v64 c1733290v64 = new C1733290v64();
            c1733290v64.LIZ(list);
            return CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt__CollectionsJVMKt.listOf(ChatRoomApiUtil.LIZ.getCommentStatus(conversationShortId, GsonUtil.LJIIJJI(c1733290v64)).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS121S0100000_34(new ALambdaS507S0200000_34((List) messages, (List<Message>) this, (MediaCommentCardRequestHandler) 67), 44), new AConsumerS121S0100000_34(AFLambdaS383S0000000_25.get$arr$(401), 44))));
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final void LJIILIIL(Message message, Object obj) {
        C1733300v65 c1733300v65;
        Boolean boolLIZIZ;
        Intrinsics.checkNotNullParameter(message, "message");
        if ((obj instanceof C1733300v65) && (c1733300v65 = (C1733300v65) obj) != null && (boolLIZIZ = c1733300v65.LIZIZ()) != null) {
            boolean zBooleanValue = boolLIZIZ.booleanValue();
            if (!Intrinsics.areEqual(message.getLocalExtValue("is_show_comment"), String.valueOf(zBooleanValue))) {
                message.addLocalExt("is_show_comment", String.valueOf(zBooleanValue));
                UpdateMessageParam.LJIIIIZZ.getClass();
                C1736770vBg.LJJIFFI(message, UpdateMessageParam.LJIIJJI);
            }
        }
    }
}
