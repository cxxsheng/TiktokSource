package com.ss.android.ugc.aweme.commerce.sdk.legou_download.task;

import X.C12O8;
import com.ss.android.ugc.aweme.commerce.sdk.legou_download.LegouDownloadDelegate;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class LegouAppTaskBuilder extends BaseTaskBuilder {
    public final Lazy LJIIIZ;

    public final int LIZJ() {
        return ((AbsDownloadTask) this.LJIIIZ.getValue()).LIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegouAppTaskBuilder(LegouDownloadDelegate delegate, C12O8 apkInfo, String fileName, Map<String, ? extends Object> map) {
        super(delegate, apkInfo, fileName, map);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(apkInfo, "apkInfo");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 479));
    }
}
