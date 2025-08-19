package com.bytedance.android.shopping.infeed.data.repo;

import X.C1298900jnR;
import X.C20617115fC;
import X.C20618315fO;
import X.C20619115fW;
import X.C20620015ff;
import X.C20621115fq;
import X.C325090Ci0;
import X.C328270Cn8;
import X.InterfaceC325100Ci1;
import Y.AConsumerS129S0100000_42;
import android.os.SystemClock;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.shopping.infeed.data.InFeedQueryParam;
import com.bytedance.android.shopping.infeed.data.api.InFeedProductFeedApi;
import com.bytedance.android.shopping.infeed.data.api.InFeedProductPackApi;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackData;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackDataElements;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.model.repository.Repository;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS48S0200100_42;
import kotlin.jvm.internal.ALambdaS65S0100100_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class InFeedProductRepository extends Repository implements InterfaceC325100Ci1 {
    public static final /* synthetic */ int A = 0;
    public final /* synthetic */ C328270Cn8 a;
    public final InFeedQueryParam b;
    public InFeedProductPackApi c;
    public InFeedProductFeedApi d;
    public final C1298900jnR e;
    public int f;
    public final int g;
    public int h;
    public String i;
    public final List<InFeedProductV2> j;
    public String k;
    public Consumer<C20617115fC> l;

    /* renamed from: m, reason: collision with root package name */
    public Consumer<String> f7134m;
    public boolean n;
    public final Lazy o;
    public String p;
    public String q;
    public final Lazy r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public long f7135t;
    public long u;
    public boolean v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    @Override // X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    public final Map<String, String> LJJ() {
        if (!((Boolean) this.r.getValue()).booleanValue()) {
            return MapsKt__MapsKt.emptyMap();
        }
        Map<String, Object> requestAddition = this.b.getRequestAddition();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : requestAddition.entrySet()) {
            Object value = entry.getValue();
            if (((value instanceof String) && ((CharSequence) value).length() > 0) || (value instanceof Number) || (value instanceof Boolean)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), entry2.getValue().toString());
        }
        return linkedHashMap2;
    }

    public final void LJJIFFI() {
        Object objCreateFailure;
        if (this.n) {
            return;
        }
        InFeedProductFeedApi inFeedProductFeedApi = this.d;
        if (inFeedProductFeedApi == null) {
            InFeedProductFeedApi.LIZ.getClass();
            try {
                objCreateFailure = (InFeedProductFeedApi) ECNetworkService.INSTANCE.create("https://ecom.snssdk.com", InFeedProductFeedApi.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.inf8.dat.api.inf69", "c", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            inFeedProductFeedApi = (InFeedProductFeedApi) objCreateFailure;
            if (inFeedProductFeedApi != null) {
                this.d = inFeedProductFeedApi;
            } else {
                return;
            }
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            Consumer<C20617115fC> consumer = this.l;
            if (consumer != null) {
                consumer.accept(new C20617115fC(true, true, null, null));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf8.dat.rep3.inf18", "lopro5fe", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            ECExceptionMonitor.ensureNotReachHere(message);
        }
        this.n = true;
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(inFeedProductFeedApi.loadInflowFeed(MapsKt__MapsKt.plus(LJJ(), MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", this.b.getEnterFrom()), TuplesKt.to("scene_id", this.b.getSceneId()), TuplesKt.to("block_name", this.b.getBlockName()), TuplesKt.to("scene_code", this.b.getSceneCode()), TuplesKt.to("rec_related", this.b.getRecRelated()), TuplesKt.to("rec_filters", this.b.getRecFilters()), TuplesKt.to("meta_param", this.b.getMetaData()), TuplesKt.to("rec_page_num", String.valueOf(this.f)), TuplesKt.to("page_count", String.valueOf(this.g)), TuplesKt.to("page_cursor", String.valueOf(this.h)), TuplesKt.to("post_back", this.i), TuplesKt.to("rec_page_name", this.b.getPageName()), TuplesKt.to("ecom_scene_id", this.b.getESceneId()), TuplesKt.to("last_actions", this.b.getLastAction()), TuplesKt.to("inner_actions", this.b.getInnerActions()), TuplesKt.to("outer_reqid", this.b.getRequestID()), TuplesKt.to("pack_card", ProfileManager.VERSION), TuplesKt.to("topic_rec_id", this.b.getTopicRecId()))))).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS65S0100100_42(jUptimeMillis, this, 0), 21), new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(this, 97), 21));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C325090Ci0.LIZ(disposableSubscribe, this);
    }

    public InFeedProductRepository(InFeedQueryParam inFeedParam) {
        Intrinsics.checkNotNullParameter(inFeedParam, "inFeedParam");
        this.a = new C328270Cn8();
        this.b = inFeedParam;
        this.e = new C1298900jnR();
        this.f = 1;
        this.g = 6;
        this.i = "";
        this.j = new ArrayList();
        this.k = "";
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(24));
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(210));
        this.v = true;
    }

    public final void LJJII(final Function1<? super Boolean, Unit> callback) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(callback, "callback");
        String recRelated = this.b.getRecRelated();
        if (recRelated.length() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("2_");
            sb.append(this.b.getProductId());
            recRelated = StringBuilderCache.release(sb);
        }
        InFeedProductPackApi inFeedProductPackApi = this.c;
        if (inFeedProductPackApi == null) {
            InFeedProductPackApi.LIZ.getClass();
            try {
                objCreateFailure = (InFeedProductPackApi) ECNetworkService.INSTANCE.create("https://ecom.snssdk.com", InFeedProductPackApi.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.inf8.dat.api.inf106", "c", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            inFeedProductPackApi = (InFeedProductPackApi) objCreateFailure;
            if (inFeedProductPackApi != null) {
                this.c = inFeedProductPackApi;
            } else {
                return;
            }
        }
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(inFeedProductPackApi.loadAnchorPack(MapsKt__MapsKt.plus(LJJ(), MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", this.b.getEnterFrom()), TuplesKt.to("scene_id", this.b.getSceneId()), TuplesKt.to("block_name", this.b.getPackBlockName()), TuplesKt.to("scene_code", this.b.getSceneCode()), TuplesKt.to("ids", recRelated), TuplesKt.to("meta_param", this.b.getMetaData()), TuplesKt.to("page_name", this.b.getPageName()), TuplesKt.to("product_id", this.b.getProductId()), TuplesKt.to("author_id", this.b.getAuthorID()), TuplesKt.to("main_image_author_id", this.b.getMainImageAuthorId()), TuplesKt.to("pack_card", ProfileManager.VERSION), TuplesKt.to("topic_rec_id", this.b.getTopicRecId()))))).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS48S0200100_42(SystemClock.uptimeMillis(), (long) this, (InFeedProductRepository) callback, (Function1<? super Boolean, Unit>) 1), 21), new AConsumerS129S0100000_42((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.infeed.data.repo.InFeedProductRepository$loadProductPack$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                callback.invoke(Boolean.FALSE);
                return Unit.INSTANCE;
            }
        }, 21));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C325090Ci0.LIZ(disposableSubscribe, this);
    }

    public final void LJJI(List<InFeedProductV2> list, C20619115fW c20619115fW, boolean z) {
        InFeedProductPackDataElements elements;
        List<C20618315fO> products;
        C20618315fO c20618315fO;
        C20620015ff c20620015ffLIZ;
        String strLIZ;
        C20621115fq custom;
        String strLIZ2;
        for (InFeedProductV2 inFeedProductV2 : list) {
            inFeedProductV2.setRespExtra(c20619115fW);
            if (z && ((custom = inFeedProductV2.getCustom()) == null || (strLIZ2 = custom.LIZ()) == null || strLIZ2.length() == 0)) {
                C20621115fq custom2 = inFeedProductV2.getCustom();
                if (custom2 != null) {
                    custom2.LIZIZ(this.b.getRecommendInfo());
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            InFeedProductPackData packData = ((InFeedProductV2) it.next()).getPackData();
            if (packData != null && (elements = packData.getElements()) != null && (products = elements.getProducts()) != null && (c20618315fO = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products)) != null && (c20620015ffLIZ = c20618315fO.LIZ()) != null && (strLIZ = c20620015ffLIZ.LIZ()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("2_");
                sb.append(strLIZ);
                arrayList.add(StringBuilderCache.release(sb));
            }
        }
        this.b.appendRecFilters(arrayList);
    }
}
