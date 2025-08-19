package com.ss.android.ugc.aweme.privacy.commonpanel;

import X.C1316330kFY;
import Y.AFunctionS461S0100000_28;
import com.ss.android.ugc.aweme.friends.friendlist.RelationList;
import com.ss.android.ugc.aweme.privacy.model.DontShareAndRelationListBean;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class CommonPanelApiManager {
    public static final /* synthetic */ int LIZ = 0;

    public static Observable LIZLLL() {
        CommonPanelApi.LIZ.getClass();
        Observable<RelationList> observableObserveOn = C1316330kFY.LIZ().getRelationList("2", "simple_panel").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    public static Observable LIZ(String str) {
        CommonPanelApi.LIZ.getClass();
        Observable<DontShareAndRelationListBean> observableObserveOn = C1316330kFY.LIZ().getDontShareAndRelationList(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    public static Observable LIZIZ(String str) {
        CommonPanelApi.LIZ.getClass();
        Observable<ExcludeUserResponse> observableObserveOn = C1316330kFY.LIZ().getExcludeUserList(0, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    public static Observable LIZJ(String str) {
        CommonPanelApi.LIZ.getClass();
        Observable<R> map = C1316330kFY.LIZ().getNewPartSeeList(1, str, Boolean.TRUE).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS461S0100000_28(AFLambdaS396S0000000_38.get$arr$(415), 15));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
