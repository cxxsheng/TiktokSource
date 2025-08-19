package com.ss.cast.discovery.mdns;

import com.byted.cast.common.ContextManager;
import com.byted.cast.common.NsdHelper;
import com.byted.cast.common.config.ConfigManager;
import com.ss.cast.discovery.mdns.NsdFactory;

/* loaded from: classes43.dex */
public class NsdUtils {
    public static final String TAG = "NsdUtils";

    public static NsdFactory.Type getNsdType() {
        return getNsdType(null);
    }

    public static boolean isDnssdEnabledFromGrayConfig() {
        return isDnssdEnabledFromGrayConfig(null);
    }

    public static boolean isDnssdEnabledFromLocalConfig() {
        return isDnssdEnabledFromLocalConfig(null);
    }

    public static boolean isEnableDnssd() {
        return isEnableDnssd(null);
    }

    public static boolean isEnableJmDNS() {
        return isEnableJmDNS(null);
    }

    public static boolean isJmDNSEnabledFromGrayConfig() {
        return isJmDNSEnabledFromGrayConfig(null);
    }

    public static boolean isJmDNSEnabledFromLocalConfig() {
        return isJmDNSEnabledFromLocalConfig(null);
    }

    public static boolean isEnableDnssd(ContextManager.CastContext castContext) {
        if (getNsdType(castContext) == NsdFactory.Type.TypeDnssd) {
            return true;
        }
        return false;
    }

    public static boolean isEnableJmDNS(ContextManager.CastContext castContext) {
        if (getNsdType(castContext) == NsdFactory.Type.TypeJmDNS) {
            return true;
        }
        return false;
    }

    public static NsdFactory.Type getNsdType(ContextManager.CastContext castContext) {
        NsdHelper nsdHelper = ContextManager.getNsdHelper(castContext);
        if (nsdHelper.isEnableJmdns()) {
            return NsdFactory.Type.TypeJmDNS;
        }
        if (nsdHelper.isEnableDnssd()) {
            return NsdFactory.Type.TypeDnssd;
        }
        return NsdFactory.Type.TypeNsdManager;
    }

    public static boolean isDnssdEnabledFromGrayConfig(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        return configManager.getLocalGrayConfigByBoolean("ByteCast.EnableDnssd", false);
    }

    public static boolean isJmDNSEnabledFromGrayConfig(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        return configManager.getLocalGrayConfigByBoolean("ByteCast.EnableJmDNS", false);
    }

    public static boolean isDnssdEnabledFromLocalConfig(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        if (!Boolean.TRUE.equals(configManager.getInitConfig().isForceDnssd()) && !configManager.getOptionByBoolean(10033, false)) {
            return false;
        }
        return true;
    }

    public static boolean isJmDNSEnabledFromLocalConfig(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        if (!Boolean.TRUE.equals(configManager.getInitConfig().isForceJmDNS()) && !configManager.getOptionByBoolean(10074, false)) {
            return false;
        }
        return true;
    }
}
