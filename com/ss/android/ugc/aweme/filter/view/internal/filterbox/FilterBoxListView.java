package com.ss.android.ugc.aweme.filter.view.internal.filterbox;

import X.AbstractC1359480lN9;
import X.C0BJO;
import X.C0QZ3;
import X.C0X0R;
import X.C0XNL;
import X.C1368830lcE;
import X.C1368910lcM;
import X.C1369030lcY;
import X.InterfaceC1369020lcX;
import Y.ACListenerS40S0100000_2;
import Y.ATListenerS451S0200000_29;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.filter.repository.api.util.DataFunctionsKt;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleRecyclerView;
import com.ss.android.ugc.tools.view.widget.AbstractLoadingLayout;
import com.ss.android.ugc.tools.view.widget.DoubleColorBallAnimationLayout;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class FilterBoxListView extends AbstractLoadingLayout {
    public final StyleRecyclerView f;
    public final StyleRecyclerView g;
    public List<? extends Pair<? extends EffectCategoryModel, ? extends List<C1369030lcY>>> h;
    public InterfaceC1369020lcX i;
    public final Drawable j;
    public final Drawable k;
    public C1368910lcM l;

    public final C1368910lcM getFilterBoxViewConfigure() {
        return this.l;
    }

    public final void setCallback(InterfaceC1369020lcX interfaceC1369020lcX) {
        this.i = interfaceC1369020lcX;
    }

    public final class DetailAdapter extends AbstractC1359480lN9<C1369030lcY> {
        public ContextWrapper b;

        public DetailAdapter() {
        }

        public final class ViewHolder extends RecyclerView.ViewHolder {
            public final SimpleDraweeView a;
            public final TextView b;
            public final ImageView c;
            public final int d;
            public final /* synthetic */ DetailAdapter e;

            public final void h2(C1369030lcY filterBean) {
                Drawable drawable;
                float f;
                Intrinsics.checkNotNullParameter(filterBean, "filterBean");
                AVFrescoHelper.bindImage(this.a, String.valueOf(filterBean.LIZ.LIZ.LJIIIIZZ));
                this.b.setText(filterBean.LIZ.LIZ.LIZJ);
                ImageView imageView = this.c;
                FilterBoxListView filterBoxListView = FilterBoxListView.this;
                if (filterBean.LIZIZ) {
                    drawable = filterBoxListView.k;
                } else {
                    drawable = filterBoxListView.j;
                }
                imageView.setImageDrawable(drawable);
                if (filterBean.LIZ.LIZJ) {
                    f = 0.5f;
                } else {
                    f = 1.0f;
                }
                imageView.setAlpha(f);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ViewHolder(DetailAdapter detailAdapter, LinearLayout itemView) {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                this.e = detailAdapter;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(itemView, 0);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type com.facebook.drawee.view.SimpleDraweeView");
                SimpleDraweeView simpleDraweeView = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                this.a = simpleDraweeView;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(itemView, 1);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, "null cannot be cast to non-null type android.widget.TextView");
                this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(itemView, 2);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3, "null cannot be cast to non-null type android.widget.ImageView");
                this.c = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3;
                this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(FilterBoxListView.this.getContext().getResources(), R.color.__res_0x7f061c26);
                GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
                hierarchy = hierarchy == null ? new GenericDraweeHierarchyBuilder(FilterBoxListView.this.getResources()).build() : hierarchy;
                RoundingParams roundingParams = new RoundingParams();
                roundingParams.setRoundAsCircle(FilterBoxListView.this.getFilterBoxViewConfigure().LIZ.LIZ);
                if (!FilterBoxListView.this.getFilterBoxViewConfigure().LIZ.LIZ) {
                    roundingParams.setCornersRadius(FilterBoxListView.this.getFilterBoxViewConfigure().LIZ.LIZIZ);
                }
                hierarchy.setRoundingParams(roundingParams);
                hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                simpleDraweeView.setHierarchy(hierarchy);
                Context context = FilterBoxListView.this.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                int iDip2Px = (int) UIUtils.dip2Px(context, FilterBoxListView.this.getFilterBoxViewConfigure().LIZ.LIZJ);
                Context context2 = FilterBoxListView.this.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                int iDip2Px2 = (int) UIUtils.dip2Px(context2, FilterBoxListView.this.getFilterBoxViewConfigure().LIZ.LIZLLL);
                ViewGroup.LayoutParams layoutParams = simpleDraweeView.getLayoutParams();
                layoutParams = layoutParams == null ? new LinearLayout.LayoutParams(iDip2Px, iDip2Px2) : layoutParams;
                layoutParams.width = iDip2Px;
                layoutParams.height = iDip2Px2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, layoutParams);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS40S0100000_2(new ALambdaS303S0300000_29(this, detailAdapter, FilterBoxListView.this, 8), 2201));
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(itemView, new ATListenerS451S0200000_29(itemView, this, 0));
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            ViewHolder viewHolder2;
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            if ((viewHolder instanceof ViewHolder) && (viewHolder2 = (ViewHolder) viewHolder) != null) {
                viewHolder2.h2(LJFF(i));
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (this.b == null) {
                Function1<? super Context, ? extends ContextWrapper> function1 = FilterBoxListView.this.getFilterBoxViewConfigure().LIZ.LJ;
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                this.b = function1.invoke(context);
            }
            ContextWrapper contextWrapper = this.b;
            Intrinsics.checkNotNull(contextWrapper);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(contextWrapper), R.layout.__res_0x7f0d0291, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.LinearLayout");
            return new ViewHolder(this, (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
    }

    @Override // com.ss.android.ugc.tools.view.widget.AbstractLoadingLayout
    public final View LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new Space(context);
    }

    @Override // com.ss.android.ugc.tools.view.widget.AbstractLoadingLayout
    public final View LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new Space(context);
    }

    public final void setFilterBoxViewConfigure(C1368910lcM value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.l = value;
        RecyclerView.Adapter adapter = this.f.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        RecyclerView.Adapter adapter2 = this.g.getAdapter();
        if (adapter2 != null) {
            adapter2.notifyDataSetChanged();
        }
    }

    @Override // com.ss.android.ugc.tools.view.widget.AbstractLoadingLayout
    public final void LIZLLL(int i) {
        int i2;
        int i3;
        int i4;
        View view = this.a;
        int i5 = 0;
        if (view != null) {
            if (i == 0) {
                i4 = 0;
            } else {
                i4 = 4;
            }
            view.setVisibility(i4);
        }
        View view2 = this.b;
        if (i == 1) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        view2.setVisibility(i2);
        View view3 = this.d;
        if (i == 2) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        view3.setVisibility(i3);
        View view4 = this.c;
        if (i != 3) {
            i5 = 8;
        }
        view4.setVisibility(i5);
    }

    public final void LJFF(EffectCategoryModel effectCategoryModel) {
        List listLIZIZ;
        RecyclerView.Adapter adapter = this.g.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.filter.view.internal.filterbox.FilterBoxListView.DetailAdapter");
        AbstractC1359480lN9 abstractC1359480lN9 = (AbstractC1359480lN9) adapter;
        if (effectCategoryModel == null) {
            abstractC1359480lN9.setData(CollectionsKt__CollectionsKt.emptyList());
            return;
        }
        List<? extends Pair<? extends EffectCategoryModel, ? extends List<C1369030lcY>>> list = this.h;
        if (list != null) {
            listLIZIZ = DataFunctionsKt.LIZIZ(effectCategoryModel, list);
        } else {
            listLIZIZ = null;
        }
        Intrinsics.checkNotNull(listLIZIZ);
        abstractC1359480lN9.setData(listLIZIZ);
    }

    @Override // com.ss.android.ugc.tools.view.widget.AbstractLoadingLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fi.v.in.filterbox.FilterBoxListView", "com_ss_android_ugc_aweme_filter_view_internal_filterbox_FilterBoxListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final EffectCategoryModel LJ(C1368830lcE filter) {
        Pair<? extends EffectCategoryModel, ? extends List<C1369030lcY>> next;
        EffectCategoryModel first;
        Intrinsics.checkNotNullParameter(filter, "filter");
        List<? extends Pair<? extends EffectCategoryModel, ? extends List<C1369030lcY>>> list = this.h;
        if (list != null) {
            Iterator<? extends Pair<? extends EffectCategoryModel, ? extends List<C1369030lcY>>> it = list.iterator();
            while (true) {
                next = null;
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
                Iterator<T> it2 = next.getSecond().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Object next2 = it2.next();
                        if (Intrinsics.areEqual(((C1369030lcY) next2).LIZ.LIZ.LIZLLL, filter.LIZ.LIZLLL)) {
                            if (next2 != null) {
                                break;
                            }
                        }
                    }
                }
            }
            Pair<? extends EffectCategoryModel, ? extends List<C1369030lcY>> pair = next;
            if (pair != null && (first = pair.getFirst()) != null) {
                return first;
            }
        }
        throw new NoSuchElementException();
    }

    public final void setCategoryMap(List<? extends Pair<? extends EffectCategoryModel, ? extends List<C1368830lcE>>> categoryMap) {
        Intrinsics.checkNotNullParameter(categoryMap, "categoryMap");
        setState(0);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(categoryMap, 10));
        Iterator<T> it = categoryMap.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            Object first = pair.getFirst();
            Iterable iterable = (Iterable) pair.getSecond();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new C1369030lcY((C1368830lcE) it2.next()));
            }
            arrayList.add(TuplesKt.to(first, arrayList2));
        }
        this.h = arrayList;
        C0BJO c0bjo = new C0BJO(this);
        this.f.setAdapter(c0bjo);
        c0bjo.submitList(DataFunctionsKt.LIZLLL(categoryMap));
        LJFF((EffectCategoryModel) CollectionsKt___CollectionsKt.firstOrNull(DataFunctionsKt.LIZLLL(categoryMap)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterBoxListView(Context context, AttributeSet attrs) throws Resources.NotFoundException {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        AttributeSet attributeSet = null;
        this.l = new C1368910lcM(null, 3);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int i = 6;
        int i2 = 0;
        StyleRecyclerView styleRecyclerView = new StyleRecyclerView(context2, attributeSet, i, i2);
        styleRecyclerView.setLayoutManager(new LinearLayoutManager(styleRecyclerView.getContext(), 1, false));
        styleRecyclerView.setAdapter(new C0BJO(this));
        Context context3 = styleRecyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        final int iDip2Px = (int) UIUtils.dip2Px(context3, 8.0f);
        styleRecyclerView.addItemDecoration(new RecyclerView.ItemDecoration(iDip2Px) { // from class: X.0BLX
            public final int a;

            {
                this.a = iDip2Px;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildAdapterPosition(view) == 0) {
                    outRect.top = this.a;
                }
            }
        });
        this.f = styleRecyclerView;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f061c25);
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0701b7);
        C0QZ3 c0qz3 = new C0QZ3();
        c0qz3.LIZIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        c0qz3.LJ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, 0);
        float f = dimensionPixelSize;
        c0qz3.LJIIIIZZ = new float[]{f, f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        styleRecyclerView.setBackground(c0qz3.LIZ());
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        StyleRecyclerView styleRecyclerView2 = new StyleRecyclerView(context4, attributeSet, i, i2);
        styleRecyclerView2.setLayoutManager(new LinearLayoutManager(styleRecyclerView2.getContext(), 1, false));
        styleRecyclerView2.setAdapter(new DetailAdapter());
        Context context5 = styleRecyclerView2.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        final int iDip2Px2 = (int) UIUtils.dip2Px(context5, 8.0f);
        styleRecyclerView2.addItemDecoration(new RecyclerView.ItemDecoration(iDip2Px2) { // from class: X.0BLX
            public final int a;

            {
                this.a = iDip2Px2;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildAdapterPosition(view) == 0) {
                    outRect.top = this.a;
                }
            }
        });
        this.g = styleRecyclerView2;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(styleRecyclerView, new LinearLayout.LayoutParams(0, -1, 1.0f));
        linearLayout.addView(styleRecyclerView2, new LinearLayout.LayoutParams(0, -1, 2.0f));
        addView(linearLayout);
        setState(1);
        this.j = C0X0R.LJ(getContext().getResources().getDrawable(R.drawable.__res_0x7f0826c7), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f061c28));
        this.k = getContext().getResources().getDrawable(R.drawable.__res_0x7f082694);
    }

    @Override // com.ss.android.ugc.tools.view.widget.AbstractLoadingLayout
    public final View LIZJ(Context context, int i, AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new DoubleColorBallAnimationLayout(context, attributeSet, i);
    }
}
