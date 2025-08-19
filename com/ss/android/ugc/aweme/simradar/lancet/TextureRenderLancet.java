package com.ss.android.ugc.aweme.simradar.lancet;

import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class TextureRenderLancet {
    public static void log(int i, int i2, String str, String str2) {
        if (PlayerSettingCenter.getTextureRenderLogMinLevel().intValue() <= i) {
            Origin.callVoid();
        }
    }
}
