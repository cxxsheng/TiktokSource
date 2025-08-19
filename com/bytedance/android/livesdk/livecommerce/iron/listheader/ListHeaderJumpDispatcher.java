package com.bytedance.android.livesdk.livecommerce.iron.listheader;

import X.C0OAI;
import X.C0OJ6;
import X.C0OP7;
import X.C0OWG;
import X.C2219541BnB;
import X.C2344151Gig;
import X.C2344881Gjr;
import X.C620250OEi;
import X.C621340OIn;
import X.C621730OKa;
import X.C622090OLk;
import X.C622130OLo;
import X.C624970OWm;
import X.RunnableC621400OIt;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.FloatExtra;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerMarketingService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.core.utils.ECUrlBuilder;
import com.bytedance.android.ec.core.utils.LoginUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.android.livesdk.livecommerce.event.ECEventUtilsV2;
import com.bytedance.android.livesdk.livecommerce.iron.listheader.entry.IronListHeaderEntryView;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionEntry;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController;
import com.bytedance.android.livesdk.livecommerce.room.coupon.ReferralCoupon;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.shopping.ligo.container.event.LiveLigoListJumpToOtherPageEventData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS84S1300000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ListHeaderJumpDispatcher {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(String str, Context context, BtmModel btmModel, Map params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        LoginUtil.INSTANCE.checkLogin(context, "list_card_clickshopstore", new ALambdaS84S1300000_14(str, (String) context, (Context) btmModel, (BtmModel) params, (Map<String, String>) 4));
    }

    public static void LIZIZ(final Context context, final Map params, View view, final String str, final List list, final BtmModel btmModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(view, "view");
        LoginUtil.INSTANCE.checkLogin(context, "list_card_clickshopstore", new Function0<Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.iron.listheader.ListHeaderJumpDispatcher$dispatchShopInfoDetail$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                IECUserTrackerMarketingService marketingService;
                ECSdk eCSdk = ECSdk.INSTANCE;
                IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) eCSdk.getService(IECUserTrackerService.class);
                if (iECUserTrackerService != null && (marketingService = iECUserTrackerService.getMarketingService()) != null) {
                    marketingService.postAction("live_click_flagship_shop_entrance", PostActionType.DO, "live");
                }
                String str2 = str;
                if (str2 != null) {
                    Context context2 = context;
                    Map<String, String> map = params;
                    BtmModel btmModel2 = btmModel;
                    List<Integer> list2 = list;
                    ECUrlBuilder eCUrlBuilder = new ECUrlBuilder(str2);
                    HashMap<String, String> mapLJIIIIZZ = C622130OLo.LJIIIIZZ();
                    Intrinsics.checkNotNullExpressionValue(mapLJIIIIZZ, "getEventGeneralParams(...)");
                    String strLJFF = C622130OLo.LJFF();
                    eCUrlBuilder.addParam("store_source_page", strLJFF);
                    eCUrlBuilder.addParam("store_source_method", C622130OLo.LJI());
                    eCUrlBuilder.addParam("pre_room_id", mapLJIIIIZZ.get("room_id"));
                    JSONObject jSONObject = new JSONObject();
                    String strLJIILIIL = C622130OLo.LJIILIIL();
                    if (strLJIILIIL != null) {
                        jSONObject.put("request_id", strLJIILIIL);
                    }
                    jSONObject.put("chnid", strLJFF);
                    ECEventUtilsV2 eCEventUtilsV2 = ECEventUtilsV2.LIZ;
                    Map<String, String> mapLJJJJLL = C2344151Gig.LIZJ(null, map.get("room_id")).LJJJJLL();
                    eCEventUtilsV2.getClass();
                    jSONObject.put("live_guide_store", ECEventUtilsV2.LIZLLL(mapLJJJJLL));
                    eCUrlBuilder.addParam("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    eCSdk.getService(IAdapterService.class, new ALambdaS898S0100000_14(context2, 57));
                    C621730OKa.LIZ(context2, C2344151Gig.LIZJ(null, map.get("room_id")).LJJJJJL(), C2344151Gig.LIZJ(null, map.get("room_id")).LJJIIZI(), BtmUtilsKt.LIZIZ(eCUrlBuilder.toString(), btmModel2), null, list2, null, null, null, 448);
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, com.bytedance.android.btm.api.model.BtmModel] */
    public static void LIZ(final Context context, final C0OJ6 c0oj6, final ECPromotionEntry eCPromotionEntry, final IronListHeaderEntryView ironListHeaderEntryView, final Map map, final boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        if (eCPromotionEntry == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("list_card_click");
        sb.append(eCPromotionEntry.getTrackName());
        String strRelease = StringBuilderCache.release(sb);
        if (map == null || (str = (String) map.get("btm_page_id")) == null) {
            str = "";
        }
        final PageFinder pageFinderVia = PageFinder.via(str);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = BtmUtilsKt.LIZLLL(pageFinderVia, "a1.b0715.c9204.d838700");
        LoginUtil.INSTANCE.checkLogin(context, strRelease, new Function0<Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.iron.listheader.ListHeaderJumpDispatcher$dispatchEntryJump$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                final Context context2 = context;
                boolean z2 = z;
                final Ref.ObjectRef<BtmModel> objectRef2 = objectRef;
                final PageFinder pageFinder = pageFinderVia;
                final ECPromotionEntry eCPromotionEntry2 = eCPromotionEntry;
                final C0OJ6 c0oj62 = c0oj6;
                final IronListHeaderEntryView ironListHeaderEntryView2 = ironListHeaderEntryView;
                final Map<String, String> map2 = map;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.iron.listheader.ListHeaderJumpDispatcher$dispatchEntryJump$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Type inference failed for: r0v105, types: [T, com.bytedance.android.btm.api.model.BtmModel] */
                    /* JADX WARN: Type inference failed for: r0v128, types: [T, com.bytedance.android.btm.api.model.BtmModel] */
                    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.bytedance.android.btm.api.model.BtmModel] */
                    /* JADX WARN: Type inference failed for: r0v22, types: [T, com.bytedance.android.btm.api.model.BtmModel] */
                    /* JADX WARN: Type inference failed for: r0v30, types: [T, com.bytedance.android.btm.api.model.BtmModel] */
                    /* JADX WARN: Type inference failed for: r0v85, types: [T, com.bytedance.android.btm.api.model.BtmModel] */
                    /* JADX WARN: Type inference failed for: r0v93, types: [T, com.bytedance.android.btm.api.model.BtmModel] */
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                        String strLJ;
                        Integer intOrNull;
                        String queryParameter;
                        IAdapterService iAdapterService;
                        String url;
                        C622090OLk c622090OLk;
                        IVideoFloatWindowAdapter liveWindowService;
                        String str2;
                        String str3;
                        String str4;
                        String str5;
                        String str6;
                        String str7;
                        C622090OLk c622090OLk2;
                        C2219541BnB<?> c2219541BnB;
                        boolean z3 = EntryController.T1;
                        String strLIZIZ = null;
                        EntryController entryControllerLJ = ControllerCenter.LJ(null, null);
                        objectRef2.element = BtmUtilsKt.LIZLLL(pageFinder, "a1.b0715.c9204.d6819");
                        int type = eCPromotionEntry2.getType();
                        String str8 = "";
                        if (type != 1) {
                            if (type != 2) {
                                if (type != 3) {
                                    if (type != 4) {
                                        if (type != 7) {
                                            if (type != 8) {
                                                if (type != 9) {
                                                    if (type != 14) {
                                                        if (Intrinsics.areEqual(eCPromotionEntry2.getShowSmallWindow(), Boolean.TRUE)) {
                                                            ECSdk.INSTANCE.getService(IAdapterService.class, new ALambdaS898S0100000_14(context2, 56));
                                                        }
                                                        if (eCPromotionEntry2.getType() == 6) {
                                                            objectRef2.element = BtmUtilsKt.LIZLLL(pageFinder, "a1.b0715.c9204.d5954");
                                                        }
                                                        Context context3 = context2;
                                                        String url2 = eCPromotionEntry2.getUrl();
                                                        if (url2 != null) {
                                                            strLIZIZ = BtmUtilsKt.LIZIZ(url2, objectRef2.element);
                                                        }
                                                        C0OP7.LJIIJJI(context3, strLIZIZ);
                                                    } else {
                                                        objectRef2.element = BtmUtilsKt.LIZLLL(pageFinder, "a1.b0715.c9204.d70073");
                                                        String url3 = eCPromotionEntry2.getUrl();
                                                        if (url3 != null) {
                                                            Context context4 = context2;
                                                            Map<String, String> map3 = map2;
                                                            Ref.ObjectRef<BtmModel> objectRef3 = objectRef2;
                                                            C0OJ6 c0oj63 = c0oj62;
                                                            ECRouterService eCRouterService = ECRouterService.INSTANCE;
                                                            if (map3 != null) {
                                                                str2 = map3.get("anchor_id");
                                                                str3 = map3.get("room_id");
                                                                map3.get("room_unique_key");
                                                                str4 = map3.get("live_list_channel");
                                                                str5 = map3.get("author_sell_score");
                                                                str6 = map3.get("entrance_info");
                                                                str7 = map3.get("promotion_live_list_config");
                                                            } else {
                                                                str2 = null;
                                                                str3 = null;
                                                                str4 = null;
                                                                str5 = null;
                                                                str6 = null;
                                                                str7 = null;
                                                            }
                                                            eCRouterService.openSchema(context4, BtmUtilsKt.LIZIZ(C621340OIn.LIZ(url3, str2, str3, str4, str5, str6, str7), objectRef3.element));
                                                            if (c0oj63 != null && (c622090OLk2 = c0oj63.f) != null && (c2219541BnB = c622090OLk2.h) != null) {
                                                                c2219541BnB.sendEvent(new C2344881Gjr(new LiveLigoListJumpToOtherPageEventData("search", null)));
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    objectRef2.element = BtmUtilsKt.LIZLLL(pageFinder, "a1.b0715.c9204.d22364");
                                                    IAdapterService iAdapterService2 = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
                                                    if (iAdapterService2 != null && (liveWindowService = iAdapterService2.getLiveWindowService()) != null) {
                                                        Activity activity = PluginHelper.getActivity(context2);
                                                        FloatExtra floatExtra = new FloatExtra();
                                                        floatExtra.setRequestPage("ecom_consulting");
                                                        liveWindowService.startShowFloatInNextLifecycle(activity, floatExtra);
                                                    }
                                                    Context context5 = context2;
                                                    String url4 = eCPromotionEntry2.getUrl();
                                                    if (url4 != null) {
                                                        strLIZIZ = BtmUtilsKt.LIZIZ(url4, objectRef2.element);
                                                    }
                                                    C0OP7.LJIIJJI(context5, strLIZIZ);
                                                }
                                            } else {
                                                objectRef2.element = BtmUtilsKt.LIZLLL(pageFinder, "a1.b0715.c9204.d052621");
                                                String url5 = eCPromotionEntry2.getUrl();
                                                if (url5 != null) {
                                                    ECLiveHybridUtil.LIZLLL(context2, BtmUtilsKt.LIZIZ(url5, objectRef2.element), null, false, false);
                                                }
                                            }
                                        } else {
                                            try {
                                                IronListHeaderEntryView ironListHeaderEntryView3 = ironListHeaderEntryView2;
                                                if (ironListHeaderEntryView3 != null) {
                                                    ECPromotionEntry eCPromotionEntry3 = eCPromotionEntry2;
                                                    C0OJ6 c0oj64 = c0oj62;
                                                    int measuredWidth = (int) ((ironListHeaderEntryView3.getMeasuredWidth() / 2) + UtilityKotlinExtentionsKt.LIZIZ(8));
                                                    int measuredWidth2 = (int) ((ironListHeaderEntryView3.getMeasuredWidth() / 2) + UtilityKotlinExtentionsKt.LIZIZ(8));
                                                    C0OAI popupWindow = ironListHeaderEntryView3.getPopupWindow();
                                                    if (popupWindow != null) {
                                                        popupWindow.LJFF(measuredWidth, -measuredWidth2, ironListHeaderEntryView3);
                                                    }
                                                    List<ECPromotionEntry> subEntries = eCPromotionEntry3.getSubEntries();
                                                    if (subEntries != null) {
                                                        for (ECPromotionEntry eCPromotionEntry4 : subEntries) {
                                                            int type2 = eCPromotionEntry4.getType();
                                                            String trackName = eCPromotionEntry4.getTrackName();
                                                            if (trackName == null) {
                                                                trackName = "";
                                                            }
                                                            Map<String, String> trackParams = eCPromotionEntry4.getTrackParams();
                                                            if (c0oj64 != null) {
                                                                c622090OLk = c0oj64.f;
                                                            } else {
                                                                c622090OLk = null;
                                                            }
                                                            AsyncTaskKt.asyncEventWithoutLibra("list_entry_show_event", new RunnableC621400OIt(type2, trackName, c622090OLk, trackParams));
                                                        }
                                                    }
                                                }
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.lis7.ListHeaderJumpDispatcher$dispatchEntryJump$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                                ECExceptionMonitor.ensureNotReachHere(e);
                                            }
                                        }
                                    } else {
                                        try {
                                            ECPromotionEntry eCPromotionEntry5 = eCPromotionEntry2;
                                            if (eCPromotionEntry5 != null) {
                                                url = eCPromotionEntry5.getUrl();
                                            } else {
                                                url = null;
                                            }
                                            String queryParameter2 = Uri.parse(url).getQueryParameter("item_id");
                                            if (queryParameter2 != null) {
                                                str8 = queryParameter2;
                                            }
                                        } catch (Exception e2) {
                                            CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.ir.lis7.ListHeaderJumpDispatcher$dispatchEntryJump$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                            ECExceptionMonitor.ensureNotReachHere(e2);
                                        }
                                        Context context6 = context2;
                                        String url6 = eCPromotionEntry2.getUrl();
                                        if (context6 != null && url6 != null && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null) {
                                            Uri uri = Uri.parse(ReferralCoupon.LIZ(ControllerCenter.LIZLLL(null, null).LJJJJZ(), url6, str8, "live_list_card").toString());
                                            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                                            IAdapterService.DefaultImpls.handleSchemaWithLive$default(iAdapterService, context6, uri, false, null, 12, null);
                                        }
                                    }
                                } else {
                                    objectRef2.element = BtmUtilsKt.LIZLLL(pageFinder, "a1.b0715.c9204.d5770");
                                    String url7 = eCPromotionEntry2.getUrl();
                                    if (C620250OEi.LIZ(url7) && (queryParameter = Uri.parse(url7).getQueryParameter("cart_height_percent")) != null) {
                                        intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter);
                                    } else {
                                        intOrNull = null;
                                    }
                                    if (ECSettingKeys.INSTANCE.getEC_CART_HALF_PANEL_ADAPT_LIVE() && intOrNull != null && new IntRange(1, 99).contains(intOrNull.intValue())) {
                                        Context context7 = context2;
                                        String url8 = eCPromotionEntry2.getUrl();
                                        if (url8 != null) {
                                            strLIZIZ = BtmUtilsKt.LIZIZ(url8, objectRef2.element);
                                        }
                                        C0OP7.LJIIJJI(context7, strLIZIZ);
                                    } else {
                                        ECSdk.INSTANCE.getService(IAdapterService.class, new ALambdaS898S0100000_14(context2, 55));
                                        Context context8 = context2;
                                        String url9 = eCPromotionEntry2.getUrl();
                                        if (url9 != null) {
                                            strLIZIZ = BtmUtilsKt.LIZIZ(url9, objectRef2.element);
                                        }
                                        C0OP7.LJIIJJI(context8, strLIZIZ);
                                    }
                                }
                            } else {
                                if (!Intrinsics.areEqual(eCPromotionEntry2.getShowSmallWindow(), Boolean.FALSE)) {
                                    ECSdk.INSTANCE.getService(IAdapterService.class, new ALambdaS898S0100000_14(context2, 54));
                                }
                                objectRef2.element = BtmUtilsKt.LIZLLL(pageFinder, "a1.b0715.c9204.d1198");
                                C0OJ6 c0oj65 = c0oj62;
                                if (c0oj65 != null) {
                                    String url10 = eCPromotionEntry2.getUrl();
                                    String schemaParamsType = eCPromotionEntry2.getSchemaParamsType();
                                    BtmModel btmModel = objectRef2.element;
                                    Function3<? super String, ? super String, ? super BtmModel, Unit> function3 = c0oj65.e;
                                    if (function3 != null) {
                                        function3.invoke(url10, schemaParamsType, btmModel);
                                    }
                                }
                            }
                        } else {
                            entryControllerLJ.LJLLI("live_ad", "click_consult", "", new JSONObject());
                            C0OWG c0owgLJJJJJL = PromotionListController.LJJJJJL();
                            if (c0owgLJJJJJL != null) {
                                strLJ = C622130OLo.LJIIL(c0owgLJJJJJL.gS(), "replay_popup_card", C622130OLo.LIZ);
                            } else {
                                strLJ = C622130OLo.LJ("replay_popup_card");
                            }
                            String strLIZ = C622130OLo.LIZ(eCPromotionEntry2.getUrl(), "entrance_info", StringExtensionsKt.putJSONValue(Uri.decode(strLJ), MapsKt__MapsJVMKt.mapOf(new Pair("ecom_group_type", "live"))));
                            Context context9 = context2;
                            if (strLIZ != null) {
                                strLIZIZ = BtmUtilsKt.LIZIZ(strLIZ, objectRef2.element);
                            }
                            C0OP7.LJIIJJI(context9, strLIZIZ);
                        }
                        return Unit.INSTANCE;
                    }
                };
                if (z2) {
                    C624970OWm.LIZIZ().checkLawHint(context2, 10L, new ALambdaS939S0100000_2(function0, (Function0<Unit>) 11));
                } else {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            }
        });
    }
}
