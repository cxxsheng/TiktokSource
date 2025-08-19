package com.ss.android.ugc.aweme.longervideo.landscape.split.presenter;

import X.C1373805Jd;
import X.C1373905Je;
import X.C1374305Ji;
import X.C1694890u68;
import X.C849320XDj;
import Y.AObjectS142S0100000_2;
import Y.ASListenerS0S0000000_2;
import android.content.Context;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.split.segment.CenterLinearLayoutManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes23.dex */
public final class LandscapeSplitMixTabPresenter extends QPresenter {
    public final Fragment a;
    public LandscapeFeedItem b;
    public RecyclerView c;
    public C1373805Jd d;
    public final List<C1373905Je> e;
    public final C1374305Ji f;
    public final Lazy g;

    public LandscapeSplitMixTabPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.e = new ArrayList();
        this.f = new C1374305Ji(0);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 341));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        int i;
        long j;
        RecyclerView.ItemAnimator itemAnimator;
        CenterLinearLayoutManager centerLinearLayoutManager;
        SimpleItemAnimator simpleItemAnimator;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            this.b = landscapeFeedItem;
            C1374305Ji c1374305Ji = this.f;
            c1374305Ji.LIZIZ = C1694890u68.LJI(landscapeFeedItem.getAweme());
            LandscapeFeedItem landscapeFeedItem2 = this.b;
            if (landscapeFeedItem2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                landscapeFeedItem2 = null;
            }
            c1374305Ji.LJ = C1694890u68.LJFF(landscapeFeedItem2.getAweme());
            long j2 = c1374305Ji.LIZIZ;
            if (j2 < 20) {
                i = 0;
            } else if (j2 < 50) {
                i = 10;
            } else if (j2 < 300) {
                i = 20;
            } else {
                i = 40;
            }
            c1374305Ji.LIZJ = i;
            if (i == 0) {
                c1374305Ji.LIZ = false;
            } else {
                c1374305Ji.LIZ = true;
                c1374305Ji.LIZLLL = MathKt__MathJVMKt.roundToInt(Math.ceil((j2 * 1.0d) / i));
                ((ArrayList) this.e).clear();
                List<C1373905Je> list = this.e;
                int i2 = c1374305Ji.LIZLLL;
                long j3 = 1;
                int i3 = 0;
                long j4 = 1;
                while (i3 < i2) {
                    int i4 = c1374305Ji.LIZJ;
                    long j5 = j4 + i4;
                    long j6 = c1374305Ji.LIZIZ;
                    if (j5 > j6) {
                        j = j6 + j3;
                    } else {
                        j = j5;
                    }
                    long j7 = c1374305Ji.LJ;
                    if (j4 <= j7 && j7 < j) {
                        c1374305Ji.LJFF = i3;
                    }
                    ((ArrayList) list).add(new C1373905Je(i3, j4, j, i4, c1374305Ji.LIZLLL));
                    j4 += c1374305Ji.LIZJ;
                    i3++;
                    j3 = 1;
                }
            }
            if (!this.f.LIZ) {
                ViewExtensionsKt.makeGone(getView());
                return;
            }
            ViewExtensionsKt.LJIIIIZZ(getView());
            RecyclerView recyclerView = (RecyclerView) getQuery().find(R.id.xni).viewNullable();
            this.c = recyclerView;
            if (recyclerView != null) {
                itemAnimator = recyclerView.getItemAnimator();
            } else {
                itemAnimator = null;
            }
            if ((itemAnimator instanceof DefaultItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator) != null) {
                simpleItemAnimator.setSupportsChangeAnimations(false);
            }
            RecyclerView recyclerView2 = this.c;
            if (recyclerView2 != null) {
                recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05R8
                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        if (parent.getChildAdapterPosition(view) != 0) {
                            outRect.left = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                    }
                });
            }
            RecyclerView recyclerView3 = this.c;
            if (recyclerView3 != null) {
                recyclerView3.setHasFixedSize(true);
            }
            RecyclerView recyclerView4 = this.c;
            if (recyclerView4 != null) {
                recyclerView4.clearOnScrollListeners();
            }
            RecyclerView recyclerView5 = this.c;
            if (recyclerView5 != null) {
                recyclerView5.addOnScrollListener(new ASListenerS0S0000000_2(1));
            }
            Context context = getView().getContext();
            if (context != null) {
                centerLinearLayoutManager = new CenterLinearLayoutManager(context);
            } else {
                centerLinearLayoutManager = null;
            }
            RecyclerView recyclerView6 = this.c;
            if (recyclerView6 != null) {
                recyclerView6.setLayoutManager(centerLinearLayoutManager);
            }
            C1373805Jd c1373805Jd = new C1373805Jd(this.e);
            LandscapeFeedItem landscapeFeedItem3 = this.b;
            if (landscapeFeedItem3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                landscapeFeedItem3 = null;
            }
            landscapeFeedItem3.getAweme();
            c1373805Jd.b = new Function4<Long, Long, Integer, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.LandscapeSplitMixTabPresenter$initTabView$4$1
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(Long l, Long l2, Integer num, Integer num2) {
                    long jLongValue = l.longValue();
                    l2.longValue();
                    num.intValue();
                    int iIntValue = num2.intValue();
                    ((C849320XDj) this.this$0.g.getValue()).k.setValue(Long.valueOf(jLongValue));
                    LandscapeSplitMixTabPresenter landscapeSplitMixTabPresenter = this.this$0;
                    C1373805Jd c1373805Jd2 = landscapeSplitMixTabPresenter.d;
                    if (c1373805Jd2 != null) {
                        int i5 = c1373805Jd2.c;
                        landscapeSplitMixTabPresenter.f.LJFF = iIntValue;
                        c1373805Jd2.c = iIntValue;
                        c1373805Jd2.notifyItemChanged(i5);
                        c1373805Jd2.notifyItemChanged(iIntValue);
                        RecyclerView recyclerView7 = landscapeSplitMixTabPresenter.c;
                        if (recyclerView7 != null) {
                            recyclerView7.smoothScrollToPosition(iIntValue);
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            c1373805Jd.c = this.f.LJFF;
            this.d = c1373805Jd;
            RecyclerView recyclerView7 = this.c;
            if (recyclerView7 != null) {
                recyclerView7.setAdapter(c1373805Jd);
            }
            RecyclerView recyclerView8 = this.c;
            if (recyclerView8 != null) {
                recyclerView8.smoothScrollToPosition(this.f.LJFF);
            }
            ((C849320XDj) this.g.getValue()).j.observe(getQContext().lifecycleOwner(), new AObjectS142S0100000_2(this, 87));
            ((C849320XDj) this.g.getValue()).i.observe(getQContext().lifecycleOwner(), new AObjectS142S0100000_2(this, 88));
        }
    }
}
