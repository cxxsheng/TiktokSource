package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C1020630cYc;
import X.C1020750cYo;
import X.C1022770cc4;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes17.dex */
public final class FeedCacheIndexReviseHandler implements InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc> {
    public static final C1022770cc4 Companion = new Object() { // from class: X.0cc4
    };
    public static int handleStatus;

    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    private final Aweme findFeedCacheAweme(C1020630cYc c1020630cYc) {
        boolean z;
        FeedItemList data;
        List<Aweme> items;
        String aid;
        FeedCacheLoader.LIZ.getClass();
        String strLJFF = FeedCacheLoader.LJFF();
        if (strLJFF != null && strLJFF.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        Object obj = null;
        if (z || (data = c1020630cYc.getData()) == null || (items = data.getItems()) == null) {
            return null;
        }
        Iterator<T> it = items.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Aweme aweme = (Aweme) next;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid, strLJFF)) {
                obj = next;
                break;
            }
        }
        return (Aweme) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    @Override // X.InterfaceC1020310cY6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handle(X.InterfaceC1020340cY9<X.C1020750cYo<com.ss.android.ugc.aweme.feed.model.FeedItemList>, X.C1020630cYc> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) throws org.json.JSONException {
        /*
            r7 = this;
            java.lang.Object r4 = r8.request()
            X.0cYo r4 = (X.C1020750cYo) r4
            android.os.Message r0 = X.C1020740cYn.LIZ(r4)
            boolean r3 = X.C1020720cYl.LIZ(r0)
            X.0cc4 r0 = com.ss.android.ugc.aweme.feed.presenter.msghandler.FeedCacheIndexReviseHandler.Companion
            r0.getClass()
            int r0 = com.ss.android.ugc.aweme.feed.presenter.msghandler.FeedCacheIndexReviseHandler.handleStatus
            r2 = 0
            r1 = 1
            if (r0 == r1) goto La7
            r0 = 0
        L1a:
            if (r0 == 0) goto L72
            if (r3 != 0) goto L72
            java.lang.Object r6 = r8.LIZIZ()
            X.0cYc r6 = (X.C1020630cYc) r6
            DATA r0 = r4.LIZ
            com.ss.android.ugc.aweme.feed.model.FeedItemList r0 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r0
            if (r0 == 0) goto L5d
            com.ss.ugc.aweme.ClientCacheStrategy r5 = r0.clientCacheStrategy
            if (r5 == 0) goto L5d
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r7.findFeedCacheAweme(r6)
            r3 = 0
            if (r4 == 0) goto L5b
            com.ss.android.ugc.aweme.feed.cache.recall.CombineReviseStrategyFactory r2 = com.ss.android.ugc.aweme.feed.cache.recall.CombineReviseStrategyFactory.LIZ
            int r1 = r5.type
            int r0 = r5.action
            X.0cc3 r0 = r2.LIZ(r1, r0)
            if (r0 == 0) goto L5b
            r0.LIZ(r6, r4)
            int r2 = r5.type
            int r1 = r5.action
            com.ss.android.ugc.aweme.feed.model.Video r0 = r4.getVideo()
            if (r0 == 0) goto L52
            java.lang.String r3 = r0.getVideoId()
        L52:
            java.lang.String r0 = r4.getAid()
            X.C1022820cc9.LIZLLL(r2, r1, r3, r0)
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
        L5b:
            if (r3 != 0) goto L63
        L5d:
            r1 = -1
            java.lang.String r0 = ""
            X.C1022820cc9.LIZLLL(r1, r1, r0, r0)
        L63:
            java.lang.Object r0 = r8.request()
            java.lang.Object r1 = r8.LIZ(r0, r9)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto Lad
            return r1
        L72:
            if (r3 == 0) goto L63
            int r0 = com.ss.android.ugc.aweme.feed.presenter.msghandler.FeedCacheIndexReviseHandler.handleStatus
            if (r0 != 0) goto L7b
            com.ss.android.ugc.aweme.feed.presenter.msghandler.FeedCacheIndexReviseHandler.handleStatus = r1
            r2 = 1
        L7b:
            if (r2 == 0) goto L63
            com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader r0 = com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader.LIZ
            r0.getClass()
            java.lang.String r0 = com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader.LJFF()
            X.C1022800cc7.LIZIZ = r0
            java.lang.Object r0 = r8.LIZIZ()     // Catch: java.lang.Throwable -> L9a
            X.0cYc r0 = (X.C1020630cYc) r0     // Catch: java.lang.Throwable -> L9a
            androidx.fragment.app.Fragment r0 = r0.b     // Catch: java.lang.Throwable -> L9a
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r0)     // Catch: java.lang.Throwable -> L9a
            java.lang.Class<X.0UGj> r0 = X.C773660UGj.class
            r1.get(r0)     // Catch: java.lang.Throwable -> L9a
            goto L63
        L9a:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.pre.msg.fee273"
            java.lang.String r2 = "h"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            goto L63
        La7:
            r0 = 2
            com.ss.android.ugc.aweme.feed.presenter.msghandler.FeedCacheIndexReviseHandler.handleStatus = r0
            r0 = 1
            goto L1a
        Lad:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.msghandler.FeedCacheIndexReviseHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
