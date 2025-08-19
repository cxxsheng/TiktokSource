package com.bytedance.badger.module;

import android.content.Context;
import android.os.Build;
import com.bytedance.badger.data.BadgerResult;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class BasicInfoModule extends BadgerModuleBase {
    @Override // com.bytedance.badger.module.BadgerModuleBase
    public final BadgerResult LIZ(Context context) {
        String str;
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("hardware", Build.HARDWARE);
        pairArr[1] = TuplesKt.to("board", Build.BOARD);
        pairArr[2] = TuplesKt.to("device", Build.DEVICE);
        pairArr[3] = TuplesKt.to("manufacturer", Build.MANUFACTURER);
        int i = Build.VERSION.SDK_INT;
        String str2 = "";
        if (i >= 31) {
            str = Build.SOC_MODEL;
            Intrinsics.checkExpressionValueIsNotNull(str, "Build.SOC_MODEL");
        } else {
            str = "";
        }
        pairArr[4] = TuplesKt.to("soc_model", str);
        if (i >= 31) {
            str2 = Build.SOC_MANUFACTURER;
            Intrinsics.checkExpressionValueIsNotNull(str2, "Build.SOC_MANUFACTURER");
        }
        pairArr[5] = TuplesKt.to("soc_manufacturer", str2);
        pairArr[6] = TuplesKt.to("product", Build.PRODUCT);
        pairArr[7] = TuplesKt.to("display_os_version", Build.DISPLAY);
        return new BadgerResult.Success(MapsKt__MapsKt.mapOf(pairArr));
    }

    @Override // com.bytedance.badger.module.BadgerModuleBase
    public String getName() {
        return "basic_info";
    }
}
