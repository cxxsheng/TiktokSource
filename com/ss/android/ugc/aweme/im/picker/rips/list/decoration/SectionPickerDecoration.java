package com.ss.android.ugc.aweme.im.picker.rips.list.decoration;

import X.C0ODW;
import X.C0ODX;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS29S0001000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public final class SectionPickerDecoration extends RecyclerView.ItemDecoration {
    public final List<C0ODW> a;
    public final Function2<Integer, RecyclerView.Adapter<?>, Boolean> b;
    public final Paint c;
    public final Paint d;
    public final Map<Integer, Integer> e;
    public final List<RectF> f;
    public final List<Shader> g;
    public final Path h;

    public final int LIZLLL(int i) {
        Map<Integer, Integer> map = this.e;
        Integer numValueOf = Integer.valueOf(i);
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object objValueOf = linkedHashMap.get(numValueOf);
        if (objValueOf == null) {
            objValueOf = Integer.valueOf(CollectionsKt__CollectionsKt.binarySearch$default(this.a, 0, 0, new ALambdaS29S0001000_14(i, 22), 3, (Object) null));
            linkedHashMap.put(numValueOf, objValueOf);
        }
        return ((Number) objValueOf).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SectionPickerDecoration(List<C0ODW> sectionInfos, Function2<? super Integer, ? super RecyclerView.Adapter<?>, Boolean> function2) {
        Intrinsics.checkNotNullParameter(sectionInfos, "sectionInfos");
        this.a = sectionInfos;
        this.b = function2;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        this.c = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.FILL);
        this.d = paint2;
        this.e = new LinkedHashMap();
        int size = ((ArrayList) sectionInfos).size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new RectF());
        }
        this.f = arrayList;
        int size2 = this.a.size();
        ArrayList arrayList2 = new ArrayList(size2);
        for (int i2 = 0; i2 < size2; i2++) {
            arrayList2.add(null);
        }
        this.g = arrayList2;
        this.h = new Path();
    }

    public final int LJ(RecyclerView.State state, RecyclerView.Adapter<?> adapter) {
        Integer next;
        int itemCount = state.getItemCount() - 1;
        if (this.b != null) {
            Iterator<Integer> it = RangesKt___RangesKt.downTo(itemCount, 0).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (!this.b.invoke(Integer.valueOf(next.intValue()), adapter).booleanValue()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Integer num = next;
            if (num != null) {
                return num.intValue();
            }
            return -1;
        }
        return itemCount;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
        RecyclerView.Adapter adapter;
        Pair pair;
        Function2<Integer, RecyclerView.Adapter<?>, Boolean> function2;
        boolean z;
        boolean z2;
        LinearGradient linearGradient;
        float f;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        if (parent.getChildCount() == 0 || this.a.isEmpty() || (adapter = parent.getAdapter()) == null) {
            return;
        }
        RecyclerView.Adapter<?> adapter2 = parent.getAdapter();
        if (adapter2 == null) {
            pair = TuplesKt.to(MapsKt__MapsKt.emptyMap(), Boolean.FALSE);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int childCount = parent.getChildCount();
            boolean z3 = false;
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, i);
                int childAdapterPosition = parent.getChildAdapterPosition(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                if (childAdapterPosition != -1 && ((function2 = this.b) == null || !function2.invoke(Integer.valueOf(childAdapterPosition), adapter2).booleanValue())) {
                    int iLIZLLL = LIZLLL(childAdapterPosition);
                    if (iLIZLLL >= 0) {
                        Integer numValueOf = Integer.valueOf(iLIZLLL);
                        Object arrayList = linkedHashMap.get(numValueOf);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            linkedHashMap.put(numValueOf, arrayList);
                        }
                        ((List) arrayList).add(TuplesKt.to(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, Integer.valueOf(childAdapterPosition)));
                    }
                    z3 = true;
                }
            }
            if (!z3) {
                pair = TuplesKt.to(MapsKt__MapsKt.emptyMap(), Boolean.FALSE);
            } else {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    List<Pair> list = (List) entry.getValue();
                    C0ODX c0odx = new C0ODX(0);
                    for (Pair pair2 : list) {
                        View view = (View) pair2.getFirst();
                        int iIntValue2 = ((Number) pair2.getSecond()).intValue();
                        RectF rectF = c0odx.LIZ;
                        rectF.top = RangesKt___RangesKt.coerceAtMost(rectF.top, view.getTop());
                        RectF rectF2 = c0odx.LIZ;
                        rectF2.bottom = RangesKt___RangesKt.coerceAtLeast(rectF2.bottom, view.getBottom());
                        RectF rectF3 = c0odx.LIZ;
                        rectF3.left = RangesKt___RangesKt.coerceAtMost(rectF3.left, view.getLeft());
                        RectF rectF4 = c0odx.LIZ;
                        rectF4.right = RangesKt___RangesKt.coerceAtLeast(rectF4.right, view.getRight());
                        c0odx.LIZIZ = RangesKt___RangesKt.coerceAtMost(c0odx.LIZIZ, iIntValue2);
                        c0odx.LIZJ = RangesKt___RangesKt.coerceAtLeast(c0odx.LIZJ, iIntValue2);
                    }
                    linkedHashMap2.put(Integer.valueOf(iIntValue), c0odx);
                }
                pair = TuplesKt.to(linkedHashMap2, Boolean.TRUE);
            }
        }
        Map map = (Map) pair.getFirst();
        if (!((Boolean) pair.getSecond()).booleanValue()) {
            return;
        }
        for (Map.Entry entry2 : map.entrySet()) {
            int iIntValue3 = ((Number) entry2.getKey()).intValue();
            C0ODX c0odx2 = (C0ODX) entry2.getValue();
            int iLJ = LJ(state, adapter);
            C0ODW c0odw = this.a.get(iIntValue3);
            RectF rectF5 = c0odx2.LIZ;
            if (c0odx2.LIZIZ == c0odw.LIZ) {
                z = true;
            } else {
                z = false;
            }
            int i2 = c0odw.LIZIZ;
            if (i2 != Integer.MAX_VALUE) {
                iLJ = i2;
            }
            if (c0odx2.LIZJ == iLJ) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                rectF5.top -= c0odw.LJ;
            }
            if (z2) {
                rectF5.bottom += c0odw.LJFF;
            }
            Pair pair3 = new Pair(Boolean.valueOf(z), Boolean.valueOf(z2));
            boolean zBooleanValue = ((Boolean) pair3.getFirst()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) pair3.getSecond()).booleanValue();
            float f2 = c0odw.LJII / 2;
            RectF rectF6 = new RectF(rectF5.left - f2, rectF5.top - f2, rectF5.right + f2, rectF5.bottom + f2);
            if (!Intrinsics.areEqual(rectF6, ((ArrayList) this.f).get(iIntValue3)) || ((ArrayList) this.g).get(iIntValue3) == null) {
                ((RectF) ((ArrayList) this.f).get(iIntValue3)).set(rectF6);
                List<Shader> list2 = this.g;
                if (c0odw.LJIIIIZZ.length >= 2) {
                    linearGradient = new LinearGradient(rectF6.left, rectF6.top, rectF6.right, rectF6.bottom, c0odw.LJIIIIZZ, (float[]) null, Shader.TileMode.CLAMP);
                } else {
                    linearGradient = null;
                }
                ((ArrayList) list2).set(iIntValue3, linearGradient);
            }
            this.d.setColor(c0odw.LJIIIZ);
            this.c.setShader((Shader) ((ArrayList) this.g).get(iIntValue3));
            this.c.setStrokeWidth(c0odw.LJII);
            this.h.reset();
            float f3 = c0odw.LJI;
            if (zBooleanValue) {
                f = f3;
            } else {
                f = 0.0f;
            }
            if (!zBooleanValue2) {
                f3 = 0.0f;
            }
            this.h.addRoundRect(rectF6, new float[]{f, f, f, f, f3, f3, f3, f3}, Path.Direction.CW);
            c.drawPath(this.h, this.d);
            if (c0odw.LJIIIIZZ.length >= 2) {
                c.drawPath(this.h, this.c);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        RecyclerView.Adapter<?> adapter;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        if (childAdapterPosition < 0 || (adapter = parent.getAdapter()) == null) {
            return;
        }
        Function2<Integer, RecyclerView.Adapter<?>, Boolean> function2 = this.b;
        if (function2 != null && function2.invoke(Integer.valueOf(childAdapterPosition), adapter).booleanValue()) {
            outRect.set(0, 0, 0, 0);
            return;
        }
        int iLIZLLL = LIZLLL(childAdapterPosition);
        if (iLIZLLL >= 0) {
            C0ODW c0odw = this.a.get(iLIZLLL);
            int i = (int) c0odw.LJII;
            outRect.left = i;
            outRect.right = i;
            if (childAdapterPosition == c0odw.LIZ) {
                outRect.top = c0odw.LIZJ + i + c0odw.LJ;
            }
            int iLJ = c0odw.LIZIZ;
            if (iLJ == Integer.MAX_VALUE) {
                iLJ = LJ(state, adapter);
            }
            if (childAdapterPosition == iLJ) {
                outRect.bottom = i + c0odw.LIZLLL + c0odw.LJFF;
            }
        }
    }
}
