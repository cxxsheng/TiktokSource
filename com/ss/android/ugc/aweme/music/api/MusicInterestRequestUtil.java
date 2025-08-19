package com.ss.android.ugc.aweme.music.api;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.ITemplateService;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.setting.FlashMobFeedExperiment;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailUtils;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes22.dex */
public final class MusicInterestRequestUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(418));

    public static Observable LIZ(MusicDetailFragmentData pageData, String musicId) {
        int iMusicDetailMatchType;
        Object cutSameSdkVersion;
        Object effectSdkVersion;
        Object cityCode;
        IABTestService iABTestServiceAbTestService;
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iABTestServiceAbTestService = orNull.abTestService()) != null) {
            iMusicDetailMatchType = iABTestServiceAbTestService.musicDetailMatchType();
        } else {
            iMusicDetailMatchType = 0;
        }
        ITemplateService iTemplateService = (ITemplateService) ServiceManagerExt.getOrNull(ITemplateService.class);
        String jSONString = null;
        if (iTemplateService == null) {
            cutSameSdkVersion = null;
        } else {
            try {
                cutSameSdkVersion = iTemplateService.getCutSameSdkVersion();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mu.api.mus5", "fetd", "java/lang/Throwable", ProfileManager.VERSION);
                cutSameSdkVersion = ResultKt.createFailure(th);
                Result.m1866constructorimpl(cutSameSdkVersion);
            }
        }
        Result.m1866constructorimpl(cutSameSdkVersion);
        if (Result.m1872isFailureimpl(cutSameSdkVersion)) {
            cutSameSdkVersion = null;
        }
        String str = (String) cutSameSdkVersion;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (iTemplateService == null) {
            effectSdkVersion = null;
        } else {
            try {
                effectSdkVersion = iTemplateService.getEffectSdkVersion();
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mu.api.mus5", "fetd", "java/lang/Throwable", ProfileManager.VERSION);
                effectSdkVersion = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(effectSdkVersion);
            }
        }
        Result.m1866constructorimpl(effectSdkVersion);
        if (Result.m1872isFailureimpl(effectSdkVersion)) {
            effectSdkVersion = null;
        }
        String str3 = (String) effectSdkVersion;
        if (str3 == null) {
            str3 = "";
        }
        if (iTemplateService == null) {
            cityCode = null;
        } else {
            try {
                cityCode = iTemplateService.getCityCode();
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.mu.api.mus5", "fetd", "java/lang/Throwable", ProfileManager.VERSION);
                cityCode = ResultKt.createFailure(th3);
                Result.m1866constructorimpl(cityCode);
            }
        }
        Result.m1866constructorimpl(cityCode);
        if (Result.m1872isFailureimpl(cityCode)) {
            cityCode = null;
        }
        String str4 = (String) cityCode;
        if (str4 != null) {
            str2 = str4;
        }
        Aweme aweme = pageData.getAweme();
        if (aweme != null) {
            jSONString = FormatExtensionKtKt.toJSONString(TrendsDetailUtils.LIZJ(aweme));
        }
        float f = 64;
        return ((MusicInterestApi) LIZ.getValue()).getMusicDetailInterestData(true, 10, FlashMobFeedExperiment.enable(), true, musicId, iMusicDetailMatchType, str, str3, str2, false, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 1, jSONString);
    }
}
