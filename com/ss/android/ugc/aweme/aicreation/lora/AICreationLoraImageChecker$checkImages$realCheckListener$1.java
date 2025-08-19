package com.ss.android.ugc.aweme.aicreation.lora;

import X.C0GOW;
import X.C1G59;
import X.C2268221DjV;
import X.C418110GKw;
import X.InterfaceC679930Qey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS15S0202000_9;
import kotlin.jvm.internal.ALambdaS1S1510000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes2.dex */
public final class AICreationLoraImageChecker$checkImages$realCheckListener$1 implements C0GOW<List<? extends AICreationLoraImageCheckResult>> {
    public final /* synthetic */ Ref.BooleanRef LIZ;
    public final /* synthetic */ C0GOW<List<AICreationLoraImageCheckResult>> LIZIZ;
    public final /* synthetic */ InterfaceC679930Qey LIZJ;
    public final /* synthetic */ String LIZLLL;
    public final /* synthetic */ boolean LJ;
    public final /* synthetic */ List<String> LJFF;

    @Override // X.C0GOW
    public final void onStart() {
        if (this.LIZ.element) {
            return;
        }
        C1G59.LJIILJJIL(C418110GKw.LIZIZ, "AILoraImageChecker", "startLocalCheck: real check start");
        this.LIZIZ.onStart();
    }

    @Override // X.C0GOW
    public final void onError(Exception exc, Integer num) {
        if (this.LIZ.element) {
            return;
        }
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS1S1510000_9(exc, (Exception) num, (Integer) this.LIZJ, (InterfaceC679930Qey) this.LJFF, (List<String>) this.LIZLLL, (String) this.LJ, (boolean) this.LIZIZ, (C0GOW<List<AICreationLoraImageCheckResult>>) 1));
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
        C1G59.LJIILJJIL(c418110GKw, "AILoraImageChecker", StringBuilderCache.release(sb));
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS15S0202000_9(this.LIZJ, (InterfaceC679930Qey) i, i2, (int) this.LIZIZ, (C0GOW<List<AICreationLoraImageCheckResult>>) 1));
    }

    @Override // X.C0GOW
    public final void LIZ(final List validIndices, final List invalidIndices, List<? extends AICreationLoraImageCheckResult> list, List<? extends AICreationLoraImageCheckResult> list2, final String str) {
        final List<? extends AICreationLoraImageCheckResult> validResults = list;
        final List<? extends AICreationLoraImageCheckResult> invalidResults = list2;
        Intrinsics.checkNotNullParameter(validIndices, "validIndices");
        Intrinsics.checkNotNullParameter(invalidIndices, "invalidIndices");
        Intrinsics.checkNotNullParameter(validResults, "validResults");
        Intrinsics.checkNotNullParameter(invalidResults, "invalidResults");
        if (!this.LIZ.element) {
            final String str2 = this.LIZLLL;
            final boolean z = this.LJ;
            final InterfaceC679930Qey interfaceC679930Qey = this.LIZJ;
            final C0GOW<List<AICreationLoraImageCheckResult>> c0gow = this.LIZIZ;
            ThreadExtensionKt.LIZLLL(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageChecker$checkImages$realCheckListener$1$onResult$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C2268221DjV.LIZ().LJJLIIIJJIZ().LJIIIIZZ(true, System.currentTimeMillis() - AICreationLoraImageChecker.LIZ, null, validIndices.size() + invalidIndices.size(), validResults.size(), invalidIndices.size(), str2, z, "original_image", str);
                    C418110GKw c418110GKw = C418110GKw.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("startGoNext: 合格图片下标: ");
                    sb.append(validIndices);
                    sb.append("\n不合格图片下标: ");
                    sb.append(invalidIndices);
                    sb.append("\n合格图片信息：");
                    sb.append(validResults);
                    C1G59.LJIILJJIL(c418110GKw, "AILoraImageChecker", StringBuilderCache.release(sb));
                    interfaceC679930Qey.dismiss();
                    c0gow.LIZ(validIndices, invalidIndices, validResults, invalidResults, str);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public AICreationLoraImageChecker$checkImages$realCheckListener$1(Ref.BooleanRef booleanRef, C0GOW<List<AICreationLoraImageCheckResult>> c0gow, InterfaceC679930Qey interfaceC679930Qey, String str, boolean z, List<String> list) {
        this.LIZ = booleanRef;
        this.LIZIZ = c0gow;
        this.LIZJ = interfaceC679930Qey;
        this.LIZLLL = str;
        this.LJ = z;
        this.LJFF = list;
    }
}
