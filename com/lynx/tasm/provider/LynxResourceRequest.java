package com.lynx.tasm.provider;

import com.lynx.tasm.service.LynxResourceServiceRequestParams;

/* loaded from: classes26.dex */
public class LynxResourceRequest<T> {
    public T mRequestParams;
    public LynxResourceType mRequestResourceType;
    public String mUrl;

    public enum LynxResourceType {
        LynxResourceTypeImage,
        LynxResourceTypeFont,
        LynxResourceTypeLottie,
        LynxResourceTypeVideo,
        LynxResourceTypeSVG,
        LynxResourceTypeTemplate,
        LynxResourceTypeLynxCoreJS,
        LynxResourceTypeDynamicComponent,
        LynxResourceTypeI18NText,
        LynxResourceTypeTheme,
        LynxResourceTypeExternalJSSource
    }

    public T getRequestParams() {
        return this.mRequestParams;
    }

    public LynxResourceType getRequestResourceType() {
        return this.mRequestResourceType;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public LynxResourceServiceRequestParams getLynxResourceServiceRequestParams() {
        T t2 = this.mRequestParams;
        if (t2 != null && (t2 instanceof LynxResourceServiceRequestParams)) {
            return (LynxResourceServiceRequestParams) t2;
        }
        return null;
    }

    public LynxResourceRequest(String str) {
        this.mUrl = str;
    }

    public LynxResourceRequest(String str, T t2) {
        this.mUrl = str;
        this.mRequestParams = t2;
    }

    public LynxResourceRequest(String str, T t2, LynxResourceType lynxResourceType) {
        this.mUrl = str;
        this.mRequestParams = t2;
        this.mRequestResourceType = lynxResourceType;
    }
}
