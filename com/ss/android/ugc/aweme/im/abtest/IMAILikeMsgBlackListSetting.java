package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_ai_like_msg_black_list")
/* loaded from: classes29.dex */
public final class IMAILikeMsgBlackListSetting {

    @Group("默认值")
    public static final int[] LIZ = {1};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(157));

    public static boolean LIZ(Integer num) {
        if (num != null) {
            num.intValue();
            if (ArraysKt___ArraysKt.indexOf((int[]) LIZIZ.getValue(), num.intValue()) > -1) {
                return true;
            }
            return false;
        }
        return false;
    }
}
