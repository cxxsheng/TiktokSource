package com.ss.android.ugc.aweme.services.composer.edit;

import android.content.Intent;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public interface EditCallback extends Serializable {

    public static final class DefaultImpls {
        public static boolean isRemainInIntent(EditCallback editCallback) {
            return false;
        }

        public static void onIntentAction(EditCallback editCallback, Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
        }

        public static void onNavEditAction(EditCallback editCallback, boolean z) {
        }
    }

    boolean isRemainInIntent();

    void onIntentAction(Intent intent);

    void onNavEditAction(boolean z);
}
