package com.bytedance.ies.android.rifle.xbridge.utils;

import X.C524860KbR;
import X.C524970Kbc;
import X.InterfaceC524770KbI;
import X.InterfaceC524990Kbe;
import X.InterfaceC525050Kbk;
import android.content.Context;
import android.content.Intent;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public abstract class XFileSelectionMethodHelper implements InterfaceC524770KbI, InterfaceC525050Kbk {
    public InterfaceC524990Kbe LIZ;

    public enum FeatureType {
        TAKE_PHOTO,
        PICK_PHOTO_FROM_ALBUM,
        TAKE_VIDEO,
        PICK_VIDEO_FROM_ALBUM,
        UNSUPPORTED;

        public static final C524970Kbc Companion = new Object() { // from class: X.0Kbc
        };
    }

    public XFileSelectionMethodHelper(WeakReference<Context> weakReference) {
    }

    @Override // X.InterfaceC525050Kbk
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (i != 1 && i != 700 && i != 800 && i != 10002 && i != 10003) {
            ((C524860KbR) this).onFailed(0, "Unrecognized request code");
            return;
        }
        InterfaceC524990Kbe interfaceC524990Kbe = this.LIZ;
        if (interfaceC524990Kbe == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIFileMediaFeature");
        }
        interfaceC524990Kbe.onActivityResult(i, i2, intent);
    }
}
