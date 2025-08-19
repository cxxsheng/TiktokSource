package com.ss.android.ugc.aweme.social.camera.depend;

import android.view.View;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class SocialCameraRecordDependDowngrade implements ISocialCameraRecordDepend {
    @Override // com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraRecordDepend
    public final View LIZ(ObjectContainer diContainer, String str) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraRecordDepend
    public final void LIZIZ(ObjectContainer diContainer, CameraShootMode shootMode) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shootMode, "shootMode");
    }

    @Override // com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraRecordDepend
    public final void LIZJ(ObjectContainer diContainer, String str, boolean z, View view) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(view, "view");
    }
}
