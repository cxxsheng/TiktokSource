package com.ss.android.ugc.aweme.content.settings;

import X.C0KNV;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

@SettingsKey("poi_content_setting")
/* loaded from: classes5.dex */
public final class PoiContentSetting {
    public static final PoiContentSetting LIZ = new PoiContentSetting();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(101));

    public static boolean LIZIZ() {
        if (LIZJ() && LIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZ() {
        boolean z;
        C0KNV c0knv = (C0KNV) SettingsManager.getInstance().getValueSafely("poi_content_setting", C0KNV.class, null);
        if (c0knv != null && c0knv.LIZLLL() == 0) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    public static boolean LIZJ() {
        C0KNV c0knv = (C0KNV) SettingsManager.getInstance().getValueSafely("poi_content_setting", C0KNV.class, null);
        if (c0knv == null || c0knv.LJI() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL() {
        C0KNV c0knv = (C0KNV) SettingsManager.getInstance().getValueSafely("poi_content_setting", C0KNV.class, null);
        if (c0knv != null && c0knv.LJIIJ() == 1) {
            return true;
        }
        return false;
    }

    public final boolean enableTransferImgKeva() {
        C0KNV c0knv = (C0KNV) SettingsManager.getInstance().getValueSafely("poi_content_setting", C0KNV.class, null);
        boolean z = false;
        if (c0knv != null && c0knv.LJIIL() == 0) {
            z = true;
        }
        return !z;
    }
}
