package com.tt.miniapp.permission;

import com.bytedance.bdp.appbase.base.event.BdpAppEventHelper;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public final class PhoneNumberAuthHelper {
    public static final PhoneNumberAuthHelper INSTANCE = new PhoneNumberAuthHelper();

    public final String buildAddPhonePageSchema(BdpAppContext appContext, boolean z) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        StringBuilder sb = new StringBuilder(AuthorizeConfig.Companion.getAddPhoneNumberSchema());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("&appid=");
        sb2.append(appContext.getAppInfo().getAppId());
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("&tea_common_params=");
        sb3.append(BdpAppEventHelper.getCommonParamsJSON(appContext.getAppInfo()));
        sb.append(StringBuilderCache.release(sb3));
        sb.append("&from_scene=1");
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("&second_confirm=");
        sb4.append(z);
        sb.append(StringBuilderCache.release(sb4));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder(AuthorizeC…m}\")\n        }.toString()");
        return string;
    }

    public final String buildManagePhonePageSchema(BdpAppContext appContext, JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        StringBuilder sb = new StringBuilder(AuthorizeConfig.Companion.getManagePhoneNumberSchema());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("&appid=");
        sb2.append(appContext.getAppInfo().getAppId());
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("&tea_common_params=");
        sb3.append(BdpAppEventHelper.getCommonParamsJSON(appContext.getAppInfo()));
        sb.append(StringBuilderCache.release(sb3));
        if (jSONArray != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("&mobile_list=");
            sb4.append(jSONArray);
            sb.append(StringBuilderCache.release(sb4));
            sb.append("&from_scene=1");
        } else {
            sb.append("&from_scene=0");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder(AuthorizeC…   }\n        }.toString()");
        return string;
    }
}
