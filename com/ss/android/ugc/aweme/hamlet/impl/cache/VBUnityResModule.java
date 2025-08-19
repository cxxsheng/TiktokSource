package com.ss.android.ugc.aweme.hamlet.impl.cache;

import X.C12Q3;
import X.C12TL;
import X.C12TM;
import X.C19793812Pt;
import X.InterfaceC19793612Pr;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.hamlet.impl.cache.HamletCacheManager;
import com.ss.android.ugc.aweme.hamlet.impl.cache.VBUnityResModule;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridgeModule;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeContext;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeManager;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeMethod;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeParam;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class VBUnityResModule implements IVBridgeModule {
    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridgeModule
    public String getBridgeTunnel() {
        return "tunnel_unity_native";
    }

    @VBridgeMethod(callName = "nativeLoadRes")
    public final void loadRes(@VBridgeParam VBridgeContext context, @VBridgeParam(optional = true, value = "res_tag") String str, @VBridgeParam(optional = true, value = "res_id") final String str2, @VBridgeParam("res_url") final String resUrl, @VBridgeParam("extension") String extName) throws JSONException {
        final HamletCacheManager.ResType type;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resUrl, "resUrl");
        Intrinsics.checkNotNullParameter(extName, "extName");
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unity@loadRes: resTag:");
        sb.append(str);
        sb.append(", resId:");
        sb.append(str2);
        sb.append(", resUrl:");
        sb.append(resUrl);
        sb.append(", extension:");
        sb.append(extName);
        LogUtil.LIZ("HamletCacheManager", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            if (Intrinsics.areEqual(str, "Hamlet-Scene-Resource")) {
                type = HamletCacheManager.ResType.UNITY_WORLD;
            } else if (Intrinsics.areEqual(str, "Hamlet-Pet-Resource")) {
                type = HamletCacheManager.ResType.UNITY_AVATAR;
            } else {
                type = HamletCacheManager.ResType.UNITY_OTHER;
            }
        } else {
            type = HamletCacheManager.ResType.UNITY_OTHER;
        }
        File fileLJ = HamletCacheManager.LJ(resUrl, extName, str2, type);
        String str3 = "unity_res";
        if (fileLJ.exists()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", fileLJ.getAbsolutePath());
            jSONObject.put("res_id", str2);
            jSONObject.put("res_url", resUrl);
            context.callBackResult(jSONObject);
            HamletCacheManager.LJIIJ(str, resUrl, extName, str2, type);
            C12TM.LIZIZ(str2, resUrl, true);
            if (str != null) {
                str3 = str;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("md5:");
            sb2.append(str2);
            WorldTechMonitor.monitorResCacheHit(str3, resUrl, StringBuilderCache.release(sb2), true);
            return;
        }
        if (!StringsKt__StringsJVMKt.startsWith(resUrl, "http", true) && !StringsKt__StringsJVMKt.startsWith(resUrl, "https", true)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("invalid url:");
            sb3.append(resUrl);
            WorldTechMonitor.monitorException("unity_load_res", StringBuilderCache.release(sb3));
            onLoadResProgressUpdate$default(this, str2, resUrl, 0.0f, null, -1, 0, null, 96, null);
            return;
        }
        if (str != null) {
            str3 = str;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("md5:");
        sb4.append(str2);
        WorldTechMonitor.monitorResCacheHit(str3, resUrl, StringBuilderCache.release(sb4), false);
        final String strLIZLLL = null;
        if (StringExtKt.isNotNullOrEmpty(str2)) {
            Intrinsics.checkNotNull(str2);
            if (StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "/", false, 2, (Object) null)) {
                strLIZLLL = C12TL.LIZLLL(str2);
            } else {
                strLIZLLL = str2;
            }
            if (strLIZLLL != null && !Intrinsics.areEqual(strLIZLLL, str2)) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("unity@resId:");
                sb5.append(str2);
                sb5.append(" to md5:");
                sb5.append(strLIZLLL);
                LogUtil.LIZ("HamletCacheManager", StringBuilderCache.release(sb5));
            }
        }
        InterfaceC19793612Pr interfaceC19793612Pr = new InterfaceC19793612Pr() { // from class: X.12Q8
            @Override // X.InterfaceC19793612Pr
            public final void onCanceled(DownloadInfo downloadInfo) {
            }

            @Override // X.InterfaceC19793612Pr
            public final void onPause(DownloadInfo downloadInfo) {
            }

            @Override // X.InterfaceC19793612Pr
            public final void onPrepare(DownloadInfo downloadInfo) {
            }

            @Override // X.InterfaceC19793612Pr
            public final void onStart(DownloadInfo downloadInfo) {
            }

            @Override // X.InterfaceC19793612Pr
            public final void onProgress(float f) {
                VBUnityResModule.onLoadResProgressUpdate$default(this, str2, resUrl, f, null, 0, 0, null, 96, null);
            }

            @Override // X.InterfaceC19793612Pr
            public final void onSuccess(String localPath) {
                Intrinsics.checkNotNullParameter(localPath, "localPath");
                C12TM.LIZIZ(str2, resUrl, false);
                VBUnityResModule.onLoadResProgressUpdate$default(this, str2, resUrl, 100.0f, localPath, 1, 0, null, 96, null);
            }

            @Override // X.InterfaceC19793612Pr
            public final void onFailed(BaseException baseException) {
                WorldTechMonitor.monitorException("unity_load_res", baseException);
                int errorCode = 0;
                C12TM.LIZIZ(str2, resUrl, false);
                VBUnityResModule vBUnityResModule = this;
                String str4 = str2;
                String str5 = resUrl;
                if (baseException != null) {
                    errorCode = baseException.getErrorCode();
                }
                VBUnityResModule.onLoadResProgressUpdate$default(vBUnityResModule, str4, str5, 0.0f, null, -1, errorCode, null, 64, null);
            }
        };
        Intrinsics.checkNotNullParameter(type, "type");
        if (StringExtKt.isNotNullOrEmpty(strLIZLLL)) {
            Map<String, C12Q3> map = C19793812Pt.LIZ;
            C12Q3 c12q3 = (C12Q3) ((LinkedHashMap) map).get(strLIZLLL);
            if (c12q3 != null && Intrinsics.areEqual(c12q3.LIZ, strLIZLLL)) {
                ((CopyOnWriteArrayList) c12q3.LIZIZ).add(interfaceC19793612Pr);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(type.getValue());
                sb6.append("@[Downloader] mergeDownloadIfNeed add task to list(");
                sb6.append(((CopyOnWriteArrayList) c12q3.LIZIZ).size());
                sb6.append(")-> md5:");
                sb6.append(strLIZLLL);
                sb6.append(",url:");
                sb6.append(resUrl);
                LogUtil.LIZLLL("HamletCacheManager", StringBuilderCache.release(sb6));
                return;
            }
            C12Q3 c12q32 = new C12Q3();
            c12q32.LIZ = strLIZLLL;
            ((CopyOnWriteArrayList) c12q32.LIZIZ).add(interfaceC19793612Pr);
            Intrinsics.checkNotNull(strLIZLLL);
            map.put(strLIZLLL, c12q32);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(type.getValue());
            sb7.append("@[Downloader] mergeDownloadIfNeed task start-> md5:");
            sb7.append(strLIZLLL);
            sb7.append(",url:");
            sb7.append(resUrl);
            LogUtil.LIZLLL("HamletCacheManager", StringBuilderCache.release(sb7));
            C19793812Pt.LIZ(str, str2, resUrl, strLIZLLL, extName, type, new InterfaceC19793612Pr() { // from class: X.12Ps
                @Override // X.InterfaceC19793612Pr
                public final void onCanceled(DownloadInfo downloadInfo) {
                    C12Q3 c12q33;
                    String str4 = strLIZLLL;
                    HamletCacheManager.ResType resType = type;
                    if (str4 != null && (c12q33 = (C12Q3) ((LinkedHashMap) C19793812Pt.LIZ).get(str4)) != null) {
                        Iterator it = ((CopyOnWriteArrayList) c12q33.LIZIZ).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC19793612Pr) it.next()).onCanceled(downloadInfo);
                        }
                        C19793812Pt.LIZ.remove(str4);
                        Lazy lazy2 = LogUtil.LIZ;
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append(resType.getValue());
                        sb8.append("@[Downloader] mergeCallbackCanceled(");
                        sb8.append(((CopyOnWriteArrayList) c12q33.LIZIZ).size());
                        sb8.append(") ->");
                        sb8.append(str4);
                        LogUtil.LIZLLL("HamletCacheManager", StringBuilderCache.release(sb8));
                    }
                }

                @Override // X.InterfaceC19793612Pr
                public final void onFailed(BaseException baseException) {
                    C12Q3 c12q33;
                    String str4 = strLIZLLL;
                    HamletCacheManager.ResType resType = type;
                    if (str4 != null && (c12q33 = (C12Q3) ((LinkedHashMap) C19793812Pt.LIZ).get(str4)) != null) {
                        Iterator it = ((CopyOnWriteArrayList) c12q33.LIZIZ).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC19793612Pr) it.next()).onFailed(baseException);
                        }
                        C19793812Pt.LIZ.remove(str4);
                        Lazy lazy2 = LogUtil.LIZ;
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append(resType.getValue());
                        sb8.append("@[Downloader] mergeCallbackFailed(");
                        sb8.append(((CopyOnWriteArrayList) c12q33.LIZIZ).size());
                        sb8.append(") ->");
                        sb8.append(str4);
                        LogUtil.LIZLLL("HamletCacheManager", StringBuilderCache.release(sb8));
                    }
                }

                @Override // X.InterfaceC19793612Pr
                public final void onPause(DownloadInfo downloadInfo) {
                    C12Q3 c12q33;
                    String str4 = strLIZLLL;
                    HamletCacheManager.ResType resType = type;
                    if (str4 != null && (c12q33 = (C12Q3) ((LinkedHashMap) C19793812Pt.LIZ).get(str4)) != null) {
                        Iterator it = ((CopyOnWriteArrayList) c12q33.LIZIZ).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC19793612Pr) it.next()).onPause(downloadInfo);
                        }
                        C19793812Pt.LIZ.remove(str4);
                        Lazy lazy2 = LogUtil.LIZ;
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append(resType.getValue());
                        sb8.append("@[Downloader] mergeCallbackPaused(");
                        sb8.append(((CopyOnWriteArrayList) c12q33.LIZIZ).size());
                        sb8.append(") ->");
                        sb8.append(str4);
                        LogUtil.LIZLLL("HamletCacheManager", StringBuilderCache.release(sb8));
                    }
                }

                @Override // X.InterfaceC19793612Pr
                public final void onPrepare(DownloadInfo downloadInfo) {
                    C12Q3 c12q33;
                    String str4 = strLIZLLL;
                    HamletCacheManager.ResType resType = type;
                    if (str4 != null && (c12q33 = (C12Q3) ((LinkedHashMap) C19793812Pt.LIZ).get(str4)) != null) {
                        Iterator it = ((CopyOnWriteArrayList) c12q33.LIZIZ).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC19793612Pr) it.next()).onPrepare(downloadInfo);
                        }
                        Lazy lazy2 = LogUtil.LIZ;
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append(resType.getValue());
                        sb8.append("@[Downloader] mergeCallbackPrepare(");
                        sb8.append(((CopyOnWriteArrayList) c12q33.LIZIZ).size());
                        sb8.append(") ->");
                        sb8.append(str4);
                        LogUtil.LIZLLL("HamletCacheManager", StringBuilderCache.release(sb8));
                    }
                }

                @Override // X.InterfaceC19793612Pr
                public final void onProgress(float f) {
                    C12Q3 c12q33;
                    String str4 = strLIZLLL;
                    HamletCacheManager.ResType resType = type;
                    if (str4 != null && (c12q33 = (C12Q3) ((LinkedHashMap) C19793812Pt.LIZ).get(str4)) != null) {
                        Iterator it = ((CopyOnWriteArrayList) c12q33.LIZIZ).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC19793612Pr) it.next()).onProgress(f);
                        }
                        Lazy lazy2 = LogUtil.LIZ;
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append(resType.getValue());
                        sb8.append("@[Downloader] mergeCallbackProgress(");
                        sb8.append(((CopyOnWriteArrayList) c12q33.LIZIZ).size());
                        sb8.append(") ->");
                        sb8.append(str4);
                        sb8.append(':');
                        sb8.append(f);
                        LogUtil.LIZLLL("HamletCacheManager", StringBuilderCache.release(sb8));
                    }
                }

                @Override // X.InterfaceC19793612Pr
                public final void onStart(DownloadInfo downloadInfo) {
                    C12Q3 c12q33;
                    String str4 = strLIZLLL;
                    HamletCacheManager.ResType resType = type;
                    if (str4 != null && (c12q33 = (C12Q3) ((LinkedHashMap) C19793812Pt.LIZ).get(str4)) != null) {
                        Iterator it = ((CopyOnWriteArrayList) c12q33.LIZIZ).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC19793612Pr) it.next()).onStart(downloadInfo);
                        }
                        Lazy lazy2 = LogUtil.LIZ;
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append(resType.getValue());
                        sb8.append("@[Downloader] mergeCallbackStart(");
                        sb8.append(((CopyOnWriteArrayList) c12q33.LIZIZ).size());
                        sb8.append(") ->");
                        sb8.append(str4);
                        LogUtil.LIZLLL("HamletCacheManager", StringBuilderCache.release(sb8));
                    }
                }

                @Override // X.InterfaceC19793612Pr
                public final void onSuccess(String localPath) {
                    C12Q3 c12q33;
                    Intrinsics.checkNotNullParameter(localPath, "localPath");
                    String str4 = strLIZLLL;
                    HamletCacheManager.ResType resType = type;
                    if (str4 != null && (c12q33 = (C12Q3) ((LinkedHashMap) C19793812Pt.LIZ).get(str4)) != null) {
                        Iterator it = ((CopyOnWriteArrayList) c12q33.LIZIZ).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC19793612Pr) it.next()).onSuccess(localPath);
                        }
                        C19793812Pt.LIZ.remove(str4);
                        Lazy lazy2 = LogUtil.LIZ;
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append(resType.getValue());
                        sb8.append("@[Downloader] mergeCallbackSuccess(");
                        sb8.append(((CopyOnWriteArrayList) c12q33.LIZIZ).size());
                        sb8.append(") ->");
                        sb8.append(str4);
                        LogUtil.LIZLLL("HamletCacheManager", StringBuilderCache.release(sb8));
                    }
                }
            }, true, false, 256);
            return;
        }
        C19793812Pt.LIZ(str, str2, resUrl, strLIZLLL, extName, type, interfaceC19793612Pr, true, false, 256);
    }

    private final void onLoadResProgressUpdate(String str, String str2, float f, String str3, int i, int i2, VBridgeCallback vBridgeCallback) {
        VBridgeManager.call(VBridgeManager.TUNNEL_UNITY, "nativeLoadResProgressUpdate", MapsKt__MapsKt.mapOf(TuplesKt.to("res_id", str), TuplesKt.to("res_url", str2), TuplesKt.to("progress", Float.valueOf(f)), TuplesKt.to("url", str3), TuplesKt.to("result", Integer.valueOf(i)), TuplesKt.to("error_code", Integer.valueOf(i2))), vBridgeCallback);
    }

    public static /* synthetic */ void onLoadResProgressUpdate$default(VBUnityResModule vBUnityResModule, String str, String str2, float f, String str3, int i, int i2, VBridgeCallback vBridgeCallback, int i3, Object obj) {
        if ((i3 & 32) != 0) {
            i2 = 0;
        }
        if ((i3 & 64) != 0) {
            vBridgeCallback = null;
        }
        vBUnityResModule.onLoadResProgressUpdate(str, str2, f, str3, i, i2, vBridgeCallback);
    }
}
