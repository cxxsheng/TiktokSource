package com.ss.android.ugc.aweme.lancet;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class LocationStateLancet {
    public void onWindowFocusChanged(boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        Origin.callVoid();
    }

    public void onRequestPermissionsResultForActivity(int i, String[] strArr, int[] iArr) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-activity");
        }
        Origin.callVoid();
    }

    public void onRequestPermissionsResultForFragment(int i, String[] strArr, int[] iArr) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-fragment");
        }
        Origin.callVoid();
    }
}
