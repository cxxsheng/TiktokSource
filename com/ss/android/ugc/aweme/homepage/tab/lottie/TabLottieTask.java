package com.ss.android.ugc.aweme.homepage.tab.lottie;

import X.C18F9;
import X.C18FA;
import X.C18FB;
import X.C18FE;
import X.C18FF;
import X.InterfaceC2307641FEh;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.tab.slomonitor.HomeTabLottieMobHelper;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes47.dex */
public final class TabLottieTask {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;
    public final long LIZLLL;
    public final boolean LJ;
    public final InterfaceC2307641FEh LJFF;
    public final Function0<Unit> LJI;
    public final AtomicReference<C18F9> LJII;

    public TabLottieTask() {
        throw null;
    }

    public final C18F9 LIZ() {
        C18F9 c18f9 = this.LJII.get();
        Intrinsics.checkNotNullExpressionValue(c18f9, "get(...)");
        return c18f9;
    }

    public final String LIZIZ() {
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.LIZJ, 1);
        if (Intrinsics.areEqual(orNull, "top_bar")) {
            return "top_tab";
        }
        if (Intrinsics.areEqual(orNull, "bottom_bar")) {
            return "bottom_tab";
        }
        return "";
    }

    public final void LIZJ() {
        this.LJII.set(new C18F9() { // from class: X.18F7
        });
        Lazy lazy = TabLottieScope.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(" onDestroy");
        TabLottieScope.LIZ(StringBuilderCache.release(sb));
    }

    public final void LIZLLL(boolean z) {
        if ((LIZ() instanceof C18FB) || (LIZ() instanceof C18FE)) {
            this.LJII.set(C18FF.LIZ);
            Lazy lazy = TabLottieScope.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZIZ);
            sb.append(" onVerify");
            TabLottieScope.LIZ(StringBuilderCache.release(sb));
            BuildersKt__Builders_commonKt.launch$default((CoroutineScope) TabLottieScope.LIZ.getValue(), null, null, new TabLottieTask$onVerify$1(this, z, null), 3, null);
        }
    }

    public final void LJ(final String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if ((LIZ() instanceof C18FF) || (LIZ() instanceof C18FE)) {
            this.LJII.set(new C18F9(reason) { // from class: X.18F6
                public final String LIZ;

                public final int hashCode() {
                    return Objects.hash(this.LIZ);
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("TabLottieTask$State$VerifyCanceled:%s", this.LIZ);
                }

                {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    this.LIZ = reason;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C18F6)) {
                        return false;
                    }
                    return CheckNpe.checkEqual(new Object[]{((C18F6) obj).LIZ}, new Object[]{this.LIZ});
                }
            });
            Lazy lazy = TabLottieScope.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZIZ);
            sb.append(" onVerifyCancel: ");
            sb.append(reason);
            TabLottieScope.LIZ(StringBuilderCache.release(sb));
            HomeTabLottieMobHelper.LIZ(this.LIZIZ, "harm", this.LIZ, LIZIZ(), HomeTabLottieMobHelper.LottieError.CANCELED);
            InterfaceC2307641FEh interfaceC2307641FEh = this.LJFF;
            if (interfaceC2307641FEh != null) {
                interfaceC2307641FEh.LIZIZ(this, reason);
            }
            LIZJ();
        }
    }

    public final void LJFF(HomeTabLottieMobHelper.LottieError failedReason) {
        Intrinsics.checkNotNullParameter(failedReason, "failedReason");
        if ((LIZ() instanceof C18FF) || (LIZ() instanceof C18FE)) {
            AtomicReference<C18F9> atomicReference = this.LJII;
            final String errorDesc = failedReason.getErrorDesc();
            atomicReference.set(new C18F9(errorDesc) { // from class: X.18F5
                public final String LIZ;

                public final int hashCode() {
                    return Objects.hash(this.LIZ);
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("TabLottieTask$State$VerifyFailed:%s", this.LIZ);
                }

                {
                    Intrinsics.checkNotNullParameter(errorDesc, "reason");
                    this.LIZ = errorDesc;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C18F5)) {
                        return false;
                    }
                    return CheckNpe.checkEqual(new Object[]{((C18F5) obj).LIZ}, new Object[]{this.LIZ});
                }
            });
            Lazy lazy = TabLottieScope.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZIZ);
            sb.append(" onVerifyFailed: ");
            sb.append(failedReason);
            TabLottieScope.LIZ(StringBuilderCache.release(sb));
            HomeTabLottieMobHelper.LIZ(this.LIZIZ, "harm", this.LIZ, LIZIZ(), failedReason);
            InterfaceC2307641FEh interfaceC2307641FEh = this.LJFF;
            if (interfaceC2307641FEh != null) {
                interfaceC2307641FEh.LIZ(false, null, null);
            }
            LIZJ();
        }
    }

    public TabLottieTask(String str, String str2, List list, long j, boolean z, InterfaceC2307641FEh interfaceC2307641FEh, Function0 function0) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = j;
        this.LJ = z;
        this.LJFF = interfaceC2307641FEh;
        this.LJI = function0;
        this.LJII = new AtomicReference<>(C18FA.LIZ);
    }
}
