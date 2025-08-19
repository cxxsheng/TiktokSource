package com.ss.android.ugc.aweme.profile;

import X.C08RA;
import X.C0W5X;
import X.InterfaceC414170G5s;
import Y.AConsumerS125S0100000_38;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import io.reactivex.Single;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS11S1001000_9;
import kotlin.jvm.internal.ALambdaS21S2000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PushSettingManager implements C0W5X, InterfaceC414170G5s {
    public static final PushSettingManager a = new PushSettingManager();
    public static PushSettings b;

    @Override // X.C0W5X
    public final boolean S() {
        return true;
    }

    @Override // X.C0W5X
    public final void onFailed(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // X.InterfaceC414170G5s
    public final Single LIZJ(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Single<BaseResponse> singleDoOnSuccess = ((PushSettingApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(PushSettingApi.class)).setItem("open_collect_detail_v2", value).doOnSuccess(new AConsumerS125S0100000_38((Function1) new ALambdaS21S2000000_9("open_collect_detail_v2", value, 2), 110));
        Intrinsics.checkNotNullExpressionValue(singleDoOnSuccess, "doOnSuccess(...)");
        return singleDoOnSuccess;
    }

    @Override // X.C0W5X
    public final void onSuccess(PushSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        b = settings;
        settings.getClass();
        Keva repo = Keva.getRepo("keva_repo_profile_component");
        if (settings.LLI() > repo.getInt(C08RA.LIZ("post_guide_count_follow_from_recommend"), 0)) {
            repo.storeInt(C08RA.LIZ("post_guide_count_follow_from_recommend"), settings.LLI());
        }
    }

    @Override // X.InterfaceC414170G5s
    public final Single<BaseResponse> LIZ(String field, String value) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(value, "value");
        Single<BaseResponse> singleDoOnSuccess = ((PushSettingApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(PushSettingApi.class)).setItemV2(field, value).doOnSuccess(new AConsumerS125S0100000_38((Function1) new ALambdaS21S2000000_9(field, value, 3), 110));
        Intrinsics.checkNotNullExpressionValue(singleDoOnSuccess, "doOnSuccess(...)");
        return singleDoOnSuccess;
    }

    @Override // X.InterfaceC414170G5s
    public final Single LIZIZ(int i, String field) {
        Intrinsics.checkNotNullParameter(field, "field");
        Single<BaseResponse> singleDoOnSuccess = ((PushSettingApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(PushSettingApi.class)).setItem(field, i).doOnSuccess(new AConsumerS125S0100000_38((Function1) new ALambdaS11S1001000_9(field, i, 0), 110));
        Intrinsics.checkNotNullExpressionValue(singleDoOnSuccess, "doOnSuccess(...)");
        return singleDoOnSuccess;
    }
}
