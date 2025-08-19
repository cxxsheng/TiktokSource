package com.ss.android.ugc.aweme.sticker.prop.presenter;

import X.C1104390eji;
import X.C5676023b;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.prop.api.StickerPropApi;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LiteStickerPropDetailViewModel extends C5676023b {
    public static final /* synthetic */ int d = 0;
    public final MutableLiveData<C1104390eji> b = new MutableLiveData<>();
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(613));

    public final void Yk1(String str) {
        Object objCreateFailure;
        new Object() { // from class: X.023d
        }.getClass();
        try {
            objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("incentive_sticker_get_challenge_server_api_switch", false));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.ab.StickerGetChallengeServerApiSwitch", "isop", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        if (!((Boolean) objCreateFailure).booleanValue() || str == null) {
            return;
        }
        Observable<ChallengeResponse<C1104390eji>> observableObserveOn = ((StickerPropApi) this.c.getValue()).getChallengeInfo(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<ChallengeResponse<C1104390eji>, Unit> function1 = new Function1<ChallengeResponse<C1104390eji>, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.prop.presenter.LiteStickerPropDetailViewModel$getChallengeInfo$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ChallengeResponse<C1104390eji> challengeResponse) {
                ChallengeResponse<C1104390eji> challengeResponse2 = challengeResponse;
                if (challengeResponse2 != null && challengeResponse2.getErrorNo() == 0) {
                    this.this$0.b.setValue(challengeResponse2.getData());
                }
                return Unit.INSTANCE;
            }
        };
        Consumer<? super ChallengeResponse<C1104390eji>> consumer = new Consumer(function1) { // from class: X.023c
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(function1, "function");
                this.a = function1;
            }

            @Override // io.reactivex.functions.Consumer
            public final /* synthetic */ void accept(Object obj) {
                this.a.invoke(obj);
            }
        };
        final LiteStickerPropDetailViewModel$getChallengeInfo$2 liteStickerPropDetailViewModel$getChallengeInfo$2 = (LiteStickerPropDetailViewModel$getChallengeInfo$2) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.prop.presenter.LiteStickerPropDetailViewModel$getChallengeInfo$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                return Unit.INSTANCE;
            }
        };
        Disposable disposableSubscribe = observableObserveOn.subscribe(consumer, new Consumer(liteStickerPropDetailViewModel$getChallengeInfo$2) { // from class: X.023c
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(liteStickerPropDetailViewModel$getChallengeInfo$2, "function");
                this.a = liteStickerPropDetailViewModel$getChallengeInfo$2;
            }

            @Override // io.reactivex.functions.Consumer
            public final /* synthetic */ void accept(Object obj) {
                this.a.invoke(obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.a.add(disposableSubscribe);
    }
}
