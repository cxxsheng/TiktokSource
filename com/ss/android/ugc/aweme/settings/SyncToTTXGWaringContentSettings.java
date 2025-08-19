package com.ss.android.ugc.aweme.settings;

import X.C765500Tth;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("afd_publish_sync_alert_tips")
/* loaded from: classes11.dex */
public final class SyncToTTXGWaringContentSettings {

    @Group(isDefault = true, value = "默认文案和版本号")
    public static final SyncToTTXGWaringConfig LIZ;

    public static final class SyncToTTXGWaringConfig {

        @SerializedName("text_content")
        public final String warningContent;

        @SerializedName("text_version")
        public final Integer warningVersion;

        public final SyncToTTXGWaringConfig copy(String str, Integer num) {
            return new SyncToTTXGWaringConfig(str, num);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SyncToTTXGWaringConfig)) {
                return false;
            }
            SyncToTTXGWaringConfig syncToTTXGWaringConfig = (SyncToTTXGWaringConfig) obj;
            return Intrinsics.areEqual(this.warningContent, syncToTTXGWaringConfig.warningContent) && Intrinsics.areEqual(this.warningVersion, syncToTTXGWaringConfig.warningVersion);
        }

        public int hashCode() {
            String str = this.warningContent;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Integer num = this.warningVersion;
            return iHashCode + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SyncToTTXGWaringConfig(warningContent=");
            sb.append(this.warningContent);
            sb.append(", warningVersion=");
            sb.append(this.warningVersion);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getWarningContent() {
            return this.warningContent;
        }

        public final Integer getWarningVersion() {
            return this.warningVersion;
        }

        public SyncToTTXGWaringConfig() {
            this(null, null);
        }

        public SyncToTTXGWaringConfig(String str, Integer num) {
            this.warningContent = str;
            this.warningVersion = num;
        }
    }

    static {
        String string = C765500Tth.LIZIZ().getResources().getString(R.string.__res_0x7f11875b);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZ = new SyncToTTXGWaringConfig(string, 0);
    }

    public static int LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        SyncToTTXGWaringConfig syncToTTXGWaringConfig = LIZ;
        SyncToTTXGWaringConfig syncToTTXGWaringConfig2 = (SyncToTTXGWaringConfig) settingsManager.getValueSafely("afd_publish_sync_alert_tips", SyncToTTXGWaringConfig.class, syncToTTXGWaringConfig);
        if (syncToTTXGWaringConfig2 == null) {
            syncToTTXGWaringConfig2 = syncToTTXGWaringConfig;
        }
        Integer warningVersion = syncToTTXGWaringConfig2.getWarningVersion();
        if (warningVersion == null && (warningVersion = syncToTTXGWaringConfig.getWarningVersion()) == null) {
            return 0;
        }
        return warningVersion.intValue();
    }
}
