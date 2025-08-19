package com.tt.miniapp.pageextract;

import X.AbstractC496610JSu;
import X.C496620JSv;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import java.util.Locale;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GetPageTextAndImageApiHandler extends AbstractC496610JSu {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetPageTextAndImageApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC496610JSu
    public void handleApi(C496620JSv paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_page_extract_info_config");
        if (settings != null && settings.optBoolean("enable", false)) {
            String str = paramParser.LIZJ;
            if (str != null && str.length() != 0) {
                String str2 = paramParser.LIZJ;
                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.crypto");
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                String upperCase = str2.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                if (Intrinsics.areEqual(upperCase, "AES")) {
                    String str3 = paramParser.LIZLLL;
                    if (str3 == null || str3.length() == 0) {
                        callbackKeyIsNull();
                        return;
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unsupported encryption algorithm: ");
                    sb.append(paramParser.LIZJ);
                    callbackInternalError(StringBuilderCache.release(sb));
                    return;
                }
            }
            BdpPool.runOnMain(new ALambdaS285S0300000_11(this, settings, paramParser, 50));
            return;
        }
        callbackSettingSwitchOff();
    }
}
