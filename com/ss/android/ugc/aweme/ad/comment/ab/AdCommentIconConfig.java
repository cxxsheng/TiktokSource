package com.ss.android.ugc.aweme.ad.comment.ab;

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

@SettingsKey("ad_comment_icon")
/* loaded from: classes.dex */
public final class AdCommentIconConfig {

    @Group(isDefault = true)
    public static final String[] LIZ = {"https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/1325/gecko/resource/aweme_commerce_preload_resource/ad_comment_no_satisfy_very.png", "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/1325/gecko/resource/aweme_commerce_preload_resource/ad_comment_no_satisfy.png", "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/1325/gecko/resource/aweme_commerce_preload_resource/ad_comment_satisfy_generally.png", "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/1325/gecko/resource/aweme_commerce_preload_resource/ad_comment_satisfy.png", "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/1325/gecko/resource/aweme_commerce_preload_resource/ad_comment_satisfy_very.png"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((AdCommentIconConfig$CONFIG$2) new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.ad.comment.ab.AdCommentIconConfig$CONFIG$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = (String[]) SettingsManager.getInstance().getValueSafely("ad_comment_icon", String[].class, AdCommentIconConfig.LIZ);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.com4.ab.AdCommentIconConfig$CONFIG$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = AdCommentIconConfig.LIZ;
            }
            return (String[]) objCreateFailure;
        }
    });
}
