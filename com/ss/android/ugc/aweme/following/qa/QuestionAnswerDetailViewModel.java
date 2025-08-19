package com.ss.android.ugc.aweme.following.qa;

import X.AbstractC1681100tjt;
import X.C1681110tju;
import X.C1681130tjw;
import X.C1681150tjy;
import Y.AConsumerS120S0100000_33;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes28.dex */
public final class QuestionAnswerDetailViewModel extends ViewModel {
    public static final /* synthetic */ int k = 0;
    public final QuestionAnswerDetailApi a;
    public long b;
    public String c;
    public String d;
    public int e;
    public final Lazy f;
    public final Lazy g;
    public boolean h;
    public boolean i;
    public final Lazy j;

    public final MutableLiveData<List<Aweme>> Yk1() {
        return (MutableLiveData) this.j.getValue();
    }

    public final MutableLiveData<AbstractC1681100tjt> Zk1() {
        return (MutableLiveData) this.g.getValue();
    }

    public QuestionAnswerDetailViewModel() {
        QuestionAnswerDetailApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(Api.LIZIZ).create(QuestionAnswerDetailApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.a = (QuestionAnswerDetailApi) objCreate;
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(432));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(432));
        this.h = true;
        this.i = true;
        this.j = LazyKt__LazyJVMKt.lazy((QuestionAnswerDetailViewModel$awemeData$2) new Function0<MutableLiveData<List<Aweme>>>() { // from class: com.ss.android.ugc.aweme.following.qa.QuestionAnswerDetailViewModel$awemeData$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ MutableLiveData<List<Aweme>> invoke() {
                MutableLiveData<List<Aweme>> mutableLiveData = new MutableLiveData<>();
                mutableLiveData.setValue(new ArrayList());
                return mutableLiveData;
            }
        });
    }

    public final void al1(final CompositeDisposable compositeDisposable, final boolean z) {
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0tjx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.al1(compositeDisposable, z);
                }
            });
            return;
        }
        String str = this.d;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            AbstractC1681100tjt value = Zk1().getValue();
            C1681150tjy c1681150tjy = C1681150tjy.LIZ;
            if (!Intrinsics.areEqual(value, c1681150tjy) && this.h) {
                this.i = z;
                Zk1().setValue(c1681150tjy);
                QuestionAnswerDetailApi questionAnswerDetailApi = this.a;
                String str2 = this.d;
                if (str2 == null) {
                    str2 = "";
                }
                Disposable disposableSubscribe = questionAnswerDetailApi.getQuestionAnswerDetail(str2, this.e, this.b, 12, this.c).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 312), 46), new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 313), 46));
                if (compositeDisposable != null) {
                    compositeDisposable.add(disposableSubscribe);
                    return;
                }
                return;
            }
            return;
        }
        Zk1().setValue(C1681110tju.LIZ);
        if (z) {
            C1681130tjw.LIZJ(1, null, -4, null, null);
        }
    }
}
