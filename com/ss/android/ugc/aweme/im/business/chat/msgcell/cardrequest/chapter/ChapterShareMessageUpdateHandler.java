package com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.chapter;

import X.C0MP9;
import X.C1736770vBg;
import X.C20453214tr;
import X.C572060MOz;
import X.C576640Mcl;
import Y.AConsumerS100S0100000_13;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterStatus;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class ChapterShareMessageUpdateHandler extends AbsMessageCardRequestHandler {
    public final String LIZLLL = "ChapterShareMsgHandler";

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final C20453214tr LJIIJJI() {
        C20453214tr c20453214tr = new C20453214tr();
        c20453214tr.LJI(154);
        c20453214tr.LJII(1);
        c20453214tr.LJIIIIZZ(300);
        c20453214tr.LJIIJ(0);
        return c20453214tr;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final boolean LIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getMsgType() == 154) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final String LJFF(Message message) {
        ChapterShareContent chapterShareContent;
        int index;
        ChapterInfo chapterInfo;
        Intrinsics.checkNotNullParameter(message, "message");
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        String awemeId = null;
        if (baseContentLIZ instanceof ChapterShareContent) {
            chapterShareContent = (ChapterShareContent) baseContentLIZ;
        } else {
            chapterShareContent = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        if (chapterShareContent != null) {
            awemeId = chapterShareContent.getAwemeId();
        }
        sb.append(awemeId);
        sb.append('_');
        if (chapterShareContent != null && (chapterInfo = chapterShareContent.getChapterInfo()) != null) {
            index = chapterInfo.getIndex();
        } else {
            index = 0;
        }
        sb.append(index);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final List<Disposable> LJIIL(List<Message> messages) throws JSONException, NumberFormatException {
        Observable observableSubscribeOn;
        Observable observableObserveOn;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(messages, "messages");
        ArrayList arrayList = new ArrayList();
        Observable observableLIZIZ = C572060MOz.LIZIZ(null, messages);
        if (observableLIZIZ != null && (observableSubscribeOn = observableLIZIZ.subscribeOn(ImThreadManager.LIZLLL())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS486S0200000_13(this, (ChapterShareMessageUpdateHandler) messages, (List<Message>) 43), 38), new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 208), 38))) != null) {
            arrayList.add(disposableSubscribe);
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final void LJIILIIL(Message message, Object obj) {
        ChapterShareContent chapterShareContent;
        String awemeId;
        ChapterInfo chapterInfo;
        Intrinsics.checkNotNullParameter(message, "message");
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if ((baseContentLIZ instanceof ChapterShareContent) && (chapterShareContent = (ChapterShareContent) baseContentLIZ) != null && obj != null && (obj instanceof C0MP9) && (awemeId = chapterShareContent.getAwemeId()) != null && ((C0MP9) obj).LIZIZ() == Long.parseLong(awemeId) && (chapterInfo = chapterShareContent.getChapterInfo()) != null && ((C0MP9) obj).LIZ() == chapterInfo.getIndex()) {
            C0MP9 c0mp9 = (C0MP9) obj;
            if (c0mp9.LJ() != ChapterStatus.VALID.getValue()) {
                Map<String, String> localExt = message.getLocalExt();
                if (localExt != null) {
                    localExt.put("chapter_status_key", String.valueOf(c0mp9.LJ()));
                }
                if (c0mp9.LJ() == ChapterStatus.UPDATE_VALID.getValue()) {
                    Map<String, String> localExt2 = message.getLocalExt();
                    if (localExt2 != null) {
                        localExt2.put("chapter_update_title", String.valueOf(c0mp9.LIZLLL()));
                    }
                    Map<String, String> localExt3 = message.getLocalExt();
                    if (localExt3 != null) {
                        localExt3.put("chapter_update_detail", String.valueOf(c0mp9.LIZJ()));
                    }
                }
                C1736770vBg.LJJII(message);
            }
        }
    }
}
