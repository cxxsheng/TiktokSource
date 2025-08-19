package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Bundle;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public interface AlbumCallback extends Serializable {

    public static final class DefaultImpls {
        public static void onBundleAction(AlbumCallback albumCallback, Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
        }
    }

    void onBundleAction(Bundle bundle);
}
