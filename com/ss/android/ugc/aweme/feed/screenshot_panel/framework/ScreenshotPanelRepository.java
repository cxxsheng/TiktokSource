package com.ss.android.ugc.aweme.feed.screenshot_panel.framework;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ScreenshotPanelRepository {
    public static final /* synthetic */ int LIZ = 0;

    /* loaded from: classes23.dex */
    public static final class Setting {
        public static Boolean LIZ;
        public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(BuildConfig.VERSION_CODE));

        @JvmStatic
        public static final boolean LIZJ() {
            return ((Keva) LIZIZ.getValue()).getBoolean("screenshot_panel_by_user", !AccountProxyService.userService().getCurUser().isSecret());
        }

        @JvmStatic
        public static final boolean LIZIZ(String from) {
            Intrinsics.checkNotNullParameter(from, "from");
            Boolean bool = LIZ;
            if (bool != null) {
                return bool.booleanValue();
            }
            return ((Keva) LIZIZ.getValue()).getBoolean("ss_p_enable", !AccountProxyService.userService().getCurUser().isSecret());
        }

        @JvmStatic
        public static final void LIZ(String from, boolean z) {
            Intrinsics.checkNotNullParameter(from, "from");
            LIZ = Boolean.valueOf(z);
            ((Keva) LIZIZ.getValue()).storeBoolean("ss_p_enable", z);
        }
    }
}
