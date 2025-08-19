package com.ss.android.ugc.aweme.setting.privacy.browserecord;

import Y.AConsumerS97S0100000_9;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.setting.privacy.browserecord.BrowseRecordSettingApi;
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
public final class BrowseRecordSettingManager {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZLLL() {
        return LIZJ().getInt("agree_video_store_view", -1);
    }

    public static Keva LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("browse_record_setting_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    @JvmStatic
    public static final Observable<BaseResponse> LIZ(boolean z) {
        BrowseRecordSettingApi.Api api = BrowseRecordSettingApi.LIZ;
        Observable<BaseResponse> observableDoOnNext = BrowseRecordSettingApi.LIZ.setSetting("view_history_push", z ? 1 : 0).doOnNext(new AConsumerS97S0100000_9((Function1) new ALambdaS11S1001000_9("view_history_push", z ? 1 : 0, 2), 46));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        return observableDoOnNext;
    }

    @JvmStatic
    public static final Observable<BaseResponse> LIZIZ(boolean z) {
        BrowseRecordSettingApi.Api api = BrowseRecordSettingApi.LIZ;
        Observable<BaseResponse> observableDoOnNext = BrowseRecordSettingApi.LIZ.setSetting("agree_video_store_view", z ? 1 : 0).doOnNext(new AConsumerS97S0100000_9((Function1) new ALambdaS11S1001000_9("agree_video_store_view", z ? 1 : 0, 3), 46));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        Observable<BaseResponse> observableDoOnError = observableDoOnNext.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS97S0100000_9((Function1) new ALambdaS29S0010000_19(z, 16), 46)).doOnError(new AConsumerS97S0100000_9((Function1) AFLambdaS377S0000000_19.get$arr$(459), 46));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }
}
