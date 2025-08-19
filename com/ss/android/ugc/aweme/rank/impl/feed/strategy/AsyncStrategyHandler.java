package com.ss.android.ugc.aweme.rank.impl.feed.strategy;

import X.C13FZ;
import X.C13GW;
import X.C13GX;
import X.C13GY;
import X.C1544500qBZ;
import X.C20021413Fh;
import X.C938320aPr;
import X.InterfaceC20021313Fg;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commercialize.model.ExtraInfoModel;
import com.ss.android.ugc.aweme.commercialize.rank.AdPitayaReRankClientAb;
import com.ss.android.ugc.aweme.commercialize.rank.AdPitayaReRankClientAbModel;
import com.ss.android.ugc.aweme.commercialize.service.AdComponentMonitorLogService;
import com.ss.android.ugc.aweme.commercialize.service.FeedAdServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IAdComponentMonitorLogService;
import com.ss.android.ugc.aweme.feed.FeedApiService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.ad.AsyncAdInfo;
import com.ss.android.ugc.aweme.rank.api.feed.FeedAsyncFetchConfig;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class AsyncStrategyHandler extends C13GX<C13FZ> {
    public final InterfaceC20021313Fg<Aweme> LIZ;
    public final Lazy LIZIZ;
    public final TransmitHandler LIZJ;
    public final FeedAsyncFetchConfig LIZLLL;

    public AsyncStrategyHandler(InterfaceC20021313Fg<Aweme> depend) {
        Intrinsics.checkNotNullParameter(depend, "depend");
        this.LIZ = depend;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(808));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AsyncStrategyHandler_<init>_handler");
        this.LIZJ = transmitHandler;
        this.LIZLLL = AdPitayaReRankClientAb.LIZ().LIZ();
    }

    public final void LIZIZ(String str) throws JSONException {
        Object objCreateFailure;
        C20021413Fh context = this.LIZ.getContext();
        Integer num = context.LIZ;
        if (num != null) {
            int iIntValue = num.intValue();
            Integer num2 = context.LIZIZ;
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                List<Aweme> items = this.LIZ.getItems();
                if (items != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
                    Iterator<T> it = items.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Aweme) it.next()).getAid());
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("before_unshow_list", str);
                    jSONObject.put("item_count", iIntValue2);
                    jSONObject.put("cur_pos", iIntValue);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("insert_count", 1);
                    jSONObject2.put("insert_reason_1", 1);
                    jSONObject2.put("diff_size", 1);
                    try {
                        objCreateFailure = FormatExtensionKtKt.toJSONString(arrayList.subList(iIntValue + 1, arrayList.size()));
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ra.im.f.str.asy5", "masgrtra1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure) || objCreateFailure == null) {
                        objCreateFailure = "";
                    }
                    jSONObject2.put("after_unshow_list", objCreateFailure);
                    jSONObject.put("ad_extra_params", jSONObject2);
                    IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
                    if (iAppLogDepend != null) {
                        iAppLogDepend.onEventV3Json("aweme_pitaya_rerank_group_trace", jSONObject);
                    }
                    if (((AdPitayaReRankClientAbModel) this.LIZIZ.getValue()).LJII()) {
                        AdALogHelper.LIZIZ("aweme_pitaya_rerank_group_trace", FormatExtensionKtKt.toJSONString(jSONObject));
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C13GX
    public final void LIZ(final C13GY c13gy, final C13GW chain) throws JSONException {
        int i;
        int i2;
        String strJoinToString$default;
        int i3;
        ExtraInfoModel extraInfoModel;
        Intrinsics.checkNotNullParameter(chain, "chain");
        final C13FZ c13fz = (C13FZ) chain.LIZ;
        JSONObject jSONObjectOptJSONObject = c13fz.LIZ.optJSONObject("request_json");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        if (jSONObjectOptJSONObject.optBoolean("async_get_similar_ad") && this.LIZLLL.LJII()) {
            i = 1;
        } else {
            i = 0;
        }
        c13fz.LJ.put("is_same_ad", i);
        long jOptLong = jSONObjectOptJSONObject.optLong("async_get_ad_ts", -1L);
        c13fz.LIZLLL.put("async_get_ad_ts", jOptLong);
        Function1<JSONObject, Unit> function1 = c13fz.LIZIZ;
        if (function1 != null) {
            function1.invoke(c13fz.LJ);
        }
        c13fz.LIZLLL.put("req_success", true);
        c13fz.LJFF = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i != 0) {
            i2 = 22;
        } else {
            i2 = 19;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("async_ad_req_tag", "prime");
            FeedItemList feedItemListFetchFeedList = FeedApiService.createIFeedApibyMonsterPlugin(false).fetchFeedList(0, 0L, 0L, 1, null, null, i2, 0, "", null, null, 0L, null, new Bundle(), 0, linkedHashMap);
            c13fz.LIZLLL.put("req_id", feedItemListFetchFeedList.getRequestId());
            JSONObject jSONObject = c13fz.LJ;
            List<Aweme> items = feedItemListFetchFeedList.getItems();
            if (items == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(items, null, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(539), 31, null)) == null) {
                strJoinToString$default = "null";
            }
            jSONObject.put("return_item_list", strJoinToString$default);
            jSONObject.put("duration", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            C938320aPr.LIZIZ.LIZIZ(feedItemListFetchFeedList, 11);
            c13fz.LJI = true;
            List<Aweme> items2 = feedItemListFetchFeedList.getItems();
            if (items2 == null) {
                items2 = CollectionsKt__CollectionsKt.emptyList();
            }
            final ArrayList arrayList = new ArrayList();
            for (Object obj : items2) {
                Aweme aweme = (Aweme) obj;
                ExtraInfoModel extraInfoModel2 = aweme.getExtraInfoModel();
                if ((extraInfoModel2 != null && extraInfoModel2.isRerankAddAd()) || ((extraInfoModel = aweme.getExtraInfoModel()) != null && extraInfoModel.isRerankAddSimilarAd())) {
                    arrayList.add(obj);
                }
            }
            c13fz.LJ.put("insert_count", String.valueOf(arrayList.size()));
            if (!arrayList.isEmpty()) {
                c13fz.LIZLLL.put("rsp_has_ad", true);
                c13fz.LJII = true;
                IAdComponentMonitorLogService iAdComponentMonitorLogServiceLJ = AdComponentMonitorLogService.LJ();
                iAdComponentMonitorLogServiceLJ.LIZJ(arrayList);
                iAdComponentMonitorLogServiceLJ.LIZ(arrayList);
                if (i != 0) {
                    i3 = 22;
                } else {
                    i3 = 19;
                }
                FeedAdServiceImpl.LIZLLL().LIZJ(Integer.valueOf(i3), arrayList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Aweme aweme2 = (Aweme) it.next();
                    AsyncAdInfo asyncAdInfo = new AsyncAdInfo();
                    asyncAdInfo.setAsyncAd(true);
                    asyncAdInfo.setAsyncGetAdTs(jOptLong);
                    aweme2.setAsyncAdInfo(asyncAdInfo);
                }
                if (this.LIZLLL.LJIIIZ()) {
                    c13fz.LJIIIIZZ = arrayList;
                    return;
                } else {
                    this.LIZJ.post(new Runnable() { // from class: X.13Ff
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Removed duplicated region for block: B:30:0x00be  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void run() throws org.json.JSONException {
                            /*
                                Method dump skipped, instructions count: 511
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC20021213Ff.run():void");
                        }
                    });
                    return;
                }
            }
            c13fz.LIZLLL.put("rsp_has_ad", false);
            c13fz.LJII = false;
            if (c13gy != null) {
                c13gy.onSuccess(chain);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ra.im.f.str.asy5", "h", "java/lang/Exception", ProfileManager.VERSION);
            c13fz.LJI = false;
            JSONObject jSONObject2 = c13fz.LJ;
            jSONObject2.put("duration", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            String message = e.getMessage();
            if (message == null) {
                message = "empty msg";
            }
            jSONObject2.put("err_msg", message);
            jSONObject2.put("err_code", "0");
            c13fz.LJII = false;
            c13fz.LIZLLL.put("rsp_has_ad", false);
            if ("req_success" != 0) {
                "req_success".onSuccess(chain);
            }
        }
    }

    public static void LIZJ(int i, String str, String str2, JSONObject jSONObject) throws JSONException {
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            jSONObject.put("trigger_source", i);
            jSONObject.put("status", str);
            jSONObject.put(Scene.SCENE_SERVICE, "feed");
            if (str2 != null) {
                jSONObject.put("err_msg", str2);
            }
            iAppLogDepend.onEventV3Json("ad_client_ai_async_trace", jSONObject);
        }
    }
}
