package com.ss.android.ugc.aweme.closefriends.runtime.widget;

import X.C1771850w6G;
import X.C1773540w8z;
import X.C989003n3;
import android.content.res.Resources;
import android.widget.FrameLayout;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class FilterLoopPager implements ViewPager.OnPageChangeListener {
    public final C989003n3<C1773540w8z> a;
    public final List<C1773540w8z> b;
    public int c;
    public int d;
    public boolean e;
    public Function3<? super C1773540w8z, ? super C1773540w8z, ? super Float, Unit> f;
    public Function2<? super C1773540w8z, ? super Integer, Unit> g;
    public Function2<? super C1773540w8z, ? super Integer, Unit> h;
    public float i;
    public int j;
    public C1773540w8z k;

    public FilterLoopPager(FrameLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C989003n3<C1773540w8z> c989003n3 = new C989003n3<>(parent);
        this.a = c989003n3;
        this.b = new ArrayList();
        c989003n3.LIZJ.addOnPageChangeListener(this);
    }

    public final void LIZIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selectPage: ");
        sb.append(i);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        ArrayList arrayList = (ArrayList) this.b;
        if (arrayList.size() > 1) {
            if (i < 0 || i >= arrayList.size()) {
                i = 0;
            }
            LIZJ(i);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        Function2<? super C1773540w8z, ? super Integer, Unit> function2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("filter origin onPageSelected ");
        sb.append(i);
        sb.append(", isDrag: ");
        sb.append(this.e);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        if (this.e) {
            C1773540w8z c1773540w8z = (C1773540w8z) CollectionsKt___CollectionsKt.getOrNull(this.a.LIZ, i);
            this.k = c1773540w8z;
            if (c1773540w8z != null && (function2 = this.h) != null) {
                function2.invoke(c1773540w8z, Integer.valueOf(c1773540w8z.LIZIZ));
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("filter onPageScrollStateChanged ");
        sb.append(i);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        if (i != 0) {
            if (i == 1 && this.d == 0) {
                this.e = true;
            }
        } else {
            boolean z = this.e;
            this.e = false;
            this.i = 0.0f;
            this.j = 0;
            C1773540w8z c1773540w8z = this.k;
            if (c1773540w8z != null && z) {
                String name = null;
                this.k = null;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("filter dispatchPageSwitch ");
                sb2.append(this.c);
                sb2.append(", name:");
                FilterBean filterBean = c1773540w8z.LIZ;
                if (filterBean != null) {
                    name = filterBean.getName();
                }
                sb2.append(name);
                C1771850w6G.LJII(StringBuilderCache.release(sb2));
                LIZIZ(c1773540w8z.LIZIZ);
                Function2<? super C1773540w8z, ? super Integer, Unit> function2 = this.g;
                if (function2 != null) {
                    function2.invoke(c1773540w8z, Integer.valueOf(c1773540w8z.LIZIZ));
                }
            }
        }
        this.d = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(int i) throws Resources.NotFoundException {
        int size;
        int i2;
        if (i >= 0 && i < ((ArrayList) this.b).size() && ((ArrayList) this.b).size() > 1) {
            if (i > 0) {
                size = i;
            } else {
                size = ((ArrayList) this.b).size();
            }
            Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.b, size - 1);
            Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(this.b, i);
            if (i < ((ArrayList) this.b).size() - 1) {
                i2 = i + 1;
            } else {
                i2 = 0;
            }
            Object orNull3 = CollectionsKt___CollectionsKt.getOrNull(this.b, i2);
            this.c = i;
            if (orNull != null && orNull2 != null && orNull3 != null) {
                List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C1773540w8z[]{orNull, orNull2, orNull3});
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listListOf, null, null, null, 0, null, AFLambdaS393S0000000_35.get$arr$(40), 31, null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setInnerPagerItems: ");
                sb.append(strJoinToString$default);
                C1771850w6G.LJII(StringBuilderCache.release(sb));
                C989003n3.LIZ(this.a, listListOf);
                C989003n3<C1773540w8z> c989003n3 = this.a;
                if (1 < ((ArrayList) c989003n3.LIZ).size()) {
                    c989003n3.LIZJ.setCurrentItem(1, false);
                }
            }
        }
    }

    public final void LIZ(float f, int i) {
        String name;
        C1773540w8z c1773540w8z = (C1773540w8z) CollectionsKt___CollectionsKt.getOrNull(this.a.LIZ, i);
        C1773540w8z c1773540w8z2 = (C1773540w8z) CollectionsKt___CollectionsKt.getOrNull(this.a.LIZ, i + 1);
        if (c1773540w8z != null && c1773540w8z2 != null) {
            StringBuilder sb = new StringBuilder("filter scroll, ");
            sb.append(i);
            sb.append(", ");
            sb.append(f);
            sb.append(", left:");
            FilterBean filterBean = c1773540w8z.LIZ;
            String name2 = null;
            if (filterBean != null) {
                name = filterBean.getName();
            } else {
                name = null;
            }
            sb.append(name);
            sb.append(", right:");
            FilterBean filterBean2 = c1773540w8z2.LIZ;
            if (filterBean2 != null) {
                name2 = filterBean2.getName();
            }
            sb.append(name2);
            sb.append(", fraction:");
            float f2 = 1 - f;
            sb.append(f2);
            Intrinsics.checkNotNullExpressionValue(sb.toString(), "toString(...)");
            CukaieManifest.LIZJ();
            Function3<? super C1773540w8z, ? super C1773540w8z, ? super Float, Unit> function3 = this.f;
            if (function3 != null) {
                function3.invoke(c1773540w8z, c1773540w8z2, Float.valueOf(f2));
            }
        }
    }

    public static void LIZLLL(FilterLoopPager filterLoopPager, List filters) {
        Intrinsics.checkNotNullParameter(filters, "filters");
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(filters, null, null, null, 0, null, AFLambdaS393S0000000_35.get$arr$(41), 31, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setItems: ");
        sb.append(strJoinToString$default);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        int i = 0;
        for (Object obj : filters) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ((C1773540w8z) obj).LIZIZ = i;
            i = i2;
        }
        ((ArrayList) filterLoopPager.b).clear();
        ((ArrayList) filterLoopPager.b).addAll(filters);
        ArrayList arrayList = (ArrayList) filters;
        if (arrayList.size() > 1) {
            ((ArrayList) filterLoopPager.b).size();
            filterLoopPager.LIZJ(0);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        if (arrayList.size() == 1) {
            arrayList2.add(CollectionsKt___CollectionsKt.first(filters));
        }
        filterLoopPager.c = 0;
        C989003n3.LIZ(filterLoopPager.a, arrayList2);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007e  */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageScrolled(int r9, float r10, int r11) {
        /*
            r8 = this;
            int r4 = r8.j
            java.lang.String r2 = "msg"
            java.lang.String r3 = ", "
            if (r9 != r4) goto L2b
            float r0 = r8.i
            int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r0 != 0) goto L2b
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "filter, page scroll same to last, "
            r1.append(r0)
            r1.append(r9)
            r1.append(r3)
            r1.append(r10)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
            com.ss.android.ugc.tools.CukaieManifest.LIZJ()
            return
        L2b:
            boolean r0 = r8.e
            if (r0 == 0) goto L82
            r1 = 0
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 > 0) goto L3a
            float r0 = r8.i
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L82
        L3a:
            int r0 = r4 + 1
            if (r9 != r0) goto L7e
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 != 0) goto L7e
            float r7 = r8.i
            double r0 = (double) r7
            r5 = 4606281698874543309(0x3feccccccccccccd, double:0.9)
            int r4 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r4 < 0) goto L7e
            r1 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 >= 0) goto L7e
            int r0 = r9 + (-1)
            r8.LIZ(r1, r0)
        L59:
            r8.i = r10
            r8.j = r9
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "filter, page scroll origin value, "
            r1.append(r0)
            int r0 = r8.j
            r1.append(r0)
            r1.append(r3)
            float r0 = r8.i
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
            com.ss.android.ugc.tools.CukaieManifest.LIZJ()
            return
        L7e:
            r8.LIZ(r10, r9)
            goto L59
        L82:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "filter, page scroll, "
            r1.append(r0)
            r1.append(r9)
            r1.append(r3)
            r1.append(r10)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
            com.ss.android.ugc.tools.CukaieManifest.LIZJ()
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.runtime.widget.FilterLoopPager.onPageScrolled(int, float, int):void");
    }
}
