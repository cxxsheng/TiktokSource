package com.ss.android.ugc.aweme.im.sdk.share.panel.utils;

import X.C1082540eAT;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.vivo.push.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@SettingsKey("ug_share_panel_setting")
/* loaded from: classes18.dex */
public final class UgSharePanelSettings {
    public static final UgSharePanelSettings LIZ = new UgSharePanelSettings();

    @Group(isDefault = true)
    public static final C1082540eAT LIZIZ = new C1082540eAT(1, "点击头像一键发送", 1, 1, Double.valueOf(0.5d));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(BuildConfig.VERSION_CODE));
}
