package com.tt.miniapp.caniuse;

import X.AbstractC1794660wh3;
import X.C1794650wh2;
import X.C1794670wh4;
import X.C483300Iqb;
import android.app.Application;
import android.util.Log;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public final class ApiCanIUseHandler extends AbstractC1794660wh3 {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    private final boolean isSupportHeic() {
        Application applicationContext = getContext().getApplicationContext();
        Settings settings = Settings.BDP_COMPONENT_IMAGE;
        boolean zOptBoolean = SettingsDAO.getJSONObject(applicationContext, settings).optBoolean("enable");
        double dOptDouble = SettingsDAO.getJSONObject(getContext().getApplicationContext(), Settings.BDP_DEVICE_SCORES).optDouble("overall", 0.0d);
        double dOptDouble2 = SettingsDAO.getJSONObject(getContext().getApplicationContext(), settings).optDouble("min_performance_score", 0.0d);
        boolean zIsFeatureSupport = C483300Iqb.b.isFeatureSupport(8);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSupportHeic ");
        sb.append(zOptBoolean);
        sb.append(", ");
        sb.append(dOptDouble);
        sb.append(", ");
        sb.append(dOptDouble2);
        sb.append(", ");
        sb.append(zIsFeatureSupport);
        BdpLogger.i("ApiCanIUseHandler", StringBuilderCache.release(sb));
        if (zOptBoolean && dOptDouble >= dOptDouble2 && zIsFeatureSupport) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiCanIUseHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC1794660wh3
    public ApiCallbackData handleApi(C1794650wh2 paramParser, ApiInvokeInfo apiInvokeInfo) {
        boolean zIsSupportHeic;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        try {
            JSONArray jSONArray = paramParser.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(jSONArray, "paramParser.type");
            JSONArray jSONArray2 = new JSONArray();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                if (Intrinsics.areEqual(JSONArrayProtectorUtils.getString(jSONArray, i), "image.media-type.heic")) {
                    zIsSupportHeic = isSupportHeic();
                } else {
                    zIsSupportHeic = false;
                }
                jSONArray2.put(zIsSupportHeic);
            }
            C1794670wh4 c1794670wh4 = new C1794670wh4();
            c1794670wh4.LIZ.put("supported", jSONArray2);
            return buildOkResult(c1794670wh4.LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.can16.api35", "hapi", "java/lang/Throwable", ProfileManager.VERSION);
            String stackTraceString = Log.getStackTraceString(th);
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(t)");
            return buildInternalError(stackTraceString);
        }
    }
}
