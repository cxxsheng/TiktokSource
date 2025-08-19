package com.ss.android.ugc.aweme.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("feed_fake_user_land_page_pass_click_from")
/* loaded from: classes.dex */
public final class FeedFakeUserLandPagePassClickFrom {

    @Group(isDefault = true)
    public static final boolean DEFAULT = true;
    public static final FeedFakeUserLandPagePassClickFrom INSTANCE = new FeedFakeUserLandPagePassClickFrom();
    public static final Lazy isEnabled$delegate = LazyKt__LazyJVMKt.lazy((AnonymousClass2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.setting.FeedFakeUserLandPagePassClickFrom.isEnabled.2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("feed_fake_user_land_page_pass_click_from", true));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.FeedFakeUserLandPagePassClickFrom$isEnabled$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = Boolean.TRUE;
            }
            return (Boolean) objCreateFailure;
        }
    });

    public final boolean isEnabled() {
        return ((Boolean) isEnabled$delegate.getValue()).booleanValue();
    }
}
