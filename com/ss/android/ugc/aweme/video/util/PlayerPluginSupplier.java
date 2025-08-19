package com.ss.android.ugc.aweme.video.util;

import com.ss.android.ugc.aweme.video.simplayer.IPlayerPluginSupplier;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;

/* loaded from: classes36.dex */
public class PlayerPluginSupplier implements IPlayerPluginSupplier {
    @Override // com.ss.android.ugc.aweme.video.simplayer.IPlayerPluginSupplier
    public boolean isPluginInstalled(String str) {
        if (str.equals("com.ss.ttm.player.afln.plugin")) {
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            return true;
        }
        return false;
    }
}
