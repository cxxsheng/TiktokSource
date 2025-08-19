package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.im.abtest.ImOpenHalfDialogInXrtcActExp;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_inner_push_black_list_setting")
/* loaded from: classes4.dex */
public final class ImInnerPushBlockListSetting {

    @Group(isDefault = true, value = "默认黑名单")
    public static final ArrayList<String> LIZ = CollectionsKt__CollectionsKt.arrayListOf("BulletContainerActivity", "XrAvCallActivity", "HunterContainerActivity");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(421));

    public static boolean LIZ(String str) {
        List list;
        if ((((Boolean) ImOpenHalfDialogInXrtcActExp.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(str, "XrAvCallActivity")) || (list = (List) LIZIZ.getValue()) == null) {
            return false;
        }
        return CollectionsKt___CollectionsKt.contains(list, str);
    }
}
