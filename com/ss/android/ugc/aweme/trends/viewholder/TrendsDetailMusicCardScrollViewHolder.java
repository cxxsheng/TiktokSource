package com.ss.android.ugc.aweme.trends.viewholder;

import X.C0G0D;
import X.C1075010dyK;
import X.C1078580e45;
import X.C1334910kjW;
import X.C1334920kjX;
import X.C1334940kjZ;
import X.C1334960kjb;
import X.C1334990kje;
import X.C1335000kjf;
import X.C1335010kjg;
import Y.ASListenerS18S0100000_28;
import android.content.Context;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.trends.ab.TrendsDetailAndInflaterSwitch;
import com.ss.android.ugc.aweme.trends.network.TrendsDetail;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.presenter.TrendsDetailHeadPresenter;
import com.ss.android.ugc.aweme.trends.ui.TrendsDetailSubCardRecyclerView;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailMusicCollectViewModel;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailViewModel;
import com.ss.ugc.aweme.TrendsInfo;
import com.ss.ugc.aweme.TrendsMusicInfo;
import com.ss.ugc.aweme.UnifiedMusicGroupStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes22.dex */
public final class TrendsDetailMusicCardScrollViewHolder extends TrendsDetailBaseViewHolder<C1334960kjb> {
    public final OwnerViewModelLazy i;
    public final OwnerViewModelLazy j;
    public final TrendsDetailHeadPresenter k;
    public final C1335000kjf l;

    /* renamed from: m, reason: collision with root package name */
    public final TrendsDetailSubCardRecyclerView f13655m;
    public View n;

    public final TrendsInfo m2() {
        List<TrendsInfo> trendsInfos;
        TrendsDetail value = ((TrendsDetailViewModel) this.i.getValue()).b.getValue();
        if (value != null && (trendsInfos = value.getTrendsInfos()) != null) {
            return (TrendsInfo) CollectionsKt___CollectionsKt.firstOrNull((List) trendsInfos);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailBaseViewHolder, X.AbstractC1078560e43
    public final void i2() {
        ViewGroup viewGroup;
        super.i2();
        C1334960kjb c1334960kjb = (C1334960kjb) this.g;
        if (c1334960kjb == null) {
            return;
        }
        int i = C1334940kjZ.LIZ[c1334960kjb.LIZ.ordinal()];
        ViewParent parent = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        View view = this.n;
                        if (view != null) {
                            parent = view.getParent();
                        }
                        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.n);
                        }
                        ViewExtensionsKt.makeGone(this.f13655m);
                        View view2 = this.itemView;
                        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
                        ViewExtensionsKt.makeGone(view2);
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                l2(false);
                return;
            }
            l2(true);
            return;
        }
        View view3 = this.itemView;
        Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type android.view.ViewGroup");
        if (((ViewGroup) view3).getChildCount() > 1) {
            return;
        }
        View view4 = this.n;
        if (view4 != null && view4.getParent() != null) {
            return;
        }
        if (this.n == null) {
            boolean zLIZ = TrendsDetailAndInflaterSwitch.LIZ();
            Context context = this.itemView.getContext();
            View view5 = this.itemView;
            Intrinsics.checkNotNull(view5, "null cannot be cast to non-null type android.view.ViewGroup");
            this.n = C1334910kjW.LIZ(zLIZ, context, R.layout.__res_0x7f0d1e9b, (ViewGroup) view5);
        }
        View view6 = this.itemView;
        Intrinsics.checkNotNull(view6, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) view6).addView(this.n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l2(boolean z) {
        ViewParent parent;
        List<Music> list;
        UnifiedMusicGroupStruct unifiedMusicGroupStruct;
        Object next;
        C1334920kjX c1334920kjX;
        TrendsMusicInfo trendsMusicInfo;
        UnifiedMusicGroupStruct unifiedMusicGroupStruct2;
        ViewGroup viewGroup;
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewExtensionsKt.LJIIIIZZ(view);
        ViewExtensionsKt.LJIIIIZZ(this.f13655m);
        View view2 = this.n;
        Music music = null;
        if (view2 != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.n);
        }
        ArrayList arrayList = new ArrayList();
        if (z) {
            Aweme aweme = ((TrendsDetailActivityPageData) this.c.LIZ).getAweme();
            if (aweme == null || aweme.trendsTopMusic == null) {
                if (aweme != null) {
                    music = aweme.getMusic();
                    trendsMusicInfo = aweme.trendsTopMusic;
                    unifiedMusicGroupStruct2 = aweme.unifiedMusicGroup;
                } else {
                    trendsMusicInfo = null;
                    unifiedMusicGroupStruct2 = null;
                }
                arrayList.add(new C1335010kjg(music, trendsMusicInfo, unifiedMusicGroupStruct2));
            }
        } else {
            this.k.LIZLLL();
            TrendsInfo trendsInfoM2 = m2();
            if (trendsInfoM2 != null && (list = trendsInfoM2.trendsMusicInfo) != null) {
                for (Music music2 : list) {
                    List<UnifiedMusicGroupStruct> list2 = trendsInfoM2.trendsUnifiedMusicGroup;
                    if (list2 != null) {
                        Iterator<T> it = list2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(String.valueOf(((UnifiedMusicGroupStruct) next).musicId), music2.getMid())) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        unifiedMusicGroupStruct = (UnifiedMusicGroupStruct) next;
                    } else {
                        unifiedMusicGroupStruct = null;
                    }
                    arrayList.add(new C1335010kjg(music2, unifiedMusicGroupStruct, 2));
                }
            }
        }
        RecyclerView.Adapter adapter = this.f13655m.getAdapter();
        if ((adapter instanceof C1334920kjX) && (c1334920kjX = (C1334920kjX) adapter) != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new C1334990kje((C1335010kjg) it2.next(), z));
            }
            c1334920kjX.c = arrayList2;
            c1334920kjX.notifyItemRangeChanged(0, arrayList.size());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrendsDetailMusicCardScrollViewHolder(View itemView, C1075010dyK<TrendsDetailActivityPageData> vhContext) {
        super(itemView, vhContext);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(TrendsDetailViewModel.class), new ALambdaS859S0100000_28(this, 1008), null);
        this.j = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(TrendsDetailMusicCollectViewModel.class), new ALambdaS859S0100000_28(this, 1007), null);
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        TrendsDetailHeadPresenter trendsDetailHeadPresenter = new TrendsDetailHeadPresenter(vhContext, (FragmentActivity) context);
        this.k = trendsDetailHeadPresenter;
        C1335000kjf c1335000kjf = new C1335000kjf();
        this.l = c1335000kjf;
        C1078580e45 c1078580e45 = (C1078580e45) this.a.getValue();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = c1078580e45.LIZIZ.get(R.id._069_res_0x7f0ab0b1);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1078580e45.LIZ, R.id._069_res_0x7f0ab0b1) : viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        c1078580e45.LIZIZ.put(R.id._069_res_0x7f0ab0b1, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            TrendsDetailSubCardRecyclerView trendsDetailSubCardRecyclerView = (TrendsDetailSubCardRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.f13655m = trendsDetailSubCardRecyclerView;
            trendsDetailSubCardRecyclerView.setAdapter(new C1334920kjX(vhContext, trendsDetailHeadPresenter));
            trendsDetailSubCardRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()) { // from class: com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailMusicCardScrollViewHolder.1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollHorizontally() {
                    Integer numValueOf;
                    if (super.canScrollHorizontally()) {
                        RecyclerView.Adapter adapter = TrendsDetailMusicCardScrollViewHolder.this.f13655m.getAdapter();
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
            trendsDetailSubCardRecyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0kjd
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    int iRoundToInt;
                    Integer numValueOf;
                    int iRoundToInt2;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (parent.getChildLayoutPosition(view) == 0) {
                        iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else {
                        iRoundToInt = 0;
                    }
                    RecyclerView.Adapter adapter = this.a.f13655m.getAdapter();
                    Integer numValueOf2 = null;
                    if (adapter != null) {
                        numValueOf = Integer.valueOf(adapter.getItemCount());
                    } else {
                        numValueOf = null;
                    }
                    if (C0G0D.LJI(numValueOf) > 1) {
                        iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else {
                        iRoundToInt2 = 0;
                    }
                    if (!C1334870kjS.LIZ()) {
                        iRoundToInt -= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    int childLayoutPosition = parent.getChildLayoutPosition(view);
                    RecyclerView.Adapter adapter2 = this.a.f13655m.getAdapter();
                    if (adapter2 != null) {
                        numValueOf2 = Integer.valueOf(adapter2.getItemCount());
                    }
                    if (childLayoutPosition == C0G0D.LJI(numValueOf2) - 1) {
                        iRoundToInt2 += MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    outRect.set(iRoundToInt, 0, iRoundToInt2, 0);
                }
            });
            trendsDetailSubCardRecyclerView.addOnScrollListener(new ASListenerS18S0100000_28(this, 16));
            try {
                c1335000kjf.attachToRecyclerView(trendsDetailSubCardRecyclerView);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tre.vie.tre7", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            this.f13655m.addOnScrollListener(new ASListenerS18S0100000_28(this, 17));
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type V of com.bytedance.ies.fluent2.util.Query.require");
    }
}
