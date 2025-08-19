package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_sdk_get_conv_member_list_limit")
/* loaded from: classes.dex */
public final class ImSdkGetConvMemberListLimitSettings {

    @Group(isDefault = true, value = "默认502")
    public static final long DEFAULT = 502;
    public static final ImSdkGetConvMemberListLimitSettings INSTANCE = new ImSdkGetConvMemberListLimitSettings();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((ImSdkGetConvMemberListLimitSettings$value$2) new Function0<Long>() { // from class: com.bytedance.ies.im.core.exp.ImSdkGetConvMemberListLimitSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            return Long.valueOf(SettingsManager.getInstance().getLongValue("im_sdk_get_conv_member_list_limit", 502L));
        }
    });

    public final long getValue() {
        return ((Number) value$delegate.getValue()).longValue();
    }
}
