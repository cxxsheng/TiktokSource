package com.ss.android.ugc.aweme.miniapp_impl.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("anchor_product_mount_button_timeout_time")
/* loaded from: classes30.dex */
public final class ProductShelfConfigSettings {
    public static final ProductShelfConfigSettings INSTANCE = new ProductShelfConfigSettings();

    @Group(isDefault = true)
    public static final ProductShelfConfig LIZ = new ProductShelfConfig();

    public final ProductShelfConfig getProductShelfConfig() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            ProductShelfConfig productShelfConfig = LIZ;
            Object valueSafely = settingsManager.getValueSafely("anchor_product_mount_button_timeout_time", ProductShelfConfig.class, productShelfConfig);
            if (valueSafely instanceof ProductShelfConfig) {
                ProductShelfConfig productShelfConfig2 = (ProductShelfConfig) valueSafely;
                if (productShelfConfig2 != null) {
                    return productShelfConfig2;
                }
            }
            return productShelfConfig;
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.set1.pro133", "gpro5she2con", "java/lang/NullPointerException", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
