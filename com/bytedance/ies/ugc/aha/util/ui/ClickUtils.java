package com.bytedance.ies.ugc.aha.util.ui;

import android.view.View;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;

/* loaded from: classes23.dex */
public final class ClickUtils {
    public static final ClickUtils LIZ = new ClickUtils();

    public final boolean isDoubleClick(View view, long j) {
        return NoDoubleClickUtils.LIZ(view, j);
    }
}
