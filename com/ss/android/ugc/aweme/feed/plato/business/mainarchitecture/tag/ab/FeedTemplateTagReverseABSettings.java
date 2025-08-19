package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.ab;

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

@SettingsKey("feed_tag_reverse_ab_settings")
/* loaded from: classes.dex */
public final class FeedTemplateTagReverseABSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final String[] LIZ = new String[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedTemplateTagReverseABSettings$list$2) new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.ab.FeedTemplateTagReverseABSettings$list$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            Object objCreateFailure;
            String[] strArr = FeedTemplateTagReverseABSettings.LIZ;
            try {
                objCreateFailure = (String[]) SettingsManager.getInstance().getValueSafely("feed_tag_reverse_ab_settings", String[].class, FeedTemplateTagReverseABSettings.LIZ);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.mai1.tag.ab.FeedTemplateTagReverseABSettings$list$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String[] strArr2 = (String[]) objCreateFailure;
            if (strArr2 == null) {
                String[] strArr3 = FeedTemplateTagReverseABSettings.LIZ;
                return FeedTemplateTagReverseABSettings.LIZ;
            }
            return strArr2;
        }
    });
}
