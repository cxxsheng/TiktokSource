package com.bytedance.android.shopping.infeed.routers;

import X.C1298880jnP;
import X.C20617215fD;
import X.C20618315fO;
import X.C20618815fT;
import X.C20619215fX;
import X.C20619615fb;
import X.C20619715fc;
import X.C20619815fd;
import X.C20622115g0;
import X.C326750Ckg;
import X.C337620D5h;
import X.C400501aK;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.base.router.IECRouter;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.infeed.InFeedProductActivity;
import com.bytedance.android.shopping.infeed.data.InFeedQueryParam;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackData;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackDataElements;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
import com.bytedance.android.shopping.infeed.data.idl.InFeedUrlModel;
import com.bytedance.android.shopping.infeed.data.repo.InFeedProductRepository;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class InFeedProductRouter implements IECRouter {
    public boolean LIZ;

    @Override // com.bytedance.android.ec.base.router.IECRouter
    public final String schema() {
        return "ec_mall_inflow_immersion_product_feed";
    }

    @Override // com.bytedance.android.ec.base.router.IECRouter
    public final boolean supportDeepLink() {
        return IECRouter.DefaultImpls.supportDeepLink(this);
    }

    public InFeedProductRouter() {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "InFeedProductRouter_<init>_handler");
    }

    @Override // com.bytedance.android.ec.base.router.IECRouter
    public final boolean open(Context context, Uri uri, boolean z) throws JSONException {
        HashMap<String, Object> map;
        HashMap<String, Object> map2;
        JSONObject jSONObjectLJIJI;
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.LIZ) {
            return false;
        }
        this.LIZ = true;
        String queryParameter = uri.getQueryParameter("ecom_scene_id");
        String queryParameter2 = uri.getQueryParameter("product_id");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        String queryParameter3 = uri.getQueryParameter("tracker");
        if (queryParameter3 != null) {
            map = C400501aK.LIZ(queryParameter3);
        } else {
            map = new HashMap<>();
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ecom_scene_id", queryParameter);
        jSONObject.put("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        jSONObject.put("inflow_type", "immersive_inner");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        String queryParameter4 = uri.getQueryParameter("rec_pass_params");
        if (queryParameter4 != null) {
            map2 = C400501aK.LIZ(queryParameter4);
        } else {
            map2 = new HashMap<>();
        }
        InFeedQueryParam inFeedQueryParam = new InFeedQueryParam(queryParameter2, queryParameter, map, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, map2, uri.getQueryParameter("source_btm_token"));
        InFeedProductRepository inFeedProductRepositoryLIZ = C20617215fD.LIZ(inFeedQueryParam);
        inFeedProductRepositoryLIZ.s = jCurrentTimeMillis;
        C1298880jnP c1298880jnP = new C1298880jnP();
        inFeedProductRepositoryLIZ.f7135t = System.currentTimeMillis();
        String queryParameter5 = uri.getQueryParameter("product");
        if (C326750Ckg.LIZ() && queryParameter5 != null && (jSONObjectLJIJI = C337620D5h.LJIJI(queryParameter5)) != null) {
            try {
                C20622115g0 c20622115g0 = new C20622115g0(jSONObjectLJIJI.optString(MiPushMessage.KEY_TITLE), null, null);
                C20619215fX c20619215fX = new C20619215fX(Integer.valueOf(jSONObjectLJIJI.optInt("sales")), null, null, null, null);
                C20619715fc c20619715fc = (C20619715fc) GsonUtil.fromJson(jSONObjectLJIJI.optString("price"), C20619715fc.class);
                InFeedUrlModel inFeedUrlModel = new InFeedUrlModel();
                inFeedUrlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(jSONObjectLJIJI.optString("cover")));
                C20618815fT c20618815fT = new C20618815fT(null, CollectionsKt__CollectionsJVMKt.listOf(inFeedUrlModel), null, null, null, null, null, null);
                C20619615fb c20619615fb = new C20619615fb();
                c20619615fb.LJFF(jSONObjectLJIJI.optString("shopName"));
                ECUrlModel eCUrlModel = new ECUrlModel();
                eCUrlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(jSONObjectLJIJI.optString("shopLogo")));
                c20619615fb.LJ(eCUrlModel);
                C20618315fO c20618315fO = new C20618315fO(null, c20622115g0, c20618815fT, null, c20619715fc, c20619215fX, null, null, new C20619815fd(c20619615fb, null, null, null), null, null, null, null, null, null, null, null, null, null, null, null);
                InFeedProductV2 inFeedProductV2 = new InFeedProductV2();
                inFeedProductV2.setPackData(new InFeedProductPackData(new InFeedProductPackDataElements(CollectionsKt__CollectionsJVMKt.listOf(c20618315fO), null)));
                ((ArrayList) inFeedProductRepositoryLIZ.j).add(inFeedProductV2);
                inFeedProductRepositoryLIZ.z = true;
                Result.m1866constructorimpl(inFeedProductV2);
                obj = inFeedProductV2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.inf8.dat.rep3.inf18", "lopro5pac1fro1", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            Result.m1865boximpl(obj);
        }
        inFeedProductRepositoryLIZ.LJJII(new ALambdaS926S0100000_42(inFeedProductRepositoryLIZ, 98));
        Intent intent = new Intent(context, (Class<?>) InFeedProductActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("inflow_feed_query_params", inFeedQueryParam);
        intent.putExtras(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        this.LIZ = false;
        c1298880jnP.a = 1;
        c1298880jnP.post(null, null);
        inFeedProductRepositoryLIZ.w = System.currentTimeMillis();
        inFeedProductRepositoryLIZ.LJJIFFI();
        return true;
    }
}
