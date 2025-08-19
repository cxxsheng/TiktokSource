package com.ss.android.ugc.aweme.services.composer.publish;

import android.content.Intent;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public interface SilentPublishCallback extends Serializable {

    public static final class DefaultImpls {
        public static boolean isControlProcessByUser(SilentPublishCallback silentPublishCallback) {
            return false;
        }

        public static void onPublishAction(SilentPublishCallback silentPublishCallback, String publishId) {
            Intrinsics.checkNotNullParameter(publishId, "publishId");
        }
    }

    boolean isControlProcessByUser();

    void onIntentAction(Intent intent);

    void onPublishAction(String str);
}
