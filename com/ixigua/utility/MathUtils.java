package com.ixigua.utility;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Random;

/* loaded from: classes36.dex */
public final class MathUtils {
    static {
        new Random();
    }

    public static int findMax(int[] iArr) {
        if (iArr != null && iArr.length > 0) {
            int i = iArr[0];
            for (int i2 = 1; i2 < iArr.length; i2++) {
                int i3 = iArr[i2];
                if (i3 > i) {
                    i = i3;
                }
            }
            return i;
        }
        return Integer.MIN_VALUE;
    }

    public static int findMin(int[] iArr) {
        if (iArr != null && iArr.length > 0) {
            int i = iArr[0];
            for (int i2 = 1; i2 < iArr.length; i2++) {
                int i3 = iArr[i2];
                if (i3 < i) {
                    i = i3;
                }
            }
            return i;
        }
        return UserPublishActiveness.INVALID_VALUE;
    }
}
