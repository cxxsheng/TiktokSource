package com.ss.android.ugc.aweme.ad.feed.downloadorder;

import X.C1567110qm2;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.commercialize.ordercenter.IDownloadOrderService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class DownloadOrderServiceImpl implements IDownloadOrderService {
    public static volatile DownloadOrderServiceImpl LIZJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(343));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 452));

    public interface OrderDownload {
        @POST("/api/ad/v1/convert/order/download/")
        Task<String> addDownloadRecord(@Body C1567110qm2 c1567110qm2);
    }

    public static DownloadOrderServiceImpl LIZIZ() {
        if (LIZJ == null) {
            synchronized (DownloadOrderServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new DownloadOrderServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.ordercenter.IDownloadOrderService
    public final void LIZ(final C1567110qm2 addDownloadOrderParam, final boolean z) {
        Intrinsics.checkNotNullParameter(addDownloadOrderParam, "addDownloadOrderParam");
        ((OrderDownload) this.LIZIZ.getValue()).addDownloadRecord(addDownloadOrderParam).continueWith(new Continuation() { // from class: X.11b6
            @Override // bolts.Continuation
            public final Object then(Task task) {
                if (task.isCompleted()) {
                    if (JSONObjectProtectorUtils.getInt(new JSONObject((String) task.getResult()), "code") == 0) {
                        EventBusWrapper.post(new C968610bCi("download", addDownloadOrderParam.LIZ()));
                    }
                } else if (task.isFaulted()) {
                    if (z) {
                        this.LIZ(addDownloadOrderParam, false);
                    }
                } else if (task.isCancelled() && z) {
                    this.LIZ(addDownloadOrderParam, false);
                }
                return Unit.INSTANCE;
            }
        }, Task.BACKGROUND_EXECUTOR);
    }
}
