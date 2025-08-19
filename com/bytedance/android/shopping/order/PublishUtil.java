package com.bytedance.android.shopping.order;

import X.C01OL;
import X.C0DY9;
import X.C20588815ad;
import X.C20589215ah;
import X.C20589415aj;
import X.C20590015ap;
import X.C337620D5h;
import X.C407550Fri;
import Y.AFunctionS474S0100000_42;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.host.api.info.IECHostAppInfo;
import com.bytedance.android.ec.model.share.ShareInfoRequestParam;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ec.sdk.helper.ECOrderShowOffService;
import com.bytedance.android.shopping.anchorv3.comment.helper.ShowOrderSource;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.order.PublishUtil;
import com.bytedance.android.shopping.order.api.OrderApi;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.ALambdaS93S1000000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class PublishUtil {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PublishUtil_<clinit>_handler");
        LIZ = transmitHandler;
    }

    public static String LIZIZ(C20588815ad c20588815ad) {
        Long lLIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"order_id\":\"");
        if (c20588815ad != null) {
            lLIZLLL = c20588815ad.LIZLLL();
        } else {
            lLIZLLL = null;
        }
        sb.append(lLIZLLL);
        sb.append("\",\"show_order_source\":\"");
        sb.append(ShowOrderSource.COMMENT_PUBLISH_SHOW_ORDER.getSource());
        sb.append("\"}");
        return StringBuilderCache.release(sb);
    }

    public static Observable LJ(ShareInfoRequestParam shareInfoRequestParam) {
        Long productId;
        String content;
        Long rankShop;
        Long rankLogistic;
        Long rankGood;
        OrderApi.LIZ.getClass();
        OrderApi orderApi = C0DY9.LIZIZ;
        Long orderId = null;
        if (shareInfoRequestParam != null) {
            orderId = shareInfoRequestParam.getOrderId();
            productId = shareInfoRequestParam.getProductId();
            content = shareInfoRequestParam.getContent();
            rankShop = shareInfoRequestParam.getRankShop();
            rankLogistic = shareInfoRequestParam.getRankLogistic();
            rankGood = shareInfoRequestParam.getRankGood();
        } else {
            productId = null;
            content = null;
            rankShop = null;
            rankLogistic = null;
            rankGood = null;
        }
        Observable<C407550Fri> observableSubscribeOn = orderApi.getShareInfo(orderId, productId, content, rankShop, rankLogistic, rankGood).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    public static void LJI(int i, String awemeId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("aweme_id", awemeId);
        jSONObject.put("motivate_ret", i);
        final JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("data", jSONObject);
        int i2 = 0;
        if (awemeId.length() == 0) {
            i2 = -1;
        }
        jSONObject2.put("code", i2);
        new PthreadTimer("r/PublishUtil").schedule(new TransmitTimerTask() { // from class: X.15aw
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay(this);
                    LIZ();
                } finally {
                    StackCarrier.restore(this);
                }
            }

            public final void LIZ() throws JSONException {
                IECHostAppInfo iECHostAppInfo = ECBaseHostService.INSTANCE.getIECHostAppInfo();
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = jSONObject2;
                jSONObject3.put("eventName", "ecPostCommentVideoTask");
                jSONObject3.put("data", jSONObject4);
                iECHostAppInfo.notifyRnAndH5(jSONObject3);
                TransmitHandler transmitHandler = PublishUtil.LIZ;
                final JSONObject jSONObject5 = jSONObject2;
                transmitHandler.post(new Runnable() { // from class: X.15ax
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        JSONObject jSONObject6 = new JSONObject();
                        JSONObject jSONObject7 = jSONObject5;
                        jSONObject6.put("eventName", "ecPostCommentVideoTask");
                        jSONObject6.put("data", jSONObject7);
                        ECLiveHybridUtil.enqueueEvent("notification", jSONObject6);
                    }
                });
            }
        }, 1000L);
    }

    public static Observable LIZJ(C20590015ap c20590015ap, C20588815ad c20588815ad) {
        Long l;
        Long l2;
        Long l3;
        String strLIZ;
        Long lLIZIZ;
        Long lLIZLLL;
        Long lLJI;
        Long lLJIIIZ;
        Long lLJIIJ;
        Long lLJIIJJI;
        String strLJ;
        String strLJIILJJIL;
        Boolean boolLIZJ;
        OrderApi.LIZ.getClass();
        OrderApi orderApi = C0DY9.LIZIZ;
        Long lLJIILL = null;
        if (c20590015ap != null) {
            l = c20590015ap.LIZ;
            l2 = c20590015ap.LIZIZ;
            l3 = c20590015ap.LIZJ;
        } else {
            l = null;
            l2 = null;
            l3 = null;
        }
        if (c20588815ad != null) {
            lLJIILL = c20588815ad.LJIILL();
            strLIZ = c20588815ad.LIZ();
            lLIZIZ = c20588815ad.LIZIZ();
            lLIZLLL = c20588815ad.LIZLLL();
            lLJI = c20588815ad.LJI();
            lLJIIIZ = c20588815ad.LJIIIZ();
            lLJIIJ = c20588815ad.LJIIJ();
            lLJIIJJI = c20588815ad.LJIIJJI();
            strLJ = c20588815ad.LJ();
            strLJIILJJIL = c20588815ad.LJIILJJIL();
            boolLIZJ = c20588815ad.LIZJ();
        } else {
            strLIZ = null;
            lLIZIZ = null;
            lLIZLLL = null;
            lLJI = null;
            lLJIIIZ = null;
            lLJIIJ = null;
            lLJIIJJI = null;
            strLJ = null;
            strLJIILJJIL = null;
            boolLIZJ = null;
        }
        Observable<C01OL> observableSubscribeOn = orderApi.publishComment(l, l2, l3, lLJIILL, strLIZ, lLIZIZ, lLIZLLL, lLJI, lLJIIIZ, lLJIIJ, lLJIIJJI, strLJ, strLJIILJJIL, boolLIZJ).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    public static void LIZ(final String str, String str2, String str3) {
        if (str == null) {
            return;
        }
        int i = 0;
        if (str3 != null && C337620D5h.LIZJ(str3)) {
            IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
            if (iEShoppingHostService != null) {
                iEShoppingHostService.uploadOrderShowInfo(str, str2, str3, new ALambdaS93S1000000_42(str, 0), new Function0<Unit>() { // from class: com.bytedance.android.shopping.order.PublishUtil$broadcast$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        TransmitHandler transmitHandler = PublishUtil.LIZ;
                        PublishUtil.LJI(0, str);
                        return Unit.INSTANCE;
                    }
                });
            }
        } else {
            IEShoppingHostService iEShoppingHostService2 = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
            if (iEShoppingHostService2 != null) {
                IEShoppingHostService.DefaultImpls.uploadOrderShowInfo$default(iEShoppingHostService2, str, null, null, null, null, 30, null);
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("aweme_id", str);
        final JSONObject jSONObject2 = new JSONObject();
        if (str.length() == 0) {
            i = -1;
        }
        jSONObject2.put("code", i);
        jSONObject2.put("data", jSONObject);
        new PthreadTimer("r/PublishUtil").schedule(new TransmitTimerTask() { // from class: X.15av
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay(this);
                    LIZ();
                } finally {
                    StackCarrier.restore(this);
                }
            }

            public final void LIZ() throws JSONException {
                IECHostAppInfo iECHostAppInfo = ECBaseHostService.INSTANCE.getIECHostAppInfo();
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = jSONObject2;
                jSONObject3.put("eventName", "ecPostCommentVideo");
                jSONObject3.put("data", jSONObject4);
                iECHostAppInfo.notifyRnAndH5(jSONObject3);
                TransmitHandler transmitHandler = PublishUtil.LIZ;
                final JSONObject jSONObject5 = jSONObject2;
                transmitHandler.post(new Runnable() { // from class: X.15au
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        JSONObject jSONObject6 = new JSONObject();
                        JSONObject jSONObject7 = jSONObject5;
                        jSONObject6.put("eventName", "ecPostCommentVideo");
                        jSONObject6.put("data", jSONObject7);
                        ECLiveHybridUtil.enqueueEvent("notification", jSONObject6);
                    }
                });
            }
        }, 1000L);
    }

    public static void LJFF(Context context, C20589415aj param, boolean z) {
        String strLIZJ;
        String string;
        String string2;
        Integer numLIZ;
        String strLIZ;
        Long lLJI;
        Long lLJI2;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(param, "param");
        C20589215ah c20589215ah = param.LIZ;
        C20588815ad c20588815ad = param.LIZIZ;
        String str = param.LIZJ;
        String str2 = param.LIZLLL;
        Object obj = param.LJ;
        Function2<Boolean, String, Unit> function2 = param.LJFF;
        JSONObject jSONObject = new JSONObject();
        String str3 = "";
        if (c20589215ah == null || (strLIZJ = c20589215ah.LIZJ()) == null) {
            strLIZJ = "";
        }
        jSONObject.put("anchor_title", strLIZJ);
        if (c20589215ah != null && (strLIZIZ = c20589215ah.LIZIZ()) != null) {
            str3 = strLIZIZ;
        }
        jSONObject.put("anchor_description", str3);
        String string3 = null;
        if (c20588815ad != null && (lLJI2 = c20588815ad.LJI()) != null) {
            string = lLJI2.toString();
        } else {
            string = null;
        }
        jSONObject.put("product_id", string);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        ECOrderShowOffService eCOrderShowOffService = ECOrderShowOffService.INSTANCE;
        Bundle bundle = new Bundle();
        bundle.putString("local_video_path", str);
        bundle.putString("music_id", str2);
        if (c20588815ad != null && (lLJI = c20588815ad.LJI()) != null) {
            string2 = lLJI.toString();
        } else {
            string2 = null;
        }
        bundle.putString("anchor_id", string2);
        bundle.putString(MiPushMessage.KEY_CONTENT, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        if (z) {
            if (c20588815ad != null) {
                strLIZ = c20588815ad.LIZ();
            } else {
                strLIZ = null;
            }
            bundle.putString("text", strLIZ);
        }
        if (c20589215ah != null && (numLIZ = c20589215ah.LIZ()) != null) {
            string3 = numLIZ.toString();
        }
        bundle.putString("rank_type", string3);
        bundle.putInt("story_source_type", 10);
        bundle.putString("shaidan_source_page", "comment_edit_page");
        bundle.putString("activity_extra_json", LIZIZ(c20588815ad));
        eCOrderShowOffService.publishVideo(context, bundle, obj, function2);
    }

    public static Observable LIZLLL(C20590015ap c20590015ap, ShareInfoRequestParam shareInfoRequestParam, C20589215ah c20589215ah, Function1 function1) {
        C20588815ad c20588815ad;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        List<C20588815ad> list = c20590015ap.LIZLLL;
        if (list != null) {
            c20588815ad = (C20588815ad) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        } else {
            c20588815ad = null;
        }
        if (c20589215ah == null) {
            Observable observableZip = Observable.zip(LJ(shareInfoRequestParam), LIZJ(c20590015ap, c20588815ad), new BiFunction() { // from class: X.15am
                @Override // io.reactivex.functions.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    C407550Fri shareInfoResponseDTO = (C407550Fri) obj;
                    C01OL commentPublishResponseDTO = (C01OL) obj2;
                    Intrinsics.checkNotNullParameter(shareInfoResponseDTO, "shareInfoResponseDTO");
                    Intrinsics.checkNotNullParameter(commentPublishResponseDTO, "commentPublishResponseDTO");
                    C20589215ah c20589215ahLIZ = shareInfoResponseDTO.LIZ();
                    if (c20589215ahLIZ == null) {
                        c20589215ahLIZ = new C20589215ah(null, null, null);
                    }
                    return new C20590215ar(c20589215ahLIZ, commentPublishResponseDTO);
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableZip, "zip(...)");
            return observableZip;
        }
        Observable map = LIZJ(c20590015ap, c20588815ad).map(new AFunctionS474S0100000_42(new ALambdaS926S0100000_42(c20589215ah, 101), 6));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
