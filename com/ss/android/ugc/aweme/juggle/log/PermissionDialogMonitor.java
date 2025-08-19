package com.ss.android.ugc.aweme.juggle.log;

import com.GlobalProxyLancet;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes14.dex */
public final class PermissionDialogMonitor implements CoroutineScope {
    public static final PermissionDialogMonitor a = new PermissionDialogMonitor();
    public static final CoroutineDispatcher b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault();

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return b;
    }

    @JvmStatic
    public static final void LIZ(String[] permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        BuildersKt__Builders_commonKt.launch$default(a, null, null, new PermissionDialogMonitor$recordPermissionRequest$1(permissions, null), 3, null);
    }
}
