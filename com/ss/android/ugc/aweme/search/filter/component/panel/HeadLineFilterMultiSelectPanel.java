package com.ss.android.ugc.aweme.search.filter.component.panel;

import X.AbstractC880060YXp;
import X.C1187020gsz;
import X.C1187100gt7;
import X.C1187690gu4;
import X.C1187950guU;
import X.C1501905na;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items.HeadLineFilterCornerBg;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class HeadLineFilterMultiSelectPanel {
    public static final List<Float> LJIIL = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(100.0f), Float.valueOf(70.0f), Float.valueOf(40.0f)});
    public static final List<Float> LJIILIIL;
    public final FilterViewModel LIZ;
    public final Context LIZIZ;
    public final LinearLayout LIZJ;
    public final List<C1187950guU> LIZLLL;
    public final List<Integer> LJ;
    public final List<List<RenderItem>> LJFF;
    public List<Integer> LJI;
    public List<List<RenderItem>> LJII;
    public List<String> LJIIIIZZ;
    public List<Float> LJIIIZ;
    public int LJIIJ;
    public final int LJIIJJI;

    static {
        Float fValueOf = Float.valueOf(30.0f);
        LJIILIIL = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf, fValueOf, fValueOf});
    }

    public final void LJI() {
        Float fValueOf;
        Float fValueOf2;
        int size = this.LIZLLL.size();
        for (int i = 0; i < size; i++) {
            if (((C1187950guU) ((ArrayList) this.LIZLLL).get(i)).LIZIZ.getVisibility() == 0) {
                int i2 = i + 1;
                if (i2 < ((ArrayList) this.LIZLLL).size() && ((C1187950guU) ((ArrayList) this.LIZLLL).get(i2)).LIZIZ.getVisibility() == 0) {
                    LinearLayout linearLayout = ((C1187950guU) ((ArrayList) this.LIZLLL).get(i)).LIZIZ;
                    List<Float> list = LJIILIIL;
                    if (i >= 0 && i < list.size()) {
                        fValueOf2 = list.get(i);
                    } else {
                        fValueOf2 = Float.valueOf(40.0f);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(0, -1, fValueOf2.floatValue()));
                } else {
                    LinearLayout linearLayout2 = ((C1187950guU) ((ArrayList) this.LIZLLL).get(i)).LIZIZ;
                    List<Float> list2 = LJIIL;
                    if (i >= 0 && i < list2.size()) {
                        fValueOf = list2.get(i);
                    } else {
                        fValueOf = Float.valueOf(40.0f);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new LinearLayout.LayoutParams(0, -1, fValueOf.floatValue()));
                }
            }
        }
        int i3 = this.LJIIJ;
        if (i3 <= 2.0d) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZJ, new FrameLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 96.0d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        } else if (i3 >= 9.5d) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZJ, new FrameLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 456.0d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZJ, new FrameLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.LJIIJ * 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        }
    }

    public static int LIZIZ(List list) {
        if (list == null) {
            return 0;
        }
        int size = list.size();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            size = Math.max(size, LIZIZ(((RenderItem) it.next()).getChildrenComponent()));
        }
        return size;
    }

    public final void LIZJ(int i) {
        int i2 = i + 1;
        if (i2 >= ((ArrayList) this.LIZLLL).size()) {
            return;
        }
        int size = ((ArrayList) this.LIZLLL).size();
        while (i2 < size) {
            ((C1187950guU) ((ArrayList) this.LIZLLL).get(i2)).LIZIZ.setVisibility(8);
            i2++;
        }
        LJI();
    }

    public final void LIZ(int i) {
        Float fValueOf;
        String str;
        float fFloatValue;
        Float f;
        if (i < 0) {
            return;
        }
        while (((ArrayList) this.LIZLLL).size() < i + 1) {
            RecyclerView recyclerView = new RecyclerView(this.LIZIZ);
            recyclerView.setPadding(0, 0, 0, C1501905na.LIZIZ(44));
            recyclerView.setLayoutManager(new GridLayoutManager(this.LIZIZ, 1));
            recyclerView.setItemAnimator(null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, new LinearLayout.LayoutParams(-1, this.LJIIJJI));
            LinearLayout linearLayout = new LinearLayout(this.LIZIZ);
            List<String> list = this.LJIIIIZZ;
            if (list != null) {
                str = (String) CollectionsKt___CollectionsKt.getOrNull(list, i);
            } else {
                str = null;
            }
            linearLayout.setBackgroundColor(C1187100gt7.LIZ(R.color.transparent, this.LIZIZ, null, str));
            linearLayout.addView(recyclerView);
            this.LIZJ.addView(linearLayout);
            List<Float> list2 = this.LJIIIZ;
            if (list2 != null && (f = (Float) CollectionsKt___CollectionsKt.getOrNull(list2, i)) != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = -1.0f;
            }
            FilterMultiSelectAdapter filterMultiSelectAdapter = new FilterMultiSelectAdapter(fFloatValue, i, this.LIZ, this);
            recyclerView.setAdapter(filterMultiSelectAdapter);
            ((ArrayList) this.LIZLLL).add(new C1187950guU(recyclerView, linearLayout, filterMultiSelectAdapter));
        }
        C1187950guU c1187950guU = (C1187950guU) CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, i);
        if (c1187950guU == null) {
            return;
        }
        c1187950guU.LIZIZ.setVisibility(0);
        LinearLayout linearLayout2 = c1187950guU.LIZIZ;
        List<Float> list3 = LJIIL;
        if (i < list3.size()) {
            fValueOf = list3.get(i);
        } else {
            fValueOf = Float.valueOf(40.0f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new LinearLayout.LayoutParams(0, -1, fValueOf.floatValue()));
    }

    public static void LJFF(int i, RenderItem renderItem) {
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        if (renderItem.getChildrenComponent() != null) {
            List<RenderItem> childrenComponent = renderItem.getChildrenComponent();
            Intrinsics.checkNotNull(childrenComponent);
            int size = childrenComponent.size();
            for (int i2 = 0; i2 < size; i2++) {
                renderItem.setCurSelected(false);
                List<RenderItem> childrenComponent2 = renderItem.getChildrenComponent();
                Intrinsics.checkNotNull(childrenComponent2);
                LJFF(i + 1, childrenComponent2.get(i2));
            }
        }
    }

    public HeadLineFilterMultiSelectPanel(FilterViewModel viewModel, Context context) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = viewModel;
        this.LIZIZ = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.LIZJ = linearLayout;
        this.LIZLLL = new ArrayList();
        this.LJ = new ArrayList();
        this.LJFF = new ArrayList();
        this.LJI = new ArrayList();
        this.LJII = new ArrayList();
        int iLIZIZ = C1501905na.LIZIZ(386);
        this.LJIIJJI = iLIZIZ;
        linearLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.BGPrimary));
        linearLayout.setOrientation(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, iLIZIZ));
    }

    public final void LIZLLL(int i, List childrenComponent) {
        FilterMultiSelectAdapter filterMultiSelectAdapter;
        Intrinsics.checkNotNullParameter(childrenComponent, "childrenComponent");
        ((ArrayList) this.LJFF).add(childrenComponent);
        this.LJII.add(childrenComponent);
        LIZ(i);
        C1187950guU c1187950guU = (C1187950guU) CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, i);
        if (c1187950guU != null && (filterMultiSelectAdapter = c1187950guU.LIZJ) != null) {
            filterMultiSelectAdapter.setData(childrenComponent);
        }
        LJI();
        int size = childrenComponent.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (Intrinsics.areEqual(((RenderItem) childrenComponent.get(i2)).isDefaultSelect(), Boolean.TRUE)) {
                ((ArrayList) this.LJ).add(Integer.valueOf(i2));
                this.LJI.add(Integer.valueOf(i2));
                List<RenderItem> childrenComponent2 = ((RenderItem) childrenComponent.get(i2)).getChildrenComponent();
                if (childrenComponent2 != null) {
                    int i3 = i + 1;
                    LIZ(i3);
                    LIZLLL(i3, childrenComponent2);
                    return;
                }
                return;
            }
        }
    }

    public static final class FilterMultiSelectAdapter extends AbstractC880060YXp<RenderItem> {
        public final float b;
        public final int c;
        public final FilterViewModel d;
        public final HeadLineFilterMultiSelectPanel e;

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
            FrameLayout.LayoutParams layoutParams;
            Intrinsics.checkNotNullParameter(parent, "parent");
            HeadLineFilterMultiSelectPanel panel = this.e;
            Intrinsics.checkNotNullParameter(panel, "panel");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fe2, parent, false);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in1);
            LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.inx);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in2);
            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in0);
            HeadLineFilterCornerBg headLineFilterCornerBg = (HeadLineFilterCornerBg) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.inw);
            headLineFilterCornerBg.setVisibility(8);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            final C1187690gu4 c1187690gu4 = new C1187690gu4(panel, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, linearLayout, smartImageView, textView, headLineFilterCornerBg);
            c1187690gu4.f3027t = this.c;
            c1187690gu4.u = this.b;
            c1187690gu4.a.setPadding(0, 0, 0, 0);
            View view = c1187690gu4.a;
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            layoutParams2.width = -1;
            layoutParams2.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
            LinearLayout linearLayout2 = c1187690gu4.g;
            if (linearLayout2 != null) {
                linearLayout2.setGravity(19);
            }
            LinearLayout linearLayout3 = c1187690gu4.g;
            if (linearLayout3 != null) {
                ViewGroup.LayoutParams layoutParams3 = linearLayout3.getLayoutParams();
                FrameLayout.LayoutParams layoutParams4 = null;
                if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams3) != null) {
                    layoutParams.gravity = 19;
                    layoutParams4 = layoutParams;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, layoutParams4);
            }
            c1187690gu4.c = true;
            c1187690gu4.o = AFLambdaS324S0000000_26.get$arr$(753);
            return new C1187020gsz(c1187690gu4) { // from class: X.0gv9
            };
        }

        @Override // X.AbstractC880060YXp
        public final void LLLLIL(Object obj, RecyclerView.ViewHolder holder, int i) {
            C1187020gsz c1187020gsz;
            RenderItem renderItem = (RenderItem) obj;
            Intrinsics.checkNotNullParameter(holder, "holder");
            if (renderItem != null && (holder instanceof C1187020gsz) && (c1187020gsz = (C1187020gsz) holder) != null) {
                c1187020gsz.a.LJIILL();
                c1187020gsz.a.LJIJI(this.d, renderItem);
                boolean z = c1187020gsz.a instanceof C1187690gu4;
            }
        }

        public FilterMultiSelectAdapter(float f, int i, FilterViewModel viewModel, HeadLineFilterMultiSelectPanel panel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(panel, "panel");
            this.b = f;
            this.c = i;
            this.d = viewModel;
            this.e = panel;
        }
    }

    public final void LJ(int i, RenderItem renderItems) {
        Object obj;
        RecyclerView recyclerView;
        RenderItem renderItem;
        Integer columnCount;
        FilterMultiSelectAdapter filterMultiSelectAdapter;
        List<String> listBgColor;
        Float fValueOf;
        Float fValueOf2;
        FilterMultiSelectAdapter filterMultiSelectAdapter2;
        Intrinsics.checkNotNullParameter(renderItems, "renderItems");
        if (i < 0) {
            return;
        }
        C1187950guU c1187950guU = (C1187950guU) CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, i);
        if (c1187950guU != null && (filterMultiSelectAdapter2 = c1187950guU.LIZJ) != null) {
            obj = filterMultiSelectAdapter2.a;
        } else {
            obj = null;
        }
        int iIntValue = 1;
        if (!Intrinsics.areEqual(obj, renderItems.getChildrenComponent())) {
            List<RenderItem> childrenComponent = renderItems.getChildrenComponent();
            if (childrenComponent == null) {
                childrenComponent = new ArrayList<>();
            }
            if (i == 0) {
                this.LJI.clear();
                this.LJII.clear();
                ((ArrayList) this.LJ).clear();
                ((ArrayList) this.LJFF).clear();
                this.LJIIIIZZ = new ArrayList();
                this.LJIIIZ = new ArrayList();
                this.LJIIJ = LIZIZ(childrenComponent);
                Integer listLevelNum = renderItems.getListLevelNum();
                if (listLevelNum != null) {
                    int iIntValue2 = listLevelNum.intValue();
                    int screenWidth = UIUtils.getScreenWidth(this.LIZIZ);
                    int i2 = iIntValue2 - 1;
                    for (int i3 = 0; i3 < i2; i3++) {
                        List<Float> list = LJIILIIL;
                        if (i3 >= 0 && i3 < list.size()) {
                            fValueOf2 = list.get(i3);
                        } else {
                            fValueOf2 = Float.valueOf(40.0f);
                        }
                        float fFloatValue = (fValueOf2.floatValue() / 100) * screenWidth;
                        List<Float> list2 = this.LJIIIZ;
                        if (list2 != null) {
                            ((ArrayList) list2).add(Float.valueOf(fFloatValue));
                        }
                    }
                    List<Float> list3 = LJIIL;
                    if (i2 >= 0 && i2 < list3.size()) {
                        fValueOf = list3.get(i2);
                    } else {
                        fValueOf = Float.valueOf(40.0f);
                    }
                    float fFloatValue2 = (fValueOf.floatValue() / 100) * screenWidth;
                    List<Float> list4 = this.LJIIIZ;
                    if (list4 != null) {
                        ((ArrayList) list4).add(Float.valueOf(fFloatValue2));
                    }
                }
                StyleItem styleItem = renderItems.getStyleItem();
                if (styleItem != null && (listBgColor = styleItem.getListBgColor()) != null) {
                    for (Object obj2 : listBgColor) {
                        List<String> list5 = this.LJIIIIZZ;
                        if (list5 != null) {
                            ((ArrayList) list5).add(obj2);
                        }
                    }
                }
                LIZLLL(0, childrenComponent);
            } else {
                LIZ(i);
                C1187950guU c1187950guU2 = (C1187950guU) CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, i);
                if (c1187950guU2 != null && (filterMultiSelectAdapter = c1187950guU2.LIZJ) != null) {
                    filterMultiSelectAdapter.setData(childrenComponent);
                }
                LJI();
                while (i >= this.LJII.size()) {
                    this.LJII.add(null);
                }
                this.LJII.set(i, childrenComponent);
            }
        } else {
            LIZ(i);
            LJI();
        }
        List<RenderItem> childrenComponent2 = renderItems.getChildrenComponent();
        if (childrenComponent2 != null && (renderItem = (RenderItem) CollectionsKt___CollectionsKt.getOrNull(childrenComponent2, 0)) != null && (columnCount = renderItem.getColumnCount()) != null) {
            iIntValue = columnCount.intValue();
        }
        C1187950guU c1187950guU3 = (C1187950guU) CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, 0);
        if (c1187950guU3 != null && (recyclerView = c1187950guU3.LIZ) != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                if (gridLayoutManager.getSpanCount() != iIntValue) {
                    gridLayoutManager.setSpanCount(iIntValue);
                    return;
                }
                return;
            }
            recyclerView.setLayoutManager(new GridLayoutManager(this.LIZIZ, iIntValue));
        }
    }
}
