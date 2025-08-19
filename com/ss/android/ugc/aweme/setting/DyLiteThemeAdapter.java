package com.ss.android.ugc.aweme.setting;

import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class DyLiteThemeAdapter {
    public static final DyLiteThemeAdapter INSTANCE = new DyLiteThemeAdapter();
    public static final Keva firstLaunchKeva;
    public static Boolean hasAdapted;
    public static final String key;

    static {
        Keva repo = Keva.getRepo("privacy_monitor");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        firstLaunchKeva = repo;
        key = "adapted_for_dylite_light_on_android_12";
    }

    public final Boolean getHasAdapted() {
        if (hasAdapted == null) {
            hasAdapted = Boolean.valueOf(firstLaunchKeva.getBoolean(key, false));
        }
        if (hasAdapted == null) {
            hasAdapted = Boolean.FALSE;
        }
        return hasAdapted;
    }

    public final void setHasAdapted(Boolean bool) {
        boolean zBooleanValue;
        Keva keva = firstLaunchKeva;
        String str = key;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        keva.storeBoolean(str, zBooleanValue);
    }
}
