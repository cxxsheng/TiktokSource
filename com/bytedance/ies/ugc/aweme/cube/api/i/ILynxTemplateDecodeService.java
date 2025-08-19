package com.bytedance.ies.ugc.aweme.cube.api.i;

import com.bytedance.forest.model.RequestParams;
import com.bytedance.ies.ugc.aweme.cube.api.model.DecodeInfo;
import com.bytedance.ies.ugc.aweme.cube.api.model.FileLoadOptions;

/* loaded from: classes26.dex */
public interface ILynxTemplateDecodeService {
    void cacheTemplateBundleByUrl(String str, boolean z, RequestParams requestParams, FileLoadOptions fileLoadOptions, TemplateBundleBuildOptions templateBundleBuildOptions, boolean z2);

    void clearAllTemplateBundles();

    DecodeInfo getTemplateBundleByUrl(String str, String str2);
}
