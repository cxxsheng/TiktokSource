package com.ss.android.ugc.aweme.miniapp.bdp.service.menu;

import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpCustomMenuServiceImplKt {
    public static final boolean LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!Intrinsics.areEqual(scene, MicroConstants.Scene.LIVE_IN_LIVE_LINK) && !Intrinsics.areEqual(scene, MicroConstants.Scene.LIVE_ANCHOR_POINT)) {
            return false;
        }
        return true;
    }
}
