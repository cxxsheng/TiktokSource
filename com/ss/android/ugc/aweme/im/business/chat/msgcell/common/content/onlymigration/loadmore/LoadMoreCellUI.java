package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.loadmore;

import X.C05I4;
import X.InterfaceC1642406Ol;
import Y.ACListenerS41S0100000_3;
import Y.AObjectS151S0100000_13;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class LoadMoreCellUI extends AbsCellUI<LoadMoreState> {
    public DmtStatusView statusView;
    public final Lazy loadMoreStatus$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 351));
    public final Lazy loadMoreListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 350));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.hng;
    }

    private final MutableLiveData<Integer> getLoadMoreStatus() {
        return (MutableLiveData) this.loadMoreStatus$delegate.getValue();
    }

    public final InterfaceC1642406Ol getLoadMoreListener() {
        return (InterfaceC1642406Ol) this.loadMoreListener$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        MutableLiveData<Integer> loadMoreStatus = getLoadMoreStatus();
        if (loadMoreStatus != null) {
            DmtStatusView dmtStatusView = this.statusView;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView = null;
            }
            Context context = dmtStatusView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            loadMoreStatus.observe((ComponentActivity) context, new AObjectS151S0100000_13(this, 62));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.statusView = new DmtStatusView(context);
        int dimensionPixelSize = itemView.getResources().getDimensionPixelSize(R.dimen.default_list_loadmore_height);
        DmtStatusView dmtStatusView = this.statusView;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, new RecyclerView.LayoutParams(-1, dimensionPixelSize));
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4472, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewInflate;
        textView.setText(R.string.load_status_click_retry);
        textView.setGravity(17);
        DmtStatusView dmtStatusView2 = this.statusView;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView2 = null;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
        builderCreateDefaultBuilder.setErrorView(textView);
        dmtStatusView2.setBuilder(builderCreateDefaultBuilder);
        DmtStatusView dmtStatusView3 = this.statusView;
        if (dmtStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtStatusView3.getStatusView(2), new ACListenerS41S0100000_3(this, 345));
        DmtStatusView dmtStatusView4 = this.statusView;
        if (dmtStatusView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            return null;
        }
        return dmtStatusView4;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((LoadMoreState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(LoadMoreState state, int i, List<? extends Object> payloads) {
        int iIntValue;
        InterfaceC1642406Ol loadMoreListener;
        Integer value;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        DmtStatusView dmtStatusView = this.statusView;
        DmtStatusView dmtStatusView2 = null;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        MutableLiveData<Integer> loadMoreStatus = getLoadMoreStatus();
        if (loadMoreStatus != null && (value = loadMoreStatus.getValue()) != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = -1;
        }
        dmtStatusView.setStatus(iIntValue);
        DmtStatusView dmtStatusView3 = this.statusView;
        if (dmtStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            dmtStatusView2 = dmtStatusView3;
        }
        if (dmtStatusView2.isReset() && (loadMoreListener = getLoadMoreListener()) != null) {
            loadMoreListener.loadMore();
        }
    }
}
