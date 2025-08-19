package com.ss.android.ugc.aweme.profile.settings;

import android.text.TextUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("profile_empty_guide_publish_schema")
/* loaded from: classes.dex */
public final class ProfileEmptyGuidePublishSchemaSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ProfileEmptyGuidePublishSchemaSettings$schema$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.profile.settings.ProfileEmptyGuidePublishSchemaSettings$schema$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = SettingsManager.getInstance().getStringValue("profile_empty_guide_publish_schema", "aweme://studio/composer?config=%7B%22common_data%22%3A%7B%22initial_scene%22%3A1%7D%2C%22camera%22%3A%7B%7D%2C%22biz_data%22%3A%7B%22shoot_way%22%3A%22empty_publish%22%2C%22enter_from%22%3A%22personal_homepage%22%7D%7D");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            if (TextUtils.isEmpty(stringValue)) {
                Lazy lazy = ProfileEmptyGuidePublishSchemaSettings.LIZ;
                return "aweme://studio/composer?config=%7B%22common_data%22%3A%7B%22initial_scene%22%3A1%7D%2C%22camera%22%3A%7B%7D%2C%22biz_data%22%3A%7B%22shoot_way%22%3A%22empty_publish%22%2C%22enter_from%22%3A%22personal_homepage%22%7D%7D";
            }
            return stringValue;
        }
    });
}
