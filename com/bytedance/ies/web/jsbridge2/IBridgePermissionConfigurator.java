package com.bytedance.ies.web.jsbridge2;

/* loaded from: classes26.dex */
public interface IBridgePermissionConfigurator {

    public interface OpenJsbPermissionValidator {
        boolean shouldIntercept(String str, String str2);

        boolean shouldValidateUrl(String str);
    }

    public interface PermissionCheckingListener {
        void LIZ(String str, String str2, String str3, boolean z);

        void LIZIZ(String str, String str2);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RegionConfig {
        public static final /* synthetic */ RegionConfig[] $VALUES;
        public static final RegionConfig CN;
        public String url = "https://jsb.snssdk.com/src/server/v2/package";

        public String getUrl() {
            return this.url;
        }

        static {
            RegionConfig regionConfig = new RegionConfig();
            CN = regionConfig;
            $VALUES = new RegionConfig[]{regionConfig};
        }

        public static RegionConfig[] values() {
            return (RegionConfig[]) $VALUES.clone();
        }

        public static RegionConfig valueOf(String str) {
            return (RegionConfig) Enum.valueOf(RegionConfig.class, str);
        }
    }
}
