package com.ss.android.ugc.aweme.im.consult;

import X.C0FF8;
import X.C1712990uZK;
import X.C1723880uqt;
import Y.AConsumerS121S0100000_34;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.im.consult.biz.IMConsultApi;
import com.ss.android.ugc.aweme.im.consult.data.IMConsultConfigRsp;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class IMConsultViewModel extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public Disposable b;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(446));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(445));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(552));

    public final NextLiveData<C1712990uZK> Yk1() {
        return (NextLiveData) this.a.getValue();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        Disposable disposable;
        super.onCleared();
        Disposable disposable2 = this.b;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.b) != null) {
            disposable.dispose();
        }
    }

    public final void Zk1(String str, String str2) {
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = str;
        userRequestParam.LIZIZ = str2;
        c0ff8.LIZIZ(UserRequestParam.Scene.NET);
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "model-fromUser";
        IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS918S0100000_34(this, 699));
    }

    public final void al1(long j, long j2, String str, String str2, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        IMConsultApi iMConsultApi = C1723880uqt.LIZ;
        Observable<IMConsultConfigRsp> observableOpenCusSerChat = C1723880uqt.LIZ.openCusSerChat(j, str, j2, str2, source);
        Intrinsics.checkNotNullExpressionValue(observableOpenCusSerChat, "openCusSerChat(...)");
        this.b = observableOpenCusSerChat.subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 700), 73), new AConsumerS121S0100000_34((IMConsultViewModel$openCusSerChat$2) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.consult.IMConsultViewModel$openCusSerChat$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("openCusSerChat e=");
                sb.append(th.getMessage());
                IMLog.LIZJ(StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }, 73));
    }
}
