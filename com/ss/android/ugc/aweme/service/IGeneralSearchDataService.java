package com.ss.android.ugc.aweme.service;

import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource;

/* loaded from: classes20.dex */
public interface IGeneralSearchDataService {
    void LIZ(BatchDetailList batchDetailList, String str);

    BatchDetailList LIZIZ(String str);

    ILandscapeDataSource createGeneralSearchDataSource(String str, String str2, String str3);
}
