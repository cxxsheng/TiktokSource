package com.bytedance.android.livesdk.livecommerce.promotionlist.repository;

import X.C0DU1;
import X.C0OP6;
import X.C0OP7;
import X.C0OV4;
import X.C0OV6;
import X.C0OWI;
import X.C1E87;
import X.C2339611GbM;
import X.C2344151Gig;
import X.C2345421Gkj;
import X.C2345431Gkk;
import X.C2345441Gkl;
import X.C2345451Gkm;
import X.C2345511Gks;
import X.C2345571Gky;
import X.C2345601Gl1;
import X.C2346411GmK;
import X.C2575009wH;
import X.C2575209wJ;
import X.C980220bVR;
import X.InterfaceC1702306eo;
import X.InterfaceC2346371GmG;
import Y.AConsumerS138S0100000_51;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.InflateTransaction;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.actionrecord.node.Action;
import com.bytedance.android.livesdk.livecommerce.model.CategoryInfo;
import com.bytedance.android.livesdk.livecommerce.model.CategoryRefreshMessage;
import com.bytedance.android.livesdk.livecommerce.model.LiveMarketingMessage;
import com.bytedance.android.livesdk.livecommerce.model.ProductRefreshMessage;
import com.bytedance.android.livesdk.livecommerce.model.ProductUpdateMessage;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.LivePromotionPageCategoryData;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListRemoteDataSource;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS175S1200000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class LivePromotionListCacheCenter implements C0OV4, InterfaceC2346371GmG {
    public final Function0<Boolean> LIZ;
    public final Function0<Boolean> LIZIZ;
    public final C0OV6 LIZJ;
    public final C2345431Gkk LIZLLL;
    public C2345421Gkj LJ;
    public final int LJFF;
    public long LJI;
    public final LivePromotionListRemoteDataSource LJII;
    public final DisposableScope LJIIIIZZ;
    public Disposable LJIIIZ;
    public Disposable LJIIJ;
    public final C980220bVR LJIIJJI;

    @Override // X.C0OV4
    public final void LIZ(ProductRefreshMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.C0OV4
    public final void LIZIZ(LiveMarketingMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.C0OV4
    public final void LIZJ(ProductUpdateMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.C0OV4
    public final void LJFF(List list, boolean z) {
    }

    @Override // X.C0OV4
    public final void LJIIJ(LiveMarketingMessage message, boolean z) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public final boolean LJIILJJIL() {
        long j = this.LJI;
        if (j > 0) {
            long j2 = j + this.LJFF;
            TransmitHandler transmitHandler = C0OP7.LIZ;
            if (j2 > SystemClock.elapsedRealtime() && this.LJ != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJIILIIL() {
        this.LJI = -1L;
        this.LJ = null;
        this.LJIIIIZZ.clearDisposable();
        this.LJIIJJI.LIZ();
        Disposable disposable = this.LJIIIZ;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LJIIJ;
        if (disposable2 != null && (!disposable2.isDisposed())) {
            disposable2.dispose();
        }
        this.LJIIIZ = null;
        this.LJIIJ = null;
    }

    @Override // X.C0OV4
    public final void LJIIL(C2575209wJ message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!LJIILJJIL()) {
            return;
        }
        this.LJIIJJI.LIZJ("update_product_list", true, 0, new ALambdaS882S0100000_51(this, 98));
    }

    public final C2345421Gkj LJIJ(C2345431Gkk reqParam) {
        C2345421Gkj c2345421Gkj;
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        boolean zLJIIIIZZ = LJIIIIZZ(reqParam);
        boolean zLJIILJJIL = LJIILJJIL();
        if (!zLJIIIIZZ || !zLJIILJJIL || (c2345421Gkj = this.LJ) == null) {
            return null;
        }
        c2345421Gkj.LJIJ = true;
        c2345421Gkj.LJIILIIL = null;
        c2345421Gkj.LJIIJ = null;
        return c2345421Gkj;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIIIIZZ(X.C2345431Gkk r4) {
        /*
            com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils r0 = com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils.INSTANCE
            boolean r0 = r0.getENABLE_LIST_COMPLETE_DATA_FIX()
            r3 = 0
            if (r0 == 0) goto L2f
            X.1Gky r1 = com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory.Companion
            java.lang.String r0 = r4.LJIJI
            r1.getClass()
            boolean r0 = X.C2345571Gky.LIZIZ(r0)
            if (r0 != 0) goto L2f
            r2 = 0
        L17:
            java.lang.String r1 = r4.LJII
            java.lang.String r0 = "live_shopping_cart"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L2e
            java.lang.String r0 = r4.LJIIJ
            if (r0 == 0) goto L2b
            int r0 = r0.length()
            if (r0 != 0) goto L2e
        L2b:
            if (r2 == 0) goto L2e
            r3 = 1
        L2e:
            return r3
        L2f:
            r2 = 1
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListCacheCenter.LJIIIIZZ(X.1Gkk):boolean");
    }

    @Override // X.C0OV4
    public final void LIZLLL(C2575009wH message) {
        boolean z;
        Intrinsics.checkNotNullParameter(message, "message");
        PromotionListController promotionListControllerLJJIJL = C2344151Gig.LIZJ(this.LIZJ, this.LIZLLL.LIZJ).LJJIIJ().LJJIJL();
        if (message.b == 1) {
            z = true;
        } else {
            z = false;
        }
        promotionListControllerLJJIJL.LLIL(Boolean.valueOf(z));
        if (!LJIILJJIL()) {
            return;
        }
        LJIILIIL();
        this.LJIIJJI.LIZJ("update_product_list", true, 0, new ALambdaS882S0100000_51(this, 97));
    }

    @Override // X.InterfaceC2346371GmG
    public final void LJIIJJI(C2575209wJ message) {
        Intrinsics.checkNotNullParameter(message, "message");
        int i = C2339611GbM.LIZ;
        ECLogService.INSTANCE.tag("StreamOpt").i("[cache] recv list refresh message");
        if (!LJIILJJIL()) {
            return;
        }
        this.LJIIJJI.LIZJ("update_product_list", true, 0, new ALambdaS882S0100000_51(this, 99));
    }

    @Override // X.InterfaceC2346371GmG
    public final void LJI(CategoryRefreshMessage message) {
        C2345421Gkj c2345421Gkj;
        LivePromotionPageCategoryData livePromotionPageCategoryData;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(message, "message");
        int i = C2339611GbM.LIZ;
        ECLogService.INSTANCE.tag("StreamOpt").i("[cache] recv category refresh message");
        if (LJIILJJIL() && (c2345421Gkj = this.LJ) != null && (livePromotionPageCategoryData = c2345421Gkj.LJIILJJIL) != null) {
            List<CategoryInfo> list = message.b;
            if (list != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (CategoryInfo categoryInfo : list) {
                    PromotionCategory.Companion.getClass();
                    arrayList.add(C2345571Gky.LIZ(categoryInfo));
                }
            } else {
                arrayList = null;
            }
            livePromotionPageCategoryData.setCategories(arrayList);
        }
    }

    @Override // X.C0OV4
    public final void LJIIIZ(CategoryRefreshMessage message) {
        C2345421Gkj c2345421Gkj;
        LivePromotionPageCategoryData livePromotionPageCategoryData;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(message, "message");
        if (LJIILJJIL() && (c2345421Gkj = this.LJ) != null && (livePromotionPageCategoryData = c2345421Gkj.LJIILJJIL) != null) {
            List<CategoryInfo> list = message.b;
            if (list != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (CategoryInfo categoryInfo : list) {
                    PromotionCategory.Companion.getClass();
                    arrayList.add(C2345571Gky.LIZ(categoryInfo));
                }
            } else {
                arrayList = null;
            }
            livePromotionPageCategoryData.setCategories(arrayList);
        }
    }

    public static void LJII(LivePromotionListCacheCenter livePromotionListCacheCenter) {
        boolean z;
        boolean z2;
        boolean z3;
        C2344151Gig.LIZJ(livePromotionListCacheCenter.LIZJ, livePromotionListCacheCenter.LIZLLL.LIZJ).LJJIIJ().LJJIJL();
        Context contextLJJIJL = C2344151Gig.LIZJ(livePromotionListCacheCenter.LIZJ, livePromotionListCacheCenter.LIZLLL.LIZJ).LJJIJL();
        if (contextLJJIJL != null) {
            ShoppingAsyncInflater shoppingAsyncInflater = ShoppingAsyncInflater.Companion.get(contextLJJIJL);
            InflateTransaction inflateTransactionAsyncInflate = shoppingAsyncInflater.asyncInflate();
            boolean zLIZ = C0DU1.LIZ(shoppingAsyncInflater, inflateTransactionAsyncInflate, R.layout.__res_0x7f0d342a, 1);
            if (!ECLiveABUtils.INSTANCE.getEC_LIVE_LIST_USE_PROMOTION_V2()) {
                if (!C0DU1.LIZ(shoppingAsyncInflater, inflateTransactionAsyncInflate, R.layout.__res_0x7f0d3486, 10) && !zLIZ) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!C0DU1.LIZ(shoppingAsyncInflater, inflateTransactionAsyncInflate, R.layout.__res_0x7f0d345e, 15) && !z2) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (!C0DU1.LIZ(shoppingAsyncInflater, inflateTransactionAsyncInflate, R.layout.__res_0x7f0d3492, 3) && !z3) {
                    return;
                }
            } else {
                if (!C0DU1.LIZ(shoppingAsyncInflater, inflateTransactionAsyncInflate, R.layout.__res_0x7f0d3497, 10) && !zLIZ) {
                    z = false;
                } else {
                    z = true;
                }
                if (!C0DU1.LIZ(shoppingAsyncInflater, inflateTransactionAsyncInflate, R.layout.__res_0x7f0d3493, 3) && !z) {
                    return;
                }
            }
            inflateTransactionAsyncInflate.commit();
        }
    }

    public final void LJIILL(final int i, boolean z) {
        if (z && !C1E87.LIZIZ()) {
            return;
        }
        if (z) {
            C2344151Gig.LIZJ(this.LIZJ, this.LIZLLL.LIZJ).LJJIIJ().LJJIJL().LLJIJIL(true);
            ECLivePerformanceMonitor eCLivePerformanceMonitorLIZ = C0OWI.LIZ();
            if (eCLivePerformanceMonitorLIZ != null) {
                eCLivePerformanceMonitorLIZ.LJIILJJIL(4, true);
            }
        }
        this.LIZLLL.LJFF = this.LIZ.invoke().booleanValue();
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        LivePromotionListRemoteDataSource livePromotionListRemoteDataSource = this.LJII;
        C2345431Gkk c2345431Gkk = this.LIZLLL;
        c2345431Gkk.LJIILJJIL = this.LIZIZ.invoke().booleanValue();
        Disposable disposableSubscribe = livePromotionListRemoteDataSource.LIZ(c2345431Gkk, 0, EComABUtils.liveListLoadPageSize(), i, true, true).observeOn(Schedulers.io()).subscribe(new AConsumerS138S0100000_51((Function1) new Function1<C2345451Gkm, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListCacheCenter$requestPromotionListForCache$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C2345451Gkm c2345451Gkm) {
                C2345451Gkm c2345451Gkm2 = c2345451Gkm;
                if (i == 11) {
                    C2345601Gl1.LIZ("data_fetched", this.LIZLLL.LIZJ, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), this.LIZJ.LJJJIL());
                }
                if (c2345451Gkm2.statusCode == 0) {
                    Intrinsics.checkNotNull(c2345451Gkm2);
                    C2345421Gkj c2345421GkjLIZIZ = C2345441Gkl.LIZIZ(c2345451Gkm2);
                    LivePromotionListCacheCenter livePromotionListCacheCenter = this;
                    C2345431Gkk c2345431Gkk2 = livePromotionListCacheCenter.LIZLLL;
                    TransmitHandler transmitHandler = C0OP7.LIZ;
                    livePromotionListCacheCenter.LJIIZILJ(c2345431Gkk2, c2345421GkjLIZIZ, SystemClock.elapsedRealtime());
                }
                C2345431Gkk c2345431Gkk3 = this.LIZLLL;
                C2345511Gks.LIZ(c2345431Gkk3.LIZJ, c2345431Gkk3.LJ, Action.SHOP_LIST_DATA_FROM, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("data_from", String.valueOf(i))));
                return Unit.INSTANCE;
            }
        }, 17), new AConsumerS138S0100000_51((Function1) AFLambdaS383S0000000_25.get$arr$(174), 17));
        if (EComABUtils.isLiveListMemoryLeakSwitchForDisposable()) {
            Disposable disposable = this.LJIIIZ;
            if (disposable != null && (true ^ disposable.isDisposed())) {
                disposable.dispose();
            }
            this.LJIIIZ = disposableSubscribe;
            return;
        }
        Intrinsics.checkNotNull(disposableSubscribe);
        DisposableScopeKt.addTo(disposableSubscribe, this.LJIIIIZZ);
    }

    public final void LJIIZILJ(C2345431Gkk reqParam, C2345421Gkj c2345421Gkj, long j) {
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        if (LJIIIIZZ(reqParam)) {
            this.LJI = j;
            this.LJ = c2345421Gkj;
        } else {
            this.LJI = -1L;
            this.LJ = null;
        }
    }

    @Override // X.C0OV4
    public final void LJ(String str, String str2, Map<String, String> map) {
        if (!LJIILJJIL()) {
            return;
        }
        if ((str == null || str.length() == 0) && ECLiveABUtils.INSTANCE.getENABLE_LIVE_API_OPT_2()) {
            C2345421Gkj c2345421Gkj = this.LJ;
            if (c2345421Gkj != null) {
                c2345421Gkj.LIZJ = null;
                return;
            }
            return;
        }
        this.LJIIJJI.LIZJ("update_explain_promotion", true, 0, new ALambdaS175S1200000_51(this, (LivePromotionListCacheCenter) str2, (String) map, (Map<String, String>) 1));
    }

    public final void LJIILLIIL(C2345431Gkk requestParam, Function1 onNext, Function0 onError) {
        InterfaceC1702306eo<ECLivePerformanceMonitor> interfaceC1702306eoEl1;
        ECLivePerformanceMonitor value;
        List<? extends C0OP6> list;
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        Intrinsics.checkNotNullParameter(onNext, "onNext");
        Intrinsics.checkNotNullParameter(onError, "onError");
        C2345421Gkj c2345421GkjLJIJ = LJIJ(requestParam);
        if (c2345421GkjLJIJ != null && (list = c2345421GkjLJIJ.LIZ) != null && (!list.isEmpty())) {
            return;
        }
        C2344151Gig.LIZJ(this.LIZJ, requestParam.LIZJ).LJJIIJ().LJJIJL().LLIZ(true);
        C2346411GmK c2346411GmKLJIILLIIL = C2344151Gig.LIZJ(this.LIZJ, requestParam.LIZJ).LJIILLIIL();
        if (c2346411GmKLJIILLIIL != null && (interfaceC1702306eoEl1 = c2346411GmKLJIILLIIL.el1()) != null && (value = interfaceC1702306eoEl1.getValue()) != null) {
            value.LJIIL(true);
        }
        Disposable disposableSubscribe = this.LJII.LIZ(requestParam, 0, EComABUtils.liveListLoadPageSize(), 1, false, true).observeOn(Schedulers.io()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS893S0100000_9(onNext, 17), 17), new AConsumerS138S0100000_51((Function1) new ALambdaS888S0100000_4(onError, (Function0<Unit>) 59), 17));
        if (EComABUtils.isLiveListMemoryLeakSwitchForDisposable()) {
            Disposable disposable = this.LJIIIZ;
            if (disposable != null && (!disposable.isDisposed())) {
                disposable.dispose();
            }
            this.LJIIIZ = disposableSubscribe;
            return;
        }
        Intrinsics.checkNotNull(disposableSubscribe);
        DisposableScopeKt.addTo(disposableSubscribe, this.LJIIIIZZ);
    }

    public LivePromotionListCacheCenter(String anchorId, String anchorSecId, String roomId, Function0<Boolean> isLinkmic, Function0<Boolean> recommendedProductDisplayed, C0OV6 roomContextController) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(anchorSecId, "anchorSecId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(isLinkmic, "isLinkmic");
        Intrinsics.checkNotNullParameter(recommendedProductDisplayed, "recommendedProductDisplayed");
        Intrinsics.checkNotNullParameter(roomContextController, "roomContextController");
        this.LIZ = isLinkmic;
        this.LIZIZ = recommendedProductDisplayed;
        this.LIZJ = roomContextController;
        boolean z = false;
        String str = null;
        this.LIZLLL = new C2345431Gkk(anchorId, anchorSecId, roomId, roomId, roomContextController.LJJIIZI(), isLinkmic.invoke().booleanValue(), z, "live_shopping_cart", z, -1, str, str, z, str, recommendedProductDisplayed.invoke().booleanValue(), str, 229376);
        this.LJFF = EComABUtils.liveListCacheExpireTime();
        this.LJI = -1L;
        this.LJII = new LivePromotionListRemoteDataSource();
        this.LJIIIIZZ = new DisposableScope();
        this.LJIIJJI = new C980220bVR();
    }
}
