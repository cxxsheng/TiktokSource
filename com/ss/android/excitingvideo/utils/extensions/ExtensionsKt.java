package com.ss.android.excitingvideo.utils.extensions;

import X.C283570AxE;
import X.C964120b5T;
import Y.ARunnableS380S0100000_44;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsModel;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.ProcessUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.live.ILiveService;
import com.ss.android.excitingvideo.log.AdLog;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.reward.StandardRewardInfo;
import com.ss.android.excitingvideo.utils.GsonUtil;
import com.ss.android.excitingvideo.utils.GsonUtilKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class ExtensionsKt {
    public static long DEFAULT_CACHE_DURATION = 1800000;

    public static final long getDEFAULT_CACHE_DURATION() {
        return DEFAULT_CACHE_DURATION;
    }

    public static final boolean checkLiveEnvAvailable() {
        ILiveService iLiveService = (ILiveService) BDAServiceManager.getService(ILiveService.class, null);
        if (iLiveService != null && iLiveService.isLiveAvailable()) {
            return true;
        }
        return false;
    }

    public static final boolean isMainProcess() {
        Context applicationContext;
        IAppContextDepend iAppContextDepend = (IAppContextDepend) BDAServiceManager.getService(IAppContextDepend.class, null);
        if (iAppContextDepend != null && (applicationContext = iAppContextDepend.getApplicationContext()) != null) {
            return ProcessUtils.isMainProcess(applicationContext);
        }
        return false;
    }

    public static final void setDEFAULT_CACHE_DURATION(long j) {
        DEFAULT_CACHE_DURATION = j;
    }

    public static final int asInt(Boolean bool) {
        return Intrinsics.areEqual(bool, Boolean.TRUE) ? 1 : 0;
    }

    public static final long millisecondsToSeconds(long j) {
        return j / 1000;
    }

    public static final boolean asBoolean(Integer num) {
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static final <T> List<T> copy(List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        return arrayList;
    }

    public static final boolean isNotNullOrEmpty(String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        return true;
    }

    public static final void runOnUiThread$lambda$0(Function0 tmp0) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    public static final boolean isDynamic(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (!jSONObject.has("ad_data") && !jSONObject.has("dynamic_ad")) {
            return false;
        }
        return true;
    }

    public static final void runOnUiThread(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ExtensionsKt_runOnUiThread");
        transmitHandler.post(new ARunnableS380S0100000_44(block, 86));
    }

    public static final JSONObject asJSONObject(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.ut.ext5.ExtensionsKt", "asjsonob", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final String getAdType(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (jSONObject.has("ad_data")) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("ad_data");
            if (jSONObjectOptJSONObject2 == null) {
                return null;
            }
            return jSONObjectOptJSONObject2.optString("type");
        }
        if (jSONObject.has("dynamic_ad")) {
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("dynamic_ad");
            if (jSONObjectOptJSONObject3 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("data")) == null) {
                return null;
            }
            return jSONObjectOptJSONObject.optString("type");
        }
        return jSONObject.optString("type");
    }

    public static final String getCacheKey(ExcitingAdParamsModel excitingAdParamsModel) {
        Intrinsics.checkNotNullParameter(excitingAdParamsModel, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(excitingAdParamsModel.getAdFrom());
        sb.append('_');
        sb.append(excitingAdParamsModel.getCreatorId());
        return StringBuilderCache.release(sb);
    }

    public static final long getTypeAdCacheDuration(String str) {
        Long lLIZ;
        Map<String, Long> mapLJJIJIL;
        Long l;
        BDARSettingsManager bDARSettingsManager = BDARSettingsManager.INSTANCE;
        BDARSettingsModel settings = bDARSettingsManager.getSettings();
        if (settings != null && (mapLJJIJIL = settings.LJJIJIL()) != null && (l = mapLJJIJIL.get(str)) != null && l.longValue() >= 0) {
            return l.longValue();
        }
        BDARSettingsModel settings2 = bDARSettingsManager.getSettings();
        if (settings2 != null && (lLIZ = settings2.LIZ()) != null) {
            return lLIZ.longValue();
        }
        return DEFAULT_CACHE_DURATION;
    }

    public static final Pair<Integer, String> getRewardInfo(String str) {
        boolean z;
        Object objCreateFailure;
        Integer intOrNull;
        List<C964120b5T> listLIZ;
        C964120b5T c964120b5T;
        Integer num;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            objCreateFailure = new JSONObject(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.exc.ut.ext5.ExtensionsKt", "getRewardInfo", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (jSONObject != null) {
            Integer numValueOf = Integer.valueOf(jSONObject.optInt("amount"));
            if (numValueOf.intValue() > 0) {
                return TuplesKt.to(Integer.valueOf(numValueOf.intValue()), jSONObject.optString("amount_type"));
            }
        }
        StandardRewardInfo standardRewardInfo = (StandardRewardInfo) GsonUtilKt.LIZ(GsonUtil.INSTANCE.getGson(), str, StandardRewardInfo.class);
        Object obj = "";
        if (standardRewardInfo != null && (listLIZ = standardRewardInfo.LIZ()) != null && (c964120b5T = (C964120b5T) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null && (num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) c964120b5T.LIZ())) != null && num.intValue() > 0) {
            Integer numValueOf2 = Integer.valueOf(num.intValue());
            Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) c964120b5T.LIZJ());
            if (objFirstOrNull != null) {
                obj = objFirstOrNull;
            }
            return TuplesKt.to(numValueOf2, obj);
        }
        if (str == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null || intOrNull.intValue() <= 0) {
            return null;
        }
        return TuplesKt.to(Integer.valueOf(intOrNull.intValue()), "");
    }

    public static final AdLog.Log appendRewardInfo(AdLog.Log log, Pair<Integer, String> pair) {
        Intrinsics.checkNotNullParameter(log, "<this>");
        if (pair != null) {
            log.adExtraData("scoreamount", pair.getFirst());
            log.adExtraData("scoreamount_type", pair.getSecond());
        }
        return log;
    }

    public static final <T> T getValue(C283570AxE<T> c283570AxE, BaseAd baseAd) {
        String adFrom;
        Intrinsics.checkNotNullParameter(c283570AxE, "<this>");
        if (baseAd != null) {
            adFrom = baseAd.getAdFrom();
        } else {
            adFrom = null;
        }
        return (T) getValue(c283570AxE, adFrom);
    }

    public static final <T> T getValue(C283570AxE<T> c283570AxE, String str) {
        Intrinsics.checkNotNullParameter(c283570AxE, "<this>");
        List<String> listLIZ = c283570AxE.LIZ();
        if (listLIZ != null && !listLIZ.isEmpty() && !CollectionsKt___CollectionsKt.contains(c283570AxE.LIZ(), str)) {
            return null;
        }
        return c283570AxE.LIZIZ();
    }

    public static final void putAll(JSONObject jSONObject, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                safePut(jSONObject, entry.getKey(), entry.getValue());
            }
        }
    }

    public static final void putAll(JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (jSONObject2 != null && jSONObject2.length() > 0) {
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                safePut(jSONObject, next, jSONObject2.opt(next));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final float calculateLynxFontScale(android.content.Context r6, com.ss.android.excitingvideo.model.BaseAd r7) {
        /*
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "calculateLynxFontScale context="
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = " ad="
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.excitingvideo.utils.RewardLogUtils.debug(r0)
            if (r7 == 0) goto Lca
            com.ss.android.excitingvideo.model.SdkAbTestParams r0 = r7.getSdkAbTestParams()
            if (r0 == 0) goto Lca
            boolean r1 = r0.LJIILIIL()
            r0 = 1
            if (r1 != r0) goto Lca
        L2a:
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r0 == 0) goto Lcd
            java.lang.Class<com.bytedance.android.ad.sdk.api.ui.IAdHostUIDepend> r0 = com.bytedance.android.ad.sdk.api.ui.IAdHostUIDepend.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.Object r0 = com.bytedance.android.ad.sdk.utils.ExtensionsKt.LIZIZ(r0)
            com.bytedance.android.ad.sdk.api.ui.IAdHostUIDepend r0 = (com.bytedance.android.ad.sdk.api.ui.IAdHostUIDepend) r0
            if (r0 == 0) goto Lb4
            float r6 = r0.getSystemFontScale()
        L40:
            java.lang.Class<com.bytedance.android.ad.sdk.api.ui.IAdHostUIDepend> r0 = com.bytedance.android.ad.sdk.api.ui.IAdHostUIDepend.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.Object r0 = com.bytedance.android.ad.sdk.utils.ExtensionsKt.LIZIZ(r0)
            com.bytedance.android.ad.sdk.api.ui.IAdHostUIDepend r0 = (com.bytedance.android.ad.sdk.api.ui.IAdHostUIDepend) r0
            if (r0 == 0) goto Lb1
            float r5 = r0.LIZIZ()
        L52:
            com.ss.android.excitingvideo.model.SdkAbTestParams r0 = r7.getSdkAbTestParams()
            if (r0 == 0) goto Lae
            float r4 = r0.LJJIII()
        L5c:
            com.bytedance.android.ad.rewarded.settings.BDARSettingsManager r0 = com.bytedance.android.ad.rewarded.settings.BDARSettingsManager.INSTANCE
            com.bytedance.android.ad.rewarded.settings.BDARSettingsModel r0 = r0.getSettings()
            if (r0 == 0) goto L6e
            X.0Ftc r0 = r0.LJIJJLI()
            if (r0 == 0) goto L6e
            float r3 = r0.LIZIZ()
        L6e:
            float r0 = java.lang.Math.max(r5, r4)
            float r0 = java.lang.Math.max(r6, r0)
            float r2 = java.lang.Math.min(r0, r3)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "calculateLynxFontScale res="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = " systemFontScale="
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = " appFontScale="
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = " abTestFontScale="
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = " fontScaleMax="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.excitingvideo.utils.RewardLogUtils.debug(r0)
            return r2
        Lae:
            r4 = 1065353216(0x3f800000, float:1.0)
            goto L5c
        Lb1:
            r5 = 1065353216(0x3f800000, float:1.0)
            goto L52
        Lb4:
            if (r6 == 0) goto Lc6
            android.content.res.Resources r0 = r6.getResources()
            if (r0 == 0) goto Lc6
            android.content.res.Configuration r0 = r0.getConfiguration()
            if (r0 == 0) goto Lc6
            float r6 = r0.fontScale
            goto L40
        Lc6:
            r6 = 1065353216(0x3f800000, float:1.0)
            goto L40
        Lca:
            r0 = 0
            goto L2a
        Lcd:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.excitingvideo.utils.extensions.ExtensionsKt.calculateLynxFontScale(android.content.Context, com.ss.android.excitingvideo.model.BaseAd):float");
    }

    public static final void safePut(JSONObject jSONObject, String str, Object obj) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (str != null && str.length() != 0 && obj != null) {
            try {
                jSONObject.put(str, obj);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.ut.ext5.ExtensionsKt", "safpu", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
