package com.bytedance.caijing.sdk.infra.base.api.trip.performance.amap;

/* loaded from: classes50.dex */
public interface IAmapPreRenderState {
    long getLeftCacheTime();

    boolean hasPreRender();

    boolean isPreRenderFail();

    boolean isPreRenderFinish();

    boolean isPreRenderSuccess();

    boolean isRendering();
}
