package com.bytedance.android.sif.feature;

import X.C0KWE;
import X.C0KXD;
import X.C0KXF;
import X.C0KXI;
import X.C0KXK;
import android.content.Context;
import android.content.Intent;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public abstract class XFileSelectionMethodHelper implements C0KWE, C0KXK {
    public final WeakReference<Context> LIZ;
    public C0KXI LIZIZ;

    public enum FeatureType {
        TAKE_PHOTO,
        PICK_PHOTO_FROM_ALBUM,
        TAKE_VIDEO,
        PICK_VIDEO_FROM_ALBUM,
        UNSUPPORTED;

        public static final C0KXF Companion = new Object() { // from class: X.0KXF
        };
    }

    public XFileSelectionMethodHelper(WeakReference<Context> context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    @Override // X.C0KXK
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (i != 1 && i != 700 && i != 800 && i != 10003) {
            ((C0KXD) this).onFailed(0, "Unrecognized request code");
            return;
        }
        C0KXI c0kxi = this.LIZIZ;
        if (c0kxi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fileMediaFeature");
            c0kxi = null;
        }
        c0kxi.onActivityResult(i, i2, intent);
    }
}
