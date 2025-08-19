package com.bytedance.gamecp.cloudgame_impl;

import X.AnonymousClass1240;
import X.C124W;
import X.C124Y;
import X.C125E;
import X.C12AE;
import X.C1478570oTE;
import X.C19613511hi;
import X.C197271120c;
import X.C197347123a;
import X.C197388124p;
import X.C197389124q;
import X.C197390124r;
import X.C197407125i;
import X.C1EWE;
import X.C826900WPd;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.GameRelatePackageSource;
import com.bytedance.android.gamecp.business.download.util.GameRelatedPkgInfoUtils;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.model.abtest.ClientABTestKey;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveMultiLinkService;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.SettingsEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.api.BootConfigResponse;
import com.bytedance.gamecp.cloudgame_impl.helper.performance.precise.PreciseExposureHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.performance.precise.PreciseMatchHelper;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.provider.CloudGameInternalDataProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGLynxDialogProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.InitFailType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class CloudGameLaunchCommon {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJII(boolean z) {
        if (!z) {
            return false;
        }
        if (HostProxy.getHostService().getLiveService().isAnchor() && !Intrinsics.areEqual(HostProxy.getHostService().getLiveService().getLiveTypeForH5(), "screen_record")) {
            return true;
        }
        ILiveMultiLinkService liveMultiLinkService = HostProxy.getHostService().getLiveService().getLiveMultiLinkService();
        if (liveMultiLinkService == null || !liveMultiLinkService.isAudienceLinkEngineOn()) {
            return false;
        }
        C197347123a.LIZJ("rtc shouldOpenRtcMulti true");
        return true;
    }

    public static void LIZ(Context context, BootConfigResponse bootConfigResponse, C124W c124w) {
        String str;
        List<String> list = null;
        if (bootConfigResponse != null) {
            str = bootConfigResponse.i;
        } else {
            str = null;
        }
        GameRelatePackageSource gameRelatePackageSource = GameRelatePackageSource.CLOUD_GAME;
        if (bootConfigResponse != null) {
            list = bootConfigResponse.v;
        }
        GameRelatedPkgInfoUtils.LIZ(context, str, gameRelatePackageSource, list, new ALambdaS923S0100000_39(c124w, 375));
    }

    public static void LIZJ(IXPlayApiForLive iXPlayApiForLive, C124W c124w, C197407125i c197407125i) {
        Map<String, String> xplayCommonParams;
        Set<Map.Entry<String, String>> setEntrySet;
        if (iXPlayApiForLive != null) {
            xplayCommonParams = iXPlayApiForLive.getXplayCommonParams();
            if (xplayCommonParams != null && (setEntrySet = xplayCommonParams.entrySet()) != null) {
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (c197407125i != null) {
                        c197407125i.LJJJJJL(entry.getValue(), (String) entry.getKey());
                    }
                }
            }
        } else {
            xplayCommonParams = null;
        }
        if (c124w != null) {
            c124w.LJJLIIIJLJLI(xplayCommonParams);
        }
        if (c197407125i != null) {
            c197407125i.LJJLJ(true);
        }
    }

    public static void LJI(CloudGameStartParam cloudGameStartParam, int i, String str) {
        JSONObject jSONObjectLIZ;
        if (cloudGameStartParam == null) {
            return;
        }
        C1478570oTE c1478570oTELIZ = C1478570oTE.LIZ();
        String str2 = cloudGameStartParam.LIZLLL;
        Integer numValueOf = Integer.valueOf(i);
        JSONObject jSONObject = cloudGameStartParam.LJJIJIIJIL;
        if (jSONObject != null) {
            jSONObjectLIZ = UtilsKt.LIZ(jSONObject);
        } else {
            jSONObjectLIZ = null;
        }
        c1478570oTELIZ.LIZIZ(new C197271120c(2, numValueOf, str2, str, jSONObjectLIZ));
    }

    public static Triple LIZIZ(C124W c124w, int i, String str) {
        String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f1134db);
        String strLJIIJJI = C826900WPd.LJIIJJI(R.string.__res_0x7f1134dc, Integer.valueOf(i));
        if (i == 2011) {
            if (Intrinsics.areEqual(str, "idc_not_available|3") || Intrinsics.areEqual(str, "idc_not_available|2")) {
                return new Triple(strLJIIJ, "暂不支持海外及港澳台地区体验云游戏，请在抖音内下载游戏客户端游玩", Boolean.FALSE);
            }
        } else if (i != 2001) {
            if (i != 2005) {
                if (i != 2010) {
                    if (i != 2016) {
                        if (i == 2017) {
                            return new Triple("当前抖音版本过低", "需要升级抖音至最新版本才能开始游戏", Boolean.FALSE);
                        }
                    } else {
                        if (str != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(str);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("getErrorDetail subcode == ");
                                sb.append(jSONObject.optInt("sub_code", -1));
                                C1EWE.LIZIZ(4, "CloudGameLaunchCommon", StringBuilderCache.release(sb));
                                if (jSONObject.optInt("sub_code", -1) == 1 && c124w != null) {
                                    c124w.LJJZ("teen_over_time");
                                }
                                strLJIIJ = jSONObject.optString(MiPushMessage.KEY_TITLE, strLJIIJ);
                                strLJIIJJI = jSONObject.optString(MiPushMessage.KEY_CONTENT, strLJIIJJI);
                                return new Triple(strLJIIJ, strLJIIJJI, Boolean.FALSE);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.g.cl.clo5", "gerdetfoinfa", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                        return new Triple(strLJIIJ, strLJIIJJI, Boolean.TRUE);
                    }
                } else {
                    return new Triple(strLJIIJ, "今日操作次数已达上限，请下个自然日再重新尝试", Boolean.FALSE);
                }
            } else {
                return new Triple(strLJIIJ, "暂不支持该手机型号，请更换设备后重新尝试", Boolean.FALSE);
            }
        } else {
            return new Triple(strLJIIJ, "游戏已经下架", Boolean.FALSE);
        }
        return new Triple(strLJIIJ, strLJIIJJI, Boolean.TRUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023 A[PHI: r8
      0x0023: PHI (r8v6 java.lang.String) = (r8v0 java.lang.String), (r8v7 java.lang.String) binds: [B:10:0x0021, B:8:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[PHI: r8
      0x0029: PHI (r8v5 java.lang.String) = (r8v0 java.lang.String), (r8v6 java.lang.String) binds: [B:10:0x0021, B:12:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002c A[PHI: r8 r9
      0x002c: PHI (r8v1 java.lang.String) = (r8v5 java.lang.String), (r8v6 java.lang.String) binds: [B:14:0x002a, B:12:0x0027] A[DONT_GENERATE, DONT_INLINE]
      0x002c: PHI (r9v0 java.lang.String) = (r9v3 java.lang.String), (r9v4 java.lang.String) binds: [B:14:0x002a, B:12:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0032 A[PHI: r8 r9
      0x0032: PHI (r8v4 java.lang.String) = (r8v1 java.lang.String), (r8v5 java.lang.String) binds: [B:16:0x0030, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x0032: PHI (r9v2 java.lang.String) = (r9v0 java.lang.String), (r9v3 java.lang.String) binds: [B:16:0x0030, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam r23, com.bytedance.gamecp.cloudgame_impl.provider.CloudGameInternalDataProvider r24, final boolean r25) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.CloudGameLaunchCommon.LJ(com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam, com.bytedance.gamecp.cloudgame_impl.provider.CloudGameInternalDataProvider, boolean):void");
    }

    public static void LIZLLL(Context context, CloudGameInternalDataProvider cloudGameInternalDataProvider, CloudGameStartParam params) {
        Map<? extends String, ? extends Object> mapEmptyMap;
        Object objCreateFailure;
        String strOptString;
        LinkedHashMap linkedHashMap;
        Object objCreateFailure2;
        String str;
        String strLJFF;
        Boolean boolValueOf;
        Object objCreateFailure3;
        Object objCreateFailure4;
        Object objCreateFailure5;
        Intrinsics.checkNotNullParameter(params, "params");
        Map<String, Object> map = params.LJIIIIZZ;
        if (map != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            CloudGameInternalDataProvider.U.getClass();
            String str2 = CloudGameInternalDataProvider.W;
            if (str2 != null) {
                linkedHashMap2.put(C197389124q.LIZIZ, str2);
            }
            String strLJIILIIL = C19613511hi.LJIILIIL();
            if (strLJIILIIL != null) {
                linkedHashMap2.put(C197389124q.LIZJ, strLJIILIIL);
            }
            if (cloudGameInternalDataProvider == null) {
                C1EWE.LIZIZ(4, "CloudGameLaunchCommon", "data provider为空");
            } else {
                String strLJIIIIZZ = cloudGameInternalDataProvider.LJIIIIZZ();
                if (strLJIIIIZZ != null) {
                    linkedHashMap2.put(C197389124q.LIZLLL, strLJIIIIZZ);
                }
                String strLJIILLIIL = cloudGameInternalDataProvider.LJIILLIIL();
                if (strLJIILLIIL != null) {
                    linkedHashMap2.put(C197389124q.LJ, strLJIILLIIL);
                }
                String strLJIJJ = cloudGameInternalDataProvider.LJIJJ();
                if (strLJIJJ != null) {
                    linkedHashMap2.put(C197389124q.LJFF, strLJIJJ);
                }
                C124Y c124y = cloudGameInternalDataProvider.z;
                KProperty<?>[] kPropertyArr = CloudGameInternalDataProvider.V;
                Integer num = (Integer) c124y.LIZ(cloudGameInternalDataProvider, kPropertyArr[24]);
                if (num != null) {
                    linkedHashMap2.put(C197389124q.LJI, Integer.valueOf(num.intValue()));
                }
                Integer numLJIL = cloudGameInternalDataProvider.LJIL();
                if (numLJIL != null) {
                    linkedHashMap2.put(C197389124q.LJII, Integer.valueOf(numLJIL.intValue()));
                }
                String strLJIILL = cloudGameInternalDataProvider.LJIILL();
                if (strLJIILL != null) {
                    linkedHashMap2.put(C197389124q.LJIIIIZZ, strLJIILL);
                }
                Integer numLJIILJJIL = cloudGameInternalDataProvider.LJIILJJIL();
                if (numLJIILJJIL != null) {
                    linkedHashMap2.put(C197389124q.LJIIIZ, Integer.valueOf(numLJIILJJIL.intValue()));
                }
                Object objLIZ = cloudGameInternalDataProvider.y.LIZ(cloudGameInternalDataProvider, kPropertyArr[23]);
                if (objLIZ != null) {
                    linkedHashMap2.put(C197389124q.LJIIJ, objLIZ);
                }
                JSONObject jSONObject = new JSONObject();
                String strLJFF2 = cloudGameInternalDataProvider.LJFF();
                if (strLJFF2 != null) {
                    linkedHashMap2.put(C197389124q.LJIILIIL, strLJFF2);
                    try {
                        objCreateFailure5 = jSONObject.put("click_id", strLJFF2);
                        Result.m1866constructorimpl(objCreateFailure5);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.g.cl.clo5", "gosdkinjp", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure5 = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure5);
                    }
                    Result.m1865boximpl(objCreateFailure5);
                }
                CloudGameStartParam cloudGameStartParam = cloudGameInternalDataProvider.b;
                if (cloudGameStartParam != null) {
                    try {
                        if (!cloudGameStartParam.LJJL) {
                            jSONObject.put("is_prelogin_scene", ProfileManager.VERSION);
                        }
                        objCreateFailure3 = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure3);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.g.cl.clo5", "gosdkinjp", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure3 = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure3);
                    }
                    Result.m1865boximpl(objCreateFailure3);
                }
                String strLJIILIIL2 = cloudGameInternalDataProvider.LJIILIIL();
                if (strLJIILIIL2 != null) {
                    try {
                        objCreateFailure4 = jSONObject.put("promote_instance_id", strLJIILIIL2);
                        Result.m1866constructorimpl(objCreateFailure4);
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.b.g.cl.clo5", "gosdkinjp", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure4 = ResultKt.createFailure(th3);
                        Result.m1866constructorimpl(objCreateFailure4);
                    }
                    Result.m1865boximpl(objCreateFailure4);
                }
                linkedHashMap2.put(C197389124q.LJIJI, ProfileManager.VERSION);
                linkedHashMap2.put(C197389124q.LJIILJJIL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                linkedHashMap2.put(C197389124q.LJIIJJI, HostProxy.getHostService().getHostContext().getDeviceId());
                linkedHashMap2.put(C197389124q.LJIIL, Integer.valueOf(HostProxy.getHostService().getHostContext().getAppId()));
            }
            map.putAll(linkedHashMap2);
        }
        Map<String, Object> map2 = params.LJIIIIZZ;
        if (map2 != null) {
            if (context == null) {
                C197347123a.LIZJ("getCommercialDeviceInfo but ctx is null");
                linkedHashMap = new LinkedHashMap();
            } else if (cloudGameInternalDataProvider != null && Intrinsics.areEqual(cloudGameInternalDataProvider.r.LIZ(cloudGameInternalDataProvider, CloudGameInternalDataProvider.V[16]), Boolean.TRUE) && !AnonymousClass1240.LIZ(cloudGameInternalDataProvider)) {
                linkedHashMap = new LinkedHashMap();
            } else {
                linkedHashMap = new LinkedHashMap();
                String property = System.getProperty("http.agent");
                if (property == null) {
                    property = "";
                }
                String strLIZ = HostProxy.getHostService().getHostContext().LIZ(context);
                try {
                    objCreateFailure2 = SettingsEntry.Companion.getAndroidId(context, TokenCert.Companion.with("bpea-cloud_game_android_id"));
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th4) {
                    CatcherTrace.reportThrowable(th4, "c.b.g.cl.clo5", "gcom49devi", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th4);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                    objCreateFailure2 = null;
                }
                linkedHashMap.put(C197389124q.LJIILL, property);
                String str3 = C197389124q.LJIILLIIL;
                if (strLIZ == null) {
                    str = "";
                } else {
                    str = strLIZ;
                }
                linkedHashMap.put(str3, str);
                String str4 = C197389124q.LJIIZILJ;
                if (objCreateFailure2 == null) {
                    objCreateFailure2 = "";
                }
                linkedHashMap.put(str4, objCreateFailure2);
                String str5 = C197389124q.LJIJ;
                if (cloudGameInternalDataProvider == null || (strLJFF = cloudGameInternalDataProvider.LJFF()) == null) {
                    strLJFF = "";
                }
                linkedHashMap.put(str5, strLJFF);
                StringBuilder sb = new StringBuilder("getCommercialDeviceInfo ");
                if (strLIZ != null) {
                    boolValueOf = Boolean.valueOf(StringsKt__StringsKt.isBlank(strLIZ));
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                C197347123a.LIZJ(sb.toString());
            }
            map2.putAll(linkedHashMap);
        }
        Map<String, Object> map3 = params.LJIIIIZZ;
        if (map3 != null) {
            Lazy<C125E> lazy = PreciseExposureHelper.c;
            String gameId = params.LIZLLL;
            Intrinsics.checkNotNullParameter(gameId, "gameId");
            PreciseExposureHelper.d.getValue().getClass();
            List<String> listLIZ = C197390124r.LIZ().LIZ();
            JSONArray jSONArray = new JSONArray();
            if (listLIZ != null) {
                Iterator<T> it = listLIZ.iterator();
                while (it.hasNext()) {
                    ClientABTestKey clientABTestKey = new ClientABTestKey((String) it.next(), String.class, "", "");
                    String str6 = (String) C197388124p.LIZIZ(clientABTestKey);
                    if (str6 != null && str6.length() != 0) {
                        try {
                            objCreateFailure = new JSONObject(str6);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th5) {
                            CatcherTrace.reportThrowable(th5, "c.b.g.cl.h.pe.precise.PreciseMiddlewareParser", "getMiddlewareConfig", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th5);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        JSONObject jSONObject2 = (JSONObject) objCreateFailure;
                        if (jSONObject2 != null && PreciseMatchHelper.LIZ(gameId, clientABTestKey, jSONObject2) && (strOptString = jSONObject2.optString("middleware_module")) != null && strOptString.length() != 0) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("middleware_module", strOptString);
                            if (jSONObject2.has("supplier_list")) {
                                jSONObject3.put("supplier_list", jSONObject2.opt("supplier_list"));
                            }
                            if (jSONObject2.has("supplier_sdk_type_list")) {
                                jSONObject3.put("supplier_sdk_type_list", jSONObject2.opt("supplier_sdk_type_list"));
                            }
                            if (jSONObject2.has("middleware_extra")) {
                                jSONObject3.put("middleware_extra", jSONObject2.opt("middleware_extra"));
                            }
                            jSONArray.put(jSONObject3);
                        }
                    }
                }
            }
            if (jSONArray.length() > 0) {
                mapEmptyMap = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("middleware_configs", jSONArray));
            } else {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            map3.putAll(mapEmptyMap);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJFF(boolean z, InitFailType type, int i, CGLynxDialogProvider cGLynxDialogProvider, Function0 function0, Function0 function02, C12AE c12ae) {
        boolean z2;
        Intrinsics.checkNotNullParameter(type, "type");
        if (i != 2026) {
            function0 = function02;
        }
        if (cGLynxDialogProvider == 0) {
            function0.invoke();
            return;
        }
        InitFailType.Companion.getClass();
        if (type != InitFailType.INIT_REQUEST && type != InitFailType.ENGINE_INIT) {
            z2 = false;
        } else {
            z2 = true;
        }
        cGLynxDialogProvider.LJJJLL(z, z2, function0, c12ae);
    }
}
