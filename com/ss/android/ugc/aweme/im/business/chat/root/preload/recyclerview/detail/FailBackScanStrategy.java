package com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.detail;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ScanStrategy;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.UpdateInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FailBackScanStrategy implements ScanStrategy {
    public final Lazy LIZ;
    public ScanStrategy LIZIZ;

    public FailBackScanStrategy(final RecyclerView.Adapter<?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        ScanStrategy scanStrategy = new ScanStrategy(adapter) { // from class: X.0uzZ
            public final RecyclerView.Adapter<?> LIZ;
            public int LIZIZ;
            public int LIZJ;

            {
                Intrinsics.checkNotNullParameter(adapter, "adapter");
                this.LIZ = adapter;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ScanStrategy
            public final Pair<Integer, Integer> LIZIZ(int i, int i2, UpdateInfo updateInfo) {
                Intrinsics.checkNotNullParameter(updateInfo, "updateInfo");
                if (this.LIZ.getItemCount() == 0) {
                    this.LIZJ = 0;
                    this.LIZIZ = 0;
                    return null;
                }
                int itemCount = (this.LIZ.getItemCount() - i) - 1;
                int itemCount2 = (this.LIZ.getItemCount() - i2) - 1;
                if (!(updateInfo instanceof C1729400uzn)) {
                    return null;
                }
                this.LIZJ = Math.min(itemCount + 15, this.LIZ.getItemCount() - 1);
                this.LIZIZ = Math.max(itemCount2 - 15, 0);
                return TuplesKt.to(Integer.valueOf((this.LIZ.getItemCount() - 1) - this.LIZJ), Integer.valueOf((this.LIZ.getItemCount() - 1) - this.LIZIZ));
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x0090  */
            @Override // com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ScanStrategy
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final kotlin.Pair<java.lang.Integer, java.lang.Integer> LIZ(int r6, int r7, com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ScanStrategy.ScanOrientation r8) {
                /*
                    r5 = this;
                    java.lang.String r0 = "orientation"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    androidx.recyclerview.widget.RecyclerView$Adapter<?> r0 = r5.LIZ
                    int r0 = r0.getItemCount()
                    if (r0 == 0) goto Lb7
                    if (r6 < 0) goto Lb7
                    if (r7 < 0) goto Lb7
                    androidx.recyclerview.widget.RecyclerView$Adapter<?> r0 = r5.LIZ
                    int r0 = r0.getItemCount()
                    int r0 = r0 - r6
                    int r4 = r0 + (-1)
                    androidx.recyclerview.widget.RecyclerView$Adapter<?> r0 = r5.LIZ
                    int r0 = r0.getItemCount()
                    int r0 = r0 - r7
                    int r3 = r0 + (-1)
                    com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ScanStrategy$ScanOrientation r0 = com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ScanStrategy.ScanOrientation.UP
                    r2 = 10
                    if (r8 != r0) goto L90
                    int r1 = r5.LIZJ
                    int r0 = r1 - r4
                    if (r0 >= r2) goto L90
                    int r1 = r1 + 1
                    androidx.recyclerview.widget.RecyclerView$Adapter<?> r0 = r5.LIZ
                    int r0 = r0.getItemCount()
                    int r0 = r0 + (-1)
                    int r2 = java.lang.Math.min(r1, r0)
                    int r0 = r5.LIZJ
                    int r1 = r0 + 15
                    androidx.recyclerview.widget.RecyclerView$Adapter<?> r0 = r5.LIZ
                    int r0 = r0.getItemCount()
                    int r0 = r0 + (-1)
                    int r0 = java.lang.Math.min(r1, r0)
                    r5.LIZJ = r0
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
                    int r0 = r5.LIZJ
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    kotlin.Pair r3 = kotlin.TuplesKt.to(r1, r0)
                L5d:
                    androidx.recyclerview.widget.RecyclerView$Adapter<?> r0 = r5.LIZ
                    int r0 = r0.getItemCount()
                    int r1 = r0 + (-1)
                    java.lang.Object r0 = r3.getSecond()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r0 = r0.intValue()
                    int r1 = r1 - r0
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
                    androidx.recyclerview.widget.RecyclerView$Adapter<?> r0 = r5.LIZ
                    int r0 = r0.getItemCount()
                    int r1 = r0 + (-1)
                    java.lang.Object r0 = r3.getFirst()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r0 = r0.intValue()
                    int r1 = r1 - r0
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
                    return r0
                L90:
                    com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ScanStrategy$ScanOrientation r0 = com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ScanStrategy.ScanOrientation.DOWN
                    if (r8 != r0) goto Lb7
                    int r0 = r5.LIZIZ
                    int r3 = r3 - r0
                    if (r3 >= r2) goto Lb7
                    int r0 = r0 + (-1)
                    r1 = 0
                    int r2 = java.lang.Math.max(r0, r1)
                    int r0 = r5.LIZIZ
                    int r0 = r0 + (-15)
                    int r0 = java.lang.Math.max(r1, r0)
                    r5.LIZIZ = r0
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
                    kotlin.Pair r3 = kotlin.TuplesKt.to(r1, r0)
                    goto L5d
                Lb7:
                    r0 = 0
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1729260uzZ.LIZ(int, int, com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ScanStrategy$ScanOrientation):kotlin.Pair");
            }
        };
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(adapter, (RecyclerView.Adapter<?>) 676));
        this.LIZIZ = scanStrategy;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ScanStrategy
    public final Pair<Integer, Integer> LIZ(int i, int i2, ScanStrategy.ScanOrientation orientation) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        return this.LIZIZ.LIZ(i, i2, orientation);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ScanStrategy
    public final Pair<Integer, Integer> LIZIZ(int i, int i2, UpdateInfo updateInfo) {
        Intrinsics.checkNotNullParameter(updateInfo, "updateInfo");
        return this.LIZIZ.LIZIZ(i, i2, updateInfo);
    }
}
