package com.ss.android.ugc.aweme.profile.preload;

import X.C1251800iZT;
import X.C395360FVj;
import com.ss.android.ugc.aweme.experiment.ProfileMainSelfRequestOpt;
import com.ss.android.ugc.aweme.experiment.ProfileSingleUserPageRequestOpt;
import com.ss.android.ugc.aweme.experiment.ProfileSlideSceneRequestOpt;
import java.util.List;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfilePreloadManagerKt {
    public static final void LIZ(List<C1251800iZT<?>> list, C1251800iZT<?> item) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(item, "item");
        if (!ProfileSlideSceneRequestOpt.LIZ() && !ProfileSingleUserPageRequestOpt.LIZ() && !ProfileMainSelfRequestOpt.LIZ()) {
            list.add(item);
        } else {
            C395360FVj.LIZ(new ALambdaS563S0200000_38((List) list, (List<C1251800iZT<?>>) item, (C1251800iZT<?>) 81));
        }
    }
}
