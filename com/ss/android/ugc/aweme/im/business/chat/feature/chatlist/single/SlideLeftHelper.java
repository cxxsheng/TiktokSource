package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.single;

import X.C1730660v1p;
import X.C1740710vI2;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SlideLeftHelper extends RecyclerView.OnScrollListener {
    public final SingleSessionInfo a;
    public final Context b;
    public long c;
    public final C1730660v1p d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public boolean i;

    public SlideLeftHelper(SingleSessionInfo singleSessionInfo) {
        Intrinsics.checkNotNullParameter(singleSessionInfo, "singleSessionInfo");
        this.a = singleSessionInfo;
        this.b = C1740710vI2.LIZJ();
        this.d = new C1730660v1p(0);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 222));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 223));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(320));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(321));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scrollState onScrollStateChanged");
        sb.append(recyclerView.getScrollState());
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (i == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("scrollTime:");
            sb2.append(jCurrentTimeMillis);
            IMLog.LIZ(StringBuilderCache.release(sb2));
            if (jCurrentTimeMillis < ((Number) this.h.getValue()).intValue()) {
                if (this.i) {
                    C1730660v1p c1730660v1p = this.d;
                    LLJJIJIL(c1730660v1p.LIZ, c1730660v1p.LIZIZ, c1730660v1p.LIZJ, c1730660v1p.LIZLLL, c1730660v1p.LJ);
                }
            } else if (this.c != 0) {
            }
            this.c = 0L;
            this.i = false;
            return;
        }
        if (this.c != 0) {
            return;
        }
        this.c = System.currentTimeMillis();
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJIJIL(float r9, float r10, float r11, float r12, float r13) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.single.SlideLeftHelper.LLJJIJIL(float, float, float, float, float):void");
    }

    public final void LLJJJIL(float f, float f2, float f3, float f4, float f5, RecyclerView recyclerView) {
        boolean z;
        if (recyclerView != null && recyclerView.getScrollState() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            IMLog iMLog = IMLog.LIZ;
            LLJJIJIL(f, f2, f3, f4, f5);
            return;
        }
        C1730660v1p c1730660v1p = this.d;
        c1730660v1p.LIZ = f;
        c1730660v1p.LIZIZ = f2;
        c1730660v1p.LIZJ = f3;
        c1730660v1p.LIZLLL = f4;
        c1730660v1p.LJ = f5;
        this.i = true;
        IMLog iMLog2 = IMLog.LIZ;
    }
}
