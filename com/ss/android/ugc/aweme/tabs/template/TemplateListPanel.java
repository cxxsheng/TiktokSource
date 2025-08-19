package com.ss.android.ugc.aweme.tabs.template;

import X.C0XH9;
import X.C1324750kT8;
import X.C1324760kT9;
import X.C1326330kVg;
import X.InterfaceC1512505pI;
import Y.AObjectS165S0100000_28;
import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.Display;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import com.ss.android.ugc.aweme.tabs.template.TemplateListPanel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TemplateListPanel implements C0XH9<MaterialStruct> {
    public final boolean a;
    public String b;
    public String c;
    public final C1324750kT8 d;
    public final LifecycleOwner e;
    public View f;
    public RecyclerView g;
    public DmtStatusView h;
    public SwipeRefreshLayout.OnRefreshListener i;
    public InterfaceC1512505pI j;
    public C1324760kT9 k;
    public final AObjectS165S0100000_28 l;

    /* renamed from: m, reason: collision with root package name */
    public int f12885m;
    public final Lazy n;

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<MaterialStruct> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        LIZIZ().showLoadMoreLoading();
    }

    @Override // X.C0XH9
    public final void showLoading() {
        DmtStatusView dmtStatusView = this.h;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
    }

    public final C1326330kVg LIZIZ() {
        return (C1326330kVg) this.n.getValue();
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        DmtStatusView dmtStatusView = this.h;
        if (dmtStatusView != null) {
            dmtStatusView.setStatus(1);
        }
    }

    public final String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateListPanel mIsMe: ");
        sb.append(this.a);
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        DmtStatusView dmtStatusView = this.h;
        if (dmtStatusView != null) {
            dmtStatusView.setStatus(2);
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        DmtStatusView dmtStatusView;
        Collection collection = LIZIZ().mItems;
        if ((collection == null || collection.isEmpty()) && (dmtStatusView = this.h) != null) {
            dmtStatusView.setStatus(2);
        }
    }

    public static DmtTextView LIZ(int i, Context context) {
        DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120720));
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextSecondary));
        dmtTextView.setText(i);
        return dmtTextView;
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<MaterialStruct> list, boolean z) {
        if (list == null) {
            return;
        }
        LIZIZ().resetLoadMoreState();
        if (!z) {
            LIZIZ().z = null;
            LIZIZ().LLLLLLLLLL();
        } else {
            LIZIZ().z = new InterfaceC1512505pI() { // from class: X.0kVi
                @Override // X.InterfaceC1512505pI
                public final void loadMore() {
                    TemplateListPanel templateListPanel = this.a;
                    templateListPanel.d.LJJJJZI(templateListPanel.b, templateListPanel.c);
                }
            };
        }
        LIZIZ().LLLLZI(list);
    }

    public final boolean LIZLLL(RecyclerView listView, int i) {
        int screenHeight;
        Intrinsics.checkNotNullParameter(listView, "listView");
        RecyclerView.LayoutManager layoutManager = listView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager);
        View viewFindViewByPosition = layoutManager.findViewByPosition(i);
        if (viewFindViewByPosition == null) {
            return true;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewFindViewByPosition, iArr);
        Context context = listView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        if (activity != null) {
            Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            screenHeight = displayMetrics.heightPixels;
        } else {
            screenHeight = UIUtils.getScreenHeight(AppContextManager.INSTANCE.getApplicationContext());
        }
        int i2 = screenHeight - iArr[1];
        if (viewFindViewByPosition.getHeight() <= 0 || (i2 * 1.0f) / viewFindViewByPosition.getHeight() <= 0.4f) {
            return true;
        }
        return false;
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<MaterialStruct> list, boolean z) {
        ArrayList arrayList;
        RecyclerView.Adapter adapter;
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        DmtStatusView dmtStatusView = this.h;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        DmtStatusView dmtStatusView2 = this.h;
        if (dmtStatusView2 != null) {
            dmtStatusView2.setLoadSucceed();
        }
        RecyclerView recyclerView = this.g;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        LIZIZ().resetLoadMoreState();
        RecyclerView.LayoutManager layoutManager = null;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (((MaterialStruct) obj).LJIILIIL() != null) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        LIZIZ().setData(arrayList);
        if (!z) {
            LIZIZ().z = null;
            LIZIZ().LLLLLLLLLL();
        } else {
            LIZIZ().z = new InterfaceC1512505pI() { // from class: X.0kVl
                @Override // X.InterfaceC1512505pI
                public final void loadMore() {
                    TemplateListPanel templateListPanel = this.a;
                    templateListPanel.d.LJJJJZI(templateListPanel.b, templateListPanel.c);
                }
            };
        }
        RecyclerView recyclerView2 = this.g;
        if (recyclerView2 != null) {
            adapter = recyclerView2.getAdapter();
        } else {
            adapter = null;
        }
        if (Intrinsics.areEqual(adapter, LIZIZ())) {
            RecyclerView recyclerView3 = this.g;
            if (recyclerView3 != null) {
                layoutManager = recyclerView3.getLayoutManager();
            }
            if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null) {
                staggeredGridLayoutManager.scrollToPositionWithOffset(0, 0);
            }
        }
    }

    public TemplateListPanel(boolean z, String str, String str2, C1324750kT8 materialListPresenter, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(materialListPresenter, "materialListPresenter");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = z;
        this.b = str;
        this.c = str2;
        this.d = materialListPresenter;
        this.e = lifecycleOwner;
        this.l = new AObjectS165S0100000_28(this, 104);
        this.f12885m = -1;
        this.n = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 655));
    }
}
