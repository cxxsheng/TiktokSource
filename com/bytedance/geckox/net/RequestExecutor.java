package com.bytedance.geckox.net;

import X.C1557550qWc;
import X.C1560290qb2;
import X.C1560490qbM;
import X.C1560530qbQ;
import X.C1560840qbv;
import X.C345870DaQ;
import X.InterfaceC1560550qbS;
import android.util.Pair;
import com.bytedance.geckox.AppSettingsManager;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.settings.model.GlobalConfigSettings;
import com.bytedance.iesgurd.model.RequestBodyBase;
import com.bytedance.iesgurd.settings.GlobalSettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class RequestExecutor {
    public static final /* synthetic */ int LJFF = 0;
    public final RequestBodyBase LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final Function1<Response, Unit> LJ;

    private final native void encrypt(String str, String str2);

    static {
        C1560530qbQ.LIZ.getClass();
        C1560530qbQ.LIZ("gecko_encrypt");
    }

    public final void LIZIZ() {
        AppSettingsManager appSettingsManagerInst = AppSettingsManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(appSettingsManagerInst, "AppSettingsManager.inst()");
        AppSettingsManager.IGeckoAppSettings geckoAppSettings = appSettingsManagerInst.getGeckoAppSettings();
        if (geckoAppSettings != null && !geckoAppSettings.LJIIIIZZ()) {
            LIZ();
        } else {
            encrypt(this.LIZ.getCommon().getEncryptStr(), this.LIZ.getAuth().getRandom());
        }
    }

    public final void LIZ() {
        Response responseDoPost;
        Pair<String, String> requestTagHeader;
        String requestBodyStr = GsonProtectorUtils.toJson(C345870DaQ.LIZIZ.LIZ, this.LIZ);
        GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
        GeckoGlobalConfig config = geckoGlobalManagerInst.getGlobalConfig();
        Intrinsics.checkExpressionValueIsNotNull(config, "config");
        INetWork netWork = config.getNetWork();
        if (netWork instanceof InterfaceC1560550qbS) {
            HashMap map = new HashMap();
            GeckoGlobalConfig.IRequestTagHeaderProvider requestTagHeaderProvider = config.getRequestTagHeaderProvider();
            if (requestTagHeaderProvider != null && (requestTagHeader = requestTagHeaderProvider.getRequestTagHeader(this.LIZJ)) != null) {
                Object obj = requestTagHeader.first;
                Intrinsics.checkExpressionValueIsNotNull(obj, "header.first");
                Object obj2 = requestTagHeader.second;
                Intrinsics.checkExpressionValueIsNotNull(obj2, "header.second");
                map.put(obj, obj2);
            }
            String str = this.LIZLLL;
            if (str != null) {
                map.put("x-gecko-probe", str);
                C1560290qb2.LIZIZ("request_start", str, this.LIZIZ);
            }
            String str2 = this.LIZIZ;
            Intrinsics.checkExpressionValueIsNotNull(requestBodyStr, "requestBodyStr");
            responseDoPost = ((InterfaceC1560550qbS) netWork).doPost(str2, requestBodyStr, map);
            Intrinsics.checkExpressionValueIsNotNull(responseDoPost, "netWork.doPost(url, requestBody, headers)");
        } else {
            Intrinsics.checkExpressionValueIsNotNull(netWork, "netWork");
            String str3 = this.LIZIZ;
            Intrinsics.checkExpressionValueIsNotNull(requestBodyStr, "requestBodyStr");
            responseDoPost = netWork.doPost(str3, requestBodyStr);
            Intrinsics.checkExpressionValueIsNotNull(responseDoPost, "netWork.doPost(url, requestBody)");
        }
        if (config.getEnv() != GeckoGlobalConfig.ENVType.PROD) {
            String str4 = responseDoPost.headers.get("X-Gecko-Tt-Env");
            if (str4 == null || str4.length() == 0) {
                str4 = responseDoPost.headers.get("x-gecko-tt-env");
            }
            C1560490qbM c1560490qbM = C1560840qbv.LIZ;
            String strLIZ = c1560490qbM.LIZ(config.getContext(), "gecko_x_tt_env", null);
            if (str4 != null && (true ^ Intrinsics.areEqual(str4, strLIZ))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("X-Gecko-Tt-Env change from ");
                sb.append(strLIZ);
                sb.append(" to ");
                sb.append(str4);
                sb.append(", delete all resources");
                GeckoLogger.LIZ(StringBuilderCache.release(sb));
                C1557550qWc.LIZ();
                GlobalConfigSettings globalConfigSettings = GlobalSettingsManager.LIZ;
                GlobalSettingsManager.LIZIZ();
                c1560490qbM.LIZJ(config.getContext(), "gecko_x_tt_env", str4);
            }
        }
        this.LJ.invoke(responseDoPost);
    }

    public final void proceedRequest(String str) {
        if (str != null) {
            this.LIZ.getAuth().setSign(StringsKt__StringsKt.trim((CharSequence) str).toString());
        }
        LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RequestExecutor(RequestBodyBase requestBodyBase, String str, boolean z, String str2, Function1<? super Response, Unit> function1) {
        this.LIZ = requestBodyBase;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = str2;
        this.LJ = function1;
    }
}
