package com.bytedance.android.shopping.inflow.common.data.repo;

import X.C0DQ9;
import X.C0DQC;
import X.C0DQO;
import X.C325090Ci0;
import X.C328270Cn8;
import X.C342330DNk;
import X.InterfaceC325100Ci1;
import Y.AConsumerS95S0100000_7;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.shopping.inflow.common.base.LoadStatus;
import com.bytedance.android.shopping.inflow.common.data.api.InFeedCardListStyleApi;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.model.repository.Repository;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS24S0200100_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class InFeedCardListStyleRepository extends Repository implements InterfaceC325100Ci1 {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f7142m = 0;
    public final /* synthetic */ C328270Cn8 a;
    public final InFeedParams b;
    public InFeedCardListStyleApi c;
    public int d;
    public final int e;
    public int f;
    public final List<C0DQ9> g;
    public final MutableLiveData h;
    public final MutableLiveData i;
    public final MutableLiveData j;
    public String k;
    public Consumer<C0DQC> l;

    @Override // X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    public InFeedCardListStyleRepository(InFeedParams feedParams) {
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        this.a = new C328270Cn8();
        this.b = feedParams;
        this.d = 1;
        this.e = 10;
        this.g = new ArrayList();
        this.h = new MutableLiveData(LoadStatus.IDLE);
        this.i = new MutableLiveData(Boolean.TRUE);
        this.j = new MutableLiveData(new ArrayList());
    }

    public final void LJJ(Function1<? super Boolean, Unit> function1) {
        Object objCreateFailure;
        T value = this.h.getValue();
        LoadStatus loadStatus = LoadStatus.LOADING;
        if (value != loadStatus && this.h.getValue() != LoadStatus.FINISH_NO_MORE) {
            MutableLiveData mutableLiveData = this.h;
            Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
            mutableLiveData.setValue(loadStatus);
            InFeedCardListStyleApi inFeedCardListStyleApi = this.c;
            if (inFeedCardListStyleApi == null) {
                InFeedCardListStyleApi.LIZ.getClass();
                try {
                    objCreateFailure = (InFeedCardListStyleApi) ECNetworkService.INSTANCE.create("https://ecom.snssdk.com", InFeedCardListStyleApi.class);
                    if (objCreateFailure == null) {
                        C0DQO.LIZJ("in_feed_list_feed_api");
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.inf6.com.dat.api.inf149", "c", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                inFeedCardListStyleApi = (InFeedCardListStyleApi) objCreateFailure;
                if (inFeedCardListStyleApi != null) {
                    this.c = inFeedCardListStyleApi;
                } else {
                    return;
                }
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            C342330DNk.LIZ(System.currentTimeMillis(), "request_start");
            String sceneId = this.b.getSceneId();
            String blockName = this.b.getBlockName();
            String recRelated = this.b.getRecRelated();
            String recFilters = this.b.getRecFilters();
            String metaData = this.b.getMetaData();
            String recTopicId = this.b.getRecTopicId();
            String recTopicSchemeType = this.b.getRecTopicSchemeType();
            String recTopicText = this.b.getRecTopicText();
            int i = this.e;
            int i2 = this.f;
            Disposable disposableSubscribe = SchedulerUtilKt.io2main(inFeedCardListStyleApi.loadInflowFeed(sceneId, blockName, recRelated, recFilters, metaData, recTopicId, recTopicSchemeType, recTopicText, Integer.valueOf(this.d), Integer.valueOf(i), Integer.valueOf(i2), this.b.getPageName(), this.b.getESceneId())).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS24S0200100_7(jUptimeMillis, (long) this, (InFeedCardListStyleRepository) function1, (Function1<? super Boolean, Unit>) 7), 72), new AConsumerS95S0100000_7((Function1) new ALambdaS480S0200000_7(this, (InFeedCardListStyleRepository) function1, (Function1<? super Boolean, Unit>) 112), 72));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            C325090Ci0.LIZ(disposableSubscribe, this);
        }
    }
}
