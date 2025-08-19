package com.bytedance.android.xr.business.helper;

import com.bytedance.android.xr.impl.settings.XrConfigFetchImpl;
import com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes31.dex */
public final class XrDebugHelper$configInfo$2 extends Lambda implements Function0<IXrConfigFetchApi> {
    public static final XrDebugHelper$configInfo$2 INSTANCE = new XrDebugHelper$configInfo$2();

    public XrDebugHelper$configInfo$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ IXrConfigFetchApi invoke() {
        return XrConfigFetchImpl.LJJJJI();
    }
}
