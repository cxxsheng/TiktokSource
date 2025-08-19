package com.bytedance.ies.ugc.aweme.cube.api.model;

import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use CubeConfig instead")
/* loaded from: classes47.dex */
public final class CubeLynxKitInitParams {
    public final boolean enableSyncFlush;
    public final Float fontScale;
    public final LynxLayoutParams layoutParams;
    public final LynxAsyncLayoutParam lynxAsyncLayoutParam;
    public final LynxGroupModel lynxGroupModel;
    public final boolean readResourceInfoInMainThread;
    public final boolean renderTemplateInMainThread;
    public final String sourceUrl;

    public final boolean getEnableSyncFlush() {
        return this.enableSyncFlush;
    }

    public final Float getFontScale() {
        return this.fontScale;
    }

    public final LynxLayoutParams getLayoutParams() {
        return this.layoutParams;
    }

    public final LynxAsyncLayoutParam getLynxAsyncLayoutParam() {
        return this.lynxAsyncLayoutParam;
    }

    public final LynxGroupModel getLynxGroupModel() {
        return this.lynxGroupModel;
    }

    public final boolean getReadResourceInfoInMainThread() {
        return this.readResourceInfoInMainThread;
    }

    public final boolean getRenderTemplateInMainThread() {
        return this.renderTemplateInMainThread;
    }

    public final String getSourceUrl() {
        return this.sourceUrl;
    }

    public CubeLynxKitInitParams(Float f, boolean z, boolean z2, LynxAsyncLayoutParam lynxAsyncLayoutParam, LynxLayoutParams layoutParams, LynxGroupModel lynxGroupModel, boolean z3, String str) {
        Intrinsics.checkNotNullParameter(lynxAsyncLayoutParam, "lynxAsyncLayoutParam");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        Intrinsics.checkNotNullParameter(lynxGroupModel, "lynxGroupModel");
        this.fontScale = f;
        this.readResourceInfoInMainThread = z;
        this.renderTemplateInMainThread = z2;
        this.lynxAsyncLayoutParam = lynxAsyncLayoutParam;
        this.layoutParams = layoutParams;
        this.lynxGroupModel = lynxGroupModel;
        this.enableSyncFlush = z3;
        this.sourceUrl = str;
    }
}
