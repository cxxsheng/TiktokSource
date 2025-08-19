package com.bytedance.android.shopping.store.shopfeed.list;

import X.AbstractC615760Nyl;
import X.C0NS3;
import X.C0NST;
import X.C0NSU;
import X.C0NSV;
import Y.AConsumerS101S0100000_14;
import androidx.paging.PositionalDataSource;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.shopping.store.shopfeed.ShopFeedParam;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS237S0300000_14;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ShopFeedLynxCardDataSource extends C0NST<AbstractC615760Nyl> {
    public final ShopFeedParam LIZLLL;
    public final C0NSV LJ;
    public final IDisposableScope LJFF;
    public final String LJI;

    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.reactivex.Observable LJIILLIIL(X.C0NSV r13) {
        /*
            com.bytedance.android.shopping.store.settings.ECShopABSettings r0 = com.bytedance.android.shopping.store.settings.ECShopABSettings.LIZ
            r0.getClass()
            boolean r0 = com.bytedance.android.shopping.store.settings.ECShopABSettings.LJFF()
            if (r0 == 0) goto L45
            X.0NSk r0 = com.bytedance.android.shopping.store.home.api.ECStoreApi.LIZ
            r0.getClass()
            com.bytedance.android.shopping.store.home.api.ECStoreApi r2 = X.C598430NSk.LIZJ
            if (r2 == 0) goto L34
            java.lang.Integer r1 = r13.LIZIZ
            com.bytedance.android.shopping.store.repository.vo.TabEnum r0 = com.bytedance.android.shopping.store.repository.vo.TabEnum.SHOP_FLOW_PAGE
            int r0 = r0.getType()
            int r3 = X.C337620D5h.LJFF(r0, r1)
            java.lang.String r4 = r13.LIZJ
            java.lang.String r5 = ""
            java.lang.String r6 = r13.LIZLLL
            r7 = 0
            java.lang.String r13 = ""
            r8 = r7
            r9 = r7
            r10 = r7
            r11 = r7
            r12 = r7
            io.reactivex.Observable r1 = r2.getProductListBFFByPost(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
        L32:
            if (r1 != 0) goto L44
        L34:
            java.lang.Throwable r1 = new java.lang.Throwable
            java.lang.String r0 = "getProductListBFF failed : network service not found"
            r1.<init>(r0)
            io.reactivex.Observable r1 = io.reactivex.Observable.error(r1)
            java.lang.String r0 = "error(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
        L44:
            return r1
        L45:
            X.0NSk r0 = com.bytedance.android.shopping.store.home.api.ECStoreApi.LIZ
            r0.getClass()
            com.bytedance.android.shopping.store.home.api.ECStoreApi r2 = X.C598430NSk.LIZJ
            if (r2 == 0) goto L34
            java.lang.Integer r1 = r13.LIZIZ
            com.bytedance.android.shopping.store.repository.vo.TabEnum r0 = com.bytedance.android.shopping.store.repository.vo.TabEnum.SHOP_FLOW_PAGE
            int r0 = r0.getType()
            int r3 = X.C337620D5h.LJFF(r0, r1)
            java.lang.String r4 = r13.LIZJ
            java.lang.String r5 = ""
            java.lang.String r6 = r13.LIZLLL
            r7 = 0
            java.lang.String r13 = ""
            r8 = r7
            r9 = r7
            r10 = r7
            r11 = r7
            r12 = r7
            io.reactivex.Observable r1 = r2.getProductListBFF(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.shopfeed.list.ShopFeedLynxCardDataSource.LJIILLIIL(X.0NSV):io.reactivex.Observable");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.AbstractC615760Nyl> LJIILL(com.bytedance.android.shopping.store.hybridproduct.dto.ECShopProductListBffResponseDTO r9) {
        /*
            r8 = this;
            com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO r0 = r9.getHybridList()
            if (r0 == 0) goto Lc7
            java.util.List r0 = r0.getSections()
            if (r0 == 0) goto Lc7
            java.util.Iterator r5 = r0.iterator()
        L10:
            boolean r0 = r5.hasNext()
            r4 = 0
            if (r0 == 0) goto L41
            java.lang.Object r3 = r5.next()
            r0 = r3
            com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListSectionDTO r0 = (com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListSectionDTO) r0
            java.lang.String r2 = r0.getSectionId()
            com.bytedance.android.shopping.store.shopfeed.ShopFeedParam r0 = r8.LIZLLL
            if (r0 == 0) goto L2a
            java.lang.Integer r4 = r0.getTabType()
        L2a:
            com.bytedance.android.shopping.store.repository.vo.TabEnum r0 = com.bytedance.android.shopping.store.repository.vo.TabEnum.SHOP_FLOW_PAGE
            int r1 = r0.getType()
            if (r4 == 0) goto Lb5
            int r0 = r4.intValue()
            if (r0 != r1) goto Lb5
        L38:
            java.lang.String r0 = "__SHOP_FLOW_SHOP_SECTION__"
        L3a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L10
            r4 = r3
        L41:
            com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListSectionDTO r4 = (com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListSectionDTO) r4
            if (r4 == 0) goto Lc7
            java.util.ArrayList r1 = r4.getItems()
            if (r1 == 0) goto Lc7
            java.util.ArrayList r6 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r6.<init>(r0)
            java.util.Iterator r7 = r1.iterator()
        L5a:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto Lcb
            java.lang.Object r0 = r7.next()
            com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListItemDTO r0 = (com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListItemDTO) r0
            java.lang.String r3 = r0.getItemData()
            java.lang.String r5 = ""
            if (r3 != 0) goto L6f
            r3 = r5
        L6f:
            com.bytedance.android.shopping.store.shopfeed.ShopFeedParam r0 = r8.LIZLLL
            if (r0 == 0) goto L79
            java.lang.String r2 = r0.getPassThroughParams()
            if (r2 != 0) goto L7a
        L79:
            r2 = r5
        L7a:
            com.google.gson.Gson r1 = new com.google.gson.Gson     // Catch: java.lang.Exception -> L90
            r1.<init>()     // Catch: java.lang.Exception -> L90
            java.lang.Class<com.bytedance.android.shopping.store.shopfeed.list.ShopFeedItemCard> r0 = com.bytedance.android.shopping.store.shopfeed.list.ShopFeedItemCard.class
            java.lang.Object r0 = r1.fromJson(r3, r0)     // Catch: java.lang.Exception -> L90
            com.bytedance.android.shopping.store.shopfeed.list.ShopFeedItemCard r0 = (com.bytedance.android.shopping.store.shopfeed.list.ShopFeedItemCard) r0     // Catch: java.lang.Exception -> L90
            X.0Nyk r1 = new X.0Nyk     // Catch: java.lang.Exception -> L90
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Exception -> L90
            r1.<init>(r0, r2)     // Catch: java.lang.Exception -> L90
            goto Lb1
        L90:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.sh.sto.shopfeed.lis.ShopFeedLynxCardVO$Companion"
            java.lang.String r2 = "createFromJsonString"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.bytedance.android.ec.sdk.log.ECLogService r1 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            java.lang.String r0 = "ShopFeedLynxCardVO"
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r0 = r1.tag(r0)
            r0.e(r2, r4)
            X.0Nyk r1 = new X.0Nyk
            com.bytedance.android.shopping.store.shopfeed.list.ShopFeedItemCard r0 = new com.bytedance.android.shopping.store.shopfeed.list.ShopFeedItemCard
            r0.<init>()
            r1.<init>(r0, r5)
        Lb1:
            r6.add(r1)
            goto L5a
        Lb5:
            com.bytedance.android.shopping.store.repository.vo.TabEnum r0 = com.bytedance.android.shopping.store.repository.vo.TabEnum.SHOP_MOMENT_FLOW_PAGE
            int r1 = r0.getType()
            if (r4 == 0) goto L38
            int r0 = r4.intValue()
            if (r0 != r1) goto L38
            java.lang.String r0 = "__SHOP_MOMENT_INNER_FLOW_SECTION__"
            goto L3a
        Lc7:
            java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()
        Lcb:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.shopfeed.list.ShopFeedLynxCardDataSource.LJIILL(com.bytedance.android.shopping.store.hybridproduct.dto.ECShopProductListBffResponseDTO):java.util.List");
    }

    @Override // X.C0NST
    public final void LJIILIIL(PositionalDataSource.LoadInitialParams params, C0NSU<AbstractC615760Nyl> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ECLogService.INSTANCE.tag(this.LJI).d("onLoadInitial");
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(LJIILLIIL(this.LJ)).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS237S0300000_14(this, (ShopFeedLynxCardDataSource) callback, (C0NSU<AbstractC615760Nyl>) params, (PositionalDataSource.LoadInitialParams) 41), 75), new AConsumerS101S0100000_14((Function1) new ALambdaS487S0200000_14(this, (ShopFeedLynxCardDataSource) callback, (C0NSU<AbstractC615760Nyl>) 77), 75));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, this.LJFF);
    }

    @Override // X.C0NST
    public final void LJIILJJIL(PositionalDataSource.LoadRangeParams params, C0NS3<AbstractC615760Nyl> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag(this.LJI);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadRange, hasMore: ");
        sb.append(this.LJ.LIZ);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        C0NSV c0nsv = this.LJ;
        if (!c0nsv.LIZ) {
            callback.LIZ(new ArrayList());
            return;
        }
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(LJIILLIIL(c0nsv)).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS487S0200000_14((C0NS3) callback, (C0NS3<AbstractC615760Nyl>) this, (ShopFeedLynxCardDataSource) 78), 75), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(callback, (C0NS3<StoreV2ProductItemVO>) 345), 75));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, this.LJFF);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShopFeedLynxCardDataSource(IDisposableScope disposableScope, ShopFeedParam shopFeedParam, C0NSV reqParam, QLiveData loadStatus) {
        super(loadStatus);
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        this.LIZLLL = shopFeedParam;
        this.LJ = reqParam;
        this.LJFF = disposableScope;
        this.LJI = "ShopFeedLynxCardDataSource";
    }
}
