package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_join_group_gift_schema")
/* loaded from: classes.dex */
public final class IMJoinGroupGiftSchemaSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMJoinGroupGiftSchemaSetting$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.IMJoinGroupGiftSchemaSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("im_join_group_gift_schema", "snssdk3102://microapp?version=v2&app_id=tt9823ee9e0718ea9c&scene=121003&version_type=current&start_page=pages%2Fdiscount-coupon%2Fhome%2Fpage%2Findex%3Ftype%3Dcoupon&bdp_log=%7B%22launch_from%22%3A%22common_functions%22%7D&bdpsum=073a3b0");
        }
    });
}
