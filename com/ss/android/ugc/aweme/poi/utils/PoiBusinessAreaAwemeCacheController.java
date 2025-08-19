package com.ss.android.ugc.aweme.poi.utils;

import X.C16LV;
import X.C20780116Dc;
import X.InterfaceC1489310okY;
import X.InterfaceC20780916Dk;
import Y.AConsumerS118S0100000_31;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.poi.api.PoiBusinessAreaFeedApi;
import com.ss.android.ugc.aweme.poi.bean.PoiAwemeFeedExtraParams;
import com.ss.android.ugc.aweme.poi.bean.PoiFeedBusinessDiscountReqStruct;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiBusinessAreaAwemeCacheController {
    public static final Lazy<PoiBusinessAreaAwemeCacheController> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(258));
    public InterfaceC20780916Dk LIZ;
    public HashMap<String, String> LIZIZ;
    public C16LV LIZJ;

    /* JADX WARN: Type inference failed for: r0v16, types: [X.16Dj] */
    public final void LIZ(final C20780116Dc feedReqParam, final InterfaceC20780916Dk callback, final boolean z) {
        String businessId;
        String str;
        PoiFeedBusinessDiscountReqStruct businessDiscountReq;
        PoiFeedBusinessDiscountReqStruct businessDiscountReq2;
        Intrinsics.checkNotNullParameter(feedReqParam, "feedReqParam");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C16LV c16lv = this.LIZJ;
        if (c16lv == null || !c16lv.LIZ) {
            this.LIZIZ = new HashMap<>();
            final C16LV c16lv2 = new C16LV();
            this.LIZJ = c16lv2;
            if (!c16lv2.LIZ) {
                c16lv2.LIZ = true;
                c16lv2.LIZJ.execute(new Runnable() { // from class: X.0okX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws InterruptedException {
                        while (c16lv2.LIZ) {
                            try {
                                Object objTake = ((LinkedBlockingDeque) c16lv2.LIZIZ).take();
                                Intrinsics.checkNotNullExpressionValue(objTake, "take(...)");
                                ((InterfaceC1489310okY) objTake).run();
                            } catch (InterruptedException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ut.PoiBusinessAreaAwemeCacheController$RequestTaskQueue$start$1", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                            }
                        }
                    }
                });
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(feedReqParam.LIZ);
        sb.append('_');
        sb.append(feedReqParam.LIZIZ);
        sb.append('_');
        sb.append(feedReqParam.LIZJ);
        sb.append('_');
        PoiAwemeFeedExtraParams poiAwemeFeedExtraParams = feedReqParam.LJI;
        String businessPoiId = null;
        if (poiAwemeFeedExtraParams != null && (businessDiscountReq2 = poiAwemeFeedExtraParams.getBusinessDiscountReq()) != null) {
            businessId = businessDiscountReq2.getBusinessId();
        } else {
            businessId = null;
        }
        sb.append(businessId);
        sb.append('_');
        PoiAwemeFeedExtraParams poiAwemeFeedExtraParams2 = feedReqParam.LJI;
        if (poiAwemeFeedExtraParams2 != null && (businessDiscountReq = poiAwemeFeedExtraParams2.getBusinessDiscountReq()) != null) {
            businessPoiId = businessDiscountReq.getBusinessPoiId();
        }
        sb.append(businessPoiId);
        final String strHexDigest = Md5Utils.hexDigest(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(strHexDigest, "hexDigest(...)");
        HashMap<String, String> map = this.LIZIZ;
        if (map != null && (str = map.get(strHexDigest)) != null) {
            callback.onSuccess(str);
            return;
        }
        final ?? r0 = new InterfaceC20780916Dk() { // from class: X.16Dj
            @Override // X.InterfaceC20780916Dk
            public final void onFail() {
                callback.onFail();
            }

            @Override // X.InterfaceC20780916Dk
            public final void onSuccess(String feedResponse) {
                InterfaceC20780916Dk interfaceC20780916Dk;
                String str2;
                Intrinsics.checkNotNullParameter(feedResponse, "feedResponse");
                HashMap<String, String> map2 = this.LIZ.LIZIZ;
                if (map2 != null && (str2 = map2.get(strHexDigest)) != null) {
                    feedResponse = str2;
                } else {
                    HashMap<String, String> map3 = this.LIZ.LIZIZ;
                    if (map3 != null) {
                        map3.put(strHexDigest, feedResponse);
                    }
                }
                if (!z && (interfaceC20780916Dk = this.LIZ.LIZ) != null) {
                    interfaceC20780916Dk.onSuccess(feedResponse);
                }
                callback.onSuccess(feedResponse);
            }
        };
        InterfaceC1489310okY interfaceC1489310okY = new InterfaceC1489310okY() { // from class: com.ss.android.ugc.aweme.poi.utils.PoiBusinessAreaAwemeCacheController$generateRequestTask$1
            @Override // X.InterfaceC1489310okY
            public final void run() {
                PoiBusinessAreaFeedApi.LIZ.getClass();
                Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(PoiBusinessAreaFeedApi.class);
                Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                PoiBusinessAreaFeedApi poiBusinessAreaFeedApi = (PoiBusinessAreaFeedApi) objCreate;
                C20780116Dc c20780116Dc = feedReqParam;
                int i = c20780116Dc.LIZ;
                long j = c20780116Dc.LIZIZ;
                int i2 = c20780116Dc.LIZJ;
                String str2 = c20780116Dc.LIZLLL;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                String str4 = c20780116Dc.LJ;
                if (str4 == null) {
                    str4 = "";
                }
                String str5 = c20780116Dc.LJFF;
                if (str5 != null) {
                    str3 = str5;
                }
                poiBusinessAreaFeedApi.getFeedAwemeList(i, j, i2, str2, str4, str3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS118S0100000_31((Function1) new ALambdaS926S0100000_42(r0, 455), 28), new AConsumerS118S0100000_31((Function1) new ALambdaS926S0100000_42(r0, 456), 28));
            }
        };
        C16LV c16lv3 = this.LIZJ;
        if (c16lv3 != null) {
            if (!((LinkedBlockingDeque) c16lv3.LIZIZ).contains(interfaceC1489310okY)) {
                ((LinkedBlockingDeque) c16lv3.LIZIZ).add(interfaceC1489310okY);
            }
            ((LinkedBlockingDeque) c16lv3.LIZIZ).size();
        }
    }
}
