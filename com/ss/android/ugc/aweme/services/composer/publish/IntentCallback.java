package com.ss.android.ugc.aweme.services.composer.publish;

import android.content.Intent;
import java.io.Serializable;

/* loaded from: classes5.dex */
public interface IntentCallback extends Serializable {

    public static final class DefaultImpls {
        public static Intent defaultIntent(IntentCallback intentCallback) {
            return null;
        }
    }

    Intent defaultIntent();
}
