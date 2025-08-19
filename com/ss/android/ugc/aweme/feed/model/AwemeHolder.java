package com.ss.android.ugc.aweme.feed.model;

import com.ss.android.ugc.aweme.exp.AwemeLeakFixOpt;
import java.lang.ref.WeakReference;

/* loaded from: classes36.dex */
public class AwemeHolder {
    public final Aweme aweme;
    public final WeakReference<Aweme> awemeRef;

    public final Aweme LIZ() {
        Aweme aweme = this.aweme;
        if (aweme != null) {
            return aweme;
        }
        WeakReference<Aweme> weakReference = this.awemeRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public AwemeHolder(Aweme aweme) {
        if (aweme == null) {
            this.aweme = null;
            this.awemeRef = null;
        } else if (((Boolean) AwemeLeakFixOpt.LIZ.getValue()).booleanValue()) {
            this.aweme = null;
            this.awemeRef = new WeakReference<>(aweme);
        } else {
            this.aweme = aweme;
            this.awemeRef = null;
        }
    }
}
