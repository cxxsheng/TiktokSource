package com.ss.android.ugc.aweme.setting.privacy.profilevisitor;

import Y.AConsumerS97S0100000_9;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.setting.privacy.profilevisitor.ProfileVisitorSettingApi;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS11S1001000_9;
import kotlin.jvm.internal.ALambdaS29S0010000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ProfileVisitorSettingManager {
    public static final /* synthetic */ int LIZ = 0;

    public static Keva LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("homepage_visitor_setting_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    @JvmStatic
    public static final Observable<BaseResponse> LIZ(boolean z) {
        ProfileVisitorSettingApi.Api api = ProfileVisitorSettingApi.LIZ;
        Observable<BaseResponse> observableDoOnNext = ProfileVisitorSettingApi.LIZ.setSetting("profile_visitor_push", z ? 1 : 0).doOnNext(new AConsumerS97S0100000_9((Function1) new ALambdaS11S1001000_9("profile_visitor_push", z ? 1 : 0, 4), 47));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        return observableDoOnNext;
    }

    @JvmStatic
    public static final Observable<BaseResponse> LIZIZ(boolean z) {
        ProfileVisitorSettingApi.Api api = ProfileVisitorSettingApi.LIZ;
        Observable<BaseResponse> observableDoOnNext = ProfileVisitorSettingApi.LIZ.setSetting("profile_visitor_permission", z ? 1 : 0).doOnNext(new AConsumerS97S0100000_9((Function1) new ALambdaS11S1001000_9("profile_visitor_permission", z ? 1 : 0, 5), 47));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        Observable<BaseResponse> observableDoOnError = observableDoOnNext.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS97S0100000_9((Function1) new ALambdaS29S0010000_19(z, 18), 48)).doOnError(new AConsumerS97S0100000_9((Function1) AFLambdaS377S0000000_19.get$arr$(462), 48));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }
}
