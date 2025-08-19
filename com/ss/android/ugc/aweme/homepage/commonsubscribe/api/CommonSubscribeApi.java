package com.ss.android.ugc.aweme.homepage.commonsubscribe.api;

import X.C0FUR;
import X.C0FV4;
import X.C0G0B;
import X.C389800F9z;
import X.C389910FAk;
import X.C390130FBg;
import X.C390150FBi;
import X.C390160FBj;
import X.C390190FBm;
import X.InterfaceC390170FBk;
import X.InterfaceC390180FBl;
import Y.AConsumerS96S0100000_8;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribeGetResponse;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.api.bean.SubscribeManageDetailResponse;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.api.bean.SubscribeManageResponse;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.api.bean.SubscribePopResponse;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.CommonSubscribeChangeObserverManager;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.ALambdaS25S0200100_8;
import kotlin.jvm.internal.ALambdaS4S1200100_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes54.dex */
public final class CommonSubscribeApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(164));

    public interface API {
        @GET("/aweme/v1/common/subscribe/get/")
        Observable<SubscribeGetResponse> subscribeGet(@Query("service_account_id") String str);

        @GET("/aweme/v1/common/subscribe/manage/")
        Observable<SubscribeManageResponse> subscribeManage();

        @GET("/aweme/v1/common/subscribe/manage/detail/")
        Observable<SubscribeManageDetailResponse> subscribeManageDetail(@Query("service_account_id") String str);

        @GET("/aweme/v1/common/subscribe/pop/get/")
        Observable<SubscribePopResponse> subscribePopGet(@Query("pop_id") String str);

        @POST("/aweme/v1/common/subscribe/set/")
        Observable<BaseResponse> subscribeSet(@Body JsonObject jsonObject);
    }

    public static Disposable LIZIZ(C390190FBm c390190FBm) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Disposable disposableSubscribe = C0G0B.LIZ(((API) LIZ.getValue()).subscribeManage()).subscribe(new AConsumerS96S0100000_8(new ALambdaS25S0200100_8(booleanRef, jElapsedRealtime, c390190FBm, 0), 4), new AConsumerS96S0100000_8(new ALambdaS25S0200100_8(booleanRef, jElapsedRealtime, c390190FBm, 1), 4));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public static void LIZ(String str, InterfaceC390170FBk interfaceC390170FBk) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Intrinsics.checkNotNullExpressionValue(C0G0B.LIZ(((API) LIZ.getValue()).subscribeGet(str)).subscribe(new AConsumerS96S0100000_8(new ALambdaS4S1200100_8(booleanRef, (Ref.BooleanRef) jElapsedRealtime, (long) str, (String) interfaceC390170FBk, (InterfaceC390170FBk<SubscribeGetResponse>) 0), 4), new AConsumerS96S0100000_8(new ALambdaS4S1200100_8(booleanRef, (Ref.BooleanRef) str, (String) jElapsedRealtime, (long) interfaceC390170FBk, (InterfaceC390170FBk<SubscribeGetResponse>) 1), 4)), "subscribe(...)");
    }

    public static Disposable LIZJ(String serviceAccountId, C390160FBj c390160FBj) {
        Intrinsics.checkNotNullParameter(serviceAccountId, "serviceAccountId");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Disposable disposableSubscribe = C0G0B.LIZ(((API) LIZ.getValue()).subscribeManageDetail(serviceAccountId)).subscribe(new AConsumerS96S0100000_8(new ALambdaS4S1200100_8(booleanRef, (Ref.BooleanRef) jElapsedRealtime, (long) serviceAccountId, (String) c390160FBj, (InterfaceC390170FBk<SubscribeGetResponse>) 2), 4), new AConsumerS96S0100000_8(new ALambdaS4S1200100_8(booleanRef, (Ref.BooleanRef) serviceAccountId, (String) jElapsedRealtime, (long) c390160FBj, (InterfaceC390170FBk<SubscribeGetResponse>) 3), 4));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public static Disposable LIZLLL(String popId, C0FUR c0fur) {
        Intrinsics.checkNotNullParameter(popId, "popId");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Disposable disposableSubscribe = C0G0B.LIZ(((API) LIZ.getValue()).subscribePopGet(popId)).subscribe(new AConsumerS96S0100000_8(new ALambdaS4S1200100_8(booleanRef, (Ref.BooleanRef) jElapsedRealtime, (long) popId, (String) c0fur, (InterfaceC390170FBk<SubscribeGetResponse>) 4), 4), new AConsumerS96S0100000_8(new ALambdaS4S1200100_8(booleanRef, (Ref.BooleanRef) popId, (String) jElapsedRealtime, (long) c0fur, (InterfaceC390170FBk<SubscribeGetResponse>) 5), 4));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public static Disposable LJ(final C390130FBg request, final InterfaceC390170FBk interfaceC390170FBk) {
        Intrinsics.checkNotNullParameter(request, "request");
        final JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("service_account_id", request.LIZ);
        Integer num = request.LIZIZ;
        if (num != null) {
            jsonObject.addProperty("service_account_sub_status", Integer.valueOf(num.intValue()));
        }
        Integer num2 = request.LIZJ;
        if (num2 != null) {
            jsonObject.addProperty("disturb_status", Integer.valueOf(num2.intValue()));
        }
        List<C390150FBi> list = request.LIZLLL;
        if (list != null) {
            JsonArray jsonArray = new JsonArray();
            for (C390150FBi c390150FBi : list) {
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.addProperty("subcategory_id", c390150FBi.LIZ);
                jsonObject2.addProperty("subcategory_name", c390150FBi.LIZIZ);
                jsonObject2.addProperty("sub_channel", c390150FBi.LIZJ);
                jsonObject2.addProperty("sub_status", Integer.valueOf(c390150FBi.LIZLLL));
                jsonArray.add(jsonObject2);
            }
            jsonObject.add("subcategory_subscribe_infos", jsonArray);
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        Disposable disposableSubscribe = C0G0B.LIZ(((API) LIZ.getValue()).subscribeSet(jsonObject)).subscribe(new AConsumerS96S0100000_8(new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.homepage.commonsubscribe.api.CommonSubscribeApi$subscribeSet$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                Integer numValueOf;
                String str;
                BaseResponse.ServerTimeExtra serverTimeExtra;
                BaseResponse baseResponse2 = baseResponse;
                booleanRef.element = true;
                C389800F9z.LIZLLL("/aweme/v1/common/subscribe/set/", baseResponse2, jElapsedRealtime);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("subscribeSet: request: [");
                sb.append(jsonObject);
                sb.append("], response: [code: ");
                String str2 = null;
                if (baseResponse2 != null) {
                    numValueOf = Integer.valueOf(baseResponse2.status_code);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(", msg: ");
                if (baseResponse2 != null) {
                    str = baseResponse2.status_msg;
                } else {
                    str = null;
                }
                sb.append(str);
                sb.append(", logId: ");
                if (baseResponse2 != null && (serverTimeExtra = baseResponse2.extra) != null) {
                    str2 = serverTimeExtra.logid;
                }
                sb.append(str2);
                sb.append(']');
                C0FV4.LIZIZ("CommonSubscribeApi", StringBuilderCache.release(sb));
                if (baseResponse2 != null && baseResponse2.status_code == 0) {
                    Lazy lazy = CommonSubscribeChangeObserverManager.LIZ;
                    C390130FBg request2 = request;
                    Intrinsics.checkNotNullParameter(request2, "request");
                    C389910FAk c389910FAkLIZIZ = CommonSubscribeChangeObserverManager.LIZIZ(request2);
                    Iterator it = ((CopyOnWriteArrayList) CommonSubscribeChangeObserverManager.LIZ.getValue()).iterator();
                    while (it.hasNext()) {
                        try {
                            InterfaceC390180FBl interfaceC390180FBl = (InterfaceC390180FBl) ((SoftReference) it.next()).get();
                            if (interfaceC390180FBl != null) {
                                interfaceC390180FBl.LIZ(c389910FAkLIZIZ);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.com60.im.com364", "dis2sub1cha", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("dispatchSubscribeChange: ");
                    sb2.append(c389910FAkLIZIZ);
                    C0FV4.LIZIZ("CommonSubscribeChangeObserverManager", StringBuilderCache.release(sb2));
                }
                InterfaceC390170FBk<BaseResponse> interfaceC390170FBk2 = interfaceC390170FBk;
                if (interfaceC390170FBk2 != null) {
                    interfaceC390170FBk2.onSuccess(baseResponse2);
                }
                return Unit.INSTANCE;
            }
        }, 4), new AConsumerS96S0100000_8(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.homepage.commonsubscribe.api.CommonSubscribeApi$subscribeSet$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                String message = null;
                if (booleanRef.element) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("subscribeSet: calledResponse, request: [");
                    sb.append(jsonObject);
                    sb.append("], throwable: [");
                    if (th2 != null) {
                        message = th2.getMessage();
                    }
                    sb.append(message);
                    sb.append(']');
                    C0FV4.LIZIZ("CommonSubscribeApi", StringBuilderCache.release(sb));
                } else {
                    C389800F9z.LIZJ(jElapsedRealtime, "/aweme/v1/common/subscribe/set/", th2);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("subscribeSet: request: [");
                    sb2.append(jsonObject);
                    sb2.append("], throwable: [");
                    if (th2 != null) {
                        message = th2.getMessage();
                    }
                    sb2.append(message);
                    sb2.append(']');
                    C0FV4.LIZIZ("CommonSubscribeApi", StringBuilderCache.release(sb2));
                    InterfaceC390170FBk<BaseResponse> interfaceC390170FBk2 = interfaceC390170FBk;
                    if (interfaceC390170FBk2 != null) {
                        interfaceC390170FBk2.onFailure(th2);
                    }
                }
                return Unit.INSTANCE;
            }
        }, 4));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
