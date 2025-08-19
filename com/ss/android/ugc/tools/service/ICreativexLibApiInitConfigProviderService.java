package com.ss.android.ugc.tools.service;

import X.InterfaceC1880970ywG;
import X.InterfaceC1882800yzD;
import X.InterfaceC1882810yzE;
import X.InterfaceC1882830yzG;
import X.InterfaceC1893020zFh;
import X.InterfaceC1893030zFi;
import X.InterfaceC2313501FaL;
import X.InterfaceC757610Tgy;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;

/* loaded from: classes32.dex */
public interface ICreativexLibApiInitConfigProviderService {
    InterfaceC1893020zFh getFileAdapterAndroidRErrorInfoReportCallback();

    InterfaceC1880970ywG getFileAdapterApplicationProvider();

    InterfaceC1893030zFi getFileMetaInfoQueryCallback();

    FileAdapterUtils.IExtraImageMimeTypeProvider getIExtraImageMimeTypeProvider();

    InterfaceC1882830yzG getIFileAdapterConfig();

    FileAdapterUtils.IMediaMimeTypeParser getIMediaMimeTypeParser();

    InterfaceC1882810yzE getIMetaInfoConfig();

    InterfaceC1882800yzD getIStyleRecommendConfig();

    InterfaceC757610Tgy getIVESDKVideoMetaQueryService();

    InterfaceC2313501FaL getQueryDataCallback();
}
