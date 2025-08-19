package com.ss.android.ugc.aweme.setting;

import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PublishPermissionApiManager {
    public static final PublishPermissionApiManager INSTANCE = new PublishPermissionApiManager();

    public final Observable<ExcludeUserResponse> getExcludeUserList(int i, String str) {
        Observable<ExcludeUserResponse> observableObserveOn = PublishPermissionApi.Companion.create().getExcludeUserList(i, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }
}
