package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.data.remote;

import com.ss.android.ugc.aweme.kiwi.model.QDataSource;

/* loaded from: classes7.dex */
public final class ExplainCardRemoteDataSource implements QDataSource {
    /* JADX WARN: Removed duplicated region for block: B:8:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Single<X.C624470OUo> LIZIZ(X.InterfaceC624370OUe r13, final boolean r14, final boolean r15, final java.lang.String r16, final java.util.Map<java.lang.String, java.lang.String> r17) {
        /*
            r12 = this;
            r7 = r13
            java.lang.String r0 = "roomInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0OUw r7 = (X.C624550OUw) r7
            java.lang.String r5 = r7.roomId()
            java.lang.String r6 = r7.LIZ()
            java.lang.String r3 = r7.broadcastId()
            java.lang.String r4 = r7.broadcastSecId()
            X.0OVC r2 = new X.0OVC
            r2.<init>()
            X.0OWG r0 = X.C623840OSd.LIZIZ(r5, r6)
            if (r0 == 0) goto L47
            boolean r0 = r0.isDialogShowing()
            r1 = 1
            if (r0 != r1) goto L47
        L2a:
            java.lang.String r0 = "list_is_show"
            r2.LIZIZ(r1, r0)
            r2.LJII()
            com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.data.remote.ExplainCardRemoteDataSource$queryPopPromotion$1 r2 = new com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.data.remote.ExplainCardRemoteDataSource$queryPopPromotion$1
            r11 = r17
            r9 = r16
            r10 = r15
            r8 = r14
            r2.<init>()
            io.reactivex.Single r1 = io.reactivex.Single.create(r2)
            java.lang.String r0 = "create(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L47:
            r1 = 0
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.data.remote.ExplainCardRemoteDataSource.LIZIZ(X.0OUe, boolean, boolean, java.lang.String, java.util.Map):io.reactivex.Single");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Observable<com.bytedance.android.ec.model.response.ECCurrentPromotion> LIZJ(X.InterfaceC624370OUe r19, boolean r20, boolean r21, boolean r22, com.bytedance.android.ec.model.response.ECPopProductInfo r23, java.util.Map<java.lang.String, java.lang.String> r24, java.lang.String r25) {
        /*
            r18 = this;
            java.lang.String r0 = "roomInfo"
            r3 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.0OVC r2 = new X.0OVC
            r2.<init>()
            java.lang.String r1 = r3.roomId()
            java.lang.String r0 = r3.LIZ()
            X.0OWG r0 = X.C623840OSd.LIZIZ(r1, r0)
            if (r0 == 0) goto L59
            boolean r0 = r0.isDialogShowing()
            r1 = 1
            if (r0 != r1) goto L59
        L21:
            java.lang.String r0 = "list_is_show"
            r2.LIZIZ(r1, r0)
            r2.LJII()
            java.lang.String r4 = r3.broadcastId()
            java.lang.String r5 = r3.broadcastSecId()
            java.lang.String r6 = r3.roomId()
            java.lang.String r7 = r3.LIZ()
            java.lang.String r0 = "live_popup_card"
            java.lang.String r8 = r3.LIZJ(r0)
            java.lang.String r9 = "3"
            r10 = 1
            r15 = r25
            r17 = r24
            r14 = r23
            r16 = r22
            r13 = r21
            r12 = r20
            r11 = r10
            io.reactivex.Observable r1 = X.C0OY9.LJIIIZ(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            java.lang.String r0 = "getPopPromotion(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L59:
            r1 = 0
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.data.remote.ExplainCardRemoteDataSource.LIZJ(X.0OUe, boolean, boolean, boolean, com.bytedance.android.ec.model.response.ECPopProductInfo, java.util.Map, java.lang.String):io.reactivex.Observable");
    }
}
