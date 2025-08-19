package com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async;

import X.AbstractC1673680tXv;
import X.C146D;
import X.C787810Uoa;
import X.C980950bWc;
import X.C995430bty;
import X.InterfaceC1673490tXc;
import X.InterfaceC21510018zv;
import com.bytedance.android.ec.model.event.SkuPanelOnCreateEvent;
import com.bytedance.android.ec.model.event.SkuPanelOnDestroyEvent;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.poi.event.GoodsDialogState;
import com.ss.android.ugc.aweme.poi.event.PoiState;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes28.dex */
public final class AsyncOtherPageStateController extends AbstractC1673680tXv {
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void skuPanelOnCreate(SkuPanelOnCreateEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C787810Uoa.LIZJ(hashCode(), ConvertPageType.SKU_PAGE);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void skuPanelOnDestroy(SkuPanelOnDestroyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C787810Uoa.LJ(hashCode(), ConvertPageType.SKU_PAGE);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onGoodsDetailHalfContainerStateChanged(C980950bWc event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ == GoodsDialogState.CLOSE) {
            C787810Uoa.LJ(hashCode(), ConvertPageType.GOODS_DETAIL_PAGE);
        } else {
            C787810Uoa.LIZJ(hashCode(), ConvertPageType.GOODS_DETAIL_PAGE);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPoiHalfContainerStateChanged(C995430bty event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == PoiState.CLOSE) {
            C787810Uoa.LJ(hashCode(), ConvertPageType.POI_PAGE);
        } else {
            C787810Uoa.LIZJ(hashCode(), ConvertPageType.POI_PAGE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    @Override // X.AbstractC1673680tXv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncOtherPageStateController$onBind$1
            if (r0 == 0) goto L38
            r4 = r6
            com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncOtherPageStateController$onBind$1 r4 = (com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncOtherPageStateController$onBind$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L38
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L2a
            if (r1 != r0) goto L3e
            java.lang.Object r0 = r4.L$0
            kotlin.ResultKt.throwOnFailure(r3)
        L24:
            com.ss.android.ugc.aweme.utils.EventBusWrapper.register(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2a:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r5
            r4.label = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != r2) goto L36
            return r2
        L36:
            r0 = r5
            goto L24
        L38:
            com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncOtherPageStateController$onBind$1 r4 = new com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncOtherPageStateController$onBind$1
            r4.<init>(r5, r6)
            goto L12
        L3e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncOtherPageStateController.LIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    @Override // X.AbstractC1673680tXv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJII(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncOtherPageStateController$onUnBind$1
            if (r0 == 0) goto L38
            r4 = r6
            com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncOtherPageStateController$onUnBind$1 r4 = (com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncOtherPageStateController$onUnBind$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L38
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L2a
            if (r1 != r0) goto L3e
            java.lang.Object r0 = r4.L$0
            kotlin.ResultKt.throwOnFailure(r3)
        L24:
            com.ss.android.ugc.aweme.utils.EventBusWrapper.unregister(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2a:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r5
            r4.label = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != r2) goto L36
            return r2
        L36:
            r0 = r5
            goto L24
        L38:
            com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncOtherPageStateController$onUnBind$1 r4 = new com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncOtherPageStateController$onUnBind$1
            r4.<init>(r5, r6)
            goto L12
        L3e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncOtherPageStateController.LJII(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncOtherPageStateController(C146D provider, InterfaceC1673490tXc lokiProvider, Function1<? super InterfaceC21510018zv, Boolean> isEnterClearedProvider) {
        super(provider, lokiProvider, isEnterClearedProvider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        Intrinsics.checkNotNullParameter(isEnterClearedProvider, "isEnterClearedProvider");
    }
}
