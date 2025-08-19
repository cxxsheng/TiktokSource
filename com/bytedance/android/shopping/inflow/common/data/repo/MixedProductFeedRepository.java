package com.bytedance.android.shopping.inflow.common.data.repo;

import X.C0DNO;
import X.C0DQO;
import X.C325090Ci0;
import X.C328270Cn8;
import X.C342030DMg;
import X.InterfaceC325100Ci1;
import Y.AConsumerS95S0100000_7;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuCheckPayNotificationResponse;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.shopping.inflow.common.base.LoadStatus;
import com.bytedance.android.shopping.inflow.common.data.api.MixedProductFeedApi;
import com.bytedance.android.shopping.inflow.common.model.MixedFeedCard;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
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
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS24S0200100_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MixedProductFeedRepository extends Repository implements InterfaceC325100Ci1 {
    public static final /* synthetic */ int o = 0;
    public final /* synthetic */ C328270Cn8 a;
    public final InFeedParams b;
    public MixedProductFeedApi c;
    public final MutableLiveData d;
    public final MutableLiveData e;
    public final MutableLiveData f;
    public final MutableLiveData g;
    public Consumer<C0DNO> h;
    public boolean i;
    public final List<MixedFeedCard> j;
    public int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public int f7143m;
    public final List<MixedFeedCard> n;

    @Override // X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    public final MixedProductFeedApi LJJ() {
        Object objCreateFailure;
        MixedProductFeedApi mixedProductFeedApi = this.c;
        if (mixedProductFeedApi == null) {
            MixedProductFeedApi.LIZ.getClass();
            try {
                objCreateFailure = (MixedProductFeedApi) ECNetworkService.INSTANCE.create("https://ecom.snssdk.com", MixedProductFeedApi.class);
                if (objCreateFailure == null) {
                    C0DQO.LIZJ("mixed_product_feed_api");
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.inf6.com.dat.api.mix19", "c", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            MixedProductFeedApi mixedProductFeedApi2 = (MixedProductFeedApi) objCreateFailure;
            this.c = mixedProductFeedApi2;
            return mixedProductFeedApi2;
        }
        return mixedProductFeedApi;
    }

    public final void LJJIFFI() {
        T value = this.d.getValue();
        LoadStatus loadStatus = LoadStatus.LOADING;
        if (value != loadStatus && this.d.getValue() != LoadStatus.FINISH_NO_MORE) {
            MutableLiveData mutableLiveData = this.d;
            Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
            mutableLiveData.setValue(loadStatus);
            MixedProductFeedApi mixedProductFeedApiLJJ = LJJ();
            if (mixedProductFeedApiLJJ == null) {
                MutableLiveData mutableLiveData2 = this.d;
                Intrinsics.checkNotNullParameter(mutableLiveData2, "<this>");
                mutableLiveData2.setValue(LoadStatus.FINISH_ERROR);
            } else {
                Disposable disposableSubscribe = SchedulerUtilKt.io2main(mixedProductFeedApiLJJ.loadFeed(this.b.getSceneId(), this.b.getBlockName(), this.b.getRecRelated(), this.b.getRecFilters(), this.b.getPageName(), Integer.valueOf(this.k), Integer.valueOf(this.f7143m), Integer.valueOf(this.l), this.b.getMetaData())).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS24S0200100_7(SystemClock.uptimeMillis(), (long) this, (MixedProductFeedRepository) null, (Function1<? super Boolean, Unit>) 9), 74), new AConsumerS95S0100000_7((Function1) new ALambdaS480S0200000_7(this, (MixedProductFeedRepository) null, (Function1<? super Boolean, Unit>) 113), 74));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                C325090Ci0.LIZ(disposableSubscribe, this);
            }
        }
    }

    public MixedProductFeedRepository(InFeedParams inFeedParams) {
        Intrinsics.checkNotNullParameter(inFeedParams, "inFeedParams");
        this.a = new C328270Cn8();
        this.b = inFeedParams;
        this.d = new MutableLiveData(LoadStatus.IDLE);
        this.e = new MutableLiveData(Boolean.TRUE);
        this.f = new MutableLiveData(new ArrayList());
        this.g = new MutableLiveData(Boolean.FALSE);
        this.j = new ArrayList();
        this.k = 1;
        this.l = 10;
        this.n = new ArrayList();
    }

    public final void LJJII(Function1<? super Boolean, Unit> function1) {
        MixedProductFeedApi mixedProductFeedApiLJJ = LJJ();
        if (mixedProductFeedApiLJJ == null) {
            MutableLiveData mutableLiveData = this.d;
            Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
            mutableLiveData.setValue(LoadStatus.FINISH_ERROR);
            function1.invoke(Boolean.FALSE);
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        String sceneId = this.b.getSceneId();
        String blockName = this.b.getBlockName();
        String recRelated = this.b.getRecRelated();
        String metaData = this.b.getMetaData();
        String pageName = this.b.getPageName();
        if (pageName == null) {
            pageName = "";
        }
        SchedulerUtilKt.io2main(mixedProductFeedApiLJJ.loadFirstCard(sceneId, blockName, recRelated, metaData, pageName)).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS24S0200100_7(jUptimeMillis, (long) this, (MixedProductFeedRepository) function1, (Function1<? super Boolean, Unit>) 10), 74), new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(function1, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 394), 74));
    }

    public final void LJJI(List<MixedFeedCard> list, C342030DMg c342030DMg, boolean z) {
        PromotionProductStruct product;
        PromotionProductBaseStruct baseInfo;
        String productId;
        FeedCardProduct promotion;
        String recommendInfo;
        for (MixedFeedCard mixedFeedCard : list) {
            mixedFeedCard.setRespExtra(c342030DMg);
            if (z && ((promotion = mixedFeedCard.getPromotion()) == null || (recommendInfo = promotion.getRecommendInfo()) == null || recommendInfo.length() == 0)) {
                FeedCardProduct promotion2 = mixedFeedCard.getPromotion();
                if (promotion2 != null) {
                    promotion2.setRecommendInfo(this.b.getRecommendInfo());
                }
            }
        }
        if (this.b.getInFeedType() == 4) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                FeedCardProduct promotion3 = ((MixedFeedCard) it.next()).getPromotion();
                if (promotion3 != null && (product = promotion3.getProduct()) != null && (baseInfo = product.getBaseInfo()) != null && (productId = baseInfo.getProductId()) != null) {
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
