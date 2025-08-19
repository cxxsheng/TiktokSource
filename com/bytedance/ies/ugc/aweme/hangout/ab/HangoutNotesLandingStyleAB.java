package com.bytedance.ies.ugc.aweme.hangout.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;

@ABKey("AWENotePublishLandingHangoutStyle")
/* loaded from: classes11.dex */
public final class HangoutNotesLandingStyleAB {
    public static final HangoutNotesLandingStyleAB INSTANCE = new HangoutNotesLandingStyleAB();
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "AWENotePublishLandingHangoutStyle", 31744, 0);

    public static boolean LIZ() {
        if (AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getAccountService().isOverSeaUser() || LIZ != 2) {
            return false;
        }
        return true;
    }

    public final boolean getEnable() {
        if (AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getAccountService().isOverSeaUser() || LIZ <= 0) {
            return false;
        }
        return true;
    }
}
