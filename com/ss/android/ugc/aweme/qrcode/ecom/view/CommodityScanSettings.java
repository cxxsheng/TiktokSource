package com.ss.android.ugc.aweme.qrcode.ecom.view;

import X.C776130UPw;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("ecom_scan_commodity_config")
/* loaded from: classes13.dex */
public final class CommodityScanSettings {

    @Group(isDefault = true)
    public static final C776130UPw DEFAULT;
    public static final CommodityScanSettings INSTANCE;
    public static final Lazy config$delegate;
    public static final boolean fixQr2760;

    public final boolean getFixQr2760() {
        return fixQr2760;
    }

    private final C776130UPw getConfig() {
        return (C776130UPw) config$delegate.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0UPw] */
    static {
        CommodityScanSettings commodityScanSettings = new CommodityScanSettings();
        INSTANCE = commodityScanSettings;
        DEFAULT = new Object() { // from class: X.0UPw

            @SerializedName("fix_qr_2760")
            public int LIZ = 1;

            public final int LIZ() {
                return this.LIZ;
            }
        };
        config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(846));
        boolean z = true;
        if (commodityScanSettings.getConfig().LIZ() != 1) {
            z = false;
        }
        fixQr2760 = z;
    }
}
