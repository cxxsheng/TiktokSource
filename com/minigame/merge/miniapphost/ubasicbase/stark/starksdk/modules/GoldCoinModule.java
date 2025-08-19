package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import X.C0JFO;
import X.C0JNH;
import X.C0JNK;
import X.C2228681C4p;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.goldcoin.GoldCoinDialogCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.goldcoin.GoldCoinService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.UNBridgeContext;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unbridge.annotation.UNBridgeParam;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.GoldCoinModule;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GoldCoinModule implements IBridgeModule {
    public static final /* synthetic */ int LIZJ = 0;
    public final BdpAppContext LIZ;
    public final String LIZIZ;

    public final BdpAppContext getAppContext() {
        return this.LIZ;
    }

    public GoldCoinModule(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
        this.LIZIZ = "GoldCoinModule";
    }

    public final synchronized void getColdCoinConfirmResult(JSONArray jSONArray, long j, final String str, final UNBridgeContext uNBridgeContext) {
        ((GoldCoinService) this.LIZ.getService(GoldCoinService.class)).requestGoldCoinPayConfirmResult(jSONArray, j, new GoldCoinDialogCallback() { // from class: X.0JI8
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.goldcoin.GoldCoinDialogCallback
            public final void onComplete() throws JSONException {
                String str2 = this.LIZ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getColdCoinConfirmResult,onComplete:");
                sb.append(str);
                BdpLogger.i(str2, StringBuilderCache.release(sb));
                uNBridgeContext.callBackResult(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("orderId", str)));
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.goldcoin.GoldCoinDialogCallback
            public final void onError(int i) {
                String str2 = this.LIZ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getColdCoinConfirmResult,onError:");
                sb.append(i);
                BdpLogger.e(str2, StringBuilderCache.release(sb));
                if (i != 0) {
                    if (i != 1) {
                        uNBridgeContext.callBackFailed(10403, "getColdCoinConfirmResult:fail unknown error");
                        return;
                    } else {
                        uNBridgeContext.callBackFailed(21102, "getColdCoinConfirmResult:fail last operation not completed");
                        return;
                    }
                }
                uNBridgeContext.callBackFailed(21101, "getColdCoinConfirmResult:fail cancel");
            }
        });
    }

    @UNBridgeMethod
    public final void requestGoldOrder(@UNBridgeParam final UNBridgeContext context, @UNBridgeParam("type") final int i, @UNBridgeParam("bizId") String bizId, @UNBridgeParam("goldNum") final long j, @UNBridgeParam("customId") String customId) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(customId, "customId");
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(C0JFO.LJI(this.LIZ).getAppInfoSync(true)).optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                context.callBackFailed(21103, "user not login");
                return;
            }
            String strOptString = jSONObjectOptJSONObject.optString("session");
            String strOptString2 = jSONObjectOptJSONObject.optString("appId");
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                C0JNK c0jnk = new C0JNK();
                c0jnk.LIZ = "https://minigame.zijieapi.com/mgplatform/api/apps/open/create_order";
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("content-type", "application/json");
                jSONObject.put("open-session", strOptString);
                c0jnk.LIZJ = jSONObject;
                c0jnk.LIZIZ = "POST";
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("mp_id", strOptString2);
                jSONObject2.put("out_trade_id", customId);
                jSONObject2.put("biz_id", bizId);
                jSONObject2.put("gold_coin_num", String.valueOf(j));
                jSONObject2.put("type", i);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "body.toString()");
                c0jnk.LIZLLL = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                c0jnk.LJFF = true;
                c0jnk.LJ = true;
                C2228681C4p.LIZIZ(this.LIZ, c0jnk, new C0JNH() { // from class: X.0JIA
                    @Override // X.C0JNH
                    public final void onResult(C0JNI requestResult) throws JSONException {
                        Intrinsics.checkNotNullParameter(requestResult, "requestResult");
                        JSONObject jSONObjectLIZ = requestResult.LIZ();
                        String str = this.LIZ.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("create order response json = ");
                        sb.append(jSONObjectLIZ);
                        BdpLogger.e(str, StringBuilderCache.release(sb));
                        int iOptInt = jSONObjectLIZ.optInt("status_code");
                        String strOptString3 = requestResult.LIZ.optString("state");
                        Intrinsics.checkNotNullExpressionValue(strOptString3, "build().optString(\"state\")");
                        if (Intrinsics.areEqual(strOptString3, "success") && iOptInt == 0) {
                            int iOptInt2 = jSONObjectLIZ.optInt("err_no", -1);
                            String strOptString4 = jSONObjectLIZ.optString("err_msg");
                            if (iOptInt2 != 0) {
                                context.callBackFailed(iOptInt2, strOptString4);
                                return;
                            }
                            JSONObject jSONObjectOptJSONObject2 = jSONObjectLIZ.optJSONObject("data");
                            if (jSONObjectOptJSONObject2 != null) {
                                String orderId = jSONObjectOptJSONObject2.optString("order_id");
                                if (TextUtils.isEmpty(orderId)) {
                                    context.callBackFailed(iOptInt2, strOptString4);
                                    return;
                                }
                                if (i == 2) {
                                    GoldCoinModule goldCoinModule = this.LIZ;
                                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("boxes");
                                    if (jSONArrayOptJSONArray == null) {
                                        jSONArrayOptJSONArray = new JSONArray();
                                    }
                                    long j2 = j;
                                    Intrinsics.checkNotNullExpressionValue(orderId, "orderId");
                                    goldCoinModule.getColdCoinConfirmResult(jSONArrayOptJSONArray, j2, orderId, context);
                                    return;
                                }
                                context.callBackResult(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("orderId", orderId)));
                                return;
                            }
                            UNBridgeContext uNBridgeContext = context;
                            int iOptInt3 = requestResult.LIZ.optInt("statusCode");
                            String strOptString5 = requestResult.LIZ.optString(BgAudioManagerClient.API_CALLBACK_ERRMSG);
                            Intrinsics.checkNotNullExpressionValue(strOptString5, "build().optString(\"errMsg\")");
                            uNBridgeContext.callBackFailed(iOptInt3, strOptString5);
                            return;
                        }
                        UNBridgeContext uNBridgeContext2 = context;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("request fail ,response :");
                        sb2.append(requestResult.LIZ);
                        uNBridgeContext2.callBackFailed(10400, StringBuilderCache.release(sb2));
                    }
                });
                return;
            }
            context.callBackFailed(21103, "user not login");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.gol13", "regolord", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            BdpLogger.e(this.LIZIZ, e.getMessage());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request fail , ");
            sb.append(e.getLocalizedMessage());
            context.callBackFailed(10400, StringBuilderCache.release(sb));
        }
    }
}
