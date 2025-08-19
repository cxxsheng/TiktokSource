package com.bytedance.gamecenter.base.order;

import X.C0HJ7;
import X.C0PKN;
import X.C11MQ;
import X.C11NB;
import X.C11OP;
import X.C11OV;
import X.C11OY;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GAppOrderDownloader;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.gamecenter.base.IGameCPBridge;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.DownloadDispatcher;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class OrderDownloadRealTriggerImpl {
    public static final OrderDownloadRealTriggerImpl LIZ = new OrderDownloadRealTriggerImpl();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(223));
    public static final ConcurrentHashMap<String, Boolean> LIZJ = new ConcurrentHashMap<>();

    public static String LJFF(C11OY c11oy) {
        JSONObject extra;
        AdDownloadModel adDownloadModel = c11oy.LJFF;
        if (adDownloadModel != null && (extra = adDownloadModel.getExtra()) != null) {
            return extra.optString("unified_game_id");
        }
        return null;
    }

    public static boolean LJI(C11OY c11oy) {
        JSONObject extra;
        AdDownloadModel adDownloadModel = c11oy.LJFF;
        if (adDownloadModel != null && (extra = adDownloadModel.getExtra()) != null) {
            return Intrinsics.areEqual("live_union", extra.optString("product_type"));
        }
        return false;
    }

    public static void LIZJ(C11OY c11oy) {
        String strLJFF = LJFF(c11oy);
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_g_order_download", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Map<String, ?> all = sharedPreferences.getAll();
        Intrinsics.checkNotNull(all);
        Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
        while (it.hasNext()) {
            Object value = it.next().getValue();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
            C11OP c11opLIZIZ = C11OP.LIZIZ((String) value);
            Intrinsics.checkNotNullExpressionValue(c11opLIZIZ, "fromString(...)");
            JSONObject extra = c11opLIZIZ.downloadModel.getExtra();
            if (Intrinsics.areEqual("live_union", extra.optString("product_type")) && Intrinsics.areEqual(extra.optString("game_id"), strLJFF)) {
                GAppOrderDownloader.getInstance().LIZLLL(c11opLIZIZ);
                editorEdit.remove(c11opLIZIZ.getKey()).apply();
            }
        }
    }

    public static void LJIIIZ(C11OY c11oy) throws JSONException {
        int size;
        Map<String, ?> all;
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_download_task_info", 0);
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("raw_data", c11oy.LJII);
        jSONObject.putOpt("time_stamp", Long.valueOf(System.currentTimeMillis()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveDownloadInfo: ");
        if (sharedPreferences != null && (all = sharedPreferences.getAll()) != null) {
            size = all.size();
        } else {
            size = 0;
        }
        sb.append(size);
        StringBuilderCache.release(sb);
        sharedPreferences.edit().putString(C0HJ7.LIZ(c11oy.LJFF.getDownloadUrl()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).apply();
        KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_task_info_key_url", 0).edit().putString(C0HJ7.LIZ(c11oy.LJFF.getDownloadUrl()), c11oy.LJFF.getDownloadUrl()).apply();
        SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_task_group_info", 0);
        String strOptString = c11oy.LJII.optString("task_group", "");
        if (strOptString != null && strOptString.length() != 0) {
            sharedPreferences2.edit().putString(c11oy.LJFF.getDownloadUrl(), strOptString).apply();
        }
    }

    public static void LIZIZ(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject != null && jSONObject2 != null) {
            try {
                Iterator<String> itKeys = jSONObject2.keys();
                Intrinsics.checkNotNull(itKeys);
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.putOpt(next, jSONObject2.opt(next));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.gam1.ba.ord.ord32", "appendJsonObjectParams", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("appendJsonObjectParams exception ");
                sb.append(e);
                StringBuilderCache.release(sb);
            }
        }
    }

    public static void LJIIJ(String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCancelCallback taskGroup = ");
        sb.append(str);
        sb.append(", hasCancel = ");
        sb.append(z);
        StringBuilderCache.release(sb);
        if (str != null) {
            LIZJ.put(str, Boolean.valueOf(z));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.downloadad.api.download.AdDownloadController LJ(com.bytedance.gamecenter.base.order.OrderDownloadTriggerFrom r4, X.C11OY r5) {
        /*
            java.lang.String r0 = "triggerFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.downloadad.api.download.AdDownloadController$Builder r0 = new com.ss.android.downloadad.api.download.AdDownloadController$Builder
            r0.<init>()
            com.ss.android.downloadad.api.download.AdDownloadController r3 = r0.build()
            com.bytedance.gamecenter.base.GameCenterBase r0 = com.bytedance.gamecenter.base.GameCenterBase.LJIIIIZZ()
            java.util.Map<java.lang.String, java.lang.Object> r1 = r0.LJFF
            boolean r0 = LJI(r5)
            if (r0 == 0) goto Lb2
            if (r1 == 0) goto Lb2
            java.lang.String r0 = "live_gamecp_download_click_start_enable"
            java.lang.Object r1 = r1.get(r0)
            boolean r0 = r1 instanceof java.lang.Integer
            if (r0 == 0) goto Lb2
            r0 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
        L34:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "click_start优化："
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ",isLiveUnion:"
            r1.append(r0)
            boolean r0 = LJI(r5)
            r1.append(r0)
            java.lang.String r0 = ",triggerFrom="
            r1.append(r0)
            r1.append(r4)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.setEnableClickStartOptForGameUnion(r2)
            com.bytedance.gamecenter.base.GameCenterBase r0 = com.bytedance.gamecenter.base.GameCenterBase.LJIIIIZZ()
            boolean r0 = r0.LIZIZ
            if (r0 != 0) goto Lac
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.lang.String r1 = "location"
            java.lang.String r0 = "{\"current_page\":\"silent_download\"}"
            r2.put(r1, r0)
            java.lang.String r1 = "page"
            java.lang.String r0 = "silent_download"
            r2.put(r1, r0)
            com.bytedance.gamecenter.base.GameCenterBase r1 = com.bytedance.gamecenter.base.GameCenterBase.LJIIIIZZ()
            com.ss.android.downloadad.api.download.AdDownloadModel r0 = r5.LJFF
            if (r0 == 0) goto Lb0
            org.json.JSONObject r0 = r0.getExtra()
            if (r0 == 0) goto Lb0
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
        L87:
            kotlin.Pair r2 = r1.LIZLLL(r0, r2)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "OrderDownloadRealTriggerImpl getDownloadController createRouteOutCertData certData: "
            r1.append(r0)
            r1.append(r2)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.Object r1 = r2.getFirst()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r2.getSecond()
            java.lang.String r0 = (java.lang.String) r0
            r3.setCertId(r1)
            r3.setBizParamsJson(r0)
        Lac:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            return r3
        Lb0:
            r0 = 0
            goto L87
        Lb2:
            r2 = 0
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecenter.base.order.OrderDownloadRealTriggerImpl.LJ(com.bytedance.gamecenter.base.order.OrderDownloadTriggerFrom, X.11OY):com.ss.android.downloadad.api.download.AdDownloadController");
    }

    public static void LJII(C11OY c11oy, OrderDownloadTriggerFrom orderDownloadTriggerFrom, JSONObject jSONObject) throws JSONException {
        Boolean boolValueOf;
        String str;
        if (LJI(c11oy)) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("is_connected", Integer.valueOf(orderDownloadTriggerFrom.getValue()));
            jSONObject2.putOpt("status", "failed");
            jSONObject2.putOpt("failed_reason", "has_download_task");
            JSONObject jSONObject3 = c11oy.LJII;
            String strOptString = null;
            if (jSONObject3 != null) {
                strOptString = jSONObject3.optString("task_group", "");
            }
            IGameCPBridge iGameCPBridge = GameCenterBase.LJIIIIZZ().LJI;
            if (iGameCPBridge != null && (boolValueOf = Boolean.valueOf(iGameCPBridge.LIZIZ(strOptString))) != null) {
                if (boolValueOf.booleanValue()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                jSONObject2.putOpt("has_recorded", str);
            }
            LIZIZ(jSONObject2, jSONObject);
            C11OV.LJFF("real_trigger_order_download", jSONObject2, c11oy.LJFF);
        }
    }

    public static void LJIIIIZZ(OrderDownloadTriggerFrom orderDownloadTriggerFrom, JSONObject jSONObject, C11OY c11oy) throws JSONException {
        String strOptString;
        Boolean boolValueOf;
        List<String> backupUrls;
        String str;
        if (LJI(c11oy)) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("is_connected", Integer.valueOf(orderDownloadTriggerFrom.getValue()));
            jSONObject2.putOpt("status", "success");
            JSONObject jSONObject3 = c11oy.LJII;
            JSONObject jSONObjectPutOpt = null;
            if (jSONObject3 != null) {
                strOptString = jSONObject3.optString("task_group", "");
            } else {
                strOptString = null;
            }
            IGameCPBridge iGameCPBridge = GameCenterBase.LJIIIIZZ().LJI;
            if (iGameCPBridge != null) {
                boolValueOf = Boolean.valueOf(iGameCPBridge.LIZIZ(strOptString));
            } else {
                boolValueOf = null;
            }
            if (boolValueOf != null) {
                if (boolValueOf.booleanValue()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                jSONObject2.putOpt("has_recorded", str);
            }
            try {
                AdDownloadModel adDownloadModel = c11oy.LJFF;
                if (adDownloadModel != null && (backupUrls = adDownloadModel.getBackupUrls()) != null) {
                    jSONObjectPutOpt = jSONObject2.putOpt("backup_urls", C0PKN.LIZ(backupUrls));
                }
                Result.m1866constructorimpl(jSONObjectPutOpt);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.gam1.ba.ord.ord32", "rrea1tridowsu", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            LIZIZ(jSONObject2, jSONObject);
            C11OV.LJFF("real_trigger_order_download", jSONObject2, c11oy.LJFF);
        }
    }

    public final void LIZLLL(final C11OY item, final OrderDownloadTriggerFrom triggerFrom, final C11MQ downloadStatusChangeListenerForInstall, final JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(triggerFrom, "triggerFrom");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(downloadStatusChangeListenerForInstall, "downloadStatusChangeListenerForInstall");
        DownloadDispatcher.getInstance().getMainHandler().post(new Runnable() { // from class: X.11MB
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:24:0x00cc A[Catch: all -> 0x00f8, DONT_GENERATE, TryCatch #0 {all -> 0x00f8, blocks: (B:3:0x0008, B:5:0x001a, B:7:0x0020, B:9:0x002e, B:11:0x0041, B:13:0x0098, B:14:0x00a0, B:19:0x00c7, B:24:0x00cc, B:22:0x00ca, B:23:0x00cb, B:25:0x00cd, B:27:0x00e5, B:28:0x00e9, B:16:0x00a3, B:18:0x00a9), top: B:34:0x0008, inners: #1 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 268
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C11MB.run():void");
            }
        });
    }

    public static void LIZ(C11OY c11oy, OrderDownloadTriggerFrom orderDownloadTriggerFrom, String str, JSONObject jSONObject) throws JSONException {
        JSONObject extra;
        Map<String, ?> all;
        boolean z = false;
        try {
            if (!TextUtils.isEmpty(str) && (all = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_g_order_download", 0).getAll()) != null && !all.isEmpty()) {
                Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String str2 = (String) it.next().getValue();
                    if (!TextUtils.isEmpty(str2)) {
                        JSONObject extra2 = C11OP.LIZIZ(str2).downloadModel.getExtra();
                        if ("live_union".equals(extra2.optString("product_type")) && extra2.optString("game_id").equals(str)) {
                            z = true;
                            break;
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gam1.ba.ord.gap5", "haveReserveRecord", "java/lang/Exception", ProfileManager.VERSION);
            e.toString();
        }
        AdDownloadModel adDownloadModel = c11oy.LJFF;
        JSONObject jSONObjectOptJSONObject = null;
        if (adDownloadModel != null) {
            extra = adDownloadModel.getExtra();
        } else {
            extra = null;
        }
        if (extra != null) {
            extra.putOpt("is_dygame_connected", Integer.valueOf(orderDownloadTriggerFrom.getValue()));
        }
        if (extra != null) {
            extra.putOpt("have_client_reserve_record", Boolean.valueOf(z));
        }
        LIZIZ(extra, jSONObject);
        JSONObject jSONObject2 = c11oy.LJII;
        if (jSONObject2 != null && (jSONObjectOptJSONObject = jSONObject2.optJSONObject(MiPushMessage.KEY_EXTRA)) != null) {
            jSONObjectOptJSONObject.putOpt("is_dygame_connected", Integer.valueOf(orderDownloadTriggerFrom.getValue()));
            jSONObjectOptJSONObject.putOpt("have_client_reserve_record", Boolean.valueOf(z));
        }
        LIZIZ(jSONObjectOptJSONObject, jSONObject);
    }
}
