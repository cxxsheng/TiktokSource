package dmt.av.video.task;

import X.InterfaceC765320TtP;
import com.ss.android.ugc.aweme.services.IFoundationAVService;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseResponseListener;
import com.ss.android.ugc.aweme.shortvideo.ui.task.ITask;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ModelFetcherTask implements ITask {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(918));
    public ReuseResponseListener b;

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
    public final boolean directlyRun() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
    public final void run() {
        ((InterfaceC765320TtP) this.a.getValue()).LIZ(new IFoundationAVService.IFetchResourcesListener() { // from class: X.0TtQ
            @Override // com.ss.android.ugc.aweme.services.IFoundationAVService.IFetchResourcesListener
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                ReuseResponseListener reuseResponseListener = this.LIZ.b;
                if (reuseResponseListener != null) {
                    reuseResponseListener.onFail();
                }
            }

            @Override // com.ss.android.ugc.aweme.services.IFoundationAVService.IFetchResourcesListener
            public final void onSuccess(String[] requirements) {
                Intrinsics.checkNotNullParameter(requirements, "requirements");
                List requirement = CollectionsKt__CollectionsKt.listOf(Arrays.copyOf(requirements, requirements.length));
                Intrinsics.checkNotNullParameter(requirement, "requirement");
                ((ArrayList) C0TI9.LIZ).addAll(requirement);
                ReuseResponseListener reuseResponseListener = this.LIZ.b;
                if (reuseResponseListener != null) {
                    reuseResponseListener.onSuccess();
                }
            }
        });
    }
}
