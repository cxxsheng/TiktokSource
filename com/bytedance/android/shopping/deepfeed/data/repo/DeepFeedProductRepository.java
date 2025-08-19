package com.bytedance.android.shopping.deepfeed.data.repo;

import X.C1298920jnT;
import X.C20617015fB;
import X.C20618415fP;
import X.C20619115fW;
import X.C20621115fq;
import X.C325090Ci0;
import X.C328270Cn8;
import X.InterfaceC325100Ci1;
import Y.AConsumerS129S0100000_42;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.shopping.api.mall.IECMallAddressService;
import com.bytedance.android.shopping.deepfeed.data.DeepFeedQueryParam;
import com.bytedance.android.shopping.deepfeed.data.api.DeepFeedProductFeedApi;
import com.bytedance.android.shopping.deepfeed.data.api.DeepFeedProductPackApi;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.model.repository.Repository;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ECMallAddressService;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class DeepFeedProductRepository extends Repository implements InterfaceC325100Ci1 {
    public static final /* synthetic */ int r = 0;
    public final /* synthetic */ C328270Cn8 a;
    public final DeepFeedQueryParam b;
    public DeepFeedProductPackApi c;
    public DeepFeedProductFeedApi d;
    public final C1298920jnT e;
    public int f;
    public final int g;
    public String h;
    public final List<InFeedProductV2> i;
    public Consumer<C20617015fB> j;
    public boolean k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public String f7104m;
    public final C20618415fP n;
    public boolean o;
    public boolean p;
    public boolean q;

    @Override // X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    public final Map<String, String> LJJ() {
        Map<String, Object> requestAddition = this.b.getRequestAddition();
        if (requestAddition != null) {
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
        return new LinkedHashMap();
    }

    public final void LJJIFFI() {
        Object objCreateFailure;
        if (this.k) {
            return;
        }
        DeepFeedProductFeedApi deepFeedProductFeedApi = this.d;
        String strLIZ = null;
        if (deepFeedProductFeedApi == null) {
            DeepFeedProductFeedApi.LIZ.getClass();
            try {
                objCreateFailure = (DeepFeedProductFeedApi) ECNetworkService.INSTANCE.create("https://ecom.snssdk.com", DeepFeedProductFeedApi.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.deepfeed.dat.api.DeepFeedProductFeedApi$Companion", "c", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            deepFeedProductFeedApi = (DeepFeedProductFeedApi) objCreateFailure;
            if (deepFeedProductFeedApi != null) {
                this.d = deepFeedProductFeedApi;
            } else {
                return;
            }
        }
        try {
            Consumer<C20617015fB> consumer = this.j;
            if (consumer != null) {
                consumer.accept(new C20617015fB(true, true, null, null));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.dat.rep3.DeepFeedProductRepository", "lopro5fe", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            ECExceptionMonitor.ensureNotReachHere(message);
        }
        this.k = true;
        Map<String, String> mapLJJ = LJJ();
        IECMallAddressService iECMallAddressServiceLIZLLL = ECMallAddressService.LIZLLL();
        if (iECMallAddressServiceLIZLLL != null) {
            strLIZ = iECMallAddressServiceLIZLLL.LIZ(null, "a1.b811296.c0.d0");
        }
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(deepFeedProductFeedApi.loadInflowFeed(MapsKt__MapsKt.plus(mapLJJ, MapsKt__MapsKt.mapOf(TuplesKt.to("biz_code", this.b.getBizCode()), TuplesKt.to("scene_code", this.b.getSceneCode()), TuplesKt.to("page_name", this.b.getPageName()), TuplesKt.to("enter_from", this.b.getEnterFrom()), TuplesKt.to("ecom_scene_id", this.b.getESceneId()), TuplesKt.to("ec_address_data", strLIZ), TuplesKt.to("triggers", this.b.getTriggers()), TuplesKt.to("filters", this.b.allFilters()), TuplesKt.to("last_actions", this.b.getLastAction()), TuplesKt.to("count", String.valueOf(this.g)), TuplesKt.to("post_back", this.h))))).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(this, 87), 15), new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(this, 88), 15));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C325090Ci0.LIZ(disposableSubscribe, this);
    }

    public DeepFeedProductRepository(DeepFeedQueryParam deepFeedParam) {
        Intrinsics.checkNotNullParameter(deepFeedParam, "deepFeedParam");
        this.a = new C328270Cn8();
        this.b = deepFeedParam;
        this.e = new C1298920jnT();
        this.f = 1;
        this.g = 4;
        this.h = "";
        this.i = new ArrayList();
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(22));
        this.n = new C20618415fP();
        this.o = true;
    }

    public final void LJJII(final Function1<? super Boolean, Unit> callback) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(callback, "callback");
        DeepFeedProductPackApi deepFeedProductPackApi = this.c;
        String strLIZ = null;
        if (deepFeedProductPackApi == null) {
            DeepFeedProductPackApi.LIZ.getClass();
            try {
                objCreateFailure = (DeepFeedProductPackApi) ECNetworkService.INSTANCE.create("https://ecom.snssdk.com", DeepFeedProductPackApi.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.deepfeed.dat.api.DeepFeedProductPackApi$Companion", "c", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            deepFeedProductPackApi = (DeepFeedProductPackApi) objCreateFailure;
            if (deepFeedProductPackApi != null) {
                this.c = deepFeedProductPackApi;
            } else {
                return;
            }
        }
        Map<String, String> mapLJJ = LJJ();
        IECMallAddressService iECMallAddressServiceLIZLLL = ECMallAddressService.LIZLLL();
        if (iECMallAddressServiceLIZLLL != null) {
            strLIZ = iECMallAddressServiceLIZLLL.LIZ(null, "a1.b811296.c0.d0");
        }
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(deepFeedProductPackApi.loadProductPack(MapsKt__MapsKt.plus(mapLJJ, MapsKt__MapsKt.mapOf(TuplesKt.to("biz_code", this.b.getBizCode()), TuplesKt.to("scene_code", this.b.getSceneCode()), TuplesKt.to("page_name", this.b.getPageName()), TuplesKt.to("enter_from", this.b.getEnterFrom()), TuplesKt.to("ecom_scene_id", this.b.getESceneId()), TuplesKt.to("card_param", this.b.getCardParam()), TuplesKt.to("ec_address_data", strLIZ))))).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS515S0200000_42(this, (DeepFeedProductRepository) callback, (Function1<? super Boolean, Unit>) 14), 15), new AConsumerS129S0100000_42((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.deepfeed.data.repo.DeepFeedProductRepository$loadProductPack$1$2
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
        }, 15));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C325090Ci0.LIZ(disposableSubscribe, this);
    }

    public final void LJJI(List<InFeedProductV2> list, C20619115fW c20619115fW, boolean z) {
        String strLIZ;
        for (InFeedProductV2 inFeedProductV2 : list) {
            inFeedProductV2.setRespExtra(c20619115fW);
            if (z) {
                C20621115fq custom = inFeedProductV2.getCustom();
                if (custom == null || (strLIZ = custom.LIZ()) == null || strLIZ.length() == 0) {
                    if (inFeedProductV2.getCustom() == null) {
                        inFeedProductV2.setCustom(new C20621115fq());
                    }
                    C20621115fq custom2 = inFeedProductV2.getCustom();
                    if (custom2 != null) {
                        custom2.LIZIZ(this.b.getRecommendInfo());
                    }
                }
                C20619115fW respExtra = inFeedProductV2.getRespExtra();
                if (respExtra != null) {
                    respExtra.LJFF = true;
                }
                C20619115fW respExtra2 = inFeedProductV2.getRespExtra();
                if (respExtra2 != null) {
                    respExtra2.LJFF(1);
                }
            } else {
                C20619115fW respExtra3 = inFeedProductV2.getRespExtra();
                if (respExtra3 != null) {
                    respExtra3.LJFF(Integer.valueOf(this.f));
                }
            }
        }
    }
}
