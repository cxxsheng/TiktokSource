package com.ss.android.ugc.aweme.bizlogic.discover.loginrec;

import X.C0VKI;
import X.C1285280jRT;
import X.C1285320jRX;
import Y.AConsumerS115S0100000_28;
import com.bytedance.apm.ApmAgent;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class AfterLoginRecommendUserDataManager implements C0VKI {
    public static final AfterLoginRecommendUserDataManager LIZ = new AfterLoginRecommendUserDataManager();
    public static final NewAccountRecommendApi LIZIZ;
    public static final AtomicBoolean LIZJ;
    public static List<User> LIZLLL;

    @Override // X.C0VKI
    public final boolean LIZ() {
        return LIZJ.get();
    }

    static {
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(NewAccountRecommendApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZIZ = (NewAccountRecommendApi) objCreate;
        LIZJ = new AtomicBoolean(false);
        LIZLLL = new ArrayList();
    }

    public static void LIZJ(int i) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("status", Integer.valueOf(i));
        C1285320jRX c1285320jRX = new C1285320jRX();
        c1285320jRX.LIZ = "create_account_recommend_info_request";
        c1285320jRX.LIZJ = eventJsonBuilderNewBuilder.build();
        ApmAgent.monitorEvent(new C1285280jRT(c1285320jRX));
    }

    @Override // X.C0VKI
    public final void LIZIZ(int i, int i2) {
        Observable<NewAccountRecommendResponse> observableSubscribeOn;
        Observable<NewAccountRecommendResponse> observableObserveOn;
        LIZJ.set(false);
        Observable<NewAccountRecommendResponse> newAccountRecommendUserInfo = LIZIZ.getNewAccountRecommendUserInfo(Integer.valueOf(i), Integer.valueOf(i2));
        if (newAccountRecommendUserInfo != null && (observableSubscribeOn = newAccountRecommendUserInfo.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(Schedulers.io())) != null) {
            observableObserveOn.subscribe(new AConsumerS115S0100000_28((Function1) AFLambdaS386S0000000_28.get$arr$(10), 15), new AConsumerS115S0100000_28((Function1) AFLambdaS386S0000000_28.get$arr$(11), 15));
        }
    }
}
