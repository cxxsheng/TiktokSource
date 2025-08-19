package com.bytedance.ies.bullet.service.base.resourceloader.config;

import android.net.Uri;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public interface ILoaderDepender {

    public static final class DefaultImpls {
        public static long getChannelVersion(ILoaderDepender iLoaderDepender, String rootDir, String accessKey, String channel) {
            Intrinsics.checkNotNullParameter(rootDir, "rootDir");
            Intrinsics.checkNotNullParameter(accessKey, "accessKey");
            Intrinsics.checkNotNullParameter(channel, "channel");
            return 0L;
        }

        public static String getSdkVersion(ILoaderDepender iLoaderDepender) {
            return "";
        }
    }

    boolean checkIsExists(String str, String str2, String str3);

    void checkUpdate(TaskConfig taskConfig, List<String> list, OnUpdateListener onUpdateListener);

    void deleteChannel(TaskConfig taskConfig);

    long getChannelVersion(String str, String str2, String str3);

    String getGeckoOfflineDir(String str, String str2, String str3);

    Map<String, String> getPreloadConfigs(String str, String str2);

    String getSdkVersion();

    ResourceLoaderService getService();

    TaskConfig mergeConfig(Uri uri, TaskConfig taskConfig);

    void setService(ResourceLoaderService resourceLoaderService);
}
