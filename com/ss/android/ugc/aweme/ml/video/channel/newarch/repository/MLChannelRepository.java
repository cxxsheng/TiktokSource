package com.ss.android.ugc.aweme.ml.video.channel.newarch.repository;

import X.C0ME1;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.data.DataProcessManager;
import com.ss.android.ugc.aweme.ml.video.channel.repository.filter.DataFilterManager;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MLChannelRepository extends C0ME1 {
    public int LIZJ;
    public final OutFlowParamsManager LIZIZ = OutFlowParamsManager.LIZ;
    public final DataFilterManager LIZLLL = new DataFilterManager("0", false);
    public final int LJ = 3;
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(715));

    @Override // X.C0ME1
    public final void LIZJ(List<Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        DataProcessManager.LIZJ(list);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005b A[Catch: all -> 0x0068, TryCatch #2 {all -> 0x0068, blocks: (B:4:0x001d, B:5:0x0021, B:6:0x0024, B:21:0x005b, B:19:0x0057, B:7:0x002b, B:9:0x0033, B:10:0x0036, B:12:0x003e, B:13:0x0041, B:15:0x0049, B:16:0x004c, B:18:0x0054), top: B:116:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00aa  */
    @Override // X.C0ME1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C09I5<X.C569200MDz> LIZIZ(com.ss.android.ugc.aweme.c2page.common.flow.RequestType r15, java.util.Map<java.lang.String, ? extends java.lang.Object> r16) {
        /*
            Method dump skipped, instructions count: 764
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.MLChannelRepository.LIZIZ(com.ss.android.ugc.aweme.c2page.common.flow.RequestType, java.util.Map):X.09I5");
    }
}
