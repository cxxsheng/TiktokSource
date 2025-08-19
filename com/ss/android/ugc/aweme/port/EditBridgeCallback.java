package com.ss.android.ugc.aweme.port;

import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public interface EditBridgeCallback {

    public static final class DefaultImpls {
        public static void onIntentAction(EditBridgeCallback editBridgeCallback, Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
        }

        public static void onNavEditAction(EditBridgeCallback editBridgeCallback, boolean z) {
        }
    }

    void onIntentAction(Intent intent);

    void onNavEditAction(boolean z);
}
