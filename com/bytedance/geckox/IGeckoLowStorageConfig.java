package com.bytedance.geckox;

import com.bytedance.geckox.model.Resources;
import java.util.Map;

/* loaded from: classes26.dex */
public interface IGeckoLowStorageConfig {
    int getLowStorageAvailable();

    Map<String, Resources> getLowStorageWhiteList();

    int getSensitiveStorageAvailable();

    Map<String, Resources> getSensitiveStorageBlockList();
}
