package com.bytedance.im.core.internal.utils;

import X.InterfaceC20396214kf;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class UidNotEqualSpInstance extends MultiInstanceBaseObject implements InterfaceC20396214kf {
    @Override // X.InterfaceC20396214kf, com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility
    public final void setConCoreInfoCreatorUpdated(boolean z) {
        throw null;
    }

    @Override // X.InterfaceC20396214kf
    public final int t(int i) {
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UidNotEqualSpInstance(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20396214kf
    public final void LLIZ(int i, long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCmdIndex not ok,inbox:");
        sb.append(i);
        sb.append(",index:");
        sb.append(j);
        logi(StringBuilderCache.release(sb));
    }
}
