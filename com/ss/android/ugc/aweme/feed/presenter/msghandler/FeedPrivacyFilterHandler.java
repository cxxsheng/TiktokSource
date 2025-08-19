package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C1020630cYc;
import X.C1020750cYo;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes17.dex */
public final class FeedPrivacyFilterHandler implements InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc> {
    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    @Override // X.InterfaceC1020310cY6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handle(X.InterfaceC1020340cY9<X.C1020750cYo<com.ss.android.ugc.aweme.feed.model.FeedItemList>, X.C1020630cYc> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            java.lang.Object r0 = r6.request()
            X.0cYo r0 = (X.C1020750cYo) r0
            DATA r4 = r0.LIZ
            com.ss.android.ugc.aweme.feed.model.FeedItemList r4 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r4
            com.ss.android.ugc.aweme.privacy.service.IPrivacyService r3 = com.ss.android.ugc.aweme.service.PrivacyServiceImpl.LJJII()
            r2 = 0
            if (r4 == 0) goto L40
            java.util.List r1 = r4.getItems()
            com.ss.android.ugc.aweme.feed.model.Extra r0 = r4.getExtra()
            if (r0 == 0) goto L41
            java.lang.String r0 = r0.LIZIZ()
        L1f:
            r3.LJII(r0, r1)
            X.1164 r0 = X.AnonymousClass1164.LIZIZ
            X.0cf8 r0 = r0.LJIIIIZZ()
            if (r4 == 0) goto L2e
            java.util.List r2 = r4.getItems()
        L2e:
            r0.LIZ(r2)
            java.lang.Object r0 = r6.request()
            java.lang.Object r1 = r6.LIZ(r0, r7)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto L43
            return r1
        L40:
            r1 = r2
        L41:
            r0 = r2
            goto L1f
        L43:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.msghandler.FeedPrivacyFilterHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
