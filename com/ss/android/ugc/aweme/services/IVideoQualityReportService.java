package com.ss.android.ugc.aweme.services;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;

/* loaded from: classes2.dex */
public interface IVideoQualityReportService {
    void reportNLEReplacePath(String str, String str2, RenderChangeFrom renderChangeFrom, String str3, int i, int i2, boolean z);

    void setCreationData(BaseShortVideoContext baseShortVideoContext);

    void updateSourceImportParamsForAIGC(BaseShortVideoContext baseShortVideoContext, String str, RenderChangeFrom renderChangeFrom, String str2, int i, int i2, boolean z);
}
