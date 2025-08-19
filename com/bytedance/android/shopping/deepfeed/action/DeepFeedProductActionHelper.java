package com.bytedance.android.shopping.deepfeed.action;

import X.C14OP;
import X.C15ZL;
import X.C20617515fG;
import X.C20617615fH;
import X.C20618315fO;
import X.C20618815fT;
import X.C20619115fW;
import X.C20619215fX;
import X.C20619715fc;
import X.C20619915fe;
import X.C20620015ff;
import X.C20620115fg;
import X.C20621015fp;
import X.C20621115fq;
import X.C20622215g1;
import X.C20622515g4;
import X.C325090Ci0;
import X.C328270Cn8;
import X.C335100Cy9;
import X.C337620D5h;
import X.C596270NKc;
import X.InterfaceC325100Ci1;
import Y.AConsumerS129S0100000_42;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3Api;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service;
import com.bytedance.android.shopping.api.anchorv3.PdpCustomizableParams;
import com.bytedance.android.shopping.deepfeed.data.DeepFeedQueryParam;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackData;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackDataElements;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
import com.bytedance.android.shopping.infeed.data.idl.InFeedUrlModel;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS35S0310000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class DeepFeedProductActionHelper implements InterfaceC325100Ci1 {
    public final /* synthetic */ C328270Cn8 a;
    public final Context b;

    @Override // X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    public final JSONObject LIZIZ(JSONObject jSONObject) {
        boolean z;
        if (jSONObject == null) {
            return new JSONObject();
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObject.opt(next);
                if (objOpt instanceof String) {
                    if (((CharSequence) objOpt).length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                    }
                }
                jSONObject2.put(next, objOpt);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.deepfeed.act1.DeepFeedProductActionHelper", "cneob", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return jSONObject2;
    }

    public final boolean LJ(JSONArray jSONArray) {
        try {
            if (jSONArray.length() != 2) {
                return false;
            }
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("track.client.entrance_info", "api.sku.entrance_info");
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                if (!Intrinsics.areEqual(jSONArray.optString(i), CollectionsKt___CollectionsKt.getOrNull(listMutableListOf, i))) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.act1.DeepFeedProductActionHelper", "jareq", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            ECExceptionMonitor.ensureNotReachHere(message);
            return false;
        }
    }

    public DeepFeedProductActionHelper(Context context, Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = new C328270Cn8();
        this.b = context;
    }

    public final void LIZ(InFeedProductV2 inFeedProductV2, DeepFeedQueryParam deepFeedQueryParam, Function1<? super Boolean, Unit> function1) {
        InFeedProductPackData packData;
        InFeedProductPackDataElements elements;
        List<C20618315fO> products;
        C20618315fO c20618315fO;
        boolean zAreEqual;
        int i;
        String strLIZ;
        String strLIZ2;
        if (inFeedProductV2 != null && (packData = inFeedProductV2.getPackData()) != null && (elements = packData.getElements()) != null && (products = elements.getProducts()) != null && (c20618315fO = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products)) != null) {
            C20620115fg c20620115fgLJ = c20618315fO.LJ();
            if (c20620115fgLJ != null) {
                zAreEqual = Intrinsics.areEqual(c20620115fgLJ.LIZIZ(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            C335100Cy9 c335100Cy9 = AnchorV3Api.LIZ;
            if (zAreEqual) {
                i = 2;
            } else {
                i = 1;
            }
            C20620015ff c20620015ffLIZ = c20618315fO.LIZ();
            String pageName = null;
            if (c20620015ffLIZ != null) {
                strLIZ = c20620015ffLIZ.LIZ();
            } else {
                strLIZ = null;
            }
            String str = "";
            if (strLIZ == null) {
                strLIZ = "";
            }
            if (deepFeedQueryParam != null) {
                pageName = deepFeedQueryParam.getPageName();
            }
            C20620015ff c20620015ffLIZ2 = c20618315fO.LIZ();
            if (c20620015ffLIZ2 != null && (strLIZ2 = c20620015ffLIZ2.LIZ()) != null) {
                str = strLIZ2;
            }
            c335100Cy9.getClass();
            Disposable disposableSubscribe = SchedulerUtilKt.io2main(C335100Cy9.LIZ("", "", 1, "", "", "", strLIZ, i, pageName, str)).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS35S0310000_42(this, (DeepFeedProductActionHelper) zAreEqual, (boolean) c20618315fO, (C20618315fO) function1, (Function1<? super Boolean, Unit>) 0), 14), new AConsumerS129S0100000_42((Function1) AFLambdaS383S0000000_25.get$arr$(183), 14));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            C325090Ci0.LIZ(disposableSubscribe, this);
        }
    }

    public final void LIZJ(InFeedProductV2 inFeedProductV2, int i, DeepFeedQueryParam deepFeedQueryParam, String str) throws JSONException {
        InFeedProductPackData packData;
        InFeedProductPackDataElements elements;
        List<C20618315fO> products;
        C20618315fO c20618315fO;
        C20622215g1 c20622215g1LJIIIIZZ;
        C14OP c14opLIZ;
        String strLIZ;
        String eSceneId;
        IEShoppingService iEShoppingService;
        IECAnchorV3Service anchorV3Service;
        if (inFeedProductV2 != null && (packData = inFeedProductV2.getPackData()) != null && (elements = packData.getElements()) != null && (products = elements.getProducts()) != null && (c20618315fO = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products)) != null && (c20622215g1LJIIIIZZ = c20618315fO.LJIIIIZZ()) != null && (c14opLIZ = c20622215g1LJIIIIZZ.LIZ()) != null && (strLIZ = c14opLIZ.LIZ()) != null && strLIZ.length() != 0) {
            JSONObject jSONObject = new JSONObject();
            LIZLLL(inFeedProductV2, deepFeedQueryParam, i, jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = new JSONObject();
            if (deepFeedQueryParam == null || (eSceneId = deepFeedQueryParam.getESceneId()) == null) {
                eSceneId = "";
            }
            jSONObject4.put("ecom_scene_id", eSceneId);
            jSONObject3.put("multi_room_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4));
            jSONObject2.put("ecom_live_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
            Context context = this.b;
            if (context != null && (iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class)) != null && (anchorV3Service = iEShoppingService.getAnchorV3Service()) != null) {
                anchorV3Service.startPDP(context, strLIZ, new PdpCustomizableParams(false, null, 1, false, null, null, jSONObject, jSONObject2, null, null, null, null, null, null, null, null, str, null, null));
            }
        }
    }

    public static void LIZLLL(InFeedProductV2 inFeedProductV2, DeepFeedQueryParam deepFeedQueryParam, int i, JSONObject jSONObject) throws JSONException {
        InFeedProductPackData packData;
        InFeedProductPackDataElements elements;
        InFeedProductPackData packData2;
        InFeedProductPackDataElements elements2;
        List<C20618315fO> products;
        C20618315fO c20618315fO;
        String strLJ;
        String strLIZIZ;
        String strLIZIZ2;
        String strLIZ;
        String strLIZIZ3;
        List<C15ZL> listLIZJ;
        String str;
        String productSourcePage;
        String carrierSource;
        Integer outflowRank;
        String prevPage;
        String tabName;
        String tabId;
        String requestID;
        String strLIZ2;
        String strLIZ3;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String string;
        String strLJII;
        String strLIZ4;
        String str2;
        List<InFeedUrlModel> listLIZIZ;
        InFeedUrlModel inFeedUrlModel;
        Integer urlType;
        Integer numLIZIZ;
        String strLIZ5;
        C20617515fG c20617515fGLIZLLL;
        String eSceneId;
        List<C15ZL> listLIZJ2;
        C15ZL c15zl;
        String eSceneId2;
        C20617515fG c20617515fGLIZIZ;
        List<C15ZL> listLIZJ3;
        List<C596270NKc> listLIZ;
        C596270NKc c596270NKc;
        List<C596270NKc> listLIZ2;
        C596270NKc c596270NKc2;
        Integer numLJI;
        JSONObject jSONObject2;
        C20618315fO c20618315fO2;
        C20620015ff c20620015ffLIZ;
        C20621015fp c20621015fpLIZ;
        C20621015fp c20621015fpLIZ2;
        C20621015fp c20621015fpLIZ3;
        if (inFeedProductV2 != null && (packData = inFeedProductV2.getPackData()) != null && (elements = packData.getElements()) != null && (packData2 = inFeedProductV2.getPackData()) != null && (elements2 = packData2.getElements()) != null && (products = elements2.getProducts()) != null && (c20618315fO = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products)) != null) {
            String str3 = "";
            if (deepFeedQueryParam != null) {
                try {
                    Map<String, Object> tracker = deepFeedQueryParam.getTracker();
                    if (tracker != null) {
                        ArrayList arrayList = new ArrayList(tracker.size());
                        for (Map.Entry<String, Object> entry : tracker.entrySet()) {
                            arrayList.add(jSONObject.put(entry.getKey(), entry.getValue()));
                        }
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.act1.DeepFeedProductActionHelper", "gentifo", "org/json/JSONException", ProfileManager.VERSION);
                    String message = e.getMessage();
                    if (message != null) {
                        str3 = message;
                    }
                    ECExceptionMonitor.ensureNotReachHere(str3);
                    return;
                }
            }
            C20619115fW respExtra = inFeedProductV2.getRespExtra();
            String strLIZLLL = null;
            if (respExtra == null || (strLJ = respExtra.LJ()) == null) {
                strLJ = "";
            }
            jSONObject.put("request_id", strLJ);
            jSONObject.put("inflow_order", i);
            jSONObject.put("click_order", i);
            C20619915fe author = elements.getAuthor();
            if (author != null && (c20621015fpLIZ3 = author.LIZ()) != null) {
                strLIZIZ = c20621015fpLIZ3.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            jSONObject.put("anchor_id", strLIZIZ);
            C20619915fe author2 = elements.getAuthor();
            if (author2 != null && (c20621015fpLIZ2 = author2.LIZ()) != null) {
                strLIZIZ2 = c20621015fpLIZ2.LIZIZ();
            } else {
                strLIZIZ2 = null;
            }
            jSONObject.put("author_id", strLIZIZ2);
            C20619915fe author3 = elements.getAuthor();
            if (author3 != null && (c20621015fpLIZ = author3.LIZ()) != null) {
                strLIZ = c20621015fpLIZ.LIZ();
            } else {
                strLIZ = null;
            }
            jSONObject.put("sec_author_id", strLIZ);
            List<C20618315fO> products2 = elements.getProducts();
            if (products2 != null && (c20618315fO2 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products2)) != null && (c20620015ffLIZ = c20618315fO2.LIZ()) != null) {
                strLIZIZ3 = c20620015ffLIZ.LIZIZ();
            } else {
                strLIZIZ3 = null;
            }
            jSONObject.put("promotion_id", strLIZIZ3);
            C20618815fT c20618815fTLJI = c20618315fO.LJI();
            if (c20618815fTLJI != null) {
                listLIZJ = c20618815fTLJI.LIZJ();
            } else {
                listLIZJ = null;
            }
            if (listLIZJ != null && !listLIZJ.isEmpty()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            jSONObject.put("is_show_main_video", str);
            if (deepFeedQueryParam == null || (productSourcePage = deepFeedQueryParam.getProductSourcePage()) == null) {
                productSourcePage = "";
            }
            jSONObject.put("product_source_page", productSourcePage);
            jSONObject.put("new_source_type", "product_inflow");
            jSONObject.put("module_label", "guess_you_like_product");
            jSONObject.put("carrier_type", "full_screen_card");
            jSONObject.put("list_type", "big_card");
            if (deepFeedQueryParam == null || (carrierSource = deepFeedQueryParam.getCarrierSource()) == null) {
                carrierSource = "";
            }
            jSONObject.put("carrier_source", carrierSource);
            jSONObject.put("source_method", "guess_you_like");
            if (deepFeedQueryParam != null) {
                outflowRank = deepFeedQueryParam.getOutflowRank();
            } else {
                outflowRank = null;
            }
            jSONObject.put("outflow_order", C337620D5h.LJI(outflowRank));
            if (deepFeedQueryParam == null || (prevPage = deepFeedQueryParam.getPrevPage()) == null) {
                prevPage = "";
            }
            jSONObject.put("previous_page", prevPage);
            if (deepFeedQueryParam == null || (tabName = deepFeedQueryParam.getTabName()) == null) {
                tabName = "";
            }
            jSONObject.put("tab_name", tabName);
            if (deepFeedQueryParam == null || (tabId = deepFeedQueryParam.getTabId()) == null) {
                tabId = "";
            }
            jSONObject.put("tab_id", tabId);
            if (deepFeedQueryParam == null || (requestID = deepFeedQueryParam.getRequestID()) == null) {
                requestID = "";
            }
            jSONObject.put("outer_reqid", requestID);
            C20621115fq custom = inFeedProductV2.getCustom();
            if (custom == null || (strLIZ2 = custom.LIZ()) == null) {
                strLIZ2 = "";
            }
            jSONObject.put("recommend_info", strLIZ2);
            C20620015ff c20620015ffLIZ2 = c20618315fO.LIZ();
            if (c20620015ffLIZ2 == null || (strLIZ3 = c20620015ffLIZ2.LIZ()) == null) {
                strLIZ3 = "";
            }
            jSONObject.put("product_id", strLIZ3);
            jSONObject.put("is_live_product", 0);
            C20619715fc c20619715fcLJIIJ = c20618315fO.LJIIJ();
            if (c20619715fcLJIIJ == null || (jSONObject2 = ECHybridGsonUtilKt.toJSONObject(c20619715fcLJIIJ)) == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)) == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            jSONObject.put("price_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            C20617615fH c20617615fHLJIIJJI = c20618315fO.LJIIJJI();
            if (c20617615fHLJIIJJI == null || (listLIZ2 = c20617615fHLJIIJJI.LIZ()) == null || (c596270NKc2 = (C596270NKc) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ2)) == null || (numLJI = c596270NKc2.LJI()) == null || (string = numLJI.toString()) == null) {
                string = "";
            }
            jSONObject.put("reason_type", string);
            C20617615fH c20617615fHLJIIJJI2 = c20618315fO.LJIIJJI();
            if (c20617615fHLJIIJJI2 == null || (listLIZ = c20617615fHLJIIJJI2.LIZ()) == null || (c596270NKc = (C596270NKc) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) == null || (strLJII = c596270NKc.LJII()) == null) {
                strLJII = "";
            }
            jSONObject.put("reason_name", strLJII);
            C20622515g4 c20622515g4LJII = c20618315fO.LJII();
            if (c20622515g4LJII != null) {
                strLIZ4 = c20622515g4LJII.LIZ();
            } else {
                strLIZ4 = null;
            }
            jSONObject.put("subside_type", strLIZ4);
            jSONObject.put("outflow_ecom_type", "product");
            C20618815fT c20618815fTLJI2 = c20618315fO.LJI();
            if (c20618815fTLJI2 != null && (listLIZJ3 = c20618815fTLJI2.LIZJ()) != null && !listLIZJ3.isEmpty()) {
                str2 = UGCMonitor.TYPE_VIDEO;
            } else {
                C20618815fT c20618815fTLJI3 = c20618315fO.LJI();
                if (c20618815fTLJI3 != null && (listLIZIZ = c20618815fTLJI3.LIZIZ()) != null && (inFeedUrlModel = (InFeedUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ)) != null && (urlType = inFeedUrlModel.getUrlType()) != null && urlType.intValue() == 2) {
                    str2 = "34_long_pic";
                } else {
                    str2 = "11_pic";
                }
            }
            jSONObject.put("main_pic_type", str2);
            C20619215fX c20619215fXLJIIL = c20618315fO.LJIIL();
            if (c20619215fXLJIIL != null) {
                numLIZIZ = c20619215fXLJIIL.LIZIZ();
            } else {
                numLIZIZ = null;
            }
            jSONObject.put("history_sale_cnt", numLIZIZ);
            C20619715fc c20619715fcLJIIJ2 = c20618315fO.LJIIJ();
            if (c20619715fcLJIIJ2 == null || (c20617515fGLIZIZ = c20619715fcLJIIJ2.LIZIZ()) == null || (strLIZ5 = c20617515fGLIZIZ.LIZ()) == null) {
                C20619715fc c20619715fcLJIIJ3 = c20618315fO.LJIIJ();
                if (c20619715fcLJIIJ3 != null && (c20617515fGLIZLLL = c20619715fcLJIIJ3.LIZLLL()) != null) {
                    strLIZ5 = c20617515fGLIZLLL.LIZ();
                } else {
                    strLIZ5 = null;
                }
            }
            jSONObject.put("price_type", strLIZ5);
            if (deepFeedQueryParam == null) {
                eSceneId = null;
            } else {
                eSceneId = deepFeedQueryParam.getESceneId();
            }
            if (C337620D5h.LIZJ(eSceneId)) {
                if (deepFeedQueryParam != null) {
                    eSceneId2 = deepFeedQueryParam.getESceneId();
                } else {
                    eSceneId2 = null;
                }
                jSONObject.put("ecom_scene_id", eSceneId2);
            }
            C20618815fT c20618815fTLJI4 = c20618315fO.LJI();
            if (c20618815fTLJI4 != null && (listLIZJ2 = c20618815fTLJI4.LIZJ()) != null && (c15zl = (C15ZL) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ2)) != null) {
                strLIZLLL = c15zl.LIZLLL();
            }
            jSONObject.put("video_id", strLIZLLL);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00dc A[Catch: Exception -> 0x00e6, TRY_LEAVE, TryCatch #0 {Exception -> 0x00e6, blocks: (B:33:0x00d5, B:35:0x00dc), top: B:43:0x00d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJFF(com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2 r23, com.bytedance.android.shopping.deepfeed.data.DeepFeedQueryParam r24, int r25, java.lang.String r26, org.json.JSONArray r27, java.lang.Long r28, java.lang.String r29, boolean r30) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.deepfeed.action.DeepFeedProductActionHelper.LJFF(com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2, com.bytedance.android.shopping.deepfeed.data.DeepFeedQueryParam, int, java.lang.String, org.json.JSONArray, java.lang.Long, java.lang.String, boolean):java.lang.String");
    }
}
