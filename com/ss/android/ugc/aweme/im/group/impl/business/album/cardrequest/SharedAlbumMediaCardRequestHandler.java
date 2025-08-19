package com.ss.android.ugc.aweme.im.group.impl.business.album.cardrequest;

import X.C20453214tr;
import X.C552560Lf1;
import X.C576640Mcl;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes6.dex */
public final class SharedAlbumMediaCardRequestHandler extends AbsMessageCardRequestHandler {
    public final CoroutineScope LIZLLL;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final void LJIILIIL(Message message, Object obj) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final void LJIIJ() {
        super.LJIIJ();
        CoroutineScopeKt.cancel$default(this.LIZLLL, null, 1, null);
    }

    public SharedAlbumMediaCardRequestHandler() {
        CoroutineDispatcher context = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZLLL = CoroutineScopeKt.CoroutineScope(context);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final C20453214tr LJIIJJI() {
        C20453214tr c20453214tr = new C20453214tr();
        c20453214tr.LJI(83);
        c20453214tr.LJII(1);
        c20453214tr.LJIIIZ(1);
        c20453214tr.LJIIIIZZ(300);
        c20453214tr.LJIIJ(1);
        return c20453214tr;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final String LJFF(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return String.valueOf(LJIILL(message));
    }

    public static String LJIILL(Message message) {
        RefContent refContent;
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if (!(baseContentLIZ instanceof RefContent) || (refContent = (RefContent) baseContentLIZ) == null) {
            return null;
        }
        return refContent.getMediaId();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final boolean LIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getMsgType() != 83) {
            return false;
        }
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if (!(baseContentLIZ instanceof RefContent) || baseContentLIZ == null) {
            return false;
        }
        String strLJIILL = LJIILL(message);
        if ((baseContentLIZ.getType() != 8309 && baseContentLIZ.getType() != 8308) || strLJIILL == null || strLJIILL.length() == 0) {
            return false;
        }
        C552560Lf1 c552560Lf1 = C552560Lf1.LIZ;
        strLJIILL.toString();
        if (c552560Lf1.LIZ(strLJIILL)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final List<Disposable> LJIIL(List<Message> messages) {
        long conversationShortId;
        Intrinsics.checkNotNullParameter(messages, "messages");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = messages.iterator();
        while (it.hasNext()) {
            String strLJIILL = LJIILL((Message) it.next());
            if (strLJIILL != null) {
                arrayList.add(strLJIILL);
            }
        }
        Message message = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) messages);
        if (message != null) {
            conversationShortId = message.getConversationShortId();
        } else {
            conversationShortId = 0;
        }
        BuildersKt__Builders_commonKt.launch$default(this.LIZLLL, null, null, new SharedAlbumMediaCardRequestHandler$requestUpdateMessage$1(conversationShortId, arrayList, this, new ArrayList(), messages, null), 3, null);
        return new ArrayList();
    }
}
