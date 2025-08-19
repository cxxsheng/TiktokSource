package com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.mask;

import X.C2160908Rw;
import X.InterfaceC1321880kOV;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.mask.user.UserMaskScene;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class AntiAddictionMaskServiceEmptyImpl implements IAntiAddictionMaskService {
    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.mask.IAntiAddictionMaskService
    public final boolean isUserMaskV2Style(int i) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.mask.IAntiAddictionMaskService
    public final InterfaceC1321880kOV LIZ(UserMaskScene scene, Context context, LifecycleOwner lifecycleOwner, C2160908Rw actionListener, Object obj) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(actionListener, "actionListener");
        return null;
    }
}
