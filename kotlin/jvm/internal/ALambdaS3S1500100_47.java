package kotlin.jvm.internal;

import X.C086Z;
import X.C20304414Qd;
import X.C2228571C4e;
import android.os.SystemClock;
import com.bytedance.bdp.app.miniapp.business.net.contextservice.CpRequestServiceImpl;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestTask;
import com.tt.miniapp.manager.basebundle.prettrequest.PreTTRequestManager;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes43.dex */
public class ALambdaS3S1500100_47 extends Lambda implements Function2 {
    public final int $t;
    public long j6;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S1500100_47 aLambdaS3S1500100_47, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        return ((CpRequestServiceImpl) aLambdaS3S1500100_47.l5).onProcessResult$miniapp_basic_release((PreTTRequestManager.PrefetchResult) it.getFirst(), (BdpNetResponse) it.getSecond(), (C086Z) aLambdaS3S1500100_47.l2, (HttpRequestTask) aLambdaS3S1500100_47.l4, (BdpNetRequest) aLambdaS3S1500100_47.l3, (C20304414Qd) aLambdaS3S1500100_47.l1, aLambdaS3S1500100_47.j6, aLambdaS3S1500100_47.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S1500100_47 aLambdaS3S1500100_47, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        PreTTRequestManager.PrefetchResult workerPrefetchResult = ((CpRequestServiceImpl) aLambdaS3S1500100_47.l5).getWorkerPrefetchResult(aLambdaS3S1500100_47.s0, (HttpRequestTask) aLambdaS3S1500100_47.l3, ((Ref.BooleanRef) aLambdaS3S1500100_47.l1).element);
        if (workerPrefetchResult.getResponse() != null) {
            workerPrefetchResult.getResponse().getMetric().exeDuration = (int) (SystemClock.elapsedRealtime() - aLambdaS3S1500100_47.j6);
            return TuplesKt.to(workerPrefetchResult, workerPrefetchResult.getResponse());
        }
        BdpNetResponse bdpNetResponseExecuteNetRequest = ((CpRequestServiceImpl) aLambdaS3S1500100_47.l5).executeNetRequest((HttpRequestTask) aLambdaS3S1500100_47.l3, (BdpNetRequest) aLambdaS3S1500100_47.l2);
        if (bdpNetResponseExecuteNetRequest.isSuccessful()) {
            HttpRequestTask httpRequestTask = (HttpRequestTask) aLambdaS3S1500100_47.l3;
            boolean z = httpRequestTask.isPrefetchRequest;
            String str = httpRequestTask.reqRuntimeType;
            Intrinsics.checkNotNullExpressionValue(str, "requestTask.reqRuntimeType");
            ((CpRequestServiceImpl) aLambdaS3S1500100_47.l5).putWorkerPrefetchResult(aLambdaS3S1500100_47.s0, new C2228571C4e(z, str, aLambdaS3S1500100_47.j6, bdpNetResponseExecuteNetRequest));
        }
        return TuplesKt.to((PreTTRequestManager.PrefetchResult) aLambdaS3S1500100_47.l4, bdpNetResponseExecuteNetRequest);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1500100_47(CpRequestServiceImpl cpRequestServiceImpl, String str, HttpRequestTask httpRequestTask, Ref.BooleanRef booleanRef, long j, BdpNetRequest bdpNetRequest, PreTTRequestManager.PrefetchResult prefetchResult, int i) {
        super(2);
        this.$t = i;
        this.l5 = cpRequestServiceImpl;
        this.s0 = str;
        this.l3 = httpRequestTask;
        this.l1 = booleanRef;
        this.j6 = j;
        this.l2 = bdpNetRequest;
        this.l4 = prefetchResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1500100_47(CpRequestServiceImpl cpRequestServiceImpl, C086Z c086z, HttpRequestTask httpRequestTask, BdpNetRequest bdpNetRequest, C20304414Qd c20304414Qd, long j, String str, int i) {
        super(2);
        this.$t = i;
        this.l5 = cpRequestServiceImpl;
        this.l2 = c086z;
        this.l4 = httpRequestTask;
        this.l3 = bdpNetRequest;
        this.l1 = c20304414Qd;
        this.j6 = j;
        this.s0 = str;
    }
}
