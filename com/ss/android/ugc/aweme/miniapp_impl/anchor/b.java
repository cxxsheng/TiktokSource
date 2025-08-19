package com.ss.android.ugc.aweme.miniapp_impl.anchor;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public interface b extends BdpAppStatusListener {

    public static final class a {
        @Deprecated(message = "Deprecated in Java", replaceWith = @ReplaceWith(expression = "Unit", imports = {}))
        public static void onCustomEvent(b bVar, String event, Bundle bundle) {
            Intrinsics.checkNotNullParameter(event, "event");
        }
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    @Deprecated(message = "Deprecated in Java", replaceWith = @ReplaceWith(expression = "Unit", imports = {}))
    void onCustomEvent(String str, Bundle bundle);
}
