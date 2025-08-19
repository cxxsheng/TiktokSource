package com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.mentioncomment;

import X.C1733290v64;
import X.C1733300v65;
import X.C1736770vBg;
import X.C1748690vUu;
import X.C20453214tr;
import X.C576640Mcl;
import Y.AConsumerS121S0100000_34;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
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
public final class MentionCommentCardRequestHandler extends AbsMessageCardRequestHandler {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final C20453214tr LJIIJJI() {
        C20453214tr c20453214tr = new C20453214tr();
        c20453214tr.LJI(83);
        c20453214tr.LJIIIIZZ(300);
        c20453214tr.LJI = 50;
        c20453214tr.LJII(1);
        return c20453214tr;
    }

    public static String LJIILL(Message message) {
        ExternalRefInfo externalRefInfo;
        String commentId;
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if (baseContentLIZ instanceof RefContent) {
            String commentId2 = ((RefContent) baseContentLIZ).getCommentId();
            if (commentId2 != null) {
                return commentId2;
            }
        } else if (baseContentLIZ.hasExternalRef() && (externalRefInfo = baseContentLIZ.getExternalRefInfo()) != null && (commentId = externalRefInfo.getCommentId()) != null) {
            return commentId;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final String LJFF(Message message) {
        RefContent refContent;
        String commentId;
        Intrinsics.checkNotNullParameter(message, "message");
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if (!(baseContentLIZ instanceof RefContent) || (refContent = (RefContent) baseContentLIZ) == null || (commentId = refContent.getCommentId()) == null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return commentId;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final boolean LIZ(Message message) {
        ExternalRefInfo externalRefInfo;
        Integer commentType;
        RefContent refContent;
        Integer commentType2;
        Intrinsics.checkNotNullParameter(message, "message");
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if (message.getMsgType() == 83) {
            if ((baseContentLIZ instanceof RefContent) && (refContent = (RefContent) baseContentLIZ) != null && C1748690vUu.LIZ(refContent.getCommentId())) {
                if (C1748690vUu.LIZ(refContent.getCommentContent()) || (commentType2 = refContent.getCommentType()) == null || commentType2.intValue() != 1) {
                    return true;
                }
                return false;
            }
            return false;
        }
        if (baseContentLIZ != null && baseContentLIZ.hasExternalRef() && (externalRefInfo = baseContentLIZ.getExternalRefInfo()) != null && C1748690vUu.LIZ(externalRefInfo.getCommentId())) {
            if (C1748690vUu.LIZ(externalRefInfo.getCommentContent()) || (commentType = externalRefInfo.getCommentType()) == null || commentType.intValue() != 1) {
                return true;
            }
            return false;
        }
        return false;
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
            return CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt__CollectionsJVMKt.listOf(ChatRoomApiUtil.LIZ.getCommentStatus(conversationShortId, GsonUtil.LJIIJJI(c1733290v64)).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS121S0100000_34(new ALambdaS507S0200000_34((List) messages, (List<Message>) this, (MentionCommentCardRequestHandler) 68), 45), new AConsumerS121S0100000_34(AFLambdaS383S0000000_25.get$arr$(402), 45))));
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
