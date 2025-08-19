package com.ss.android.ugc.aweme.local_life_template_impl;

import android.content.Context;
import android.view.View;
import com.alibaba.gaiax.GXRegisterCenter;
import com.alibaba.gaiax.api.GXRegisterCenterApi;
import com.alibaba.gaiax.api.IGXRegisterCenter;
import com.ss.android.ugc.aweme.local_life_template_api.IGXEngineRegisterCenter;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class GXEngineRegisterCenter implements IGXEngineRegisterCenter {
    public static volatile GXEngineRegisterCenter LIZ;

    public static GXEngineRegisterCenter LIZ() {
        if (LIZ == null) {
            synchronized (GXEngineRegisterCenter.class) {
                if (LIZ == null) {
                    LIZ = new GXEngineRegisterCenter();
                }
            }
        }
        return LIZ;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public final void reset() {
        GXRegisterCenter.Companion.getInstance().reset();
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public final IGXRegisterCenter registerExtensionBizMapRelation(GXRegisterCenterApi.GXIExtensionBizMap extensionBizMap) {
        Intrinsics.checkNotNullParameter(extensionBizMap, "extensionBizMap");
        GXRegisterCenter.Companion.getInstance().registerExtensionBizMapRelation(extensionBizMap);
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public final IGXRegisterCenter registerExtensionColor(GXRegisterCenterApi.GXIExtensionColor extensionColor) {
        Intrinsics.checkNotNullParameter(extensionColor, "extensionColor");
        GXRegisterCenter.Companion.getInstance().registerExtensionColor(extensionColor);
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public final IGXRegisterCenter registerExtensionDataBinding(GXRegisterCenterApi.GXIExtensionDataBinding databindingExtensionDataBinding) {
        Intrinsics.checkNotNullParameter(databindingExtensionDataBinding, "databindingExtensionDataBinding");
        GXRegisterCenter.Companion.getInstance().registerExtensionDataBinding(databindingExtensionDataBinding);
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public final IGXRegisterCenter registerExtensionException(GXRegisterCenterApi.GXIExtensionException extensionException) {
        Intrinsics.checkNotNullParameter(extensionException, "extensionException");
        GXRegisterCenter.Companion.getInstance().registerExtensionException(extensionException);
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public final IGXRegisterCenter registerExtensionExpression(GXRegisterCenterApi.GXIExtensionExpression extensionExpression) {
        Intrinsics.checkNotNullParameter(extensionExpression, "extensionExpression");
        GXRegisterCenter.Companion.getInstance().registerExtensionExpression(extensionExpression);
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public final IGXRegisterCenter registerExtensionFontFamily(GXRegisterCenterApi.GXIExtensionFontFamily extensionFontFamily) {
        Intrinsics.checkNotNullParameter(extensionFontFamily, "extensionFontFamily");
        GXRegisterCenter.Companion.getInstance().registerExtensionFontFamily(extensionFontFamily);
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public final IGXRegisterCenter registerExtensionSize(GXRegisterCenterApi.GXIExtensionSize extensionSize) {
        Intrinsics.checkNotNullParameter(extensionSize, "extensionSize");
        GXRegisterCenter.Companion.getInstance().registerExtensionSize(extensionSize);
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public final IGXRegisterCenter registerExtensionStaticProperty(GXRegisterCenterApi.GXIExtensionStaticProperty extensionStaticProperty) {
        Intrinsics.checkNotNullParameter(extensionStaticProperty, "extensionStaticProperty");
        GXRegisterCenter.Companion.getInstance().registerExtensionStaticProperty(extensionStaticProperty);
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public final IGXRegisterCenter registerExtensionViewClass(GXRegisterCenterApi.GXIExtensionViewClass viewClassConvertor) {
        Intrinsics.checkNotNullParameter(viewClassConvertor, "viewClassConvertor");
        GXRegisterCenter.Companion.getInstance().registerExtensionViewClass(viewClassConvertor);
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public final IGXRegisterCenter registerGXMonitor(GXRegisterCenterApi.GXMonitor monitor) {
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        GXRegisterCenter.Companion.getInstance().registerGXMonitor(monitor);
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public final IGXRegisterCenter registerImageLoader(GXRegisterCenterApi.GXImageLoader imageLoader) {
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        GXRegisterCenter.Companion.getInstance().registerImageLoader(imageLoader);
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public final IGXRegisterCenter registerExtensionTemplateSource(GXRegisterCenterApi.GXIExtensionTemplateSource source, int i) {
        Intrinsics.checkNotNullParameter(source, "source");
        GXRegisterCenter.Companion.getInstance().registerExtensionTemplateSource(source, i);
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public final IGXRegisterCenter registerExtensionViewSupport(String viewType, Function1<? super Context, ? extends View> viewCreator) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(viewCreator, "viewCreator");
        GXRegisterCenter.Companion.getInstance().registerExtensionViewSupport(viewType, viewCreator);
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public final IGXRegisterCenter registerExtensionViewSupport(String viewType, Class<?> clazz) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        GXRegisterCenter.Companion.getInstance().registerExtensionViewSupport(viewType, clazz);
        return this;
    }
}
