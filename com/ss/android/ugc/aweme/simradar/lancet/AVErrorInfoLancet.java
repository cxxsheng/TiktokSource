package com.ss.android.ugc.aweme.simradar.lancet;

import android.content.Context;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import me.ele.lancet.base.Origin;

/* loaded from: classes3.dex */
public class AVErrorInfoLancet {
    public static void setupPhoneInfo(Context context, StringBuilder sb) {
        if (!PlayerSettingCenter.getAvErrorInfoFuncLancet()) {
            Origin.callVoid();
        }
    }
}
