package com.ss.android.ugc.aweme.compliance.business.experiment;

import X.C19RA;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@SettingsKey("im_report_url_change_setting")
/* loaded from: classes40.dex */
public final class IMReportUrlSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final C19RA LIZ = new C19RA(Boolean.TRUE, "sslocal://webcast_redirect?entry=im_report");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(344));
}
