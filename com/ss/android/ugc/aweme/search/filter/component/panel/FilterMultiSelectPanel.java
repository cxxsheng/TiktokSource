package com.ss.android.ugc.aweme.search.filter.component.panel;

import X.AbstractC880060YXp;
import X.AbstractViewOnClickListenerC1187620gtx;
import X.C1044620dBJ;
import X.C1187020gsz;
import X.C1187100gt7;
import X.C1187700gu5;
import X.C1187940guT;
import X.C176600fJ;
import android.content.Context;
import android.graphics.Typeface;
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
import com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class FilterMultiSelectPanel {
    public static final List<Float> LJIIZILJ = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(100.0f), Float.valueOf(70.0f), Float.valueOf(40.0f)});
    public static final List<Float> LJIJ;
    public final FilterViewModel LIZ;
    public final Context LIZIZ;
    public final LinearLayout LIZJ;
    public final List<C1187940guT> LIZLLL;
    public List<Integer> LJ;
    public List<List<RenderItem>> LJFF;
    public List<Integer> LJI;
    public List<List<RenderItem>> LJII;
    public List<Integer> LJIIIIZZ;
    public List<List<RenderItem>> LJIIIZ;
    public boolean LJIIJ;
    public List<String> LJIIJJI;
    public List<Float> LJIIL;
    public int LJIILIIL;
    public final int LJIILJJIL;
    public boolean LJIILL;
    public int LJIILLIIL;

    static {
        Float fValueOf = Float.valueOf(30.0f);
        LJIJ = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf, fValueOf, fValueOf});
    }

    public void LIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZJ);
        ((ArrayList) this.LIZLLL).clear();
        this.LJ.clear();
        this.LJFF.clear();
        this.LJI.clear();
        this.LJII.clear();
        this.LJIIIIZZ.clear();
        this.LJIIIZ.clear();
        this.LJIIJ = false;
        List<String> list = this.LJIIJJI;
        if (list != null) {
            ((ArrayList) list).clear();
        }
        List<Float> list2 = this.LJIIL;
        if (list2 != null) {
            ((ArrayList) list2).clear();
        }
        this.LJIILIIL = 0;
        this.LJIILL = false;
    }

    public final void LJIIJJI() {
        Float fValueOf;
        Float fValueOf2;
        int size = this.LIZLLL.size();
        for (int i = 0; i < size; i++) {
            if (((C1187940guT) ((ArrayList) this.LIZLLL).get(i)).LIZIZ.getVisibility() == 0) {
                int i2 = i + 1;
                if (i2 < ((ArrayList) this.LIZLLL).size() && ((C1187940guT) ((ArrayList) this.LIZLLL).get(i2)).LIZIZ.getVisibility() == 0) {
                    LinearLayout linearLayout = ((C1187940guT) ((ArrayList) this.LIZLLL).get(i)).LIZIZ;
                    List<Float> list = LJIJ;
                    if (i >= 0 && i < list.size()) {
                        fValueOf2 = list.get(i);
                    } else {
                        fValueOf2 = Float.valueOf(40.0f);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(0, -1, fValueOf2.floatValue()));
                    LJI(i, true);
                } else {
                    LinearLayout linearLayout2 = ((C1187940guT) ((ArrayList) this.LIZLLL).get(i)).LIZIZ;
                    List<Float> list2 = LJIIZILJ;
                    if (i >= 0 && i < list2.size()) {
                        fValueOf = list2.get(i);
                    } else {
                        fValueOf = Float.valueOf(40.0f);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new LinearLayout.LayoutParams(0, -1, fValueOf.floatValue()));
                    LJI(i, false);
                }
            }
        }
        if (this.LJIILIIL >= 9.5d) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZJ, new LinearLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 456.0d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZJ, new LinearLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.LJIILIIL * 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        }
    }

    public final void LJII() {
        Integer num;
        RenderItem renderItem;
        RenderItem renderItemLIZ;
        Object obj;
        final RecyclerView recyclerView;
        RenderItem renderItem2;
        C1187700gu5 c1187700gu5;
        C1187940guT c1187940guT;
        FilterMultiSelectAdapter filterMultiSelectAdapter;
        FilterMultiSelectAdapter filterMultiSelectAdapter2;
        LinearLayout linearLayout;
        RenderItem renderItem3;
        C1187700gu5 c1187700gu52;
        LinearLayout linearLayout2;
        this.LJIILL = false;
        if (this.LJIIJ) {
            this.LJIIJ = false;
            return;
        }
        int size = this.LJII.size();
        for (int i = 0; i < size; i++) {
            C1187940guT c1187940guT2 = (C1187940guT) CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, i);
            if (c1187940guT2 != null && (linearLayout2 = c1187940guT2.LIZIZ) != null) {
                linearLayout2.setVisibility(8);
            }
            Integer num2 = (Integer) CollectionsKt___CollectionsKt.getOrNull(this.LJI, i);
            if (num2 != null) {
                int iIntValue = num2.intValue();
                List<RenderItem> list = this.LJII.get(i);
                if (list != null && (renderItem3 = (RenderItem) CollectionsKt___CollectionsKt.getOrNull(list, iIntValue)) != null) {
                    if (renderItem3.getRenderView() != null) {
                        BaseSelectItemView renderView = renderItem3.getRenderView();
                        if ((renderView instanceof C1187700gu5) && (c1187700gu52 = (C1187700gu5) renderView) != null) {
                            c1187700gu52.LJJJJ(false);
                        }
                    } else {
                        this.LIZ.l.LJIL(renderItem3.getStatusPath(), null, false);
                    }
                }
            }
        }
        int size2 = this.LJFF.size();
        for (int i2 = 0; i2 < size2; i2++) {
            List<RenderItem> list2 = this.LJFF.get(i2);
            if (list2 != null) {
                C1187940guT c1187940guT3 = (C1187940guT) CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, i2);
                if (c1187940guT3 != null && (linearLayout = c1187940guT3.LIZIZ) != null) {
                    linearLayout.setVisibility(0);
                }
                C1187940guT c1187940guT4 = (C1187940guT) CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, i2);
                if (c1187940guT4 != null && (filterMultiSelectAdapter2 = c1187940guT4.LIZJ) != null) {
                    obj = filterMultiSelectAdapter2.a;
                } else {
                    obj = null;
                }
                if (!Intrinsics.areEqual(list2, obj) && (c1187940guT = (C1187940guT) CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, i2)) != null && (filterMultiSelectAdapter = c1187940guT.LIZJ) != null) {
                    filterMultiSelectAdapter.setData(list2);
                }
                Integer num3 = (Integer) CollectionsKt___CollectionsKt.getOrNull(this.LJ, i2);
                if (num3 != null) {
                    final int iIntValue2 = num3.intValue();
                    List<RenderItem> list3 = this.LJFF.get(i2);
                    if (list3 != null && (renderItem2 = (RenderItem) CollectionsKt___CollectionsKt.getOrNull(list3, iIntValue2)) != null) {
                        if (renderItem2.getRenderView() != null) {
                            BaseSelectItemView renderView2 = renderItem2.getRenderView();
                            if ((renderView2 instanceof C1187700gu5) && (c1187700gu5 = (C1187700gu5) renderView2) != null) {
                                c1187700gu5.LJJJ(false);
                            }
                        } else {
                            this.LIZ.l.LJIL(renderItem2.getStatusPath(), this.LIZ.l.LIZ(renderItem2), false);
                        }
                    }
                    C1187940guT c1187940guT5 = (C1187940guT) CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, i2);
                    if (c1187940guT5 != null && (recyclerView = c1187940guT5.LIZ) != null) {
                        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0QMJ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                                if (layoutManager != null) {
                                    layoutManager.scrollToPosition(iIntValue2);
                                }
                            }
                        });
                    }
                }
            }
        }
        if (C176600fJ.LIZ) {
            int size3 = this.LJIIIZ.size();
            for (int i3 = 0; i3 < size3; i3++) {
                if (this.LJIIIZ.get(i3) != null && (num = (Integer) CollectionsKt___CollectionsKt.getOrNull(this.LJIIIIZZ, i3)) != null) {
                    int iIntValue3 = num.intValue();
                    List<RenderItem> list4 = this.LJIIIZ.get(i3);
                    if (list4 != null && (renderItem = (RenderItem) CollectionsKt___CollectionsKt.getOrNull(list4, iIntValue3)) != null && renderItem.getRenderView() != null) {
                        BaseSelectItemView renderView3 = renderItem.getRenderView();
                        if ((renderView3 instanceof C1187700gu5) && renderView3 != null && (renderItemLIZ = renderView3.LIZ()) != null) {
                            renderItemLIZ.setManualSelected(true);
                        }
                    }
                }
            }
        }
        this.LJI = CollectionsKt___CollectionsKt.toMutableList((Collection) this.LJ);
        this.LJII = CollectionsKt___CollectionsKt.toMutableList((Collection) this.LJFF);
    }

    public static int LIZJ(List list) {
        if (list == null) {
            return 0;
        }
        int size = list.size();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            size = Math.max(size, LIZJ(((RenderItem) it.next()).getChildrenComponent()));
        }
        return size;
    }

    public final void LIZLLL(int i) {
        int i2 = i + 1;
        if (i2 >= ((ArrayList) this.LIZLLL).size()) {
            return;
        }
        int size = ((ArrayList) this.LIZLLL).size();
        while (i2 < size) {
            ((C1187940guT) ((ArrayList) this.LIZLLL).get(i2)).LIZIZ.setVisibility(8);
            i2++;
        }
        LJIIJJI();
    }

    public void LIZIZ(int i) {
        Float fValueOf;
        String str;
        float fFloatValue;
        Float f;
        if (i < 0) {
            return;
        }
        while (((ArrayList) this.LIZLLL).size() < i + 1) {
            RecyclerView recyclerView = new RecyclerView(this.LIZIZ);
            recyclerView.setPadding(0, 0, 0, 0);
            recyclerView.setLayoutManager(new GridLayoutManager(this.LIZIZ, 1));
            recyclerView.setItemAnimator(null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, new LinearLayout.LayoutParams(-1, -2));
            LinearLayout linearLayout = new LinearLayout(this.LIZIZ);
            List<String> list = this.LJIIJJI;
            if (list != null) {
                str = (String) CollectionsKt___CollectionsKt.getOrNull(list, i);
            } else {
                str = null;
            }
            linearLayout.setBackgroundColor(C1187100gt7.LIZ(R.color.transparent, this.LIZIZ, null, str));
            linearLayout.addView(recyclerView);
            this.LIZJ.addView(linearLayout);
            List<Float> list2 = this.LJIIL;
            if (list2 != null && (f = (Float) CollectionsKt___CollectionsKt.getOrNull(list2, i)) != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = -1.0f;
            }
            FilterMultiSelectAdapter filterMultiSelectAdapter = new FilterMultiSelectAdapter(fFloatValue, i, this.LIZ, this);
            recyclerView.setAdapter(filterMultiSelectAdapter);
            ((ArrayList) this.LIZLLL).add(new C1187940guT(recyclerView, linearLayout, filterMultiSelectAdapter));
        }
        C1187940guT c1187940guT = (C1187940guT) CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, i);
        if (c1187940guT == null) {
            return;
        }
        c1187940guT.LIZIZ.setVisibility(0);
        LinearLayout linearLayout2 = c1187940guT.LIZIZ;
        List<Float> list3 = LJIIZILJ;
        if (i < list3.size()) {
            fValueOf = list3.get(i);
        } else {
            fValueOf = Float.valueOf(40.0f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new LinearLayout.LayoutParams(0, -1, fValueOf.floatValue()));
    }

    public FilterMultiSelectPanel(FilterViewModel viewModel, Context context) {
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
        this.LJIIIIZZ = new ArrayList();
        this.LJIIIZ = new ArrayList();
        this.LJIILJJIL = R.color.BGPrimary;
        linearLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.BGPrimary));
        linearLayout.setOrientation(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -2));
    }

    public final void LJFF(int i, List childrenComponent) {
        FilterMultiSelectAdapter filterMultiSelectAdapter;
        Intrinsics.checkNotNullParameter(childrenComponent, "childrenComponent");
        this.LJFF.add(childrenComponent);
        this.LJII.add(childrenComponent);
        LIZIZ(i);
        C1187940guT c1187940guT = (C1187940guT) CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, i);
        if (c1187940guT != null && (filterMultiSelectAdapter = c1187940guT.LIZJ) != null) {
            filterMultiSelectAdapter.setData(childrenComponent);
        }
        LJIIJJI();
        int size = childrenComponent.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (Intrinsics.areEqual(((RenderItem) childrenComponent.get(i2)).isDefaultSelect(), Boolean.TRUE)) {
                this.LJ.add(Integer.valueOf(i2));
                this.LJI.add(Integer.valueOf(i2));
                List<RenderItem> childrenComponent2 = ((RenderItem) childrenComponent.get(i2)).getChildrenComponent();
                if (childrenComponent2 != null && (!childrenComponent2.isEmpty())) {
                    int i3 = i + 1;
                    LIZIZ(i3);
                    LJFF(i3, childrenComponent2);
                    return;
                }
                return;
            }
        }
    }

    public final void LJIIIZ(List<RenderItem> childrenComponent, boolean z) {
        Intrinsics.checkNotNullParameter(childrenComponent, "childrenComponent");
        if (childrenComponent.isEmpty()) {
            return;
        }
        int size = childrenComponent.size();
        for (int i = 0; i < size; i++) {
            RenderItem renderItem = childrenComponent.get(i);
            if (renderItem.getCurrentStatus() != null && (!z || (!Intrinsics.areEqual(renderItem.isDefaultSelect(), Boolean.TRUE) && !renderItem.isManualSelected()))) {
                renderItem.setCurrentStatus(null);
                this.LIZ.l.LJIL(renderItem.getStatusPath(), null, false);
                List<RenderItem> childrenComponent2 = renderItem.getChildrenComponent();
                if (childrenComponent2 != null) {
                    LJIIIZ(childrenComponent2, false);
                }
            }
        }
    }

    public static final class FilterMultiSelectAdapter extends AbstractC880060YXp<RenderItem> {
        public float b;
        public final int c;
        public final FilterViewModel d;
        public final FilterMultiSelectPanel e;

        /* JADX WARN: Type inference failed for: r6v0, types: [X.0gtt, X.0gtx, X.0gu5, X.0gu8] */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
            FrameLayout.LayoutParams layoutParams;
            Intrinsics.checkNotNullParameter(parent, "parent");
            final FilterMultiSelectPanel panel = this.e;
            Intrinsics.checkNotNullParameter(panel, "panel");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fea, parent, false);
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in1);
            final LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.inx);
            final TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in2);
            final SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in0);
            final TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ipg);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.inw);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            final ?? r6 = new C1187700gu5(panel, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, linearLayout, smartImageView, textView, textView2) { // from class: X.0gu8
                public static final /* synthetic */ int y = 0;
                public final TextView x;

                @Override // X.C1187700gu5, X.C1187580gtt, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
                public final void LJIIJ(RenderItem renderItem) {
                    int paddingLeft;
                    int paddingRight;
                    Intrinsics.checkNotNullParameter(renderItem, "renderItem");
                    super.LJIIJ(renderItem);
                    String subText = renderItem.getSubText();
                    if (subText != null && subText.length() != 0) {
                        float f = 7;
                        this.f.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        TextView textView3 = this.x;
                        if (textView3 != null) {
                            LinearLayout linearLayout2 = this.g;
                            if (linearLayout2 != null) {
                                paddingLeft = linearLayout2.getPaddingLeft();
                            } else {
                                paddingLeft = 0;
                            }
                            LinearLayout linearLayout3 = this.g;
                            if (linearLayout3 != null) {
                                paddingRight = linearLayout3.getPaddingRight();
                            } else {
                                paddingRight = 0;
                            }
                            textView3.setPadding(paddingLeft, 0, paddingRight, 0);
                        }
                        TextView textView4 = this.x;
                        if (textView4 != null) {
                            textView4.setText(renderItem.getSubText());
                        }
                        TextView textView5 = this.x;
                        if (textView5 != null) {
                            textView5.setVisibility(0);
                        }
                        String defaultSubTextColor = null;
                        if (LIZIZ() && !LIZLLL()) {
                            TextView textView6 = this.x;
                            if (textView6 != null) {
                                StyleItem styleItem = renderItem.getStyleItem();
                                if (styleItem != null) {
                                    defaultSubTextColor = styleItem.getSelectedSubTextColor();
                                }
                                AbstractViewOnClickListenerC1187620gtx.LJJIIJ(this, textView6, defaultSubTextColor);
                            }
                            TextView textView7 = this.x;
                            if (textView7 != null) {
                                textView7.setTypeface(Typeface.DEFAULT_BOLD);
                                return;
                            }
                            return;
                        }
                        TextView textView8 = this.x;
                        if (textView8 != null) {
                            StyleItem styleItem2 = renderItem.getStyleItem();
                            if (styleItem2 != null) {
                                defaultSubTextColor = styleItem2.getDefaultSubTextColor();
                            }
                            AbstractViewOnClickListenerC1187620gtx.LJJIIJ(this, textView8, defaultSubTextColor);
                        }
                        TextView textView9 = this.x;
                        if (textView9 == null) {
                            return;
                        }
                        textView9.setTypeface(Typeface.DEFAULT);
                        return;
                    }
                    float f2 = 14;
                    this.f.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    TextView textView10 = this.x;
                    if (textView10 != null) {
                        textView10.setVisibility(8);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(panel, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, linearLayout, null, smartImageView, null, textView, null);
                    Intrinsics.checkNotNullParameter(panel, "panel");
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "root");
                    this.x = textView2;
                }
            };
            r6.f3028t = this.c;
            r6.u = this.b;
            float f = 14;
            r6.a.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            View view = r6.a;
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            layoutParams2.width = -1;
            layoutParams2.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
            LinearLayout linearLayout2 = r6.g;
            if (linearLayout2 != null) {
                linearLayout2.setGravity(19);
            }
            LinearLayout linearLayout3 = r6.g;
            if (linearLayout3 != null) {
                ViewGroup.LayoutParams layoutParams3 = linearLayout3.getLayoutParams();
                FrameLayout.LayoutParams layoutParams4 = null;
                if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams3) != null) {
                    layoutParams.gravity = 19;
                    layoutParams4 = layoutParams;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, layoutParams4);
            }
            r6.c = true;
            r6.o = AFLambdaS324S0000000_26.get$arr$(752);
            return new C1187020gsz(r6) { // from class: X.0gv7
            };
        }

        @Override // X.AbstractC880060YXp
        public final void LLLLIL(Object obj, RecyclerView.ViewHolder holder, int i) {
            C1187020gsz c1187020gsz;
            C1187700gu5 c1187700gu5;
            RenderItem renderItem = (RenderItem) obj;
            Intrinsics.checkNotNullParameter(holder, "holder");
            if (renderItem != null && (holder instanceof C1187020gsz) && (c1187020gsz = (C1187020gsz) holder) != null) {
                c1187020gsz.a.LJIILL();
                c1187020gsz.a.LJIJI(this.d, renderItem);
                AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtx = c1187020gsz.a;
                if ((abstractViewOnClickListenerC1187620gtx instanceof C1187700gu5) && (c1187700gu5 = (C1187700gu5) abstractViewOnClickListenerC1187620gtx) != null) {
                    c1187700gu5.v = i;
                }
            }
        }

        public FilterMultiSelectAdapter(float f, int i, FilterViewModel viewModel, FilterMultiSelectPanel panel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(panel, "panel");
            this.b = f;
            this.c = i;
            this.d = viewModel;
            this.e = panel;
        }
    }

    public final void LJI(int i, boolean z) {
        int screenWidth;
        Float fValueOf;
        float fFloatValue;
        C1187700gu5 c1187700gu5;
        Float fValueOf2;
        if (this.LJIILLIIL == 0 || (screenWidth = UIUtils.getScreenWidth(this.LIZIZ)) == 0) {
            return;
        }
        if (z) {
            List<Float> list = LJIJ;
            if (i >= 0 && i < list.size()) {
                fValueOf2 = list.get(i);
            } else {
                fValueOf2 = Float.valueOf(40.0f);
            }
            fFloatValue = fValueOf2.floatValue();
        } else {
            List<Float> list2 = LJIIZILJ;
            if (i >= 0 && i < list2.size()) {
                fValueOf = list2.get(i);
            } else {
                fValueOf = Float.valueOf(40.0f);
            }
            fFloatValue = fValueOf.floatValue();
        }
        float f = (fFloatValue / 100) * screenWidth;
        ((C1187940guT) ((ArrayList) this.LIZLLL).get(i)).LIZJ.b = f;
        List<? extends T> list3 = ((C1187940guT) ((ArrayList) this.LIZLLL).get(i)).LIZJ.a;
        if (list3 == 0) {
            return;
        }
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            BaseSelectItemView renderView = ((RenderItem) it.next()).getRenderView();
            if ((renderView instanceof C1187700gu5) && (c1187700gu5 = (C1187700gu5) renderView) != null && f >= 0.0f) {
                c1187700gu5.u = f;
                C1044620dBJ.LJJJZ(c1187700gu5.g, (int) f);
            }
        }
    }

    public final void LJIIIIZZ(int i, RenderItem renderItems) {
        Object obj;
        RecyclerView recyclerView;
        RenderItem renderItem;
        Integer columnCount;
        final RecyclerView recyclerView2;
        FilterMultiSelectAdapter filterMultiSelectAdapter;
        List<String> listBgColor;
        Float fValueOf;
        Float fValueOf2;
        FilterMultiSelectAdapter filterMultiSelectAdapter2;
        Intrinsics.checkNotNullParameter(renderItems, "renderItems");
        if (i < 0) {
            return;
        }
        C1187940guT c1187940guT = (C1187940guT) CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, i);
        if (c1187940guT != null && (filterMultiSelectAdapter2 = c1187940guT.LIZJ) != null) {
            obj = filterMultiSelectAdapter2.a;
        } else {
            obj = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(obj, renderItems.getChildrenComponent());
        int iIntValue = 1;
        if (!zAreEqual) {
            List<RenderItem> childrenComponent = renderItems.getChildrenComponent();
            if (childrenComponent == null) {
                childrenComponent = new ArrayList<>();
            }
            if (i == 0) {
                this.LJI.clear();
                this.LJII.clear();
                this.LJ.clear();
                this.LJFF.clear();
                this.LJIIIIZZ.clear();
                this.LJIIIZ.clear();
                this.LJIIJJI = new ArrayList();
                this.LJIIL = new ArrayList();
                this.LJIILIIL = LIZJ(childrenComponent);
                Integer listLevelNum = renderItems.getListLevelNum();
                if (listLevelNum != null) {
                    int iIntValue2 = listLevelNum.intValue();
                    int screenWidth = UIUtils.getScreenWidth(this.LIZIZ);
                    int i2 = iIntValue2 - 1;
                    for (int i3 = 0; i3 < i2; i3++) {
                        List<Float> list = LJIJ;
                        if (i3 >= 0 && i3 < list.size()) {
                            fValueOf2 = list.get(i3);
                        } else {
                            fValueOf2 = Float.valueOf(40.0f);
                        }
                        float fFloatValue = (fValueOf2.floatValue() / 100) * screenWidth;
                        List<Float> list2 = this.LJIIL;
                        if (list2 != null) {
                            ((ArrayList) list2).add(Float.valueOf(fFloatValue));
                        }
                    }
                    List<Float> list3 = LJIIZILJ;
                    if (i2 >= 0 && i2 < list3.size()) {
                        fValueOf = list3.get(i2);
                    } else {
                        fValueOf = Float.valueOf(40.0f);
                    }
                    float fFloatValue2 = (fValueOf.floatValue() / 100) * screenWidth;
                    List<Float> list4 = this.LJIIL;
                    if (list4 != null) {
                        ((ArrayList) list4).add(Float.valueOf(fFloatValue2));
                    }
                }
                StyleItem styleItem = renderItems.getStyleItem();
                if (styleItem != null && (listBgColor = styleItem.getListBgColor()) != null) {
                    for (Object obj2 : listBgColor) {
                        List<String> list5 = this.LJIIJJI;
                        if (list5 != null) {
                            ((ArrayList) list5).add(obj2);
                        }
                    }
                }
                LJFF(0, childrenComponent);
                LJIIIZ(childrenComponent, true);
            } else if (C176600fJ.LIZ) {
                LJ(childrenComponent, i, renderItems);
            } else {
                LIZIZ(i);
                C1187940guT c1187940guT2 = (C1187940guT) CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, i);
                if (c1187940guT2 != null && (filterMultiSelectAdapter = c1187940guT2.LIZJ) != null) {
                    filterMultiSelectAdapter.setData(childrenComponent);
                }
                LJIIJJI();
                while (i >= this.LJII.size()) {
                    this.LJII.add(null);
                }
                this.LJII.set(i, childrenComponent);
                C1187940guT c1187940guT3 = (C1187940guT) CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, i);
                if (c1187940guT3 != null && (recyclerView2 = c1187940guT3.LIZ) != null) {
                    TimonTransmit.android_view_View_post(recyclerView2, new Runnable() { // from class: X.0QML
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                            if (layoutManager != null) {
                                layoutManager.scrollToPosition(0);
                            }
                        }
                    });
                }
            }
        } else if (C176600fJ.LIZ) {
            List<RenderItem> childrenComponent2 = renderItems.getChildrenComponent();
            if (childrenComponent2 == null) {
                childrenComponent2 = new ArrayList<>();
            }
            LJ(childrenComponent2, i, renderItems);
        } else {
            LIZIZ(i);
            LJIIJJI();
        }
        List<RenderItem> childrenComponent3 = renderItems.getChildrenComponent();
        if (childrenComponent3 != null && (renderItem = (RenderItem) CollectionsKt___CollectionsKt.getOrNull(childrenComponent3, 0)) != null && (columnCount = renderItem.getColumnCount()) != null) {
            iIntValue = columnCount.intValue();
        }
        C1187940guT c1187940guT4 = (C1187940guT) CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, 0);
        if (c1187940guT4 != null && (recyclerView = c1187940guT4.LIZ) != null) {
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

    public final void LJIIJ(int i, int i2, RenderItem renderItem) {
        final RecyclerView recyclerView;
        RenderItem renderItem2;
        C1187700gu5 c1187700gu5;
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        LJIIL(i, i2, renderItem, false);
        Integer num = (Integer) CollectionsKt___CollectionsKt.getOrNull(this.LJI, i);
        if (num != null) {
            final int iIntValue = num.intValue();
            List<RenderItem> list = this.LJII.get(i);
            if (list != null && (renderItem2 = (RenderItem) CollectionsKt___CollectionsKt.getOrNull(list, iIntValue)) != null) {
                if (renderItem2.getRenderView() != null) {
                    BaseSelectItemView renderView = renderItem2.getRenderView();
                    if ((renderView instanceof C1187700gu5) && (c1187700gu5 = (C1187700gu5) renderView) != null) {
                        c1187700gu5.LJJJ(false);
                    }
                } else {
                    this.LIZ.l.LJIL(renderItem2.getStatusPath(), this.LIZ.l.LIZ(renderItem2), false);
                }
            }
            C1187940guT c1187940guT = (C1187940guT) CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, i);
            if (c1187940guT != null && (recyclerView = c1187940guT.LIZ) != null) {
                TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0QMK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                        if (layoutManager != null) {
                            layoutManager.scrollToPosition(iIntValue);
                        }
                    }
                });
            }
        }
    }

    public final void LJ(List<RenderItem> childrenComponent, int i, RenderItem renderItems) {
        Object obj;
        RenderItem renderItem;
        FilterMultiSelectAdapter filterMultiSelectAdapter;
        Collection collection;
        C1187940guT c1187940guT;
        final RecyclerView recyclerView;
        FilterMultiSelectAdapter filterMultiSelectAdapter2;
        FilterMultiSelectAdapter filterMultiSelectAdapter3;
        Intrinsics.checkNotNullParameter(childrenComponent, "childrenComponent");
        Intrinsics.checkNotNullParameter(renderItems, "renderItems");
        C1187940guT c1187940guT2 = (C1187940guT) CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, i);
        if (c1187940guT2 != null && (filterMultiSelectAdapter3 = c1187940guT2.LIZJ) != null) {
            obj = filterMultiSelectAdapter3.a;
        } else {
            obj = null;
        }
        if (!Intrinsics.areEqual(obj, renderItems.getChildrenComponent())) {
            LIZIZ(i);
            C1187940guT c1187940guT3 = (C1187940guT) CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, i);
            if (c1187940guT3 != null && (filterMultiSelectAdapter2 = c1187940guT3.LIZJ) != null) {
                filterMultiSelectAdapter2.setData(childrenComponent);
            }
            LJIIJJI();
        } else {
            LIZIZ(i);
            LJIIJJI();
        }
        while (i >= this.LJII.size()) {
            this.LJII.add(null);
        }
        while (i >= this.LJI.size()) {
            this.LJI.add(null);
        }
        Integer num = this.LJI.get(i);
        if (i < this.LJI.size() && num != null && num.intValue() < childrenComponent.size()) {
            RenderItem renderItem2 = childrenComponent.get(num.intValue());
            LJIIJ(i, num.intValue(), renderItem2);
            List<RenderItem> childrenComponent2 = renderItem2.getChildrenComponent();
            if (childrenComponent2 != null) {
                int i2 = i + 1;
                LIZIZ(i2);
                LJ(childrenComponent2, i2, renderItem2);
                return;
            }
            return;
        }
        if (!this.LJIILL) {
            int size = childrenComponent.size();
            for (int i3 = 0; i3 < size; i3++) {
                if (Intrinsics.areEqual(childrenComponent.get(i3).isDefaultSelect(), Boolean.TRUE)) {
                    this.LJI.set(i, Integer.valueOf(i3));
                    RenderItem renderItem3 = childrenComponent.get(i3);
                    LJIIJ(i, i3, renderItem3);
                    List<RenderItem> childrenComponent3 = renderItem3.getChildrenComponent();
                    if (childrenComponent3 != null) {
                        int i4 = i + 1;
                        LIZIZ(i4);
                        LJ(childrenComponent3, i4, renderItem3);
                        return;
                    }
                    return;
                }
            }
        }
        if ((!childrenComponent.isEmpty()) && (renderItem = (RenderItem) CollectionsKt___CollectionsKt.getOrNull(childrenComponent, 0)) != null) {
            if (renderItem.getChildrenComponent() != null && (!r0.isEmpty())) {
                this.LJI.set(i, 0);
                LJIIJ(i, 0, renderItem);
                List<RenderItem> childrenComponent4 = renderItem.getChildrenComponent();
                if (childrenComponent4 != null) {
                    int i5 = i + 1;
                    LIZIZ(i5);
                    LJ(childrenComponent4, i5, renderItem);
                    return;
                }
                return;
            }
            C1187940guT c1187940guT4 = (C1187940guT) CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, i);
            if (c1187940guT4 == null || (filterMultiSelectAdapter = c1187940guT4.LIZJ) == null || (collection = filterMultiSelectAdapter.a) == null || !(!collection.isEmpty()) || (c1187940guT = (C1187940guT) CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, i)) == null || (recyclerView = c1187940guT.LIZ) == null) {
                return;
            }
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0QMI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.scrollToPosition(0);
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(int r9, int r10, com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.filter.component.panel.FilterMultiSelectPanel.LJIIL(int, int, com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem, boolean):void");
    }
}
