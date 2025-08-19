package com.lynx.tasm.service;

import java.io.File;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class LynxResourceServiceProxyErrorResponse implements ILynxResourceServiceResponse {
    public Integer mErrorCode;
    public String mErrorMessage;

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public String getCharset() {
        return null;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse, com.lynx.tasm.provider.ILynxResourceResponseDataInfo
    public String getDataType() {
        return null;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse, com.lynx.tasm.provider.ILynxResourceResponseDataInfo
    public String getFilePath() {
        return null;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse, com.lynx.tasm.provider.ILynxResourceResponseDataInfo
    public String getFrom() {
        return null;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse, com.lynx.tasm.provider.ILynxResourceResponseDataInfo
    public Object getImage() {
        return null;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public String getOriginFrom() {
        return "";
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public String getSourceType() {
        return "";
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public String getSuccessFetcher() {
        return "";
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse, com.lynx.tasm.provider.ILynxResourceResponseDataInfo
    public byte[] provideBytes() {
        return null;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public File provideFile() {
        return null;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse, com.lynx.tasm.provider.ILynxResourceResponseDataInfo
    public InputStream provideInputStream() {
        return null;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public Integer getErrorCode() {
        return this.mErrorCode;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public String getErrorInfoString() {
        return this.mErrorMessage;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public Boolean getHasBeenPaused() {
        return Boolean.FALSE;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public Boolean getIsDataTypeEmpty() {
        return Boolean.TRUE;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public Boolean isCache() {
        return Boolean.FALSE;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public Boolean isCanceled() {
        return Boolean.TRUE;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public Boolean isPreloaded() {
        return Boolean.FALSE;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public Boolean isRequestReused() {
        return Boolean.FALSE;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse, com.lynx.tasm.provider.ILynxResourceResponseDataInfo
    public Boolean isSucceed() {
        return Boolean.FALSE;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public Map<String, Long> getPerformanceInfo() {
        return new HashMap();
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public Long getVersion() {
        return 0L;
    }

    public LynxResourceServiceProxyErrorResponse(Integer num, String str) {
        this.mErrorCode = num;
        this.mErrorMessage = str;
    }
}
