package com.ss.android.ugc.aweme.im.sdk.chat.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_text_invalid_exam_setting")
/* loaded from: classes29.dex */
public final class ImTextInvalidSettings {

    @Group(isDefault = true)
    public static final int[] LIZ = {0};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(627));

    @JvmStatic
    public static final boolean LIZ(int i) {
        int[] iArr;
        Lazy lazy = LIZIZ;
        int[] iArr2 = (int[]) lazy.getValue();
        if (iArr2 != null && iArr2.length != 0 && ((iArr = (int[]) lazy.getValue()) == null || ArraysKt___ArraysKt.contains(iArr, i))) {
            return false;
        }
        return true;
    }
}
