package com.ss.android.ugc.aweme.trends.viewholder;

import X.C0G0D;
import X.C1075010dyK;
import X.C1078580e45;
import X.C1332470kfa;
import X.C1332480kfb;
import X.C1334860kjR;
import X.C1334880kjT;
import X.C1334890kjU;
import X.C1334900kjV;
import Y.ASListenerS18S0100000_28;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.trends.ab.TrendsDetailAndInflaterSwitch;
import com.ss.android.ugc.aweme.trends.network.TrendsDetail;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailViewModel;
import com.ss.ugc.aweme.TrendsInfo;
import com.ss.ugc.aweme.TrendsMaterial;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes22.dex */
public final class TrendsDetailMaterialsScrollViewHolder extends TrendsDetailBaseViewHolder<C1334890kjU> {
    public final OwnerViewModelLazy i;
    public final RecyclerView j;
    public C1332470kfa k;

    public final TrendsInfo l2() {
        List<TrendsInfo> trendsInfos;
        TrendsDetail value = ((TrendsDetailViewModel) this.i.getValue()).b.getValue();
        if (value != null && (trendsInfos = value.getTrendsInfos()) != null) {
            return (TrendsInfo) CollectionsKt___CollectionsKt.firstOrNull((List) trendsInfos);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0kfa] */
    @Override // com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailBaseViewHolder, X.AbstractC1078560e43
    public final void i2() {
        ViewParent parent;
        List<TrendsMaterial> list;
        C1334900kjV c1334900kjV;
        List<TrendsMaterial> materialList;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.i2();
        C1334890kjU c1334890kjU = (C1334890kjU) this.g;
        if (c1334890kjU == null) {
            return;
        }
        int i = C1334880kjT.LIZ[c1334890kjU.LIZ.ordinal()];
        Integer numValueOf = null;
        ViewParent parent2 = null;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    C1332470kfa c1332470kfa = this.k;
                    if (c1332470kfa != null) {
                        parent2 = c1332470kfa.getParent();
                    }
                    if ((parent2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent2) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, this.k);
                    }
                    ViewExtensionsKt.makeGone(this.j);
                    View view = this.itemView;
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
                    ViewExtensionsKt.makeGone(view);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            View view2 = this.itemView;
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewExtensionsKt.LJIIIIZZ(view2);
            ViewExtensionsKt.LJIIIIZZ(this.j);
            C1332470kfa c1332470kfa2 = this.k;
            if (c1332470kfa2 != null) {
                parent = c1332470kfa2.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.k);
            }
            TrendsInfo trendsInfoL2 = l2();
            if (trendsInfoL2 != null) {
                list = trendsInfoL2.trendsMaterials;
            } else {
                list = null;
            }
            RecyclerView.Adapter adapter = this.j.getAdapter();
            if (!(adapter instanceof C1334900kjV) || (c1334900kjV = (C1334900kjV) adapter) == null) {
                return;
            }
            if (list == null) {
                materialList = CollectionsKt__CollectionsKt.emptyList();
            } else {
                materialList = list;
            }
            Intrinsics.checkNotNullParameter(materialList, "materialList");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(materialList, 10));
            Iterator<T> it = materialList.iterator();
            while (it.hasNext()) {
                arrayList.add(new C1334860kjR((TrendsMaterial) it.next()));
            }
            c1334900kjV.b = arrayList;
            if (list != null) {
                numValueOf = Integer.valueOf(list.size());
            }
            c1334900kjV.notifyItemRangeChanged(0, C0G0D.LJI(numValueOf));
            return;
        }
        View view3 = this.itemView;
        Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type android.view.ViewGroup");
        if (((ViewGroup) view3).getChildCount() > 1) {
            return;
        }
        C1332470kfa c1332470kfa3 = this.k;
        if (c1332470kfa3 != null && c1332470kfa3.getParent() != null) {
            return;
        }
        if (this.k == null) {
            final Context context = getContext();
            View view4 = this.itemView;
            Intrinsics.checkNotNull(view4, "null cannot be cast to non-null type android.view.ViewGroup");
            final ViewGroup viewGroup3 = (ViewGroup) view4;
            this.k = new FrameLayout(context, viewGroup3) { // from class: X.0kfa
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tre.ui.TrendsDetailMaterialShimmerLoadingView", "com_ss_android_ugc_aweme_trends_ui_TrendsDetailMaterialShimmerLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                    super(context);
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(viewGroup3, "rootView");
                    LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
                    if (C1332480kfb.LIZ.LIZLLL()) {
                        if (TrendsDetailAndInflaterSwitch.LIZ()) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d1e99, viewGroup3, false, -1);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d1e99, viewGroup3, false);
                        }
                    } else if (TrendsDetailAndInflaterSwitch.LIZ()) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d1e9a, viewGroup3, false, -1);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d1e9a, viewGroup3, false);
                    }
                    addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    C1383805Mz c1383805Mz = new C1383805Mz(context);
                    c1383805Mz.setShimmerColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0603c4));
                    addView(c1383805Mz, new FrameLayout.LayoutParams(-1, -1));
                }
            };
        }
        View view5 = this.itemView;
        Intrinsics.checkNotNull(view5, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) view5).addView(this.k);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrendsDetailMaterialsScrollViewHolder(View itemView, C1075010dyK<TrendsDetailActivityPageData> vhContext) {
        super(itemView, vhContext);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(TrendsDetailViewModel.class), new ALambdaS859S0100000_28(this, 1006), null);
        C1078580e45 c1078580e45 = (C1078580e45) this.a.getValue();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = c1078580e45.LIZIZ.get(R.id._068_res_0x7f0ab0b0);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1078580e45.LIZ, R.id._068_res_0x7f0ab0b0) : viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        c1078580e45.LIZIZ.put(R.id._068_res_0x7f0ab0b0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.j = recyclerView;
            recyclerView.setAdapter(new C1334900kjV(vhContext));
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()) { // from class: com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailMaterialsScrollViewHolder.1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollHorizontally() {
                    Integer numValueOf;
                    if (super.canScrollHorizontally()) {
                        RecyclerView.Adapter adapter = TrendsDetailMaterialsScrollViewHolder.this.j.getAdapter();
                        if (adapter != null) {
                            numValueOf = Integer.valueOf(adapter.getItemCount());
                        } else {
                            numValueOf = null;
                        }
                        if (C0G0D.LJI(numValueOf) > 1) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
            });
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0kjQ
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) throws Resources.NotFoundException {
                    int iRoundToInt;
                    Integer numValueOf;
                    float dimension;
                    int iRoundToInt2;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (parent.getChildLayoutPosition(view) == 0) {
                        if (!C1332480kfb.LIZ.LIZLLL() && C1334870kjS.LIZ()) {
                            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        } else {
                            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                    } else {
                        iRoundToInt = 0;
                    }
                    RecyclerView.Adapter adapter = this.a.j.getAdapter();
                    Integer numValueOf2 = null;
                    if (adapter != null) {
                        numValueOf = Integer.valueOf(adapter.getItemCount());
                    } else {
                        numValueOf = null;
                    }
                    if (C0G0D.LJI(numValueOf) <= 1) {
                        iRoundToInt2 = 0;
                    } else {
                        if (C1332480kfb.LIZ.LIZLLL()) {
                            dimension = this.a.getContext().getResources().getDimension(R.dimen.__res_0x7f070adf);
                        } else if (C1334870kjS.LIZ()) {
                            dimension = this.a.getContext().getResources().getDimension(R.dimen.__res_0x7f070ae0);
                        } else {
                            dimension = this.a.getContext().getResources().getDimension(R.dimen.__res_0x7f070ae1);
                        }
                        iRoundToInt2 = (int) dimension;
                    }
                    int childLayoutPosition = parent.getChildLayoutPosition(view);
                    RecyclerView.Adapter adapter2 = this.a.j.getAdapter();
                    if (adapter2 != null) {
                        numValueOf2 = Integer.valueOf(adapter2.getItemCount());
                    }
                    if (childLayoutPosition == C0G0D.LJI(numValueOf2) - 1) {
                        iRoundToInt2 += MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    outRect.set(iRoundToInt, 0, iRoundToInt2, 0);
                }
            });
            if (C1332480kfb.LIZ.LIZLLL()) {
                try {
                    new PagerSnapHelper().attachToRecyclerView(recyclerView);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tre.vie.tre16", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            this.j.addOnScrollListener(new ASListenerS18S0100000_28(this, 15));
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type V of com.bytedance.ies.fluent2.util.Query.require");
    }
}
