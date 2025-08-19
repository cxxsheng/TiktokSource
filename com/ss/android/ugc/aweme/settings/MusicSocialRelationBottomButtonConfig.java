package com.ss.android.ugc.aweme.settings;

import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.abtest.bean.DownloadComplianceKeysButtonTextChange;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@SettingsKey("social_bottom_bar_text")
/* loaded from: classes42.dex */
public final class MusicSocialRelationBottomButtonConfig {
    public static final Lazy LIZ;

    static {
        if (!DownloadComplianceKeysButtonTextChange.LIZ()) {
            DownloadComplianceKeysButtonTextChange.LIZIZ();
        }
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(552));
    }

    public static String LIZ() {
        Lazy lazy = LIZ;
        if (!StringsKt__StringsKt.isBlank((String) lazy.getValue()) && !Intrinsics.areEqual(lazy.getValue(), "去汽水听 TA 喜欢的音乐")) {
            return (String) lazy.getValue();
        }
        if (DownloadComplianceKeysButtonTextChange.LIZ()) {
            return "下载汽水听 TA 喜欢的音乐";
        }
        if (!DownloadComplianceKeysButtonTextChange.LIZIZ()) {
            return "去汽水听 TA 喜欢的音乐";
        }
        return "去听 TA 喜欢的音乐";
    }
}
