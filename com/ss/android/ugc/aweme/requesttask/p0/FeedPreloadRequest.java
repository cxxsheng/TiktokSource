package com.ss.android.ugc.aweme.requesttask.p0;

import X.C1023200ccl;
import X.C1241500iIr;
import X.C1259950imc;
import X.C997103oM;
import android.content.Context;
import android.os.SystemClock;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultFeedPreloadFlavorService;
import com.ss.android.ugc.aweme.awemepaas_adapt.IFeedPreloadFlavorService;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.lego.RequestType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class FeedPreloadRequest implements LegoRequest {
    public static final Object b = new Object();
    public static volatile boolean c;
    public final boolean a;

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoRequest.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoRequest.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoRequest.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return ResourceType.REMOTE_IO;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoRequest.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ void run(Context context) {
        LegoRequest.CC.$default$run(this, context);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ int targetProcess() {
        return LegoComponent.CC.$default$targetProcess(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest
    public final RequestType type() {
        return RequestType.P0;
    }

    public FeedPreloadRequest() {
        this.a = true;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, kotlin.Unit] */
    public static void LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            C1259950imc c1259950imc = C997103oM.LIZ;
            c1259950imc.LJI("feed_boot_to_feed_request", true);
            c1259950imc.LIZLLL("feed_request_to_network", true);
            c1259950imc.LJI("feed_lego_add_to_request", false);
            c1259950imc.LIZLLL("feed_request_to_feed_api", false);
            c1259950imc.LJI("feed_main_to_feed_request", false);
            C1241500iIr.LJ("feed_main_to_feed_request");
            C1241500iIr.LJ("feed_boot_to_feed_request");
            String[] strArr = {"feed_request_to_feed_api", "feed_request_to_network"};
            if (!C1241500iIr.LIZ && strArr.length > 0) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                for (String str : strArr) {
                    C1241500iIr.LIZ(jUptimeMillis, str);
                }
            }
            C1023200ccl.LIZIZ.LIZ().preload();
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public FeedPreloadRequest(boolean z, boolean z2) {
        IFeedPreloadFlavorService iFeedPreloadFlavorServiceLIZIZ;
        this();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedPreloadFlavorService.class, false);
        if (serviceFromMap != null) {
            iFeedPreloadFlavorServiceLIZIZ = (IFeedPreloadFlavorService) serviceFromMap;
        } else {
            iFeedPreloadFlavorServiceLIZIZ = DefaultFeedPreloadFlavorService.LIZIZ();
        }
        this.a = iFeedPreloadFlavorServiceLIZIZ.LIZ(z, z2);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest
    public final void request(Context context, boolean z) {
        IFeedPreloadFlavorService iFeedPreloadFlavorServiceLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.a) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedPreloadFlavorService.class, false);
            if (serviceFromMap != null) {
                iFeedPreloadFlavorServiceLIZIZ = (IFeedPreloadFlavorService) serviceFromMap;
            } else {
                iFeedPreloadFlavorServiceLIZIZ = DefaultFeedPreloadFlavorService.LIZIZ();
            }
            iFeedPreloadFlavorServiceLIZIZ.request();
            return;
        }
        if (!c) {
            synchronized (b) {
                if (!c) {
                    c = true;
                    LIZ();
                }
            }
        }
    }
}
