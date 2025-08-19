package com.bytedance.android.shopping.slice.action;

import X.C02UQ;
import X.C0D0O;
import X.C0D10;
import X.C0D11;
import X.C0D1C;
import X.C2399551Ipq;
import X.C330710Cr4;
import X.C336370D0m;
import X.C336420D0r;
import X.C336480D0x;
import X.C337620D5h;
import X.C5804027z;
import X.InterfaceC335580Cyv;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.common.api.entranceinfo.IEntranceInfoService;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.buynow.BuyNowPrefetchPitayaJudger;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.core.monitor.param.ECParamTracker;
import com.bytedance.android.ec.core.monitor.param.ECParamTrackerCenter;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.core.utils.ThreadUtilKt;
import com.bytedance.android.ec.model.BuyNowMonitorContext;
import com.bytedance.android.ec.model.ECAdInfo;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.CheckParamResult;
import com.bytedance.android.ecom.arch.slice.action.CommonActionHandler;
import com.bytedance.android.ecom.arch.slice.action.ExecuteContext;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.data.api.ChainPoint;
import com.bytedance.android.shopping.data.api.IChainMonitor;
import com.bytedance.android.shopping.data.api.IECBuyNowService;
import com.bytedance.android.shopping.data.api.IECSkuYataService;
import com.bytedance.android.shopping.utils.PdpSchemaSkuEventCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.utils.UriParserKt;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS5S0600000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SchemaUltimateBuyActionHandler extends CommonActionHandler<C336420D0r> implements ByteXGenericLifecycleObserver {
    public final AnchorV4VM a;
    public final boolean b;
    public final CompositeDisposable c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.c.clear();
        BuyNowPrefetchPitayaJudger.LIZ.put("pdp", null);
    }

    public SchemaUltimateBuyActionHandler(AnchorV4VM anchorV4VM, boolean z) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.a = anchorV4VM;
        this.b = z;
        LifecycleOwner lifecycleOwner = anchorV4VM.C2;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        this.c = new CompositeDisposable();
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final CheckParamResult<C336420D0r> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
        Intrinsics.checkNotNullParameter(action, "action");
        return CheckParamResult.Companion.normalResult(C0D10.LIZ(map));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.ec.model.order.IOrderSchema LIZ(java.lang.String r7, X.C336420D0r r8, com.bytedance.android.ecom.arch.slice.action.ActionUIContext r9) {
        /*
            r6 = this;
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.common.api.IECCommonService> r0 = com.bytedance.android.ec.common.api.IECCommonService.class
            java.lang.Object r4 = r1.getService(r0)
            com.bytedance.android.ec.common.api.IECCommonService r4 = (com.bytedance.android.ec.common.api.IECCommonService) r4
            r2 = 0
            if (r4 == 0) goto L48
            com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene r3 = new com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene
            java.lang.String r1 = "sku"
            java.lang.String r0 = "orderUrl"
            r3.<init>(r1, r0)
            com.bytedance.android.ec.model.order.IOrderSchema r5 = r4.convertToOrderSchema(r7, r3)
        L1a:
            if (r8 == 0) goto L4a
            java.util.Map r0 = r8.LIZLLL()
            if (r0 == 0) goto L4a
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r3 = r0.iterator()
        L2a:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L4a
            java.lang.Object r0 = r3.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            if (r5 == 0) goto L2a
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            r5.replaceOrAppendParam(r1, r0)
            goto L2a
        L48:
            r5 = r2
            goto L1a
        L4a:
            java.lang.String r0 = X.C336400D0p.LIZ
            com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r0 = r6.a
            X.C336400D0p.LIZ(r5, r0)
            if (r5 == 0) goto L91
            if (r9 == 0) goto L96
            android.view.View r1 = r9.getView()
        L59:
            if (r8 == 0) goto L92
            X.0Cr4 r0 = r8.LIZ()
            if (r0 == 0) goto L92
            java.lang.String r4 = r0.LIZIZ()
        L65:
            X.0Cr4 r0 = r8.LIZ()
            if (r0 == 0) goto L6f
            java.util.Map r2 = r0.LIZ()
        L6f:
            if (r4 == 0) goto L91
            com.bytedance.android.bcm.api.model.BcmParams$Companion r0 = com.bytedance.android.bcm.api.model.BcmParams.Companion
            com.bytedance.android.bcm.api.model.BcmParams r3 = r0.fromMap(r2)
            com.bytedance.android.btm.api.BtmSDK r2 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            com.bytedance.android.btm.api.model.PageFinder r1 = com.bytedance.android.btm.api.model.PageFinder.via(r1)
            java.lang.String r0 = "via(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = r2.createJumpSourceBtmToken(r4, r1, r3)
            java.lang.String r1 = com.bytedance.android.ec.core.utils.StringUtilsKt.takeIfNotEmpty(r0)
            if (r1 == 0) goto L91
            java.lang.String r0 = "source_btm_token"
            r5.replaceOrAppendParam(r0, r1)
        L91:
            return r5
        L92:
            r4 = r2
            if (r8 == 0) goto L6f
            goto L65
        L96:
            r1 = r2
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.slice.action.SchemaUltimateBuyActionHandler.LIZ(java.lang.String, X.0D0r, com.bytedance.android.ecom.arch.slice.action.ActionUIContext):com.bytedance.android.ec.model.order.IOrderSchema");
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final void onHandle(ActionContext actionContext, SlcCommonAction action, C336420D0r c336420D0r, ActionUIContext actionUIContext) {
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final void onHandle(ActionContext actionContext, SlcCommonAction action, C336420D0r c336420D0r, ActionUIContext actionUIContext, ExecuteContext executeContext) throws JSONException {
        IECBuyNowService buyNowService;
        String strLIZJ;
        IECBuyNowService buyNowService2;
        IChainMonitor currentChainMonitor;
        C336480D0x schemaUnion;
        Context context;
        View view;
        C336420D0r c336420D0r2 = c336420D0r;
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        Intrinsics.checkNotNullParameter(action, "action");
        if (c336420D0r2 != null && c336420D0r2.LJFF()) {
            if (this.b) {
                ThreadUtilKt.LIZIZ(new ALambdaS5S0600000_7(this, actionContext, action, c336420D0r2, actionUIContext, executeContext, 2));
                return;
            }
            ECSdk eCSdk = ECSdk.INSTANCE;
            IEShoppingService iEShoppingService = (IEShoppingService) eCSdk.getService(IEShoppingService.class);
            if (iEShoppingService != null) {
                buyNowService = iEShoppingService.getBuyNowService();
            } else {
                buyNowService = null;
            }
            if (buyNowService != null) {
                IChainMonitor currentChainMonitor2 = buyNowService.getCurrentChainMonitor();
                if (currentChainMonitor2 == null) {
                    if (actionUIContext != null && (view = actionUIContext.getView()) != null) {
                        context = view.getContext();
                    } else {
                        context = null;
                    }
                    currentChainMonitor2 = buyNowService.createChainMonitor(new BuyNowMonitorContext(context, "SchemaUltimateBuyActionHandler", System.currentTimeMillis()));
                    if (currentChainMonitor2 != null) {
                        IChainMonitor.DefaultImpls.addPoint$default(currentChainMonitor2, ChainPoint.PAGE_INIT, null, 2, null);
                        IChainMonitor.DefaultImpls.addPoint$default(currentChainMonitor2, ChainPoint.PAGE_START, null, 2, null);
                        IChainMonitor.DefaultImpls.addPoint$default(currentChainMonitor2, ChainPoint.CREATE_SCHEMA_START, null, 2, null);
                    }
                } else {
                    IChainMonitor.DefaultImpls.addPoint$default(currentChainMonitor2, ChainPoint.PAGE_START, null, 2, null);
                    IChainMonitor.DefaultImpls.addPoint$default(currentChainMonitor2, ChainPoint.CREATE_SCHEMA_START, null, 2, null);
                }
            }
            CommonMeta commonMetaBl1 = this.a.bl1();
            if (commonMetaBl1 != null && (schemaUnion = commonMetaBl1.getSchemaUnion()) != null) {
                strLIZJ = schemaUnion.LIZJ();
            } else {
                strLIZJ = null;
            }
            String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(strLIZJ);
            if (strTakeIfNotEmpty == null) {
                CommonActionHandler.reportActionError$default(this, "ultimateBuy schema is nil", actionContext, action, actionUIContext, executeContext, null, null, 96, null);
                return;
            }
            IOrderSchema iOrderSchemaLIZ = LIZ(strTakeIfNotEmpty, c336420D0r2, actionUIContext);
            IEShoppingService iEShoppingService2 = (IEShoppingService) eCSdk.getService(IEShoppingService.class);
            if (iEShoppingService2 != null && (buyNowService2 = iEShoppingService2.getBuyNowService()) != null && (currentChainMonitor = buyNowService2.getCurrentChainMonitor()) != null) {
                IChainMonitor.DefaultImpls.addPoint$default(currentChainMonitor, ChainPoint.CREATE_SCHEMA_END, null, 2, null);
            }
            if (iOrderSchemaLIZ != null) {
                if (buyNowService != null) {
                    buyNowService.openBuyNowPage(actionContext.getActivity(), iOrderSchemaLIZ);
                }
                PdpSchemaSkuEventCenter pdpSchemaSkuEventCenter = this.a.p2;
                String queryParam = iOrderSchemaLIZ.getQueryParam("sku_session_id");
                String str = "";
                if (queryParam == null) {
                    queryParam = "";
                }
                String queryParam2 = iOrderSchemaLIZ.getQueryParam("scene_type");
                if (queryParam2 != null) {
                    str = queryParam2;
                }
                pdpSchemaSkuEventCenter.LIZJ(queryParam, new C0D11(str));
                return;
            }
            CommonActionHandler.reportActionError$default(this, "create order schema failed", actionContext, action, actionUIContext, executeContext, null, null, 96, null);
            return;
        }
        if (this.b) {
            this.c.add(ThreadUtilKt.LIZIZ(new ALambdaS5S0600000_7(this, actionContext, action, c336420D0r2, actionUIContext, executeContext, 3)));
        } else {
            LIZIZ(actionContext, action, c336420D0r2, actionUIContext, executeContext);
        }
    }

    public final void LIZIZ(ActionContext actionContext, SlcCommonAction slcCommonAction, C336420D0r c336420D0r, ActionUIContext actionUIContext, ExecuteContext executeContext) throws JSONException {
        IECBuyNowService buyNowService;
        String strLIZIZ;
        String strLIZJ;
        ArrayList arrayList;
        Map<String, ? extends Object> mapLIZJ;
        List<C02UQ> listLIZLLL;
        View view;
        C330710Cr4 c330710Cr4LIZ;
        C0D1C c0d1c;
        IEntranceInfo iEntranceInfoInitEntranceInfo;
        String transmissibleJson;
        String authorId;
        String entranceInfoString;
        ECAdLogExtra adLogExtra;
        IECSkuYataService skuYataService;
        String productId;
        Map<String, String> map;
        String creativeId;
        String brandVerified;
        String labelName;
        String labelNameLive;
        String hasReplay;
        String withVideo;
        String promotionId;
        Long lValueOf;
        String productId2;
        ECAdLogExtra adLogExtra2;
        IECBuyNowService buyNowService2;
        IVideoFloatWindowAdapter liveWindowService;
        String strLIZLLL;
        Map linkedHashMap;
        C336480D0x schemaUnion;
        List<Map<String, Object>> listLIZIZ;
        C336480D0x schemaUnion2;
        C336480D0x schemaUnion3;
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null) {
            buyNowService = iEShoppingService.getBuyNowService();
        } else {
            buyNowService = null;
        }
        ALambdaS281S0300000_7 aLambdaS281S0300000_7 = new ALambdaS281S0300000_7(buyNowService, (IECBuyNowService) new Ref.ObjectRef(), (Ref.ObjectRef<IChainMonitor>) actionUIContext, (ActionUIContext) 73);
        if (!this.b) {
            aLambdaS281S0300000_7.invoke();
        }
        CommonMeta commonMetaBl1 = this.a.bl1();
        if (commonMetaBl1 != null && (schemaUnion3 = commonMetaBl1.getSchemaUnion()) != null) {
            strLIZIZ = schemaUnion3.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(strLIZIZ);
        if (strTakeIfNotEmpty == null) {
            CommonActionHandler.reportActionError$default(this, "sku schema is nil", actionContext, slcCommonAction, actionUIContext, executeContext, null, null, 96, null);
            return;
        }
        CommonMeta commonMetaBl12 = this.a.bl1();
        if (commonMetaBl12 != null && (schemaUnion2 = commonMetaBl12.getSchemaUnion()) != null) {
            strLIZJ = schemaUnion2.LIZJ();
        } else {
            strLIZJ = null;
        }
        String strTakeIfNotEmpty2 = StringUtilsKt.takeIfNotEmpty(strLIZJ);
        if (strTakeIfNotEmpty2 == null) {
            CommonActionHandler.reportActionError$default(this, "ultimateBuy schema is nil", actionContext, slcCommonAction, actionUIContext, executeContext, null, null, 96, null);
            return;
        }
        if (c336420D0r != null && (listLIZIZ = c336420D0r.LIZIZ()) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
            Iterator<T> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                arrayList.add(MapsKt__MapsKt.toMutableMap((Map) it.next()));
            }
        } else {
            arrayList = null;
        }
        Uri uri = Uri.parse(strTakeIfNotEmpty);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        C336370D0m c336370D0m = new C336370D0m(uri);
        if (c336420D0r != null) {
            mapLIZJ = c336420D0r.LIZJ();
        } else {
            mapLIZJ = null;
        }
        c336370D0m.LJFF(mapLIZJ);
        c336370D0m.LJ(arrayList);
        c336370D0m.LIZLLL(this.a);
        Uri uriLIZ = c336370D0m.LIZ();
        CommonMeta commonMetaBl13 = this.a.bl1();
        if (commonMetaBl13 != null && (schemaUnion = commonMetaBl13.getSchemaUnion()) != null) {
            listLIZLLL = schemaUnion.LIZLLL();
        } else {
            listLIZLLL = null;
        }
        if (listLIZLLL != null) {
            for (C02UQ c02uq : listLIZLLL) {
                if (c02uq.LIZ() != null && c02uq.LIZIZ() != null) {
                    String path = c02uq.LIZ();
                    Intrinsics.checkNotNullParameter(path, "path");
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) path, new String[]{"."}, false, 0, 6, (Object) null);
                    Object objLast = CollectionsKt___CollectionsKt.last((List<? extends Object>) listSplit$default);
                    Map mapAsMutableMap = c336370D0m.LIZIZ;
                    for (Object obj : CollectionsKt___CollectionsKt.dropLast(listSplit$default, 1)) {
                        Object obj2 = mapAsMutableMap.get(obj);
                        if (TypeIntrinsics.isMutableMap(obj2)) {
                            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                            mapAsMutableMap = TypeIntrinsics.asMutableMap(obj2);
                        } else {
                            if (obj2 instanceof String) {
                                JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull((String) obj2);
                                if (jSONObjectOrNull == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(StringExtensionsKt.LJFF(jSONObjectOrNull))) == null) {
                                    linkedHashMap = new LinkedHashMap();
                                }
                                mapAsMutableMap.put(obj, linkedHashMap);
                            } else {
                                linkedHashMap = new LinkedHashMap();
                                mapAsMutableMap.put(obj, linkedHashMap);
                            }
                            mapAsMutableMap = linkedHashMap;
                        }
                    }
                    Object obj3 = mapAsMutableMap.get(objLast);
                    if (obj3 != null) {
                        if (!(obj3 instanceof Map) && !(obj3 instanceof List)) {
                            strTakeIfNotEmpty2 = C5804027z.LIZ(strTakeIfNotEmpty2, c02uq.LIZIZ(), obj3.toString());
                        } else {
                            strTakeIfNotEmpty2 = C5804027z.LIZ(strTakeIfNotEmpty2, c02uq.LIZIZ(), GsonProtectorUtils.toJson(GsonHelper.get(), obj3));
                        }
                    }
                }
            }
        }
        if (actionUIContext != null) {
            view = actionUIContext.getView();
        } else {
            view = null;
        }
        if (c336420D0r != null) {
            c330710Cr4LIZ = c336420D0r.LIZ();
        } else {
            c330710Cr4LIZ = null;
        }
        Intrinsics.checkNotNullParameter(strTakeIfNotEmpty2, "<this>");
        if (c330710Cr4LIZ != null && c330710Cr4LIZ.LIZIZ() != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            String strLIZIZ2 = c330710Cr4LIZ.LIZIZ();
            PageFinder pageFinderVia = PageFinder.via(view);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            String strTakeIfNotEmpty3 = StringUtilsKt.takeIfNotEmpty(btmSDK.createJumpSourceBtmToken(strLIZIZ2, pageFinderVia, BcmParams.Companion.fromMap(c330710Cr4LIZ.LIZ())));
            if (strTakeIfNotEmpty3 != null && (strLIZLLL = C0D0O.LIZLLL(strTakeIfNotEmpty2, strTakeIfNotEmpty3)) != null) {
                strTakeIfNotEmpty2 = strLIZLLL;
            }
        }
        if (!this.b) {
            ECSdk eCSdk = ECSdk.INSTANCE;
            IAdapterService iAdapterService = (IAdapterService) eCSdk.getService(IAdapterService.class);
            if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
                liveWindowService.stopShowFloatInNextLifecycle();
            }
            IEShoppingService iEShoppingService2 = (IEShoppingService) eCSdk.getService(IEShoppingService.class);
            if (iEShoppingService2 != null && (buyNowService2 = iEShoppingService2.getBuyNowService()) != null) {
                buyNowService2.reportEnterSubmitOrders(strTakeIfNotEmpty2, "a1.b8094.c7963.d2435");
            }
        }
        if (this.b) {
            c0d1c = null;
        } else {
            c0d1c = new C0D1C(this.a, uriLIZ);
        }
        ECMegaUrlDataUtils eCMegaUrlDataUtils = ECMegaUrlDataUtils.INSTANCE;
        Uri uri2 = Uri.parse(strTakeIfNotEmpty2);
        Intrinsics.checkNotNull(uri2);
        String strSafeGetQueryParameter = UriParserKt.safeGetQueryParameter(uri2, "entrance_info");
        CommonMeta commonMetaBl14 = this.a.bl1();
        ECSdk eCSdk2 = ECSdk.INSTANCE;
        IEntranceInfoService iEntranceInfoService = (IEntranceInfoService) eCSdk2.getService(IEntranceInfoService.class);
        if (iEntranceInfoService != null) {
            iEntranceInfoInitEntranceInfo = iEntranceInfoService.initEntranceInfo(new EntranceInfoScene("sku", "orderUrl"), strSafeGetQueryParameter);
        } else {
            iEntranceInfoInitEntranceInfo = null;
        }
        if (iEntranceInfoInitEntranceInfo != null) {
            Pair<String, ? extends Object>[] pairArr = new Pair[10];
            pairArr[0] = TuplesKt.to("with_sku", ProfileManager.VERSION);
            if (commonMetaBl14 != null && (adLogExtra2 = commonMetaBl14.getAdLogExtra()) != null) {
                creativeId = adLogExtra2.getCreativeId();
            } else {
                creativeId = null;
            }
            pairArr[1] = TuplesKt.to("cid", creativeId);
            if (commonMetaBl14 != null) {
                brandVerified = commonMetaBl14.getBrandVerified();
            } else {
                brandVerified = null;
            }
            pairArr[2] = TuplesKt.to("brand_verified", brandVerified);
            if (commonMetaBl14 != null) {
                labelName = commonMetaBl14.getLabelName();
            } else {
                labelName = null;
            }
            pairArr[3] = TuplesKt.to("label_name", labelName);
            if (commonMetaBl14 != null) {
                labelNameLive = commonMetaBl14.getLabelNameLive();
            } else {
                labelNameLive = null;
            }
            pairArr[4] = TuplesKt.to("label_name_live", labelNameLive);
            if (commonMetaBl14 != null) {
                hasReplay = commonMetaBl14.getHasReplay();
            } else {
                hasReplay = null;
            }
            pairArr[5] = TuplesKt.to("is_replay", hasReplay);
            if (commonMetaBl14 != null) {
                withVideo = commonMetaBl14.getWithVideo();
            } else {
                withVideo = null;
            }
            pairArr[6] = TuplesKt.to("is_with_video", withVideo);
            if (commonMetaBl14 != null) {
                promotionId = commonMetaBl14.getPromotionId();
            } else {
                promotionId = null;
            }
            pairArr[7] = TuplesKt.to("commodity_id", promotionId);
            if (commonMetaBl14 != null) {
                lValueOf = Long.valueOf(commonMetaBl14.getPromotionSource());
            } else {
                lValueOf = null;
            }
            pairArr[8] = TuplesKt.to("commodity_type", lValueOf);
            if (commonMetaBl14 != null) {
                productId2 = commonMetaBl14.getProductId();
            } else {
                productId2 = null;
            }
            pairArr[9] = TuplesKt.to("product_id", productId2);
            iEntranceInfoInitEntranceInfo.putWithValueFilter(pairArr, AFLambdaS359S0000000_7.get$arr$(307));
        }
        if (commonMetaBl14 != null) {
            transmissibleJson = commonMetaBl14.getTransmissibleJson();
        } else {
            transmissibleJson = null;
        }
        JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(transmissibleJson);
        if (jSONObjectLJIJI != null && (map = StringExtensionsKt.toMap(jSONObjectLJIJI)) != null && iEntranceInfoInitEntranceInfo != null) {
            iEntranceInfoInitEntranceInfo.putAll(map);
        }
        C2399551Ipq c2399551Ipq = C2399551Ipq.LIZIZ;
        if (commonMetaBl14 != null) {
            authorId = commonMetaBl14.getAuthorId();
        } else {
            authorId = null;
        }
        ECAdInfo latestRecommendFeedAdInfo = c2399551Ipq.getLatestRecommendFeedAdInfo(authorId);
        if (latestRecommendFeedAdInfo != null) {
            if (iEntranceInfoInitEntranceInfo != null) {
                iEntranceInfoInitEntranceInfo.putAll(TuplesKt.to("creative_id", latestRecommendFeedAdInfo.getCid()), TuplesKt.to("log_extra", latestRecommendFeedAdInfo.getLogExtra()));
                entranceInfoString = iEntranceInfoInitEntranceInfo.getEntranceInfoString();
            }
            entranceInfoString = null;
        } else if (iEntranceInfoInitEntranceInfo != null) {
            entranceInfoString = iEntranceInfoInitEntranceInfo.getEntranceInfoString();
        } else {
            entranceInfoString = null;
        }
        JSONObject jSONObject = StringExtensionsKt.toJSONObject(entranceInfoString);
        JSONObject jSONObjectAppendEntranceInfo = EcomBcmTracker.appendEntranceInfo((PageFinder) null, jSONObject);
        if (jSONObjectAppendEntranceInfo != null) {
            jSONObject = jSONObjectAppendEntranceInfo;
        }
        CommonMeta commonMetaBl15 = this.a.bl1();
        if (commonMetaBl15 != null) {
            adLogExtra = commonMetaBl15.getAdLogExtra();
        } else {
            adLogExtra = null;
        }
        String strReplaceOrAppendUriParameter = ECUrlUtil.INSTANCE.replaceOrAppendUriParameter(strTakeIfNotEmpty2, "entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        if (adLogExtra != null && StringUtilsKt.isNonNullOrEmpty(adLogExtra.getCreativeId())) {
            String adExtraData = adLogExtra.getAdExtraData();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cid", adLogExtra.getCreativeId());
            jSONObject2.put("log_extra", adLogExtra.getLogExtra());
            jSONObject2.put("ad_extra_data", adExtraData);
            Uri.Builder builderBuildUpon = Uri.parse(strReplaceOrAppendUriParameter).buildUpon();
            builderBuildUpon.appendQueryParameter("has_adinfojson", ProfileManager.VERSION);
            builderBuildUpon.appendQueryParameter("adinfojson", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            strReplaceOrAppendUriParameter = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(strReplaceOrAppendUriParameter, "toString(...)");
        }
        Uri uri3 = Uri.parse(eCMegaUrlDataUtils.LIZIZ(strReplaceOrAppendUriParameter, "", false, false));
        AFLambdaS303S0000000_7 aFLambdaS303S0000000_7 = AFLambdaS303S0000000_7.get$arr$(704);
        if (!this.b) {
            aFLambdaS303S0000000_7.invoke();
        }
        if (this.b && ECSettingKeys.getPDP_PRELOAD_USE_PITAYA() && BuyNowPrefetchPitayaJudger.LIZIZ) {
            CommonMeta commonMetaBl16 = this.a.bl1();
            if (commonMetaBl16 != null) {
                productId = commonMetaBl16.getProductId();
            } else {
                productId = null;
            }
            BuyNowPrefetchPitayaJudger.LIZLLL(productId, "pdp", new ALambdaS532S0200000_7(uri3, c0d1c, 199));
        } else {
            IEShoppingService iEShoppingService3 = (IEShoppingService) eCSdk2.getService(IEShoppingService.class);
            if (iEShoppingService3 != null && (skuYataService = iEShoppingService3.getSkuYataService()) != null) {
                Intrinsics.checkNotNull(uri3);
                skuYataService.LJ(uri3, c0d1c, null, this.b);
            }
        }
        if (!this.b) {
            Map<String, ECParamTracker> map2 = ECParamTrackerCenter.LIZ;
            InterfaceC335580Cyv interfaceC335580CyvLIZJ = ECParamTrackerCenter.LIZJ(this.a.c);
            if (interfaceC335580CyvLIZJ != null) {
                Intrinsics.checkNotNull(uri3);
                interfaceC335580CyvLIZJ.LIZLLL(uri3, "ultimateBuy");
            }
        }
    }
}
