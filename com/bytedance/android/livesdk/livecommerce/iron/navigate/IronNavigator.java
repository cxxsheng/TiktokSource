package com.bytedance.android.livesdk.livecommerce.iron.navigate;

import X.C0A42;
import X.C0ONH;
import X.C0OOL;
import X.C0OP6;
import X.C0OQA;
import X.C0OS0;
import X.C0OS1;
import X.C0OV6;
import X.C0OXX;
import X.C0OY9;
import X.C1490130ols;
import X.C2346411GmK;
import X.C622210OLw;
import X.C623660ORl;
import X.C624010OSu;
import X.C624810OVw;
import X.InterfaceC1702306eo;
import X.InterfaceC623870OSg;
import Y.AConsumerS101S0100000_14;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.common.api.jump.model.BaseParamsKt;
import com.bytedance.android.ec.common.api.jump.model.PageParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.MetricNames;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.ec.model.promotion.ECUIPromotionV2;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.ec.sdk.helper.ECLocalServiceKt;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.event.ECEventUtilsV2;
import com.bytedance.android.livesdk.livecommerce.iron.navigate.IronNavigator;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.android.livesdk.livecommerce.promotion.card.DefaultPromotionSimpleSku;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.utils.ECEnterRoomJumpLogUtils;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS183S1100000_7;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS7S1500000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class IronNavigator {
    public static final IronNavigator LIZ = new IronNavigator();

    public static void LIZIZ(final String str, final JSONObject jSONObject, final String str2, final String str3) {
        ECLocalServiceKt.runLocal(new Function0<Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.iron.navigate.IronNavigator$checkParamsForPromotionList$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
                if (eCLocalService != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    String str4 = str;
                    String str5 = str2;
                    String str6 = str3;
                    JSONObject jSONObject3 = jSONObject;
                    if (str4 == null) {
                        str4 = "";
                    }
                    jSONObject2.put("related_info", str4);
                    if (str5 == null) {
                        str5 = "";
                    }
                    jSONObject2.put("live_list_channel", str5);
                    if (str6 == null) {
                        str6 = "";
                    }
                    jSONObject2.put("source_btm_token", str6);
                    if (jSONObject3 == null) {
                        jSONObject3 = new JSONObject();
                    }
                    jSONObject2.put("live_room_info", jSONObject3);
                    new Pair("promotion_list", jSONObject2);
                    eCLocalService.LIZIZ("check_params");
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJ(String str, String str2, String str3, Throwable th) {
        String message;
        ECLocalServiceKt.runLocal(new ALambdaS183S1100000_7(str2, th, 10));
        String message2 = null;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        ECEnterRoomJumpLogUtils.LIZJ(str2, message, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("network req failed, path: ");
        sb.append(str2);
        sb.append(", msg: ");
        if (th != null) {
            message2 = th.getMessage();
        }
        sb.append(message2);
        ECEnterRoomJumpLogUtils.LJFF(str, str3, StringBuilderCache.release(sb));
    }

    public static PromotionParams LIZ(C0OV6 c0ov6, Context context, JSONObject jSONObject, C0OP6 c0op6) throws JSONException {
        String pageId;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        AbsBaseParams absBaseParamsOrEmpty = BaseParamsKt.orEmpty(c0ov6.LJJJIL());
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(PageParams.class);
        String str = "c0.d0";
        Activity activityFindActivity = ECUIExtensionsKt.findActivity(context);
        if (activityFindActivity != null && (window = activityFindActivity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            pageId = BtmSDK.INSTANCE.getPageId(PageFinder.via(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView));
        } else {
            pageId = null;
        }
        C622210OLw c622210OLw = C622210OLw.LIZIZ;
        C624010OSu c624010OSu = C624010OSu.LIZIZ;
        String str2 = "schema";
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject != null) {
            StringExtensionsKt.LIZIZ(jSONObject2, jSONObject);
        }
        jSONObject2.put("carrier_type", "schema");
        jSONObject2.put("live_list_channel", "schema");
        return (PromotionParams) absBaseParamsOrEmpty.buildParams(orCreateKotlinClass, new PageParams.Factory(str, pageId, c622210OLw, c624010OSu, str2, jSONObject2, null, 64)).buildParams(Reflection.getOrCreateKotlinClass(PromotionParams.class), new PromotionParams.Factory(c0op6));
    }

    public static void LIZLLL(final Context context, final String str, final String roomId, String anchorId, String anchorSecId, final String str2, final String str3, final BtmModel btmModel, C624810OVw disposableContext) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(anchorSecId, "anchorSecId");
        Intrinsics.checkNotNullParameter(btmModel, "btmModel");
        Intrinsics.checkNotNullParameter(disposableContext, "disposableContext");
        boolean z = EntryController.T1;
        final String str4 = null;
        final C0OXX c0oxxLIZ = ControllerCenter.LJ(roomId, null).LJJJJ().LIZ("livesdk_enter_room", btmModel);
        ECLocalServiceKt.runLocal(new Function0<Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.iron.navigate.IronNavigator$checkParamsForOrderOrSKU$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
                if (eCLocalService != null) {
                    JSONObject jSONObject = new JSONObject();
                    String str5 = str;
                    String str6 = str4;
                    String str7 = str2;
                    String str8 = str3;
                    if (str5 == null) {
                        str5 = "";
                    }
                    jSONObject.put("promotion_id", str5);
                    if (str6 == null) {
                        str6 = "";
                    }
                    jSONObject.put("product_id", str6);
                    if (str7 == null) {
                        str7 = "";
                    }
                    jSONObject.put("pass_through_data", str7);
                    if (str8 == null) {
                        str8 = "";
                    }
                    jSONObject.put("request_additions", str8);
                    new Pair("order", jSONObject);
                    eCLocalService.LIZIZ("check_params");
                }
                return Unit.INSTANCE;
            }
        });
        LIZJ(str, null, null, ECEventUtilsV2.LIZJ(ECEventUtilsV2.LIZ, "schema", "schema", str2), str3, disposableContext, new InterfaceC623870OSg(context, roomId) { // from class: X.0OSZ
            public final /* synthetic */ String LIZ;

            {
                this.LIZ = roomId;
            }

            @Override // X.InterfaceC623870OSg
            public final <T extends ECApiData> void LIZ(String path, T t2) {
                Intrinsics.checkNotNullParameter(path, "path");
                IronNavigator.LIZ.getClass();
                ECLocalServiceKt.runLocal(new ALambdaS183S1100000_7(path, (String) t2, (Object) 11));
                ECEnterRoomJumpLogUtils.LIZJ(path, null, true);
            }

            @Override // X.InterfaceC623870OSg
            public final void onFailure(String path, Throwable th) {
                Intrinsics.checkNotNullParameter(path, "path");
                IronNavigator ironNavigator = IronNavigator.LIZ;
                String str5 = this.LIZ;
                ironNavigator.getClass();
                IronNavigator.LJ(str5, path, "ec_live_buy", th);
            }
        }, c0oxxLIZ, new Function1<C0OP6, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.iron.navigate.IronNavigator$goToBuyById$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C0OP6 c0op6) throws JSONException {
                C0OXX c0oxxLIZIZ;
                C624810OVw c624810OVw;
                C0ONH c0onhLIZIZ;
                C0A42 c0a42LIZ;
                InterfaceC1702306eo<C624810OVw> interfaceC1702306eoCl1;
                InterfaceC1702306eo<ECLivePerformanceMonitor> interfaceC1702306eoEl1;
                ECLivePerformanceMonitor value;
                C0OP6 c0op62 = c0op6;
                if (c0op62 != null) {
                    Context context2 = context;
                    String str5 = roomId;
                    String str6 = str2;
                    BtmModel btmModel2 = btmModel;
                    C0OXX c0oxx = c0oxxLIZ;
                    IronNavigator.LIZ.getClass();
                    if (context2 == null) {
                        ECEnterRoomJumpLogUtils.LJFF(str5, "ec_live_buy", "context is null.");
                    } else {
                        C0OV6 c0ov6LIZLLL = ControllerCenter.LIZLLL(null, null);
                        C2346411GmK c2346411GmKLJIILLIIL = c0ov6LIZLLL.LJIILLIIL();
                        if (c2346411GmKLJIILLIIL != null && (interfaceC1702306eoEl1 = c2346411GmKLJIILLIIL.el1()) != null && (value = interfaceC1702306eoEl1.getValue()) != null) {
                            value.LJIILIIL("ec_live_buy");
                        }
                        C0OS1 c0os1 = C0OS0.LIZ;
                        if (c2346411GmKLJIILLIIL == null || (interfaceC1702306eoCl1 = c2346411GmKLJIILLIIL.cl1()) == null || (c624810OVw = interfaceC1702306eoCl1.getValue()) == null) {
                            c624810OVw = new C624810OVw();
                        }
                        IPromotionJumpDispatcher iPromotionJumpDispatcherLIZ = C0OS0.LIZ(c624810OVw, null, DefaultPromotionSimpleSku.INSTANCE);
                        if (c0op62.getExtraTransmissibleLogParams() == null) {
                            c0op62.setExtraTransmissibleLogParams(new JSONObject());
                        }
                        JSONObject extraTransmissibleLogParams = c0op62.getExtraTransmissibleLogParams();
                        if (extraTransmissibleLogParams != null) {
                            StringExtensionsKt.putJSONString(extraTransmissibleLogParams, str6);
                        }
                        PromotionParams promotionParamsLIZ = IronNavigator.LIZ(c0ov6LIZLLL, context2, StringExtensionsKt.toJSONObjectOrNull(str6), c0op62);
                        if (c0oxx != null) {
                            c0oxx.LJI = promotionParamsLIZ;
                        }
                        if (ECLiveABUtils.INSTANCE.getEC_LIVE_LIST_USE_PROMOTION_V2()) {
                            C0OP6 c0op63 = promotionParamsLIZ.a;
                            Intrinsics.checkNotNull(c0op63, "null cannot be cast to non-null type com.bytedance.android.ec.model.promotion.ECUIPromotionV2");
                            C0OOL purchase = ((ECUIPromotionV2) c0op63).getPurchase();
                            if (purchase != null && (c0onhLIZIZ = purchase.LIZIZ()) != null && (c0a42LIZ = c0onhLIZIZ.LIZ()) != null) {
                                iPromotionJumpDispatcherLIZ.LIZIZ(0, 0, -1, context2, btmModel2, null, promotionParamsLIZ, c0a42LIZ, null, c0oxx, 1, "button");
                            }
                        } else {
                            iPromotionJumpDispatcherLIZ.LJII(context2, "button", promotionParamsLIZ, btmModel2, c0oxx, null, null);
                        }
                        ECEnterRoomJumpLogUtils.LIZIZ(str5, "ec_live_buy");
                    }
                } else {
                    C0OXX c0oxx2 = c0oxxLIZ;
                    String str7 = roomId;
                    if (c0oxx2 != null && (c0oxxLIZIZ = c0oxx2.LIZIZ("open_buy_now", "promotion_model_null", false, null, null, null)) != null) {
                        c0oxxLIZIZ.LIZLLL(false);
                    }
                    ECEnterRoomJumpLogUtils.LJFF(str7, "ec_live_buy", "promotion model is null.");
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZJ(final String str, final String str2, String str3, String str4, String str5, C624810OVw c624810OVw, final InterfaceC623870OSg interfaceC623870OSg, final C0OXX c0oxx, final Function1 function1) {
        List listListOf;
        InterfaceC1702306eo<ECLivePerformanceMonitor> interfaceC1702306eoEl1;
        ECLivePerformanceMonitor value;
        String str6;
        List listListOf2 = null;
        C0OV6 c0ov6LIZLLL = ControllerCenter.LIZLLL(null, null);
        C2346411GmK c2346411GmKLJIILLIIL = ControllerCenter.LIZLLL(null, null).LJIILLIIL();
        if (c2346411GmKLJIILLIIL != null && (interfaceC1702306eoEl1 = c2346411GmKLJIILLIIL.el1()) != null && (value = interfaceC1702306eoEl1.getValue()) != null && (str6 = value.LJIILLIIL) != null && !value.LIZIZ) {
            CommerceMonitorManager.INSTANCE.startMetricDurationMonitor(str6, MetricNames.GET_API_DURATION, null);
        }
        final boolean ec_live_list_use_promotion_v2 = ECLiveABUtils.INSTANCE.getEC_LIVE_LIST_USE_PROMOTION_V2();
        if (str != null) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C1490130ols(null, str, str3, 1));
        } else {
            listListOf = null;
        }
        if (str2 != null) {
            listListOf2 = CollectionsKt__CollectionsJVMKt.listOf(new C1490130ols(str2, null, str3, 2));
        }
        if (c0oxx != null) {
            c0oxx.LIZIZ("req_get", null, true, MapsKt__MapsKt.mapOf(TuplesKt.to("use_promotion_v2", String.valueOf(ec_live_list_use_promotion_v2)), TuplesKt.to("promotion_id", str), TuplesKt.to("product_id", str2), TuplesKt.to("sku_id", str3)), null, null);
        }
        String strLJJJJI = c0ov6LIZLLL.LJJJJI();
        String strLJJJJIZL = c0ov6LIZLLL.LJJJJIZL();
        String strLJJJJJL = c0ov6LIZLLL.LJJJJJL();
        String strLJJIIZI = c0ov6LIZLLL.LJJIIZI();
        String strLJJJJJL2 = c0ov6LIZLLL.LJJJJJL();
        if (listListOf != null) {
            listListOf2 = listListOf;
        }
        Disposable disposableSubscribe = C0OY9.LJIIIIZZ(31, 73, strLJJJJI, strLJJJJIZL, strLJJJJJL, strLJJIIZI, strLJJJJJL2, str4, str5, null, listListOf2, null, ec_live_list_use_promotion_v2).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) new Function1<C0OQA, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.iron.navigate.IronNavigator$getCurrentPromotionById$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C0OQA r8) {
                /*
                    r7 = this;
                    X.0OQA r8 = (X.C0OQA) r8
                    X.0OQx r0 = r2
                    if (r0 == 0) goto Ld2
                    java.lang.String r1 = "req_get_success"
                    r2 = 0
                    java.lang.String r5 = r8.LIZ()
                    r3 = 1
                    r4 = r2
                    r6 = r2
                    r0.LIZIZ(r1, r2, r3, r4, r5, r6)
                L13:
                    int r0 = r8.statusCode
                    if (r0 != 0) goto L70
                    boolean r0 = r3
                    r2 = 0
                    if (r0 == 0) goto L81
                    java.util.Map r1 = r8.LJ()
                    if (r1 == 0) goto L2c
                    java.lang.String r0 = r4
                    java.lang.Object r4 = r1.get(r0)
                    X.0OPG r4 = (X.C0OPG) r4
                    if (r4 != 0) goto L3c
                L2c:
                    java.util.Map r1 = r8.LIZJ()
                    if (r1 == 0) goto L70
                    java.lang.String r0 = r5
                    java.lang.Object r4 = r1.get(r0)
                    X.0OPG r4 = (X.C0OPG) r4
                    if (r4 == 0) goto L70
                L3c:
                    kotlin.jvm.functions.Function1<X.0OP6, kotlin.Unit> r3 = r7
                    X.0OV6 r0 = com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter.LIZLLL(r2, r2)
                    X.1GmK r0 = r0.LJIILLIIL()
                    if (r0 == 0) goto L65
                    X.06eo r0 = r0.el1()
                    if (r0 == 0) goto L65
                    java.lang.Object r0 = r0.getValue()
                    com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor r0 = (com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor) r0
                    if (r0 == 0) goto L65
                    java.lang.String r2 = r0.LJIILLIIL
                    if (r2 == 0) goto L65
                    boolean r0 = r0.LIZIZ
                    if (r0 != 0) goto L65
                    com.bytedance.android.ec.core.monitor.CommerceMonitorManager r1 = com.bytedance.android.ec.core.monitor.CommerceMonitorManager.INSTANCE
                    com.bytedance.android.ec.core.monitor.MetricNames r0 = com.bytedance.android.ec.core.monitor.MetricNames.GET_API_DURATION
                    r1.stopMetricDurationMonitor(r2, r0)
                L65:
                    java.lang.String r0 = r8.LIZ()
                    com.bytedance.android.ec.model.promotion.ECUIPromotionV2 r0 = X.C0OP9.LIZ(r4, r0)
                    r3.invoke(r0)
                L70:
                    X.0OSg r2 = r6
                    if (r2 == 0) goto L7e
                    java.lang.String r1 = X.C0OYD.LJIIJ
                    java.lang.String r0 = "URL_LIVE_PROMOTION_LIST_PAGE_GET"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    r2.LIZ(r1, r8)
                L7e:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L81:
                    java.util.Map r1 = r8.LIZLLL()
                    if (r1 == 0) goto L91
                    java.lang.String r0 = r4
                    java.lang.Object r4 = r1.get(r0)
                    com.bytedance.android.ec.model.response.ECPromotion r4 = (com.bytedance.android.ec.model.response.ECPromotion) r4
                    if (r4 != 0) goto La1
                L91:
                    java.util.Map r1 = r8.LIZIZ()
                    if (r1 == 0) goto L70
                    java.lang.String r0 = r5
                    java.lang.Object r4 = r1.get(r0)
                    com.bytedance.android.ec.model.response.ECPromotion r4 = (com.bytedance.android.ec.model.response.ECPromotion) r4
                    if (r4 == 0) goto L70
                La1:
                    kotlin.jvm.functions.Function1<X.0OP6, kotlin.Unit> r3 = r7
                    X.0OV6 r0 = com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter.LIZLLL(r2, r2)
                    X.1GmK r0 = r0.LJIILLIIL()
                    if (r0 == 0) goto Lca
                    X.06eo r0 = r0.el1()
                    if (r0 == 0) goto Lca
                    java.lang.Object r0 = r0.getValue()
                    com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor r0 = (com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor) r0
                    if (r0 == 0) goto Lca
                    java.lang.String r2 = r0.LJIILLIIL
                    if (r2 == 0) goto Lca
                    boolean r0 = r0.LIZIZ
                    if (r0 != 0) goto Lca
                    com.bytedance.android.ec.core.monitor.CommerceMonitorManager r1 = com.bytedance.android.ec.core.monitor.CommerceMonitorManager.INSTANCE
                    com.bytedance.android.ec.core.monitor.MetricNames r0 = com.bytedance.android.ec.core.monitor.MetricNames.GET_API_DURATION
                    r1.stopMetricDurationMonitor(r2, r0)
                Lca:
                    com.bytedance.android.ec.model.promotion.ECUIPromotion r0 = X.C0OP7.LIZLLL(r4)
                    r3.invoke(r0)
                    goto L70
                Ld2:
                    if (r8 == 0) goto L70
                    goto L13
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.navigate.IronNavigator$getCurrentPromotionById$1.invoke(java.lang.Object):java.lang.Object");
            }
        }, 18), new AConsumerS101S0100000_14((Function1) new ALambdaS487S0200000_14(c0oxx, interfaceC623870OSg, 12), 18));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C623660ORl.LIZ(disposableSubscribe, c624810OVw);
    }

    @JvmStatic
    public static final void LJFF(final Context context, final String str, final String str2, final String str3, final String str4, final JSONObject jSONObject, final JSONObject jSONObject2, final String str5, BtmModel btmModel, C624810OVw disposableContext) {
        String strTakeIfNotEmpty;
        String strOptString;
        C0OXX c0oxxLIZIZ;
        Intrinsics.checkNotNullParameter(btmModel, "btmModel");
        Intrinsics.checkNotNullParameter(disposableContext, "disposableContext");
        boolean z = EntryController.T1;
        C0OXX c0oxxLIZ = ControllerCenter.LJ(str, null).LJJJJ().LIZ("livesdk_enter_room", null);
        LIZ.getClass();
        ECLocalServiceKt.runLocal(new Function0<Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.iron.navigate.IronNavigator$checkParamsForPDP$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
                if (eCLocalService != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    String str6 = str2;
                    String str7 = str3;
                    String str8 = str4;
                    JSONObject jSONObject4 = jSONObject;
                    JSONObject jSONObject5 = jSONObject2;
                    String str9 = str5;
                    if (str6 == null) {
                        str6 = "";
                    }
                    jSONObject3.put("promotion_id", str6);
                    if (str7 == null) {
                        str7 = "";
                    }
                    jSONObject3.put("product_id", str7);
                    if (str8 == null) {
                        str8 = "";
                    }
                    jSONObject3.put("sku_id", str8);
                    if (jSONObject4 == null) {
                        jSONObject4 = new JSONObject();
                    }
                    jSONObject3.put("track_params", jSONObject4);
                    if (jSONObject5 == null) {
                        jSONObject5 = new JSONObject();
                    }
                    jSONObject3.put("pass_through_data", jSONObject5);
                    if (str9 == null) {
                        str9 = "";
                    }
                    jSONObject3.put("request_additions", str9);
                    new Pair("pdp", jSONObject3);
                    eCLocalService.LIZIZ("check_params");
                }
                return Unit.INSTANCE;
            }
        });
        if (str2 == null && str3 == null) {
            ECEnterRoomJumpLogUtils.LJFF(str, "ec_live_detail", "no promotion_id or product_id parameter is passed.");
            if (c0oxxLIZ != null && (c0oxxLIZIZ = c0oxxLIZ.LIZIZ("open_product_detail", "promotion_id_is_null", false, null, null, null)) != null) {
                c0oxxLIZIZ.LIZLLL(false);
                return;
            }
            return;
        }
        if (jSONObject2 == null || (strOptString = jSONObject2.optString("ecom_entrance_form")) == null || (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(strOptString)) == null) {
            strTakeIfNotEmpty = "live_auto";
        }
        ECEventUtilsV2.LIZ.getClass();
        LIZJ(str2, str3, str4, ECEventUtilsV2.LJ(strTakeIfNotEmpty), str5, disposableContext, new InterfaceC623870OSg(context, str) { // from class: X.0OSY
            public final /* synthetic */ String LIZ;

            {
                this.LIZ = str;
            }

            @Override // X.InterfaceC623870OSg
            public final <T extends ECApiData> void LIZ(String path, T t2) {
                Intrinsics.checkNotNullParameter(path, "path");
                IronNavigator.LIZ.getClass();
                ECLocalServiceKt.runLocal(new ALambdaS183S1100000_7(path, (String) t2, (Object) 11));
                ECEnterRoomJumpLogUtils.LIZJ(path, null, true);
            }

            @Override // X.InterfaceC623870OSg
            public final void onFailure(String path, Throwable th) {
                Intrinsics.checkNotNullParameter(path, "path");
                IronNavigator ironNavigator = IronNavigator.LIZ;
                String str6 = this.LIZ;
                ironNavigator.getClass();
                IronNavigator.LJ(str6, path, "ec_live_detail", th);
            }
        }, c0oxxLIZ, new ALambdaS7S1500000_14(context, str, jSONObject, jSONObject2, btmModel, c0oxxLIZ, 2));
    }
}
