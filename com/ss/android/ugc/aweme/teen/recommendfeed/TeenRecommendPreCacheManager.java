package com.ss.android.ugc.aweme.teen.recommendfeed;

import X.C1305620jyH;
import Y.AConsumerS115S0100000_28;
import android.os.Bundle;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.compliance.api.services.guide.TeenModeEnterOptService;
import com.ss.android.ugc.aweme.teen.common.settings.TeenC2RecommendExp;
import com.ss.android.ugc.aweme.teen.common.settings.TeenColdLaunchPreloadExp;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenAgeScopeInfo;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.TeenFeedApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenRecommendPreCacheManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(615));
    public static volatile boolean LIZIZ;
    public static volatile boolean LIZJ;

    public static Keva LIZIZ() {
        return (Keva) LIZ.getValue();
    }

    public static void LIZ() {
        if (!TeenColdLaunchPreloadExp.LIZIZ("TeenCacheHelper_PBStore")) {
            LIZIZ().storeString("teen_feed_pre_cache_data", "");
        }
        LIZIZ().storeLong("teen_feed_pre_cache_date", -1L);
    }

    public static void LIZJ(boolean z) {
        Integer numValueOf;
        TeenAgeScopeInfo ageScopeInfo;
        if (!LIZIZ || z) {
            C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
            Pair<Integer, String> genderAndBirthday = c1305620jyH.getGenderAndBirthday();
            int currentAgeScope = TeenModeEnterOptService.INSTANCE.getCurrentAgeScope();
            Integer numValueOf2 = null;
            if (currentAgeScope <= 0) {
                TeenUserSelf curUser = c1305620jyH.getCurUser();
                if (curUser != null && (ageScopeInfo = curUser.getAgeScopeInfo()) != null) {
                    currentAgeScope = ageScopeInfo.getAgeScope();
                    numValueOf = Integer.valueOf(currentAgeScope);
                } else {
                    numValueOf = null;
                }
            } else {
                numValueOf = Integer.valueOf(currentAgeScope);
            }
            if (c1305620jyH.getAge() > 0) {
                numValueOf2 = Integer.valueOf(c1305620jyH.getAge());
            }
            TeenFeedApi teenFeedApi = TeenFeedApi.LIZ;
            int iIntValue = genderAndBirthday.getFirst().intValue();
            String second = genderAndBirthday.getSecond();
            boolean landingC2 = TeenC2RecommendExp.INSTANCE.getLandingC2();
            teenFeedApi.getClass();
            TeenFeedApi.LIZ(8, iIntValue, second, null, "", false, numValueOf, numValueOf2, landingC2).subscribeOn(Schedulers.io()).subscribe(new AConsumerS115S0100000_28((Function1) AFLambdaS386S0000000_28.get$arr$(192), 118), new AConsumerS115S0100000_28((Function1) AFLambdaS356S0000000_4.get$arr$(600), 118));
        }
    }

    public static Disposable LIZLLL(int i, String str, Function1 consumer, boolean z, boolean z2) {
        Integer numValueOf;
        TeenAgeScopeInfo ageScopeInfo;
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
        Pair<Integer, String> genderAndBirthday = c1305620jyH.getGenderAndBirthday();
        int currentAgeScope = TeenModeEnterOptService.INSTANCE.getCurrentAgeScope();
        Integer numValueOf2 = null;
        if (currentAgeScope <= 0) {
            TeenUserSelf curUser = c1305620jyH.getCurUser();
            if (curUser != null && (ageScopeInfo = curUser.getAgeScopeInfo()) != null) {
                currentAgeScope = ageScopeInfo.getAgeScope();
                numValueOf = Integer.valueOf(currentAgeScope);
            } else {
                numValueOf = null;
            }
        } else {
            numValueOf = Integer.valueOf(currentAgeScope);
        }
        if (c1305620jyH.getAge() > 0) {
            numValueOf2 = Integer.valueOf(c1305620jyH.getAge());
        }
        TeenFeedApi teenFeedApi = TeenFeedApi.LIZ;
        int iIntValue = genderAndBirthday.getFirst().intValue();
        String second = genderAndBirthday.getSecond();
        teenFeedApi.getClass();
        Disposable disposableSubscribe = TeenFeedApi.LIZ(i, iIntValue, second, str, "", z, numValueOf, numValueOf2, z2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(consumer, (Function1<? super Bundle, Unit>) 539), 118), new AConsumerS115S0100000_28((Function1) AFLambdaS356S0000000_4.get$arr$(601), 118));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
