package com.ss.android.ugc.aweme.account.business.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

@SettingsKey("account_pad_screen_size_settings")
/* loaded from: classes13.dex */
public final class AccountPadScreenSizeSettings {
    public static final AccountScreenSizeConfig LIZ;

    public static final class AccountScreenSizeConfig {

        @SerializedName("height")
        public final int height;

        @SerializedName("width")
        public final int width;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.width), Integer.valueOf(this.height)};
        }

        public final AccountScreenSizeConfig copy(int i, int i2) {
            return new AccountScreenSizeConfig(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof AccountScreenSizeConfig) {
                return CheckNpe.checkEqual(((AccountScreenSizeConfig) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("AccountPadScreenSizeSettings$AccountScreenSizeConfig:%s,%s", getObjects());
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getWidth() {
            return this.width;
        }

        public AccountScreenSizeConfig() {
            this(592, 640);
        }

        public AccountScreenSizeConfig(int i, int i2) {
            this.width = i;
            this.height = i2;
        }
    }

    static {
        AccountScreenSizeConfig accountScreenSizeConfig = new AccountScreenSizeConfig(592, 640);
        AccountScreenSizeConfig accountScreenSizeConfig2 = (AccountScreenSizeConfig) SettingsManager.getInstance().getValueSafely("account_pad_screen_size_settings", AccountScreenSizeConfig.class, accountScreenSizeConfig);
        if (accountScreenSizeConfig2 != null) {
            accountScreenSizeConfig = accountScreenSizeConfig2;
        }
        LIZ = accountScreenSizeConfig;
    }
}
