package com.ss.android.ugc.aweme.commercialize.coupon;

import X.C19779812Kj;
import X.C2125708Ei;
import X.C2125808Ej;
import X.C931300aEX;
import X.InterfaceC1572150quA;
import X.InterfaceC928930aAi;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.ILabelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewGuide;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.feed.coupon.ICouponService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes16.dex */
public final class CouponServiceImpl implements ICouponService {
    public static volatile CouponServiceImpl LIZLLL;
    public final CouponInnerAPI LIZ;
    public final CheckBalanceAPI LIZIZ;
    public final ConcurrentHashMap<String, C2125808Ej> LIZJ;

    public interface CheckBalanceAPI {
        @GET("/api/incentive/ug/wallet")
        Task<C2125708Ei> checkBalanceStatus(@Query("wallet_types") String str);
    }

    public interface CouponInnerAPI {
        @GET("/api/incentive/coupon/qcpx/info")
        Task<C2125808Ej> checkCouponStatus(@Query("cid") String str, @Query("req_id") String str2, @Query(Scene.SCENE_SERVICE) String str3);
    }

    public static CouponServiceImpl LJFF() {
        if (LIZLLL == null) {
            synchronized (CouponServiceImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new CouponServiceImpl();
                }
            }
        }
        return LIZLLL;
    }

    public static ICouponService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICouponService.class, false);
        if (serviceFromMap != null) {
            return (ICouponService) serviceFromMap;
        }
        return LJFF();
    }

    public CouponServiceImpl() {
        CouponInnerAPI couponInnerAPI;
        C19779812Kj c19779812Kj = C19779812Kj.LIZ;
        InterfaceC1572150quA interfaceC1572150quALIZ = c19779812Kj.LIZ();
        if (interfaceC1572150quALIZ != null) {
            couponInnerAPI = (CouponInnerAPI) interfaceC1572150quALIZ.LIZ(CouponInnerAPI.class);
        } else {
            couponInnerAPI = null;
        }
        this.LIZ = couponInnerAPI;
        InterfaceC1572150quA interfaceC1572150quALIZ2 = c19779812Kj.LIZ();
        this.LIZIZ = interfaceC1572150quALIZ2 != null ? (CheckBalanceAPI) interfaceC1572150quALIZ2.LIZ(CheckBalanceAPI.class) : null;
        this.LIZJ = new ConcurrentHashMap<>();
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.coupon.ICouponService
    public final void LIZJ(final C931300aEX c931300aEX) {
        Task<C2125708Ei> taskCheckBalanceStatus;
        CheckBalanceAPI checkBalanceAPI = this.LIZIZ;
        if (checkBalanceAPI != null && (taskCheckBalanceStatus = checkBalanceAPI.checkBalanceStatus("CNY")) != null) {
            taskCheckBalanceStatus.continueWith(new Continuation() { // from class: X.0alP
                /* JADX WARN: Multi-variable type inference failed */
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    if (task.isCancelled()) {
                        InterfaceC928930aAi<C2125708Ei> interfaceC928930aAi = c931300aEX;
                        if (interfaceC928930aAi != null) {
                            interfaceC928930aAi.onFailed(new Exception("Task is cancel."));
                            return Unit.INSTANCE;
                        }
                        return null;
                    }
                    if (task.isFaulted()) {
                        InterfaceC928930aAi<C2125708Ei> interfaceC928930aAi2 = c931300aEX;
                        if (interfaceC928930aAi2 != null) {
                            Exception error = task.getError();
                            Intrinsics.checkNotNullExpressionValue(error, "getError(...)");
                            interfaceC928930aAi2.onFailed(error);
                            return Unit.INSTANCE;
                        }
                        return null;
                    }
                    if (task.isCompleted()) {
                        Object result = task.getResult();
                        if (result != null) {
                            InterfaceC928930aAi<C2125708Ei> interfaceC928930aAi3 = c931300aEX;
                            if (interfaceC928930aAi3 != 0) {
                                interfaceC928930aAi3.onSuccess(result);
                                return Unit.INSTANCE;
                            }
                            return null;
                        }
                        InterfaceC928930aAi<C2125708Ei> interfaceC928930aAi4 = c931300aEX;
                        if (interfaceC928930aAi4 != null) {
                            interfaceC928930aAi4.onFailed(new Exception("Response is null."));
                            return Unit.INSTANCE;
                        }
                        return null;
                    }
                    InterfaceC928930aAi<C2125708Ei> interfaceC928930aAi5 = c931300aEX;
                    if (interfaceC928930aAi5 != null) {
                        interfaceC928930aAi5.onFailed(new Exception("Unknown exception."));
                        return Unit.INSTANCE;
                    }
                    return null;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.coupon.ICouponService
    public final void LIZLLL(Aweme aweme) throws JSONException {
        Room roomLIZ;
        PreviewExposeData previewExposeData;
        PreviewGuide previewGuide;
        String extra;
        String logExtra;
        PreviewExposeData previewExposeData2;
        PreviewGuide previewGuide2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        try {
            if (aweme.isAd() && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null && (previewExposeData = roomLIZ.exposeData) != null && (previewGuide = previewExposeData.getPreviewGuide()) != null) {
                long type = previewGuide.getType();
                ILabelInfo.Companion.getClass();
                if (type == ILabelInfo.Companion.LJIIIIZZ) {
                    Room roomLIZ2 = AwemeUtilsKt.LIZ(aweme);
                    String str = "{}";
                    if (roomLIZ2 == null || (previewExposeData2 = roomLIZ2.exposeData) == null || (previewGuide2 = previewExposeData2.getPreviewGuide()) == null || (extra = previewGuide2.getExtra()) == null) {
                        extra = "{}";
                    }
                    JSONObject jSONObject = new JSONObject(JSONObjectProtectorUtils.getString(new JSONObject(extra), "point_info"));
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ != null && (logExtra = awemeRawAdLIZIZ.getLogExtra()) != null) {
                        str = logExtra;
                    }
                    JSONObject jSONObject2 = new JSONObject(str);
                    Iterator<String> itKeys = jSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject2.put(next, jSONObject.get(next));
                    }
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ2 != null) {
                        awemeRawAdLIZIZ2.setLogExtra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                    }
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.cou.cou29", "apexdint7lex", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.coupon.ICouponService
    public final C2125808Ej LIZ(String str, String str2, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        ConcurrentHashMap<String, C2125808Ej> concurrentHashMap = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(str);
        C2125808Ej c2125808Ej = concurrentHashMap.get(StringBuilderCache.release(sb));
        if (c2125808Ej == null) {
            LIZIZ(str, str2, scene, null);
        }
        return c2125808Ej;
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.coupon.ICouponService
    public final void LIZIZ(final String str, final String str2, String scene, final InterfaceC928930aAi<C2125808Ej> interfaceC928930aAi) {
        Task<C2125808Ej> taskCheckCouponStatus;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (str != null && str2 != null) {
            CouponInnerAPI couponInnerAPI = this.LIZ;
            if (couponInnerAPI != null && (taskCheckCouponStatus = couponInnerAPI.checkCouponStatus(str, str2, scene)) != null) {
                taskCheckCouponStatus.continueWith(new Continuation() { // from class: X.0alO
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        if (task.isCancelled()) {
                            InterfaceC928930aAi<C2125808Ej> interfaceC928930aAi2 = interfaceC928930aAi;
                            if (interfaceC928930aAi2 != null) {
                                interfaceC928930aAi2.onFailed(new Exception("Task is cancel."));
                                return Unit.INSTANCE;
                            }
                            return null;
                        }
                        if (task.isFaulted()) {
                            InterfaceC928930aAi<C2125808Ej> interfaceC928930aAi3 = interfaceC928930aAi;
                            if (interfaceC928930aAi3 != null) {
                                Exception error = task.getError();
                                Intrinsics.checkNotNullExpressionValue(error, "getError(...)");
                                interfaceC928930aAi3.onFailed(error);
                                return Unit.INSTANCE;
                            }
                            return null;
                        }
                        if (task.isCompleted()) {
                            Object result = task.getResult();
                            if (result != null) {
                                ConcurrentHashMap<String, C2125808Ej> concurrentHashMap = this.LIZJ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(str2);
                                sb.append(str);
                                concurrentHashMap.put(StringBuilderCache.release(sb), result);
                                InterfaceC928930aAi<C2125808Ej> interfaceC928930aAi4 = interfaceC928930aAi;
                                if (interfaceC928930aAi4 != 0) {
                                    interfaceC928930aAi4.onSuccess(result);
                                    return Unit.INSTANCE;
                                }
                                return null;
                            }
                            InterfaceC928930aAi<C2125808Ej> interfaceC928930aAi5 = interfaceC928930aAi;
                            if (interfaceC928930aAi5 != null) {
                                interfaceC928930aAi5.onFailed(new Exception("Response is null."));
                                return Unit.INSTANCE;
                            }
                            return null;
                        }
                        InterfaceC928930aAi<C2125808Ej> interfaceC928930aAi6 = interfaceC928930aAi;
                        if (interfaceC928930aAi6 != null) {
                            interfaceC928930aAi6.onFailed(new Exception("Unknown exception."));
                            return Unit.INSTANCE;
                        }
                        return null;
                    }
                }, Task.UI_THREAD_EXECUTOR);
                return;
            }
            return;
        }
        if (interfaceC928930aAi != null) {
            interfaceC928930aAi.onFailed(new Exception("creative_id or request_id is null."));
        }
    }
}
