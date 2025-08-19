package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.doublecolumn;

import X.C0ZHE;
import X.C1216750hew;
import X.C1216760hex;
import X.C898510Z6o;
import X.InterfaceC1216770hey;
import X.InterfaceC887880Ylb;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class DoubleColumnDecoration extends RecyclerView.ItemDecoration {
    public final C0ZHE a;
    public final InterfaceC1216770hey b;
    public final InterfaceC887880Ylb<Object, C898510Z6o> c;
    public final C1216760hex d;
    public final C1216760hex e;
    public final Lazy f;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        LJ(c, parent, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDrawOver(Canvas c, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        LJ(c, parent, true);
    }

    public DoubleColumnDecoration(C0ZHE config, InterfaceC1216770hey interfaceC1216770hey, InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880Ylb) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.b = interfaceC1216770hey;
        this.c = interfaceC887880Ylb;
        this.d = new C1216760hex(0);
        this.e = new C1216760hex(0);
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(633));
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(android.graphics.Canvas r14, androidx.recyclerview.widget.RecyclerView r15, boolean r16) {
        /*
            r13 = this;
            X.0ZHE r0 = r13.a
            if (r16 == 0) goto L9
            X.0hew r7 = r0.LIZIZ
        L6:
            if (r7 != 0) goto Lc
            return
        L9:
            X.0hew r7 = r0.LIZ
            goto L6
        Lc:
            if (r16 == 0) goto Le9
            X.0hex r6 = r13.e
        L10:
            r6.LIZ()
            kotlin.sequences.Sequence r0 = androidx.core.view.ViewGroupKt.getChildren(r15)
            java.util.Iterator r12 = r0.iterator()
        L1b:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto Led
            java.lang.Object r9 = r12.next()
            android.view.View r9 = (android.view.View) r9
            int r8 = r15.getChildAdapterPosition(r9)
            X.0Ylb<java.lang.Object, X.0Z6o> r0 = r13.c
            r5 = 0
            if (r0 == 0) goto Le4
            X.0Z6o r0 = r0.h()
            if (r0 == 0) goto Le4
            java.util.List r4 = r0.getFlatList()
            if (r4 == 0) goto Le4
            java.lang.Object r3 = kotlin.collections.CollectionsKt.getOrNull(r4, r8)
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r3 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r3
            r2 = 1
            if (r3 == 0) goto Le4
            java.lang.Integer r0 = r3.getLayoutType()
            if (r0 == 0) goto Le4
            int r1 = r0.intValue()
            r0 = 2
            if (r1 != r0) goto Le4
            java.lang.Integer r11 = r3.getIndexInParent()
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r1 = r3.m1036getParent()
            if (r11 == 0) goto L85
            int r0 = r11.intValue()
            if (r0 != 0) goto L6f
            r6.LIZ = r2
            if (r16 != 0) goto L6d
            X.0hey r0 = r13.b
            if (r0 == 0) goto L6d
            r0.LLJILJIL(r9, r3, r4)
        L6d:
            r6.LIZLLL = r2
        L6f:
            if (r1 == 0) goto L85
            java.util.concurrent.CopyOnWriteArrayList r10 = r1.getChildren()
            if (r10 == 0) goto L85
            int r0 = r11.intValue()
            int r1 = r0 + 1
            int r0 = r10.size()
            if (r1 != r0) goto L85
            r6.LIZIZ = r2
        L85:
            java.lang.Integer r0 = r6.LJ
            if (r0 == 0) goto L93
            int r1 = r0.intValue()
            int r0 = r9.getTop()
            if (r1 <= r0) goto L9d
        L93:
            int r0 = r9.getTop()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6.LJ = r0
        L9d:
            java.lang.Integer r0 = r6.LJFF
            if (r0 == 0) goto Lab
            int r1 = r0.intValue()
            int r0 = r9.getBottom()
            if (r1 >= r0) goto Lb5
        Lab:
            int r0 = r9.getBottom()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6.LJFF = r0
        Lb5:
            boolean r0 = r6.LIZIZ
            if (r0 == 0) goto L1b
            if (r16 == 0) goto Ldb
            X.0hey r0 = r13.b
            if (r0 == 0) goto Le2
            boolean r0 = r0.LLIIIJ(r9, r3, r4, r8)
            if (r0 != 0) goto Le2
            r0 = 0
        Lc6:
            r6.LIZJ = r0
            if (r0 != r2) goto Ld3
            X.0hey r0 = r13.b
            if (r0 == 0) goto Ld1
            r0.w(r9, r3, r4)
        Ld1:
            r6.LJI = r5
        Ld3:
            r13.LIZLLL(r14, r15, r6, r7)
            r6.LIZ()
            goto L1b
        Ldb:
            X.0hey r0 = r13.b
            if (r0 == 0) goto Le2
            r0.N(r9, r3, r4)
        Le2:
            r0 = 1
            goto Lc6
        Le4:
            r6.LIZ()
            goto L1b
        Le9:
            X.0hex r6 = r13.d
            goto L10
        Led:
            java.lang.Integer r0 = r6.LJ
            if (r0 == 0) goto Lf8
            java.lang.Integer r0 = r6.LJFF
            if (r0 == 0) goto Lf8
            r13.LIZLLL(r14, r15, r6, r7)
        Lf8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.doublecolumn.DoubleColumnDecoration.LJ(android.graphics.Canvas, androidx.recyclerview.widget.RecyclerView, boolean):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        C898510Z6o c898510Z6oH;
        List<FeedStructModel> flatList;
        FeedStructModel feedStructModel;
        FeedStructModel feedStructModel2;
        Integer layoutType;
        FeedStructModel feedStructModel3;
        Integer layoutType2;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        InterfaceC1216770hey interfaceC1216770hey = this.b;
        if (interfaceC1216770hey != null && interfaceC1216770hey.LLIL()) {
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880Ylb = this.c;
            if (interfaceC887880Ylb != null && (c898510Z6oH = interfaceC887880Ylb.h()) != null && (flatList = c898510Z6oH.getFlatList()) != null && (feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.getOrNull(flatList, childAdapterPosition)) != null) {
                Integer layoutType3 = feedStructModel.getLayoutType();
                if (layoutType3 != null && layoutType3.intValue() == 2) {
                    return;
                }
                if (childAdapterPosition > 0 && (feedStructModel3 = (FeedStructModel) CollectionsKt___CollectionsKt.getOrNull(flatList, childAdapterPosition - 1)) != null && (layoutType2 = feedStructModel3.getLayoutType()) != null && layoutType2.intValue() == 2) {
                    outRect.top = this.b.LJJLIIIJILLIZJL(view, feedStructModel, flatList);
                } else {
                    if (childAdapterPosition >= flatList.size() - 1 || (feedStructModel2 = (FeedStructModel) CollectionsKt___CollectionsKt.getOrNull(flatList, childAdapterPosition + 1)) == null || (layoutType = feedStructModel2.getLayoutType()) == null || layoutType.intValue() != 2) {
                        return;
                    }
                    outRect.bottom = this.b.LLJJLIIIJLLLLLLLZ(view, feedStructModel, flatList);
                }
            }
        }
    }

    public final void LIZLLL(Canvas canvas, RecyclerView recyclerView, C1216760hex c1216760hex, C1216750hew c1216750hew) {
        Integer num;
        Integer num2;
        Integer num3 = c1216750hew.LIZ;
        if (num3 != null) {
            int iIntValue = num3.intValue();
            if (c1216760hex.LIZ && c1216760hex.LIZLLL) {
                if (c1216760hex.LJII == null) {
                    c1216760hex.LJII = ContextCompat.getDrawable(recyclerView.getContext(), iIntValue);
                }
                Drawable drawable = c1216760hex.LJII;
                if (drawable != null && (num2 = c1216760hex.LJ) != null) {
                    int iIntValue2 = num2.intValue();
                    Integer num4 = c1216750hew.LJFF;
                    if (num4 != null) {
                        iIntValue2 += num4.intValue();
                    }
                    drawable.setBounds(c1216750hew.LJII + recyclerView.getPaddingStart(), iIntValue2, (recyclerView.getWidth() - c1216750hew.LJIIIIZZ) - recyclerView.getPaddingEnd(), c1216750hew.LIZLLL + iIntValue2);
                    drawable.draw(canvas);
                }
            }
        }
        Integer num5 = c1216750hew.LIZJ;
        if (num5 != null) {
            int iIntValue3 = num5.intValue();
            Integer num6 = c1216760hex.LJ;
            Integer num7 = c1216760hex.LJFF;
            if (num6 != null && num7 != null) {
                int iIntValue4 = num6.intValue() + c1216750hew.LIZLLL;
                Integer num8 = c1216750hew.LJFF;
                if (num8 != null) {
                    iIntValue4 += num8.intValue();
                }
                int iIntValue5 = num7.intValue() - c1216750hew.LJ;
                Integer num9 = c1216750hew.LJI;
                if (num9 != null) {
                    iIntValue5 += num9.intValue();
                }
                ((Paint) this.f.getValue()).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(recyclerView.getContext(), iIntValue3));
                canvas.drawRect(c1216750hew.LJII + recyclerView.getPaddingStart(), iIntValue4, (recyclerView.getWidth() - c1216750hew.LJIIIIZZ) - recyclerView.getPaddingEnd(), iIntValue5, (Paint) this.f.getValue());
            }
        }
        Integer num10 = c1216750hew.LIZIZ;
        if (num10 != null) {
            int iIntValue6 = num10.intValue();
            if (c1216760hex.LIZIZ && c1216760hex.LIZJ) {
                if (c1216760hex.LJIIIIZZ == null) {
                    c1216760hex.LJIIIIZZ = ContextCompat.getDrawable(recyclerView.getContext(), iIntValue6);
                }
                Drawable drawable2 = c1216760hex.LJIIIIZZ;
                if (drawable2 != null && (num = c1216760hex.LJFF) != null) {
                    int iIntValue7 = num.intValue();
                    Integer num11 = c1216760hex.LJI;
                    if (num11 != null || (num11 = c1216750hew.LJI) != null) {
                        iIntValue7 += num11.intValue();
                    }
                    drawable2.setBounds(c1216750hew.LJII + recyclerView.getPaddingStart(), iIntValue7 - c1216750hew.LJ, (recyclerView.getWidth() - c1216750hew.LJIIIIZZ) - recyclerView.getPaddingEnd(), iIntValue7);
                    drawable2.draw(canvas);
                }
            }
        }
    }
}
