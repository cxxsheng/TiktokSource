package com.ss.android.ugc.playerkit.exp.model;

import com.ss.android.ugc.playerkit.model.ExCacheDir;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes36.dex */
public class CustomProtectCacheDirExp {
    public List<String> customCacheConfig = Arrays.asList(ExCacheDir.OfflineMode.getCacheDir());

    public List<String> getConfig() {
        return this.customCacheConfig;
    }
}
