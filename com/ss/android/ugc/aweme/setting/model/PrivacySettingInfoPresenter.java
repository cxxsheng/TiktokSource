package com.ss.android.ugc.aweme.setting.model;

import X.C0G80;
import X.C2244551CmQ;
import X.C820800W1r;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.setting.api.PrivacySettingInfoResponse;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.rxkotlin.SubscribersKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PrivacySettingInfoPresenter extends C2244551CmQ<C0G80<BaseResponse>, IPrivacySettingInfoView> {
    public final CompositeDisposable mCompositeDisposable = new CompositeDisposable();

    public final CompositeDisposable LJJJJL() {
        return this.mCompositeDisposable;
    }

    @Override // X.C2244551CmQ
    public final void unBindView() {
        super.unBindView();
        this.mCompositeDisposable.clear();
    }

    public PrivacySettingInfoPresenter() {
        bindModel(new C0G80<BaseResponse>() { // from class: com.ss.android.ugc.aweme.setting.model.PrivacySettingInfoPresenter.1
            @Override // X.C0G80
            public final boolean checkParams(Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return true;
            }

            @Override // X.C0G80
            public final boolean sendRequest(Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
                Observable<PrivacySettingInfoResponse> observableObserveOn = C820800W1r.LIZ().observeOn(AndroidSchedulers.mainThread());
                Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
                PrivacySettingInfoPresenter.this.LJJJJL().add(SubscribersKt.LIZ(observableObserveOn, AFLambdaS377S0000000_19.get$arr$(458), SubscribersKt.LIZJ, new ALambdaS903S0100000_19(PrivacySettingInfoPresenter.this, 578)));
                return true;
            }
        });
    }
}
