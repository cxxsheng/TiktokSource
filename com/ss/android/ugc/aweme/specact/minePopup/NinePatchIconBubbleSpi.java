package com.ss.android.ugc.aweme.specact.minePopup;

import X.C2310841FQp;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class NinePatchIconBubbleSpi implements INinePatchIconBubbleManager {
    public static volatile NinePatchIconBubbleSpi LIZ;

    public static NinePatchIconBubbleSpi LIZIZ() {
        if (LIZ == null) {
            synchronized (NinePatchIconBubbleSpi.class) {
                if (LIZ == null) {
                    LIZ = new NinePatchIconBubbleSpi();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.specact.minePopup.INinePatchIconBubbleManager
    public final C2310841FQp LIZ(View anchor, FragmentActivity activity, UgAwemeActivitySetting ugAwemeActivitySetting) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        return new C2310841FQp(anchor, activity, ugAwemeActivitySetting);
    }
}
