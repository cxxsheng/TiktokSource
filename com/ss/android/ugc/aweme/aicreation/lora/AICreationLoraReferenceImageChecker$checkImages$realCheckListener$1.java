package com.ss.android.ugc.aweme.aicreation.lora;

import X.C0GOW;
import X.C1G59;
import X.C2268221DjV;
import X.C418110GKw;
import X.C418950GOc;
import X.InterfaceC679930Qey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.model.AICreationCheckResult;
import com.ss.android.ugc.aweme.album.api.impl.AICreationLoraRefImgChosenResultImpl$startLocalCheck$checkListener$1;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS15S0202000_9;
import kotlin.jvm.internal.ALambdaS16S1500000_9;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.Job;

/* loaded from: classes2.dex */
public final class AICreationLoraReferenceImageChecker$checkImages$realCheckListener$1 implements C0GOW<List<? extends AICreationCheckResult>> {
    public final /* synthetic */ Ref.BooleanRef LIZ;
    public final /* synthetic */ InterfaceC679930Qey LIZIZ;
    public final /* synthetic */ C0GOW<List<AICreationCheckResult>> LIZJ;
    public final /* synthetic */ Job LIZLLL;
    public final /* synthetic */ String LJ = "album";
    public final /* synthetic */ List<String> LJFF;

    @Override // X.C0GOW
    public final void onStart() {
        if (this.LIZ.element) {
            return;
        }
        C1G59.LJIILJJIL(C418110GKw.LIZIZ, "AICreationLoraReferenceImageChecker", "startLocalCheck: real check start");
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS534S0200000_9(this.LIZIZ, (InterfaceC679930Qey) this.LIZJ, (C0GOW<List<AICreationCheckResult>>) 2));
    }

    @Override // X.C0GOW
    public final void onError(Exception exc, Integer num) {
        Job.DefaultImpls.cancel$default(this.LIZLLL, (CancellationException) null, 1, (Object) null);
        if (this.LIZ.element) {
            return;
        }
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS16S1500000_9(exc, (Exception) num, (Integer) this.LIZIZ, (InterfaceC679930Qey) this.LJFF, (List<String>) this.LJ, (String) this.LIZJ, (C0GOW<List<AICreationCheckResult>>) 1));
    }

    @Override // X.C0GOW
    public final void onProgress(int i, int i2) {
        if (this.LIZ.element) {
            return;
        }
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startLocalCheck: current = ");
        sb.append(i);
        sb.append(", total = ");
        sb.append(i2);
        C1G59.LJIILJJIL(c418110GKw, "AICreationLoraReferenceImageChecker", StringBuilderCache.release(sb));
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS15S0202000_9(this.LIZIZ, (InterfaceC679930Qey) i, i2, (int) this.LIZJ, (C0GOW<List<AICreationLoraImageCheckResult>>) 3));
    }

    public AICreationLoraReferenceImageChecker$checkImages$realCheckListener$1(Ref.BooleanRef booleanRef, InterfaceC679930Qey interfaceC679930Qey, AICreationLoraRefImgChosenResultImpl$startLocalCheck$checkListener$1 aICreationLoraRefImgChosenResultImpl$startLocalCheck$checkListener$1, Job job, List list) {
        this.LIZ = booleanRef;
        this.LIZIZ = interfaceC679930Qey;
        this.LIZJ = aICreationLoraRefImgChosenResultImpl$startLocalCheck$checkListener$1;
        this.LIZLLL = job;
        this.LJFF = list;
    }

    @Override // X.C0GOW
    public final void LIZ(final List validIndices, final List invalidIndices, List<? extends AICreationCheckResult> list, List<? extends AICreationCheckResult> list2, final String str) {
        final List<? extends AICreationCheckResult> validResults = list;
        final List<? extends AICreationCheckResult> invalidResults = list2;
        Intrinsics.checkNotNullParameter(validIndices, "validIndices");
        Intrinsics.checkNotNullParameter(invalidIndices, "invalidIndices");
        Intrinsics.checkNotNullParameter(validResults, "validResults");
        Intrinsics.checkNotNullParameter(invalidResults, "invalidResults");
        Job.DefaultImpls.cancel$default(this.LIZLLL, (CancellationException) null, 1, (Object) null);
        if (!this.LIZ.element) {
            final String str2 = this.LJ;
            final InterfaceC679930Qey interfaceC679930Qey = this.LIZIZ;
            final C0GOW<List<AICreationCheckResult>> c0gow = this.LIZJ;
            ThreadExtensionKt.LIZLLL(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraReferenceImageChecker$checkImages$realCheckListener$1$onResult$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C2268221DjV.LIZ().LJJLIIIJJIZ().LJIIIIZZ(true, System.currentTimeMillis() - C418950GOc.LIZ, null, validIndices.size() + invalidIndices.size(), validResults.size(), invalidIndices.size(), str2, false, "reference_image", str);
                    C418110GKw c418110GKw = C418110GKw.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("startGoNext: 合格图片下标: ");
                    sb.append(validIndices);
                    sb.append("\n不合格图片下标: ");
                    sb.append(invalidIndices);
                    sb.append("\n合格图片信息：");
                    sb.append(validResults);
                    C1G59.LJIILJJIL(c418110GKw, "AICreationLoraReferenceImageChecker", StringBuilderCache.release(sb));
                    interfaceC679930Qey.dismiss();
                    c0gow.LIZ(validIndices, invalidIndices, validResults, invalidResults, str);
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
