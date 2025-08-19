package com.ss.android.ugc.aweme.im.business.favoriteawemedialog;

import X.C0XH9;
import X.C1019740cXB;
import X.C1326140kVN;
import X.C1740710vI2;
import X.C2244551CmQ;
import X.InterfaceC1017920cUF;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.im.platform.aweme.profile.wrapper.AwemeListCategoryStub;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MyFavoriteAwemeFragment extends AbsFragment implements C0XH9<Aweme>, InterfaceC1512505pI, InterfaceC1017920cUF {
    public static final List<String> g = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{C1740710vI2.LIZJ().getString(R.string.__res_0x7f113f95), C1740710vI2.LIZJ().getString(R.string.__res_0x7f113f96)});
    public boolean d;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 346));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 345));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 344));

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/favoriteawemedialog/MyFavoriteAwemeFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MyFavoriteAwemeFragment";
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
        return this.d;
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        IMLog iMLog = IMLog.LIZ;
        loadMore();
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        uV().showLoadMoreLoading();
    }

    public final C1326140kVN uV() {
        return (C1326140kVN) this.f.getValue();
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        IMLog iMLog = IMLog.LIZ;
        ((C2244551CmQ) this.e.getValue()).sendRequest(4);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ((C2244551CmQ) this.e.getValue()).unBindView();
        NotificationManager.LIZ().LJJJJLI();
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = getView();
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (dmtStatusView != null) {
            dmtStatusView.showEmpty();
        }
    }

    @Override // X.C0XH9
    public final void showLoading() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = getView();
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        uV().LLLLLLZZ();
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = getView();
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (dmtStatusView != null) {
            dmtStatusView.showError();
        }
    }

    public final DmtTextView createStatusTextView(Context context, int i) {
        DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120720));
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextSecondary));
        dmtTextView.setText(i);
        return dmtTextView;
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<? extends Aweme> list, boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = getView();
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        uV().setData(list);
        this.d = z;
        if (!z) {
            uV().o = null;
            uV().LLLLLLLLLL();
        } else {
            uV().o = this;
        }
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<Aweme> list, boolean z) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadMoreResult ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog.LIZ(StringBuilderCache.release(sb));
        uV().LLLLZI(list);
        this.d = z;
        if (!z) {
            uV().o = null;
            uV().LLLLLLLLLL();
        } else {
            uV().resetLoadMoreState();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        int i2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view);
        Context context = recyclerView.getContext();
        if (PlatformAbility.LIZIZ.getPad().LJI()) {
            i = 4;
        } else {
            i = 3;
        }
        recyclerView.setLayoutManager(new GridLayoutManager(context, i));
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0kVF
            public static final int a = UnitUtils.dp2px(1.5d);

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                int i3;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view2);
                if (childAdapterPosition < 0) {
                    return;
                }
                if (PlatformAbility.LIZIZ.getPad().LJI()) {
                    i3 = 4;
                } else {
                    i3 = 3;
                }
                if ((childAdapterPosition + 1) % i3 != 0) {
                    outRect.right = a;
                }
                outRect.bottom = a;
            }
        });
        recyclerView.setAdapter(uV());
        recyclerView.addOnScrollListener(new C1019740cXB(recyclerView, this, 3));
        if (getContext() != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
            Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            DmtTextView dmtTextViewCreateStatusTextView = createStatusTextView(context2, R.string.__res_0x7f115413);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewCreateStatusTextView, new ACListenerS40S0100000_2(this, 2484));
            builderCreateDefaultBuilder.setErrorView(dmtTextViewCreateStatusTextView);
            Context context3 = getContext();
            Intrinsics.checkNotNull(context3);
            if (this.c.getValue() == AwemeListCategoryStub.FavoriteMy) {
                i2 = R.string.__res_0x7f114514;
            } else {
                i2 = R.string.__res_0x7f114518;
            }
            builderCreateDefaultBuilder.setEmptyView(createStatusTextView(context3, i2));
            View view2 = getView();
            if (view2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.uje);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (dmtStatusView != null) {
                dmtStatusView.reset();
                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            }
        }
        ((C2244551CmQ) this.e.getValue()).sendRequest(1);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1bae, viewGroup, false);
    }
}
