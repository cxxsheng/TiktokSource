package com.ss.android.ugc.aweme.contact.service;

import X.C03V0;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ContactPermissionListenerManager {
    public static final ContactPermissionListenerManager LIZ = new ContactPermissionListenerManager();
    public static final List<C03V0> LIZIZ = new ArrayList();

    public final void LIZ(LifecycleOwner lifecycleOwner, Observer<Boolean> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS563S0200000_38(lifecycleOwner, (LifecycleOwner) listener, (Observer<Boolean>) 13));
    }
}
