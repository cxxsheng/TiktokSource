package com.bytedance.bdp.bdpbase;

import android.app.Application;
import com.bytedance.bdp.bdpbase.core.BdpPluginService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class BdpBuildConstants {
    public static final Companion Companion = new Companion();
    public static final ConcurrentHashMap<String, Properties> modulePropertiesMap = new ConcurrentHashMap<>();

    public static final class Companion {
        public final String loadPropertiesFromAssets(String modulePropertiesFileName, String propertyKey) throws IOException {
            Intrinsics.checkNotNullParameter(modulePropertiesFileName, "modulePropertiesFileName");
            Intrinsics.checkNotNullParameter(propertyKey, "propertyKey");
            ConcurrentHashMap<String, Properties> concurrentHashMap = BdpBuildConstants.modulePropertiesMap;
            Properties properties = concurrentHashMap.get(modulePropertiesFileName);
            if (properties == null) {
                Application hostApplication = ((BdpPluginService) BdpManager.getInst().getService(BdpPluginService.class)).getHostApplication();
                properties = new Properties();
                properties.load(hostApplication.getAssets().open(modulePropertiesFileName));
                concurrentHashMap.putIfAbsent(modulePropertiesFileName, properties);
            }
            String property = properties.getProperty(propertyKey);
            if (property == null) {
                return "";
            }
            return property;
        }
    }
}
