package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C0ME3;
import X.C1687070ttW;
import X.C1B63;
import X.C1B8J;
import X.C2384211IEu;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CardUIOpt2;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVideoCliPaddingConfig;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes28.dex */
public final class DynamicDecorationComponent extends C1B8J {
    public final void LJJIIJZLJL() {
        RecyclerView recyclerView;
        int dpInt;
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null) {
            if (CardUIOpt2.LIZ()) {
                dpInt = UtilityKotlinExtentionsKt.getDpInt(2);
            } else {
                dpInt = UtilityKotlinExtentionsKt.getDpInt(4);
            }
            if (!C2384211IEu.LIZIZ.LJIIJ(LJIILIIL().getContext())) {
                recyclerView.setPadding(dpInt, 0, dpInt, 0);
            } else {
                recyclerView.setPadding(UnitExtKt.LIZIZ(4), 0, UnitExtKt.LIZIZ(4), 0);
            }
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null) {
            recyclerView.setClipToPadding(((Boolean) MLVideoCliPaddingConfig.LIZ.getValue()).booleanValue());
            LJJIIJZLJL();
            C0ME3 c0me3LJIILIIL = LJIILIIL();
            c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C1687070ttW.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS917S0100000_33(this, 472));
            final Context context = LJIILIIL().getContext();
            if (context != null) {
                final boolean zLIZ = CardUIOpt2.LIZ();
                recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(context, zLIZ) { // from class: X.0i1C
                    public static final int c;
                    public final Context a;
                    public final boolean b;

                    static {
                        float fLJJIJ = 2.0f;
                        if (IPadCommonServiceDelegate.INSTANCE.isPad() || IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
                            fLJJIJ = r1.LJJIJ() / 2.0f;
                        }
                        c = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fLJJIJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }

                    {
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.a = context;
                        this.b = zLIZ;
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a1, code lost:
                    
                        if (r1 == null) goto L27;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
                    /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x0079  */
                    /* JADX WARN: Removed duplicated region for block: B:20:0x0084  */
                    /* JADX WARN: Removed duplicated region for block: B:21:0x0088  */
                    /* JADX WARN: Removed duplicated region for block: B:32:0x00b3  */
                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void getItemOffsets(android.graphics.Rect r12, android.view.View r13, androidx.recyclerview.widget.RecyclerView r14, androidx.recyclerview.widget.RecyclerView.State r15) {
                        /*
                            r11 = this;
                            java.lang.String r0 = "outRect"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                            java.lang.String r0 = "view"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                            java.lang.String r0 = "parent"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                            java.lang.String r0 = "state"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
                            kotlin.Lazy r0 = com.ss.android.ugc.aweme.c2page.common.newarchitecture.utils.DCPadHelper.LIZ
                            android.content.Context r0 = r11.a
                            int r5 = com.ss.android.ugc.aweme.c2page.common.newarchitecture.utils.DCPadHelper.LIZ(r0)
                            boolean r0 = r11.b
                            r2 = 1
                            r7 = 2
                            if (r0 == 0) goto La7
                            r3 = 1
                        L23:
                            android.view.ViewGroup$LayoutParams r1 = r13.getLayoutParams()
                            boolean r0 = r1 instanceof androidx.recyclerview.widget.GridLayoutManager.LayoutParams
                            r4 = 0
                            if (r0 == 0) goto L8c
                            android.view.ViewGroup$LayoutParams r1 = r13.getLayoutParams()
                            java.lang.String r0 = "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams"
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                            androidx.recyclerview.widget.GridLayoutManager$LayoutParams r1 = (androidx.recyclerview.widget.GridLayoutManager.LayoutParams) r1
                            int r0 = r1.getSpanSize()
                            if (r0 != r5) goto La0
                            r10 = 1
                        L3e:
                            int r9 = r14.getChildAdapterPosition(r13)
                            int r8 = r9 % r5
                            if (r8 != 0) goto L88
                            int r6 = r3 * 2
                            int r0 = X.C1230550i1C.c
                            int r6 = r6 * r0
                            float r1 = (float) r7
                            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
                            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
                            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
                            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
                            int r6 = r6 - r0
                        L5d:
                            int r5 = r5 - r2
                            if (r8 != r5) goto L84
                            int r5 = r3 * 2
                            int r0 = X.C1230550i1C.c
                            int r5 = r5 * r0
                            float r1 = (float) r7
                            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
                            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
                            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
                            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
                            int r5 = r5 - r0
                        L77:
                            if (r10 == 0) goto Lb3
                            if (r9 != 0) goto Laa
                            int r2 = -r6
                            int r1 = -r5
                            int r0 = X.C1230550i1C.c
                            int r3 = r3 * r0
                            r12.set(r2, r4, r1, r3)
                            return
                        L84:
                            int r5 = X.C1230550i1C.c
                            int r5 = r5 * r3
                            goto L77
                        L88:
                            int r6 = X.C1230550i1C.c
                            int r6 = r6 * r3
                            goto L5d
                        L8c:
                            boolean r0 = r1 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams
                            if (r0 == 0) goto La3
                            android.view.ViewGroup$LayoutParams r1 = r13.getLayoutParams()
                            java.lang.String r0 = "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams"
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r1 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r1
                            boolean r10 = r1.isFullSpan()
                            goto L3e
                        La0:
                            r10 = 0
                            if (r1 != 0) goto L3e
                        La3:
                            super.getItemOffsets(r12, r13, r14, r15)
                            return
                        La7:
                            r3 = 2
                            goto L23
                        Laa:
                            int r1 = -r6
                            int r0 = X.C1230550i1C.c
                            int r3 = r3 * r0
                            int r0 = -r5
                            r12.set(r1, r3, r0, r3)
                            return
                        Lb3:
                            int r0 = X.C1230550i1C.c
                            int r3 = r3 * r0
                            r12.set(r6, r3, r5, r3)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1230550i1C.getItemOffsets(android.graphics.Rect, android.view.View, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
                    }
                });
            }
        }
    }
}
