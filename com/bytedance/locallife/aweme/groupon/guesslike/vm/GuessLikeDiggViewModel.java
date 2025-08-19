package com.bytedance.locallife.aweme.groupon.guesslike.vm;

import X.C0G0F;
import X.C819590Vyk;
import X.C979760bUh;
import X.C992170boi;
import X.C993780brJ;
import X.C996080bv1;
import X.C997770bxk;
import Y.AConsumerS110S0100000_23;
import android.content.Context;
import android.text.TextUtils;
import androidx.core.util.Pair;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeBizData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCardData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.api.FeedActionApi;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS42S0301000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GuessLikeDiggViewModel extends C979760bUh {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS854S0100000_23(this, 165));
    public final MutableLiveData<String> c = new MutableLiveData<>();
    public final MutableLiveData<String> d = new MutableLiveData<>();

    public static void Zk1(boolean z, C996080bv1 c996080bv1, Throwable th) {
        C993780brJ c993780brJLIZJ;
        String message;
        String str;
        if (z) {
            c996080bv1.LJFF("succeed", ProfileManager.VERSION);
        } else {
            String str2 = null;
            if (th != null) {
                c993780brJLIZJ = C997770bxk.LIZJ(th);
                message = th.getMessage();
            } else {
                c993780brJLIZJ = null;
                message = null;
            }
            c996080bv1.LJFF("error_msg", message);
            if (c993780brJLIZJ != null) {
                str = c993780brJLIZJ.LIZ;
            } else {
                str = null;
            }
            c996080bv1.LJFF("error_message_simple", str);
            if (c993780brJLIZJ != null) {
                str2 = c993780brJLIZJ.LIZIZ;
            }
            c996080bv1.LJFF("error_code", str2);
            c996080bv1.LJFF("succeed", "0");
        }
        c996080bv1.LJ();
    }

    public final void Yk1(final GuessLikeCardData data, final int i, C992170boi c992170boi) {
        String aid;
        Map<String, String> mapLJJIIZ;
        final Context context = null;
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("diggItem 1: ");
        GuessLikeBizData bizData = data.getBizData();
        Map<String, String> mapLJJIJ = null;
        if (bizData != null) {
            aid = bizData.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
        final C996080bv1 c996080bv1 = new C996080bv1("life_feed_digg_request_monitor");
        if (c992170boi != null) {
            mapLJJIIZ = c992170boi.LJJIIZ();
        } else {
            mapLJJIIZ = null;
        }
        c996080bv1.LJIIIIZZ = mapLJJIIZ;
        if (c992170boi != null) {
            mapLJJIJ = c992170boi.LJJIJ();
        }
        c996080bv1.LJII = mapLJJIJ;
        c996080bv1.LJFF("is_digg", String.valueOf(i));
        this.b.getValue().getClass();
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0VkE
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<C810580VkD> emitter) {
                String strLJIIJJI;
                String str;
                String aid2;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                try {
                    int iLIZ = C16EP.LIZ("homepage_fresh");
                    if (TextUtils.isEmpty(C1006140cBF.LJIIJJI())) {
                        strLJIIJJI = C1006140cBF.LIZJ();
                        str = "getCurrentCityCode(...)";
                    } else {
                        strLJIIJJI = C1006140cBF.LJIIJJI();
                        str = "getSelectCityCode(...)";
                    }
                    Intrinsics.checkNotNullExpressionValue(strLJIIJJI, str);
                    GuessLikeBizData bizData2 = data.getBizData();
                    if (bizData2 != null) {
                        aid2 = bizData2.getAid();
                    } else {
                        aid2 = null;
                    }
                    Pair pairLIZLLL = FeedActionApi.LIZLLL(i, iLIZ, aid2, strLJIIJJI, null);
                    F f = pairLIZLLL.first;
                    Intrinsics.checkNotNull(f);
                    S s = pairLIZLLL.second;
                    Intrinsics.checkNotNull(s);
                    emitter.onNext(new C810580VkD((String) f, ((Number) s).intValue()));
                    emitter.onComplete();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.rep.GuessLikeDiggRepository$diggItem$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                    emitter.onError(e);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        Observable observableLIZIZ = C0G0F.LIZIZ(observableCreate);
        Intrinsics.checkNotNullParameter(observableLIZIZ, "<this>");
        Observable observableObserveOn = observableLIZIZ.observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        Disposable disposableSubscribe = observableObserveOn.subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS42S0301000_23(data, i, this, c996080bv1, 1), 21), new AConsumerS110S0100000_23((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.locallife.aweme.groupon.guesslike.vm.GuessLikeDiggViewModel$diggItem$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                String aid2;
                int i2;
                Throwable th2 = th;
                MutableLiveData<String> mutableLiveData = this.this$0.d;
                GuessLikeBizData bizData2 = data.getBizData();
                if (bizData2 != null) {
                    aid2 = bizData2.getAid();
                } else {
                    aid2 = null;
                }
                mutableLiveData.setValue(aid2);
                if (i == 1) {
                    i2 = R.string.__res_0x7f112497;
                } else {
                    i2 = R.string.__res_0x7f11b4dc;
                }
                C819590Vyk.LJFF(context, th2, i2);
                GuessLikeDiggViewModel guessLikeDiggViewModel = this.this$0;
                C996080bv1 c996080bv12 = c996080bv1;
                guessLikeDiggViewModel.getClass();
                GuessLikeDiggViewModel.Zk1(false, c996080bv12, th2);
                return Unit.INSTANCE;
            }
        }, 21));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.a.add(disposableSubscribe);
    }
}
