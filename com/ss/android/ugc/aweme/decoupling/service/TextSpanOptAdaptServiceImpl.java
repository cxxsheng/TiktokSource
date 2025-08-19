package com.ss.android.ugc.aweme.decoupling.service;

import com.ss.android.ugc.aweme.text.TextSpanOpt;
import com.ss.android.ugc.aweme.views.CustomVerticalCenterSpan;

/* loaded from: classes12.dex */
public final class TextSpanOptAdaptServiceImpl implements CustomVerticalCenterSpan.TextSpanOptAdaptService {
    public static volatile TextSpanOptAdaptServiceImpl LIZ;

    public static TextSpanOptAdaptServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (TextSpanOptAdaptServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TextSpanOptAdaptServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.views.CustomVerticalCenterSpan.TextSpanOptAdaptService
    public final boolean isEnable() {
        return TextSpanOpt.LIZ();
    }
}
