package com.lynx.tasm.resourceprovider;

import java.util.Map;

/* loaded from: classes21.dex */
public final class LynxResourceRequest {
    public AsyncMode asyncMode;
    public Map<String, Object> params;
    public final LynxResourceType resourceType;
    public final String url;

    /* loaded from: classes13.dex */
    public enum AsyncMode {
        EXACTLY_ASYNC,
        EXACTLY_SYNC,
        MOST_SYNC
    }

    /* loaded from: classes26.dex */
    public enum LynxResourceType {
        LynxResourceTypeGeneric,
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

    public AsyncMode getAsyncMode() {
        return this.asyncMode;
    }

    public Map<String, Object> getParams() {
        return this.params;
    }

    public LynxResourceType getResourceType() {
        return this.resourceType;
    }

    public String getUrl() {
        return this.url;
    }

    public void setAsyncMode(AsyncMode asyncMode) {
        this.asyncMode = asyncMode;
    }

    public void setParams(Map<String, Object> map) {
        this.params = map;
    }

    public LynxResourceRequest(String str, LynxResourceType lynxResourceType) {
        this.url = str;
        this.resourceType = lynxResourceType;
    }
}
