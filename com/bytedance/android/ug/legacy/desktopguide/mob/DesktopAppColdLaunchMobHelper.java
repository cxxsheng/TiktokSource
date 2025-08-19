package com.bytedance.android.ug.legacy.desktopguide.mob;

import com.bytedance.keva.Keva;
import com.example.ug.explore.api.widget.desktopguide.DesktopAppInfo;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DesktopAppColdLaunchMobHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(76));

    public static Keva LIZIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x01b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.lang.String r29) {
        /*
            Method dump skipped, instructions count: 1173
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.legacy.desktopguide.mob.DesktopAppColdLaunchMobHelper.LIZJ(java.lang.String):void");
    }

    public static void LIZ(String str, String str2, int i, HashMap map, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        int count;
        DesktopAppInfo desktopAppInfo = (DesktopAppInfo) map.get(str);
        if (desktopAppInfo != null) {
            count = desktopAppInfo.getCount();
        } else {
            count = 0;
        }
        int i2 = i - count;
        if (i2 > 0) {
            arrayList.add(new DesktopAppInfo(str, str2, Math.abs(i2)));
        } else if (i2 < 0) {
            arrayList2.add(new DesktopAppInfo(str, str2, Math.abs(i2)));
        }
        arrayList3.add(new DesktopAppInfo(str, str2, i));
    }
}
