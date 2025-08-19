package com.bytedance.android.xr.impl.settings;

import X.C1820610xMu;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("im_av_show_feedback_page_setting")
/* loaded from: classes31.dex */
public final class IMAVShowFeedbackPageSetting {
    public static final IMAVShowFeedbackPageSetting LIZ = new IMAVShowFeedbackPageSetting();

    @Group(isDefault = true, value = "默认支持")
    public static final C1820610xMu LIZIZ = new C1820610xMu(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"MainActivity", "ChatRoomActivity", "UserProfileActivity", "DetailActivity"}), 7, 10, "", true);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(166));
}
