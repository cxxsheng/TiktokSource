package com.bytedance.ott.sourceui.api.common.interfaces;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* loaded from: classes44.dex */
public interface IGeckoDepend {
    String getGeckoChannelPath(String str);

    File getGeckoFile(String str, String str2);

    String getGeckoFilePath(String str, String str2);

    public static final class DefaultImpls {
        public static File getGeckoFile(IGeckoDepend iGeckoDepend, String str, String str2) {
            return new File(iGeckoDepend.getGeckoChannelPath(str), str2);
        }

        public static String getGeckoFilePath(IGeckoDepend iGeckoDepend, String str, String str2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iGeckoDepend.getGeckoChannelPath(str));
            sb.append("/");
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
    }
}
