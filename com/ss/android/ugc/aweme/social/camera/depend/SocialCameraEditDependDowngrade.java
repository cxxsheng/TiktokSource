package com.ss.android.ugc.aweme.social.camera.depend;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SocialCameraEditDependDowngrade implements ISocialCameraEditDepend {
    @Override // com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraEditDepend
    public final void LIZ(ObjectContainer diContainer, LifecycleOwner lifecycleOwner, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraEditDepend
    public final void LIZIZ(ObjectContainer diContainer, View view) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
    }

    @Override // com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraEditDepend
    public final void LIZJ(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
    }

    @Override // com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraEditDepend
    public final void LIZLLL(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
    }

    @Override // com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraEditDepend
    public final void LJ(int i, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
    }
}
