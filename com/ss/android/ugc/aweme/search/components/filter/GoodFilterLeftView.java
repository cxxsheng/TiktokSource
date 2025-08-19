package com.ss.android.ugc.aweme.search.components.filter;

import X.AbstractC880060YXp;
import X.AbstractViewOnClickListenerC1187620gtx;
import X.C083K;
import X.C0XNL;
import X.C1098090eZY;
import X.C1187020gsz;
import X.C1187770guC;
import X.C2289408rJ;
import X.C616400Nzn;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.search.filter.good.GoodFilterLeftSubView;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class GoodFilterLeftView extends FrameLayout {
    public final GoodFilterLeftView$adapter$1 a;
    public View b;
    public RecyclerView c;
    public View d;
    public FilterViewModel e;
    public C616400Nzn f;

    public final void setVisible(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        setVisibility(i);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com7.fi.GoodFilterLeftView", "com_ss_android_ugc_aweme_search_components_filter_GoodFilterLeftView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(Fragment fragment) {
        NextLiveData<C083K> nextLiveData;
        NextLiveData<C1098090eZY> nextLiveData2;
        NextLiveData<List<RenderItem>> nextLiveData3;
        if (fragment != null) {
            this.e = C1187770guC.LIZIZ(fragment);
            setAdapter(this.a);
            FilterViewModel filterViewModel = this.e;
            if (filterViewModel != null && (nextLiveData3 = filterViewModel.H) != null) {
                nextLiveData3.observe(fragment, new C2289408rJ(new ALambdaS910S0100000_26(this, 519)));
            }
            FilterViewModel filterViewModel2 = this.e;
            if (filterViewModel2 != null && (nextLiveData2 = filterViewModel2.I) != null) {
                nextLiveData2.observe(fragment, new C2289408rJ(new ALambdaS910S0100000_26(this, 520)));
            }
            FilterViewModel filterViewModel3 = this.e;
            if (filterViewModel3 != null && (nextLiveData = filterViewModel3.f12088J) != null) {
                nextLiveData.observe(fragment, new C2289408rJ(new ALambdaS888S0100000_4(this, 674)));
            }
        }
    }

    public final void setAdapter(AbstractC880060YXp<RenderItem> abstractC880060YXp) {
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, new ConstraintLayout.LayoutParams(-1, -2));
        }
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(abstractC880060YXp);
        }
        RecyclerView recyclerView3 = this.c;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(new GridLayoutManager(getContext(), 1));
        }
        RecyclerView recyclerView4 = this.c;
        if (recyclerView4 != null) {
            recyclerView4.setItemAnimator(null);
        }
        C616400Nzn c616400Nzn = new C616400Nzn(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 132, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        this.f = c616400Nzn;
        RecyclerView recyclerView5 = this.c;
        if (recyclerView5 != null) {
            recyclerView5.addItemDecoration(c616400Nzn);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.search.components.filter.GoodFilterLeftView$adapter$1] */
    public GoodFilterLeftView(Context context, AttributeSet attributeSet) {
        RecyclerView recyclerView;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new AbstractC880060YXp<RenderItem>() { // from class: com.ss.android.ugc.aweme.search.components.filter.GoodFilterLeftView$adapter$1
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                FrameLayout.LayoutParams layoutParams;
                Intrinsics.checkNotNullParameter(parent, "parent");
                final GoodFilterLeftSubView goodFilterLeftSubViewLIZ = GoodFilterLeftSubView.Companion.LIZ(parent);
                View view = goodFilterLeftSubViewLIZ.a;
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                layoutParams2.width = -1;
                layoutParams2.height = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
                LinearLayout linearLayout = goodFilterLeftSubViewLIZ.g;
                if (linearLayout != null) {
                    ViewGroup.LayoutParams layoutParams3 = linearLayout.getLayoutParams();
                    FrameLayout.LayoutParams layoutParams4 = null;
                    if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams3) != null) {
                        layoutParams.gravity = 16;
                        layoutParams4 = layoutParams;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams4);
                }
                LinearLayout linearLayout2 = goodFilterLeftSubViewLIZ.g;
                if (linearLayout2 != null) {
                    float f = 16;
                    linearLayout2.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                goodFilterLeftSubViewLIZ.c = true;
                goodFilterLeftSubViewLIZ.o = new ALambdaS857S0100000_26(goodFilterLeftSubViewLIZ, 870);
                return new C1187020gsz(goodFilterLeftSubViewLIZ) { // from class: X.0gtD
                };
            }

            @Override // X.AbstractC880060YXp
            public final void LLLLIL(Object obj, RecyclerView.ViewHolder holder, int i) {
                C1187020gsz c1187020gsz;
                AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtx;
                Long minInterval;
                RenderItem renderItem = (RenderItem) obj;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (renderItem != null && this.b.e != null) {
                    RenderItem.FilterLogParams filterLogParams = renderItem.getFilterLogParams();
                    Long maxInterval = null;
                    if (filterLogParams != null) {
                        filterLogParams.LJIIJJI(renderItem.getText());
                        filterLogParams.LJIIL(renderItem.getDataId());
                        filterLogParams.setFilterOptionType(renderItem.getComponentType());
                        filterLogParams.LJIJ(String.valueOf(i));
                        BusinessItem businessItem = renderItem.getBusinessItem();
                        if (businessItem != null) {
                            minInterval = businessItem.getMinInterval();
                        } else {
                            minInterval = null;
                        }
                        filterLogParams.LJIIZILJ(minInterval);
                        BusinessItem businessItem2 = renderItem.getBusinessItem();
                        if (businessItem2 != null) {
                            maxInterval = businessItem2.getMaxInterval();
                        }
                        filterLogParams.LJIILLIIL(maxInterval);
                    }
                    if ((holder instanceof C1187020gsz) && (c1187020gsz = (C1187020gsz) holder) != null && (abstractViewOnClickListenerC1187620gtx = c1187020gsz.a) != null) {
                        FilterViewModel viewModel = this.b.e;
                        Intrinsics.checkNotNull(viewModel);
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        abstractViewOnClickListenerC1187620gtx.LJIILJJIL(i);
                        abstractViewOnClickListenerC1187620gtx.LJIJI(viewModel, renderItem);
                    }
                }
            }
        };
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2f8e, this);
        this.b = viewInflate;
        if (viewInflate != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iow);
        } else {
            recyclerView = null;
        }
        this.c = recyclerView;
        View view = this.b;
        this.d = view != null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tg0) : null;
    }
}
