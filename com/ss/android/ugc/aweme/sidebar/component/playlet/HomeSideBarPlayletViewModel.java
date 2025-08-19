package com.ss.android.ugc.aweme.sidebar.component.playlet;

import X.C0IQ9;
import X.C0WY4;
import X.C1BQX;
import X.C2059407vJ;
import Y.AConsumerS107S0100000_20;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.TypeToken;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS145S1100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class HomeSideBarPlayletViewModel extends ViewModel {
    public int a = 2;
    public int b = 1;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(615));
    public String d = "";

    public final void bl1(boolean z) {
        Keva keva = (Keva) this.c.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.d);
        sb.append("_video_serires_has_appear_");
        sb.append(AccountProxyService.userService().getCurUserId());
        keva.storeBoolean(StringBuilderCache.release(sb), z);
    }

    public final boolean Yk1(List<C0WY4> playlets) {
        Intrinsics.checkNotNullParameter(playlets, "playlets");
        Keva keva = (Keva) this.c.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.d);
        sb.append("_video_serires_has_appear_");
        sb.append(AccountProxyService.userService().getCurUserId());
        boolean z = keva.getBoolean(StringBuilderCache.release(sb), false);
        if (z) {
            if (playlets.size() >= this.b) {
                return true;
            }
        } else if (playlets.size() >= this.a) {
            return true;
        }
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("can't show, hasAppear:");
        sb2.append(z);
        sb2.append(" size:");
        sb2.append(playlets.size());
        c1bqx.LIZLLL("HomeSideBarPlayletViewModel", StringBuilderCache.release(sb2));
        return false;
    }

    public final void al1(String businessId, Map<String, Object> data) {
        int iDoubleValue;
        int iDoubleValue2;
        Double d;
        Double d2;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(data, "data");
        this.d = businessId;
        Object obj = data.get("first_appear_limit");
        if ((obj instanceof Double) && (d2 = (Double) obj) != null) {
            iDoubleValue = (int) d2.doubleValue();
        } else {
            iDoubleValue = 2;
        }
        this.a = iDoubleValue;
        Object obj2 = data.get("exit_limit");
        if ((obj2 instanceof Double) && (d = (Double) obj2) != null) {
            iDoubleValue2 = (int) d.doubleValue();
        } else {
            iDoubleValue2 = 1;
        }
        this.b = iDoubleValue2;
    }

    public static Disposable Zk1(final String data, Function1 onResult) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        Disposable disposableSubscribe = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.sidebar.component.playlet.HomeSideBarPlayletViewModel$handleModuleData$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<C0IQ9<C2059407vJ>> it) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(it, "it");
                try {
                    it.onNext(new C0IQ9<>((C2059407vJ) GsonProvider.CC.get().getGson().fromJson(data, new TypeToken<C2059407vJ>() { // from class: com.ss.android.ugc.aweme.sidebar.component.playlet.HomeSideBarPlayletViewModel$handleModuleData$1$1$dataInfo$1
                    }.getType())));
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.si.com3.pla2.HomeSideBarPlayletViewModel$handleModuleData$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    it.onError(thM1869exceptionOrNullimpl);
                }
            }
        }).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(onResult, (Function1<? super Integer, Unit>) 319), 69), new AConsumerS107S0100000_20((Function1) new ALambdaS145S1100000_20(data, (String) onResult, (Function1<? super C2059407vJ, Unit>) 12), 69));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
