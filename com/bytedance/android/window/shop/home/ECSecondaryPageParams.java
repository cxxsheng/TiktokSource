package com.bytedance.android.window.shop.home;

import X.C606080Nj9;
import X.C606820NkL;
import X.C607140Nkr;
import X.C610100Npd;
import X.C612650Ntk;
import Y.AConsumerS101S0100000_14;
import android.net.Uri;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.window.base.shopping.paging.WindowLoadStatus;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.repository.ShopRepository;
import com.bytedance.android.window.shop.repository.api.ECWindowApi;
import com.bytedance.android.window.shop.repository.api.WindowAuthorRequestParam;
import com.bytedance.android.window.shop.repository.dto.WindowAuthorInfoResponseDTO;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.ReplaySubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECSecondaryPageParams {
    public final ECWindowViewModel LIZ;
    public C606820NkL LIZIZ;
    public Uri LIZJ;
    public boolean LIZLLL;
    public final C606080Nj9 LJ;
    public final C612650Ntk<Boolean> LJFF;
    public final C612650Ntk<C610100Npd> LJI;

    public final void LIZ() {
        int iIntValue;
        Observable<WindowAuthorInfoResponseDTO> observableError;
        this.LIZ.j.setValue(WindowLoadStatus.Initialize);
        ShopRepository shopRepository = ShopRepository.LIZ;
        WindowAuthorRequestParam windowAuthorRequestParam = new WindowAuthorRequestParam();
        windowAuthorRequestParam.setSecAuthorId(this.LIZ.i.getSecAuthorId());
        Integer targetTabType = this.LIZ.i.getTargetTabType();
        if (targetTabType != null) {
            iIntValue = targetTabType.intValue();
        } else {
            iIntValue = 100;
        }
        windowAuthorRequestParam.setTabType(iIntValue);
        windowAuthorRequestParam.setPassThroughApi(String.valueOf(this.LIZ.i.getPassThroughParams().get("pass_through_api")));
        shopRepository.getClass();
        ReplaySubject replaySubjectCreate = ReplaySubject.create();
        Intrinsics.checkNotNullExpressionValue(replaySubjectCreate, "create(...)");
        ECWindowApi.LIZ.getClass();
        ECWindowApi eCWindowApi = C607140Nkr.LIZIZ;
        if (eCWindowApi == null || (observableError = eCWindowApi.getAuthorInfo(windowAuthorRequestParam.getSecAuthorId(), windowAuthorRequestParam.getTabType(), windowAuthorRequestParam.getPassThroughApi())) == null) {
            observableError = Observable.error(new Throwable("ECNetworkService not init"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        }
        observableError.subscribeOn(Schedulers.io()).subscribe(replaySubjectCreate);
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(replaySubjectCreate).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 426), 84), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 427), 84));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, this.LIZ);
        this.LIZ.ml1(true);
    }

    public ECSecondaryPageParams(ECWindowViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
        this.LJ = new C606080Nj9();
        C612650Ntk<Boolean> c612650Ntk = new C612650Ntk<>(6, true);
        c612650Ntk.setValue(Boolean.FALSE);
        this.LJFF = c612650Ntk;
        this.LJI = new C612650Ntk<>(6, true);
    }
}
