package com.ss.android.ugc.aweme.aicreation;

import X.C0GOW;
import X.C417920GKd;
import X.C418680GNb;
import X.InterfaceC679930Qey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.model.AICreationCheckResult;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS283S0300000_9;
import kotlin.jvm.internal.ALambdaS48S0500000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.Job;

/* loaded from: classes2.dex */
public final class AIGCUgcFusionChecker$checkImagesOnUIThread$realCheckListener$1 implements C0GOW<List<? extends AICreationCheckResult>> {
    public final /* synthetic */ Ref.BooleanRef LIZ;
    public final /* synthetic */ InterfaceC679930Qey LIZIZ;
    public final /* synthetic */ C0GOW<List<AICreationCheckResult>> LIZJ;
    public final /* synthetic */ Job LIZLLL;

    @Override // X.C0GOW
    public final void onStart() {
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS283S0300000_9(this.LIZ, (Ref.BooleanRef) this.LIZIZ, (InterfaceC679930Qey) this.LIZJ, (C0GOW<List<AICreationCheckResult>>) 1));
    }

    @Override // X.C0GOW
    public final void onError(Exception exc, Integer num) {
        Job.DefaultImpls.cancel$default(this.LIZLLL, (CancellationException) null, 1, (Object) null);
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS48S0500000_9(this.LIZ, (Ref.BooleanRef) this.LIZIZ, (InterfaceC679930Qey) exc, (Exception) num, (Integer) this.LIZJ, (C0GOW<List<AICreationCheckResult>>) 1));
    }

    @Override // X.C0GOW
    public final void onProgress(final int i, final int i2) {
        final Ref.BooleanRef booleanRef = this.LIZ;
        final InterfaceC679930Qey interfaceC679930Qey = this.LIZIZ;
        final C0GOW<List<AICreationCheckResult>> c0gow = this.LIZJ;
        ThreadExtensionKt.LIZLLL(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.aicreation.AIGCUgcFusionChecker$checkImagesOnUIThread$realCheckListener$1$onProgress$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                if (!booleanRef.element) {
                    interfaceC679930Qey.T1(((int) ((i * 70.0d) / i2)) + 30);
                    c0gow.onProgress(i, i2);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public AIGCUgcFusionChecker$checkImagesOnUIThread$realCheckListener$1(Ref.BooleanRef booleanRef, InterfaceC679930Qey interfaceC679930Qey, C0GOW<List<AICreationCheckResult>> c0gow, Job job) {
        this.LIZ = booleanRef;
        this.LIZIZ = interfaceC679930Qey;
        this.LIZJ = c0gow;
        this.LIZLLL = job;
    }

    @Override // X.C0GOW
    public final void LIZ(final List validIndices, final List invalidIndices, List<? extends AICreationCheckResult> list, List<? extends AICreationCheckResult> list2, final String str) {
        final List<? extends AICreationCheckResult> validResult = list;
        final List<? extends AICreationCheckResult> invalidResult = list2;
        Intrinsics.checkNotNullParameter(validIndices, "validIndices");
        Intrinsics.checkNotNullParameter(invalidIndices, "invalidIndices");
        Intrinsics.checkNotNullParameter(validResult, "validResult");
        Intrinsics.checkNotNullParameter(invalidResult, "invalidResult");
        final Job job = this.LIZLLL;
        final Ref.BooleanRef booleanRef = this.LIZ;
        final InterfaceC679930Qey interfaceC679930Qey = this.LIZIZ;
        final C0GOW<List<AICreationCheckResult>> c0gow = this.LIZJ;
        ThreadExtensionKt.LIZLLL(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.aicreation.AIGCUgcFusionChecker$checkImagesOnUIThread$realCheckListener$1$onResult$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                if (!booleanRef.element) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("startGoNext: 合格图片下标: ");
                    sb.append(validIndices);
                    sb.append("\n不合格图片下标: ");
                    sb.append(invalidIndices);
                    sb.append("\n合格图片信息：");
                    sb.append(validResult);
                    C417920GKd.LJI("AIGCUgcFusionChecker", StringBuilderCache.release(sb));
                    interfaceC679930Qey.dismiss();
                    c0gow.LIZ(validIndices, invalidIndices, validResult, invalidResult, str);
                    C418680GNb.LIZ("bach_detect", System.currentTimeMillis() - AIGCUgcFusionChecker.LIZ, true, null, null);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
