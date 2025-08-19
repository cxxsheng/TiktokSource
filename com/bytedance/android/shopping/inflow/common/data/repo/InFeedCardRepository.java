package com.bytedance.android.shopping.inflow.common.data.repo;

import X.C0DNU;
import X.C0DQO;
import X.C325090Ci0;
import X.C328270Cn8;
import X.C342030DMg;
import X.C342330DNk;
import X.InterfaceC325100Ci1;
import Y.AConsumerS95S0100000_7;
import android.os.SystemClock;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuCheckPayNotificationResponse;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.shopping.inflow.common.data.api.InFeedCardFeedApi;
import com.bytedance.android.shopping.inflow.common.data.api.InFeedCardPackApi;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.model.FeedCardProduct;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.model.repository.Repository;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS24S0200100_7;
import kotlin.jvm.internal.ALambdaS36S0100100_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class InFeedCardRepository extends Repository implements InterfaceC325100Ci1 {
    public static final /* synthetic */ int l = 0;
    public final /* synthetic */ C328270Cn8 a;
    public final InFeedParams b;
    public InFeedCardPackApi c;
    public InFeedCardFeedApi d;
    public int e;
    public final int f;
    public int g;
    public final List<FeedCard> h;
    public Consumer<C0DNU> i;
    public boolean j;
    public final Lazy k;

    @Override // X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    public final void LJJII(Consumer<C0DNU> consumer) {
        Consumer<C0DNU> consumer2;
        this.i = consumer;
        if ((!this.h.isEmpty()) && (consumer2 = this.i) != null) {
            consumer2.accept(new C0DNU(true, this.h, true));
        }
    }

    public InFeedCardRepository(InFeedParams feedParams) {
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        this.a = new C328270Cn8();
        this.b = feedParams;
        this.e = 1;
        this.f = 6;
        this.h = new ArrayList();
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(403));
    }

    public final void LJJI(boolean z) {
        Object objCreateFailure;
        if (this.j) {
            return;
        }
        InFeedCardFeedApi inFeedCardFeedApi = this.d;
        String productId = null;
        if (inFeedCardFeedApi == null) {
            InFeedCardFeedApi.LIZ.getClass();
            try {
                objCreateFailure = (InFeedCardFeedApi) ECNetworkService.INSTANCE.create("https://ecom.snssdk.com", InFeedCardFeedApi.class);
                if (objCreateFailure == null) {
                    C0DQO.LIZJ("in_feed_feed_api");
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.inf6.com.dat.api.inf100", "c", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            inFeedCardFeedApi = (InFeedCardFeedApi) objCreateFailure;
            if (inFeedCardFeedApi != null) {
                this.d = inFeedCardFeedApi;
            } else {
                return;
            }
        }
        this.j = true;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (z && ((ArrayList) this.h).isEmpty()) {
            productId = this.b.getProductId();
        }
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(inFeedCardFeedApi.loadInflowFeed(productId, this.b.getSceneId(), this.b.getBlockName(), this.b.getRecRelated(), this.b.getRecFilters(), this.b.getMetaData(), this.b.getRecTopicId(), this.b.getRecTopicSchemeType(), this.b.getRecTopicText(), Integer.valueOf(this.e), Integer.valueOf(this.f), Integer.valueOf(this.g), this.b.getPageName())).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS36S0100100_7(jUptimeMillis, this, 7), 73), new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 392), 73));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C325090Ci0.LIZ(disposableSubscribe, this);
    }

    public final void LJJIFFI(Function1<? super Boolean, Unit> callback) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(callback, "callback");
        String recRelated = this.b.getRecRelated();
        if (recRelated.length() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("2_");
            sb.append(this.b.getProductId());
            recRelated = StringBuilderCache.release(sb);
        }
        InFeedCardPackApi inFeedCardPackApi = this.c;
        if (inFeedCardPackApi == null) {
            InFeedCardPackApi.LIZ.getClass();
            try {
                objCreateFailure = (InFeedCardPackApi) ECNetworkService.INSTANCE.create("https://ecom.snssdk.com", InFeedCardPackApi.class);
                if (objCreateFailure == null) {
                    C0DQO.LIZJ("in_feed_pack_api");
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.inf6.com.dat.api.inf77", "c", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            inFeedCardPackApi = (InFeedCardPackApi) objCreateFailure;
            if (inFeedCardPackApi != null) {
                this.c = inFeedCardPackApi;
            } else {
                return;
            }
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        C342330DNk.LIZ(System.currentTimeMillis(), "request_start");
        String sceneId = this.b.getSceneId();
        String packBlockName = this.b.getPackBlockName();
        String metaData = this.b.getMetaData();
        String pageName = this.b.getPageName();
        if (pageName == null) {
            pageName = "";
        }
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(inFeedCardPackApi.loadAnchorPack(sceneId, packBlockName, recRelated, metaData, pageName)).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS24S0200100_7(jUptimeMillis, (long) this, (InFeedCardRepository) callback, (Function1<? super Boolean, Unit>) 8), 73), new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(callback, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 393), 73));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C325090Ci0.LIZ(disposableSubscribe, this);
    }

    public final void LJJ(List<FeedCard> list, C342030DMg c342030DMg, boolean z) {
        PromotionProductStruct product;
        PromotionProductBaseStruct baseInfo;
        String productId;
        FeedCardProduct product2;
        String recommendInfo;
        for (FeedCard feedCard : list) {
            feedCard.setRespExtra(c342030DMg);
            if (z && ((product2 = feedCard.getProduct()) == null || (recommendInfo = product2.getRecommendInfo()) == null || recommendInfo.length() == 0)) {
                FeedCardProduct product3 = feedCard.getProduct();
                if (product3 != null) {
                    product3.setRecommendInfo(this.b.getRecommendInfo());
                }
            }
        }
        if (this.b.getInFeedType() == 2 || this.b.getInFeedType() == 3) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                FeedCardProduct product4 = ((FeedCard) it.next()).getProduct();
                if (product4 != null && (product = product4.getProduct()) != null && (baseInfo = product.getBaseInfo()) != null && (productId = baseInfo.getProductId()) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("2_");
                    sb.append(productId);
                    arrayList.add(StringBuilderCache.release(sb));
                }
            }
            this.b.appendRecFilters(arrayList);
        }
    }
}
