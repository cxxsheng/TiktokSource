package com.ss.android.ugc.aweme.feed.utils;

import X.C2401111IsM;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class NearbyPageSourceHelper {
    public static final NearbyPageSourceHelper INSTANCE = new NearbyPageSourceHelper();

    public final boolean isFromNearbyWithSingleStyle(String str) {
        if (str != null && str.length() != 0 && Intrinsics.areEqual(str, "homepage_fresh") && !C2401111IsM.LIZIZ.LJIIZILJ()) {
            return true;
        }
        return false;
    }
}
