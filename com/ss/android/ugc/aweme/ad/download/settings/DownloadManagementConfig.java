package com.ss.android.ugc.aweme.ad.download.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("download_management_url")
/* loaded from: classes.dex */
public final class DownloadManagementConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DownloadManagementConfig$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.ad.download.settings.DownloadManagementConfig$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = SettingsManager.getInstance().getStringValue("download_management_url", "https://apps.bytesfield.com/app/download?from_scene=cancel_dialog");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            return stringValue;
        }
    });
}
