package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_bubble_msg_white_list")
/* loaded from: classes29.dex */
public final class IMMsgBubbleWhiteListSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final ArrayList<String> LIZ = CollectionsKt__CollectionsKt.arrayListOf("7", "17", "109", "501", "104", "91", "92", "105", "83", "73");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(195));

    public static boolean LIZ(int i) {
        if (i == 83) {
            if (!((Boolean) IMSendMsg83EnableRenderBubbleSetting.LIZ.getValue()).booleanValue() || !((List) LIZIZ.getValue()).contains(String.valueOf(i))) {
                return false;
            }
            return true;
        }
        return ((List) LIZIZ.getValue()).contains(String.valueOf(i));
    }
}
