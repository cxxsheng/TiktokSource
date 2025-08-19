package com.ss.android.ugc.aweme.ml.video.channel;

import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;

/* loaded from: classes12.dex */
public final class MLVideoChanelTabConfigExtension implements IHomeTabConfigExtension {
    public static volatile MLVideoChanelTabConfigExtension LIZ;

    public static MLVideoChanelTabConfigExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (MLVideoChanelTabConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new MLVideoChanelTabConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension
    public final Class<MLVideoChannelTab> LIZ() {
        return MLVideoChannelTab.class;
    }
}
