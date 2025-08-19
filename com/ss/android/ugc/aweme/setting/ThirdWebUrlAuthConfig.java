package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("third_web_url_auth_config")
/* loaded from: classes17.dex */
public final class ThirdWebUrlAuthConfig {
    public static ThirdWebUrlAuthModel inst;
    public static final ThirdWebUrlAuthConfig INSTANCE = new ThirdWebUrlAuthConfig();

    @Group(isDefault = true)
    public static final ThirdWebUrlAuthModel DEFAULT = new ThirdWebUrlAuthModel();

    public final ThirdWebUrlAuthModel getDEFAULT() {
        return DEFAULT;
    }

    public final ThirdWebUrlAuthModel getInst() {
        return inst;
    }

    @JvmStatic
    public static final ThirdWebUrlAuthModel getThirdWebUrlAuthConfig() {
        ThirdWebUrlAuthModel thirdWebUrlAuthModel = inst;
        if (thirdWebUrlAuthModel == null) {
            SettingsManager settingsManager = SettingsManager.getInstance();
            ThirdWebUrlAuthModel thirdWebUrlAuthModel2 = DEFAULT;
            ThirdWebUrlAuthModel thirdWebUrlAuthModel3 = (ThirdWebUrlAuthModel) settingsManager.getValueSafely("third_web_url_auth_config", ThirdWebUrlAuthModel.class, thirdWebUrlAuthModel2);
            inst = thirdWebUrlAuthModel3;
            if (thirdWebUrlAuthModel3 != null) {
                return thirdWebUrlAuthModel3;
            }
            return thirdWebUrlAuthModel2;
        }
        Intrinsics.checkNotNull(thirdWebUrlAuthModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.setting.ThirdWebUrlAuthModel");
        return thirdWebUrlAuthModel;
    }

    public final void setInst(ThirdWebUrlAuthModel thirdWebUrlAuthModel) {
        inst = thirdWebUrlAuthModel;
    }
}
