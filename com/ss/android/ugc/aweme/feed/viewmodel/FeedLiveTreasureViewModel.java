package com.ss.android.ugc.aweme.feed.viewmodel;

import X.C1627510sLS;
import X.C795250V1k;
import Y.AActionS585S0100000_22;
import Y.AConsumerS109S0100000_22;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.retrofit2.http.Header;
import com.ss.android.ugc.aweme.feed.model.LiveTreasureData;
import com.ss.android.ugc.aweme.feed.model.LiveTreasureResponse;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes16.dex */
public final class FeedLiveTreasureViewModel extends C1627510sLS {
    public final CompositeDisposable b;
    public String c;
    public final MutableLiveData<Boolean> d;
    public long e;
    public Disposable f;

    public interface LiveTreasureApi {
        public static final Companion LIZ = Companion.LIZ;

        public static final class Companion {
            public static final /* synthetic */ Companion LIZ = new Companion();
            public static final Lazy<LiveTreasureApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(838));
        }

        @GET("/luckycat/aweme/v1/live/get_treasure_status")
        Observable<LiveTreasureResponse> fetchTreasureStatus(@Query("room_id") String str, @Header("x-tt-request-tag") String str2);
    }

    public FeedLiveTreasureViewModel() throws Throwable {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.b = compositeDisposable;
        Disposable disposableSubscribe = Yk1().subscribe(new AActionS585S0100000_22(this, 7));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        compositeDisposable.add(disposableSubscribe);
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(Boolean.FALSE);
        this.d = mutableLiveData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [T, java.lang.Boolean] */
    public final void Zk1() {
        C795250V1k.LIZ.getClass();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (!((Boolean) callScope.getCallResult().value).booleanValue()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.e;
        SettingsManager settingsManager = SettingsManager.getInstance();
        long j2 = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        long longValue = settingsManager.getLongValue("live_treasure_update_frequency", ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        if (longValue >= 0) {
            j2 = longValue;
        }
        if (j <= j2) {
            return;
        }
        this.e = jCurrentTimeMillis;
        LiveTreasureApi.LIZ.getClass();
        LiveTreasureApi value = LiveTreasureApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.f = value.fetchTreasureStatus(null, (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.feed.viewmodel.FeedLiveTreasureViewModel$updateTreasureStatus$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new Function1<LiveTreasureResponse, Unit>() { // from class: com.ss.android.ugc.aweme.feed.viewmodel.FeedLiveTreasureViewModel$updateTreasureStatus$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LiveTreasureResponse liveTreasureResponse) {
                LiveTreasureData liveTreasureDataLIZ;
                LiveTreasureResponse liveTreasureResponse2 = liveTreasureResponse;
                if (liveTreasureResponse2 != null && (liveTreasureDataLIZ = liveTreasureResponse2.LIZ()) != null) {
                    FeedLiveTreasureViewModel feedLiveTreasureViewModel = this.this$0;
                    boolean z = true;
                    if (liveTreasureDataLIZ.getStatus() != 1) {
                        z = false;
                    }
                    if (!Intrinsics.areEqual(feedLiveTreasureViewModel.d.getValue(), Boolean.valueOf(z)) || !TextUtils.equals(feedLiveTreasureViewModel.c, liveTreasureDataLIZ.getText())) {
                        feedLiveTreasureViewModel.c = liveTreasureDataLIZ.getText();
                        feedLiveTreasureViewModel.d.postValue(Boolean.valueOf(z));
                    }
                }
                return Unit.INSTANCE;
            }
        }, 146), new AConsumerS109S0100000_22((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.feed.viewmodel.FeedLiveTreasureViewModel$updateTreasureStatus$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                this.this$0.d.postValue(Boolean.FALSE);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return Unit.INSTANCE;
            }
        }, 146));
    }
}
