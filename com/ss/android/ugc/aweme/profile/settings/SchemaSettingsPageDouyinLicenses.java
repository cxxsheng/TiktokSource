package com.ss.android.ugc.aweme.profile.settings;

import android.text.TextUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("schema_settings_page_douyin_licenses")
/* loaded from: classes.dex */
public final class SchemaSettingsPageDouyinLicenses {

    @Group("default")
    public static final String LIZ;
    public static final Lazy LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Boolean] */
    static {
        String str;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue()) {
            str = "aweme://lynxview/?dynamic=1&hide_nav_bar=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10170%2Fgecko%2Fresource%2Faweme_settings_page_douyin_licenses%2Fpages%2Fdouyin_licenses%2Ftemplate.js";
        } else {
            str = "aweme://lynxview/?dynamic=1&hide_nav_bar=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Faweme_settings_page_douyin_licenses%2Fpages%2Fdouyin_licenses%2Ftemplate.js";
        }
        LIZ = str;
        LIZIZ = LazyKt__LazyJVMKt.lazy((SchemaSettingsPageDouyinLicenses$schema$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.profile.settings.SchemaSettingsPageDouyinLicenses$schema$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                String stringValue = SettingsManager.getInstance().getStringValue("schema_settings_page_douyin_licenses", "aweme://lynxview/?dynamic=1&hide_nav_bar=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Faweme_settings_page_douyin_licenses%2Fpages%2Fdouyin_licenses%2Ftemplate.js");
                Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                if (TextUtils.isEmpty(stringValue)) {
                    String str2 = SchemaSettingsPageDouyinLicenses.LIZ;
                    return SchemaSettingsPageDouyinLicenses.LIZ;
                }
                return stringValue;
            }
        });
    }
}
