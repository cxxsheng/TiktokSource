package com.bytedance.android.xr.business.helper;

import com.bytedance.android.xrsdk.api.host.env.IXQAppInfoApi;
import com.bytedance.android.xrtc.host.env.XrAppInfoImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes31.dex */
public final class XrDebugHelper$appInfo$2 extends Lambda implements Function0<IXQAppInfoApi> {
    public static final XrDebugHelper$appInfo$2 INSTANCE = new XrDebugHelper$appInfo$2();

    public XrDebugHelper$appInfo$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ IXQAppInfoApi invoke() {
        return XrAppInfoImpl.LJ();
    }
}
