package com.bytedance.forest;

import X.C1528320plT;
import X.C1529570pnU;
import X.C1530670ppG;
import X.C1530850ppY;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.PreloadConfig;
import com.bytedance.forest.model.PreloadType;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.forest.pollyfill.NetWorker;
import com.bytedance.forest.preload.PreLoader;
import com.bytedance.forest.utils.LogUtils;
import com.bytedance.forest.utils.UriParserKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class Forest$preload$task$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Forest a;
    public final /* synthetic */ String b;
    public final /* synthetic */ RequestParams c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ Function1 g;

    public Forest$preload$task$1(Forest forest, String str, RequestParams requestParams, String str2, String str3, boolean z, Function1 function1) {
        this.a = forest;
        this.b = str;
        this.c = requestParams;
        this.d = str2;
        this.e = str3;
        this.f = z;
        this.g = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        String strSubstring;
        PreloadType preloadTypeValueOf;
        String strName;
        PreLoader preLoader = this.a.getPreLoader();
        String str = this.b;
        RequestParams requestParams = this.c;
        String str2 = this.d;
        if (str2 == null) {
            str2 = "";
        }
        requestParams.LJIIIZ = str2;
        requestParams.LJIIJ = this.e;
        preLoader.LJ(str, requestParams);
        C1530850ppY c1530850ppY = new C1530850ppY(this.a.getApplication());
        if (!this.f) {
            c1530850ppY.LJI.LIZIZ(3, "PreloadAPI", false, null, "", new ALambdaS862S0100000_31(this, 102));
            return;
        }
        Request requestLIZ = C1529570pnU.LIZ(this.a, this.c, c1530850ppY, this.b, false);
        if (requestLIZ.getGeckoModel().LIZIZ()) {
            c1530850ppY.LJI.LIZIZ(6, "PreloadAPI", false, null, "", new ALambdaS862S0100000_31(this, 103));
        }
        Forest forest = this.a;
        RequestParams requestParams2 = new RequestParams(Scene.PRELOAD_CONFIG);
        String str3 = this.d;
        if (str3 == null) {
            str3 = "";
        }
        requestParams2.LJIIIZ = str3;
        requestParams2.LJIIJ = this.e;
        requestParams2.LIZIZ().put("rl_container_uuid", requestParams2.LJIIIZ);
        requestParams2.setChannel(requestLIZ.getGeckoModel().getChannel());
        requestParams2.setBundle("preload.json");
        requestParams2.setAccessKey(requestLIZ.getGeckoModel().getAccessKey());
        requestParams2.setDisableBuiltin(true);
        requestParams2.setDisableCdn(true);
        requestParams2.setOnlyLocal(true);
        RequestOperation requestOperationCreateSyncRequest = forest.createSyncRequest("", requestParams2);
        if (requestOperationCreateSyncRequest == null) {
            C1530670ppG.LIZ(c1530850ppY.LJI, 6, "PreloadAPI", "Can not build RequestOperation for preload.json", false, null, null, 56);
            return;
        }
        Response responseExecute = requestOperationCreateSyncRequest.execute();
        Object errorInfo = null;
        if (responseExecute != null && responseExecute.isSucceed()) {
            try {
                Uri uri = Uri.parse(this.b);
                Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
                if (!Intrinsics.areEqual(uri.getScheme(), "http") && !Intrinsics.areEqual(uri.getScheme(), "https")) {
                    z = false;
                } else {
                    z = true;
                }
                Map<String, String> mapLIZ = UriParserKt.LIZ(uri);
                if (z) {
                    strSubstring = this.b;
                    if (StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring, "?", 0, false, 6, (Object) null) != -1 || strSubstring == null) {
                        String str4 = this.b;
                        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str4, "?", 0, false, 6, (Object) null);
                        if (str4 != null) {
                            strSubstring = str4.substring(0, iIndexOf$default);
                            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }
                    }
                } else {
                    strSubstring = this.b;
                }
                byte[] bArrProvideBytes = responseExecute.provideBytes();
                if (bArrProvideBytes == null) {
                    Intrinsics.throwNpe();
                }
                JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(new JSONObject(new String(bArrProvideBytes, Charsets.UTF_8)), strSubstring);
                if ((jSONObject instanceof JSONObject) && jSONObject != null) {
                    int i = C1528320plT.LIZIZ[this.c.LJJIFFI.ordinal()];
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            Object objRemove = jSONObject.remove("type");
                            if (!(objRemove instanceof String)) {
                                objRemove = null;
                            }
                            String str5 = (String) objRemove;
                            if (str5 != null && str5.length() != 0) {
                                strName = str5.toUpperCase();
                                Intrinsics.checkExpressionValueIsNotNull(strName, "(this as java.lang.String).toUpperCase()");
                            } else {
                                strName = PreloadType.LYNX.name();
                            }
                            preloadTypeValueOf = PreloadType.valueOf(strName);
                        } else {
                            preloadTypeValueOf = PreloadType.LYNX;
                        }
                    } else {
                        preloadTypeValueOf = PreloadType.WEB;
                    }
                    Forest forest2 = this.a;
                    boolean zLIZLLL = this.c.LIZLLL();
                    RequestParams requestParams3 = this.c;
                    NetWorker netWorker = requestParams3.LJIILLIIL;
                    if (netWorker == null) {
                        netWorker = NetWorker.Downloader;
                    }
                    PreloadConfig preloadConfig = new PreloadConfig(preloadTypeValueOf, forest2.parseSubResourceConfig(jSONObject, mapLIZ, zLIZLLL, netWorker, requestParams3.LJIJ, this.g));
                    Object obj = this.c.LIZIZ().get("x-forest-preload-from");
                    if (obj instanceof String) {
                        errorInfo = obj;
                    }
                    preloadConfig.LIZ = (String) errorInfo;
                    preloadConfig.LIZIZ = this.c.LJIIIIZZ();
                    this.a.preload(preloadConfig, this.d, this.e);
                    return;
                }
                LogUtils.INSTANCE.e("PreloadAPI", "Building PreloadConfig for " + this.b + " failed, no matched item in preload.json", null);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.for2.Forest$preload$task$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                LogUtils.INSTANCE.e("PreloadAPI", "Building PreloadConfig for " + this.b + " failed, " + th, null);
                return;
            }
        }
        C1530670ppG c1530670ppG = c1530850ppY.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Getting preload.json failed, msg: ");
        if (responseExecute != null) {
            errorInfo = responseExecute.getErrorInfo();
        }
        sb.append(errorInfo);
        C1530670ppG.LIZ(c1530670ppG, 6, "PreloadAPI", StringBuilderCache.release(sb), false, null, null, 56);
    }
}
