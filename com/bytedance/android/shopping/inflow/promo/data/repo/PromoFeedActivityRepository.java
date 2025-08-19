package com.bytedance.android.shopping.inflow.promo.data.repo;

import X.C325090Ci0;
import X.C328270Cn8;
import X.InterfaceC325100Ci1;
import Y.AConsumerS95S0100000_7;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.promo.data.api.PromoFeedActivityConfApi;
import com.bytedance.android.shopping.inflow.promo.data.api.PromoFeedActivityConfResponse;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.jedi.model.repository.Repository;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS36S0100100_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PromoFeedActivityRepository extends Repository implements InterfaceC325100Ci1 {
    public static final /* synthetic */ int g = 0;
    public final /* synthetic */ C328270Cn8 a;
    public final InFeedParams b;
    public final PromoFeedActivityConfApi c;
    public final MutableLiveData d;
    public final MutableLiveData e;
    public final MutableLiveData f;

    @Override // X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    public final void LJJ() {
        Single<PromoFeedActivityConfResponse> activityPageConf;
        Single singleIo2main;
        Disposable disposableSubscribe;
        T value = this.d.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            return;
        }
        MutableLiveData mutableLiveData = this.d;
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        mutableLiveData.setValue(bool);
        long jUptimeMillis = SystemClock.uptimeMillis();
        PromoFeedActivityConfApi promoFeedActivityConfApi = this.c;
        if (promoFeedActivityConfApi != null && (activityPageConf = promoFeedActivityConfApi.getActivityPageConf(this.b.getSceneId(), this.b.getActivityBlockName(), this.b.getRecTopicTag(), this.b.getRecTopicSchemeType())) != null && (singleIo2main = SchedulerUtilKt.io2main(activityPageConf)) != null && (disposableSubscribe = singleIo2main.subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS36S0100100_7(jUptimeMillis, this, 8), 80), new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 401), 80))) != null) {
            C325090Ci0.LIZ(disposableSubscribe, this);
        }
    }

    public PromoFeedActivityRepository(InFeedParams params, PromoFeedActivityConfApi promoFeedActivityConfApi) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = new C328270Cn8();
        this.b = params;
        this.c = promoFeedActivityConfApi;
        this.d = new MutableLiveData();
        this.e = new MutableLiveData();
        this.f = new MutableLiveData();
    }
}
