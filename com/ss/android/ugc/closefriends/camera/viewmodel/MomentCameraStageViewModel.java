package com.ss.android.ugc.closefriends.camera.viewmodel;

import X.C1765930vwi;
import X.C1771850w6G;
import Y.AConsumerS122S0100000_35;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.api.model.MomentLandingParams;
import com.ss.android.ugc.aweme.closefriends.api.model.TabIndexChangeEvent;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraStageViewModel;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentStageChangeEvent;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MomentCameraStageViewModel extends ViewModel implements IMomentCameraStageViewModel {
    public static final /* synthetic */ int i = 0;
    public final CompositeDisposable a = new CompositeDisposable();
    public MomentPageStage b;
    public MomentPageStage c;
    public final PublishSubject<MomentStageChangeEvent> d;
    public final MutableLiveData<MomentStageChangeEvent> e;
    public final MutableLiveData f;
    public final MutableLiveData g;
    public final MomentLandingParams h;

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraStageViewModel
    public final LiveData<Boolean> getBlockShowNoteSoftInput() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraStageViewModel
    public final MomentPageStage getCurrentState() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraStageViewModel
    public final MomentLandingParams getMomentLandingParams() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraStageViewModel
    public final LiveData<TabIndexChangeEvent> getTabIndexChanged() {
        return this.f;
    }

    public MomentCameraStageViewModel() {
        MomentPageStage momentPageStage = MomentPageStage.SHOOT;
        this.b = momentPageStage;
        this.c = momentPageStage;
        PublishSubject<MomentStageChangeEvent> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.d = publishSubjectCreate;
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData(null);
        this.g = new MutableLiveData(null);
        this.h = new MomentLandingParams(null, false, null, 7, null);
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraStageViewModel
    public final void notifyBlockShowNoteSoftInput(boolean z) {
        IMomentCameraStageViewModel.DefaultImpls.notifyBlockShowNoteSoftInput(this, z);
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraStageViewModel
    public final void setMomentLandingParams(MomentLandingParams momentLandingParams) {
        IMomentCameraStageViewModel.DefaultImpls.setMomentLandingParams(this, momentLandingParams);
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraStageViewModel
    public final void setInitStage(MomentPageStage stageValue) {
        Intrinsics.checkNotNullParameter(stageValue, "stageValue");
        this.b = stageValue;
        this.c = stageValue;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraStageViewModel
    public final void onStageChange(MomentPageStage newStage) {
        Intrinsics.checkNotNullParameter(newStage, "newStage");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStageChange from ");
        sb.append(this.b);
        sb.append(" -> ");
        sb.append(newStage);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        this.d.onNext(new MomentStageChangeEvent(this.b, newStage));
        this.c = this.b;
        this.b = newStage;
    }

    public final void Zk1(LifecycleOwner lifecycleOwner, Function1<? super MomentStageChangeEvent, Unit> callback) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Yk1(lifecycleOwner, new ALambdaS919S0100000_35(callback, (Function1<? super C1765930vwi, Unit>) 214));
    }

    public final void Yk1(LifecycleOwner lifecycleOwner, Function1<? super MomentStageChangeEvent, Unit> callback) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Disposable disposableSubscribe = this.d.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(callback, (Function1<? super C1765930vwi, Unit>) 213), 33));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.a.add(disposableSubscribe);
    }
}
