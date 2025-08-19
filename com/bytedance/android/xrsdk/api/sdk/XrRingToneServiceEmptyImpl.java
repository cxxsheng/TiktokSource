package com.bytedance.android.xrsdk.api.sdk;

import X.InterfaceC1825850xVM;
import Y.AObserverS274S0100000_48;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.service.model.JumpRingToneParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrRingToneServiceEmptyImpl implements IXrRingToneService {
    @Override // com.bytedance.android.xrsdk.api.sdk.IXrRingToneService
    public final void LIZ(FragmentActivity fragmentActivity, InterfaceC1825850xVM params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrRingToneService
    public final void LIZIZ(long j) {
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrRingToneService
    public final void LIZJ(FragmentActivity fragmentActivity, JumpRingToneParams params, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrRingToneService
    public final void LIZLLL(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrRingToneService
    public final void LJ(LifecycleOwner owner, AObserverS274S0100000_48 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
    }
}
