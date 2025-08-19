package com.ss.android.ugc.aweme.external.ui;

import android.content.Context;
import com.ss.android.ugc.aweme.external.AVLegoTask;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import dmt.av.video.superentrance.SuperEntranceServiceImpl;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class DownloadSuperEntranceResTask extends AVLegoTask {
    public static final AtomicBoolean a = new AtomicBoolean();

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) throws NoSuchAlgorithmException, IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!a.compareAndSet(false, true)) {
            return;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            SuperEntranceServiceImpl.LIZIZ.getValue().preDownloadSuperEntranceRes(context);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
