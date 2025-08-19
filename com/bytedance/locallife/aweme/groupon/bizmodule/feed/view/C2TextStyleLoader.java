package com.bytedance.locallife.aweme.groupon.bizmodule.feed.view;

import android.widget.TextView;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS9S0120000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class C2TextStyleLoader {
    public static final /* synthetic */ int LIZ = 0;

    public static Function2 LIZLLL(int i, boolean z, int i2) {
        if ((i2 & 8) != 0) {
            z = false;
        }
        return new C2TextStyleLoader$createLocalStyleProvider$1(i, false, null, z);
    }

    public static Function2 LIZJ(int i, boolean z, Integer num, boolean z2) {
        return new C2TextStyleLoader$createLocalStyleProvider$1(i, z, num, z2);
    }

    public static void LIZ(TextView textView, NearbyVideoAttribute.GrouponTextStruct grouponTextStruct, Function2 localStyleProvider, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(localStyleProvider, "localStyleProvider");
        localStyleProvider.invoke(textView, Boolean.valueOf(z));
        if (grouponTextStruct == null) {
            return;
        }
        new ALambdaS9S0120000_20(grouponTextStruct, z, z2, 2).invoke(textView);
    }
}
