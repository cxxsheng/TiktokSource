package com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.util;

import com.bytedance.caijing.sdk.infra.base.api.plugin.gecko.ICJGeckoConfig;
import com.bytedance.caijing.sdk.infra.base.api.plugin.gecko.IPluginGecko;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.ies.bullet.kit.resourceloader.DownloaderDepend;
import com.bytedance.ies.bullet.kit.resourceloader.GeckoXDepender;
import com.bytedance.ies.bullet.service.base.resourceloader.config.GeckoConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ResourceLoaderConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CJPayChannelBundleParser {
    public static final CJPayChannelBundleParser LIZ = new CJPayChannelBundleParser();

    public static ResourceLoaderConfig LIZ() {
        ICJGeckoConfig geckoConfig;
        IPluginGecko iPluginGecko = (IPluginGecko) CJServiceManager.INSTANCE.getService(IPluginGecko.class);
        if (iPluginGecko != null && (geckoConfig = iPluginGecko.getGeckoConfig()) != null) {
            GeckoConfig geckoConfig2 = new GeckoConfig(geckoConfig.getAK(), geckoConfig.getOfflineDir(), new GeckoXDepender(), false, false);
            String host = geckoConfig.getHost();
            String region = geckoConfig.getRegion();
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("https://lf3-static.bytefae.com/obj/fae-static/caijing/fe", "https://lf6-static.bytefae.com/obj/fae-static/caijing/fe", "https://lf9-static.bytefae.com/obj/fae-static/caijing/fe", "https://lf26-static.bytefae.com/obj/fae-static/caijing/fe");
            arrayListArrayListOf.addAll(geckoConfig.getPrefix());
            return new ResourceLoaderConfig(host, region, arrayListArrayListOf, geckoConfig.getAppId(), geckoConfig.getAppVersion(), geckoConfig.getDid(), geckoConfig2, new LinkedHashMap(), new DownloaderDepend(), null, null, false);
        }
        return null;
    }

    /* loaded from: classes17.dex */
    public static final class ChannelBundleModel {
        public final String LIZ;
        public final String LIZIZ;
        public final boolean LIZJ;

        public final Object[] LIZ() {
            return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ChannelBundleModel) {
                return CheckNpe.checkEqual(((ChannelBundleModel) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("CJPayChannelBundleParser$ChannelBundleModel:%s,%s,%s", LIZ());
        }

        public ChannelBundleModel(String channel, String bundlePath, boolean z) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            Intrinsics.checkNotNullParameter(bundlePath, "bundlePath");
            this.LIZ = channel;
            this.LIZIZ = bundlePath;
            this.LIZJ = z;
        }
    }
}
