package com.ss.android.ugc.aweme.im.format.albumchoose;

import X.C0XH9;
import X.C1019740cXB;
import X.C1373205Ix;
import X.C1711360uWh;
import X.C2244551CmQ;
import X.InterfaceC1017920cUF;
import X.InterfaceC1357105Cs;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FormatAwemeChooseFragment extends AbsFragment implements C0XH9<Aweme>, InterfaceC1512505pI, InterfaceC1017920cUF {
    public static final /* synthetic */ int j = 0;
    public View c;
    public DmtStatusView d;
    public InterfaceC1357105Cs e;
    public boolean f;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 352));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 286));

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/format/albumchoose/FormatAwemeChooseFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FormatAwemeChooseFragment";
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<Aweme> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        return this.f;
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        loadMore();
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        vV(3);
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        uV().showLoadMoreLoading();
    }

    @Override // X.C0XH9
    public final void showLoading() {
        vV(1);
    }

    public final C1373205Ix uV() {
        return (C1373205Ix) this.h.getValue();
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        ((C2244551CmQ) this.g.getValue()).sendRequest(4);
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        vV(2);
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        uV().LLLLLLZZ();
    }

    public final void vV(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        DmtStatusView dmtStatusView = this.d;
                        if (dmtStatusView != null) {
                            dmtStatusView.setVisibility(0);
                        }
                        DmtStatusView dmtStatusView2 = this.d;
                        if (dmtStatusView2 != null) {
                            dmtStatusView2.showEmpty();
                            return;
                        }
                        return;
                    }
                    return;
                }
                DmtStatusView dmtStatusView3 = this.d;
                if (dmtStatusView3 != null) {
                    dmtStatusView3.setVisibility(0);
                }
                DmtStatusView dmtStatusView4 = this.d;
                if (dmtStatusView4 == null) {
                    return;
                }
                dmtStatusView4.showError();
                return;
            }
            DmtStatusView dmtStatusView5 = this.d;
            if (dmtStatusView5 != null) {
                dmtStatusView5.setVisibility(0);
            }
            DmtStatusView dmtStatusView6 = this.d;
            if (dmtStatusView6 == null) {
                return;
            }
            dmtStatusView6.showLoading();
            return;
        }
        DmtStatusView dmtStatusView7 = this.d;
        if (dmtStatusView7 == null) {
            return;
        }
        dmtStatusView7.setVisibility(8);
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<Aweme> list, boolean z) {
        uV().LLLLZI(list);
        this.f = z;
        if (!z) {
            uV().o = null;
            uV().LLLLLLLLLL();
        } else {
            uV().resetLoadMoreState();
        }
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<Aweme> list, boolean z) {
        uV().setData(list);
        this.f = z;
        if (!z) {
            uV().o = null;
            uV().LLLLLLLLLL();
        } else {
            uV().o = this;
        }
        vV(0);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.d = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jjs);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view);
        if (recyclerView != null) {
            GridLayoutManager gridLayoutManager = new GridLayoutManager(recyclerView.getContext(), 3);
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0kC1
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    return 3;
                }
            });
            recyclerView.setLayoutManager(gridLayoutManager);
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05UX
                public static final int a = UnitUtils.dp2px(1.5d);

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view2);
                    if (childAdapterPosition < 0) {
                        return;
                    }
                    if ((childAdapterPosition + 1) % 3 != 0) {
                        outRect.right = a;
                    }
                    outRect.bottom = a;
                }
            });
            recyclerView.addOnScrollListener(new C1019740cXB(recyclerView, this, 3));
            recyclerView.setAdapter(uV());
        }
        Context context = getContext();
        if (context != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
            Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
            C1711360uWh.LIZ.getClass();
            DmtTextView dmtTextViewLIZ = C1711360uWh.LIZ(context, R.string.__res_0x7f1132e6);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewLIZ, new ACListenerS40S0100000_2(this, 2562));
            builderCreateDefaultBuilder.setErrorView(dmtTextViewLIZ);
            builderCreateDefaultBuilder.setEmptyView(C1711360uWh.LIZ(context, R.string.__res_0x7f1132e5));
            DmtStatusView dmtStatusView = this.d;
            if (dmtStatusView != null) {
                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            }
        }
        ((C2244551CmQ) this.g.getValue()).sendRequest(1);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d121a, viewGroup, false);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
