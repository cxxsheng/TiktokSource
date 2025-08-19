package com.bytedance.android.shopping.api.preconnect;

import X.InterfaceC415770GBw;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.shopping.api.preconnect.IPreConnectModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PreConnectAbilityExt {
    public static final PreConnectAbilityExt INSTANCE = new PreConnectAbilityExt();

    public final void preConnectHost(IPreConnectAbility iPreConnectAbility, LifecycleOwner owner, IPreConnectModel.LaunchType launchType, InterfaceC415770GBw interfaceC415770GBw) {
        Intrinsics.checkNotNullParameter(iPreConnectAbility, "<this>");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(launchType, "launchType");
        iPreConnectAbility.LIZ().LIZ(owner, launchType, interfaceC415770GBw);
    }
}
