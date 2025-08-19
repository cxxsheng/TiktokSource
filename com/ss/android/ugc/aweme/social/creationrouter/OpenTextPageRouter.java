package com.ss.android.ugc.aweme.social.creationrouter;

import X.C0LBV;
import android.app.Activity;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.ugc.aweme.creation.DataConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes2.dex */
public final class OpenTextPageRouter implements C0LBV {
    @Override // X.C0LBV
    public final boolean LIZ(Creation creation) {
        Intrinsics.checkNotNullParameter(creation, "creation");
        return true;
    }

    @Override // X.C0LBV
    public final boolean LIZIZ(Creation creation) {
        Intrinsics.checkNotNullParameter(creation, "creation");
        DataConfig dataConfig = creation.getDataConfig();
        if (dataConfig != null && dataConfig.getTextConfig() != null) {
            return true;
        }
        return false;
    }

    @Override // X.C0LBV
    public final void LIZJ(Activity activity, Creation creation) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creation, "creation");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new OpenTextPageRouter$route$1(activity, creation, null), 3, null);
    }
}
