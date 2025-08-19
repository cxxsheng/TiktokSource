package com.ss.android.ugc.aweme.im.abtest;

import X.C1726240uuh;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_msg_thread_entrance_block_list")
/* loaded from: classes29.dex */
public final class ThreadEntranceMessageBlockSetting {

    @Group(isDefault = true, value = "默认开启")
    public static final C1726240uuh[] LIZ = {new C1726240uuh(92, null), new C1726240uuh(91, null), new C1726240uuh(104, null), new C1726240uuh(152, null), new C1726240uuh(2, new int[]{6}), new C1726240uuh(7, new int[]{711, 712}), new C1726240uuh(18, null), new C1726240uuh(19, null), new C1726240uuh(21, null), new C1726240uuh(22, null), new C1726240uuh(60, null), new C1726240uuh(64, null), new C1726240uuh(66, null), new C1726240uuh(70, null), new C1726240uuh(72, null), new C1726240uuh(183, new int[]{0}), new C1726240uuh(77, new int[]{7701}), new C1726240uuh(80, null), new C1726240uuh(86, null), new C1726240uuh(87, null), new C1726240uuh(88, null), new C1726240uuh(90, null), new C1726240uuh(94, null), new C1726240uuh(97, null), new C1726240uuh(115, null), new C1726240uuh(110, new int[]{11012, 11013, 11014, 11015, 11016, 11020, 11021, 11022, 11023, 11030})};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(288));

    public static boolean LIZ(int i, Integer num) {
        for (C1726240uuh c1726240uuh : (C1726240uuh[]) LIZIZ.getValue()) {
            Integer numLIZIZ = c1726240uuh.LIZIZ();
            if (numLIZIZ != null && numLIZIZ.intValue() == i) {
                if (num != null && c1726240uuh.LIZ() != null && c1726240uuh.LIZ().length != 0 && !ArraysKt___ArraysKt.contains(c1726240uuh.LIZ(), num.intValue())) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }
}
