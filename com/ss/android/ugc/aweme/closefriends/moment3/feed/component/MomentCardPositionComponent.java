package com.ss.android.ugc.aweme.closefriends.moment3.feed.component;

import X.C1070710drO;
import X.C1404270mXO;
import X.C1404280mXP;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes24.dex */
public final class MomentCardPositionComponent extends MomentBaseFeedComponent {
    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent
    public final void LJL(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MomentCardPositionComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void VL() {
        LJLIL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v16, types: [X.01JV] */
    public final void LJLIL() {
        Pair pairLIZIZ = C1070710drO.LIZIZ(LJJLIIJ());
        FragmentActivity context = LJJLIIJ();
        int iIntValue = ((Number) pairLIZIZ.getSecond()).intValue();
        Intrinsics.checkNotNullParameter(context, "context");
        int iLIZ = C1070710drO.LIZ(context);
        float statusBarHeight = ((iLIZ - iIntValue) * 0.45f) + ScreenUtils.getStatusBarHeight() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getTopMargin2Screen: getCardMaxHeight = ");
        sb.append(iLIZ);
        ALog.d("MomentCardState", StringBuilderCache.release(sb));
        final int i = (int) statusBarHeight;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("calculateCardPosition: width = ");
        sb2.append(((Number) pairLIZIZ.getFirst()).intValue());
        sb2.append(", height = ");
        sb2.append(((Number) pairLIZIZ.getSecond()).intValue());
        sb2.append(", topMargin ");
        sb2.append(i);
        ALog.d("MomentCardState", StringBuilderCache.release(sb2));
        C1404270mXO c1404270mXOLIZ = LJIIIIZZ().LIZ();
        if (c1404270mXOLIZ != 0) {
            final int iIntValue2 = ((Number) pairLIZIZ.getFirst()).intValue();
            final int iIntValue3 = ((Number) pairLIZIZ.getSecond()).intValue();
            c1404270mXOLIZ.Yk1(new Object(iIntValue2, iIntValue3, i) { // from class: X.01JV
                public final int LIZ;
                public final int LIZIZ;
                public final int LIZJ;

                public final Object[] LIZ() {
                    return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof C01JV) {
                        return CheckNpe.checkEqual(((C01JV) obj).LIZ(), LIZ());
                    }
                    return false;
                }

                public final int hashCode() {
                    return Objects.hash(LIZ());
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("CardUiState:%s,%s,%s", LIZ());
                }

                {
                    this.LIZ = iIntValue2;
                    this.LIZIZ = iIntValue3;
                    this.LIZJ = i;
                }
            });
        }
        float fIntValue = ((Number) pairLIZIZ.getFirst()).intValue() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f = 3;
        float f2 = 4;
        float fIntValue2 = ((Number) pairLIZIZ.getFirst()).intValue() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        ((Number) pairLIZIZ.getFirst()).intValue();
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        C1404280mXP.LJ = ((Number) pairLIZIZ.getFirst()).intValue();
        C1404280mXP.LJFF = ((Number) pairLIZIZ.getSecond()).intValue();
        C1404280mXP.LJI = i;
        C1404280mXP.LIZ = fIntValue / ((Number) pairLIZIZ.getFirst()).floatValue();
        C1404280mXP.LIZIZ = fIntValue2 / ((Number) pairLIZIZ.getFirst()).floatValue();
        ((Number) pairLIZIZ.getFirst()).floatValue();
        float f3 = 2;
        C1404280mXP.LIZJ = ((((Number) pairLIZIZ.getSecond()).floatValue() - ((fIntValue / f) * f2)) / f3) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 7.6d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        C1404280mXP.LIZLLL = (((((Number) pairLIZIZ.getSecond()).floatValue() - ((fIntValue2 / f) * f2)) / f3) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - C1404280mXP.LIZJ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onCalculated, scale ");
        sb3.append(C1404280mXP.LIZ);
        sb3.append(' ');
        sb3.append(C1404280mXP.LIZIZ);
        sb3.append(" transY: ");
        sb3.append(C1404280mXP.LIZJ);
        sb3.append(' ');
        sb3.append(C1404280mXP.LIZLLL);
        sb3.append(' ');
        ALog.i("MomentCardPosition", StringBuilderCache.release(sb3));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentCardPositionComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        LJLIL();
    }
}
