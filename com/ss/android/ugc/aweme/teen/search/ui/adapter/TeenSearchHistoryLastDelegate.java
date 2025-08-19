package com.ss.android.ugc.aweme.teen.search.ui.adapter;

import X.AbstractC1018040cUR;
import X.C0BKK;
import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchHistoryLast;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchHistoryManager;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class TeenSearchHistoryLastDelegate extends AbstractC1018040cUR<List<? extends Object>> {
    public final C0BKK LIZ;

    public TeenSearchHistoryLastDelegate(C0BKK c0bkk) {
        this.LIZ = c0bkk;
    }

    @Override // X.AbstractC1018040cUR
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d36ec, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new TeenSearchHistoryLastViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.LIZ);
    }

    @Override // X.AbstractC1018040cUR
    public final boolean LIZ(int i, Object obj) {
        List items = (List) obj;
        Intrinsics.checkNotNullParameter(items, "items");
        return items.get(i) instanceof TeenSearchHistoryLast;
    }

    public static final class TeenSearchHistoryLastViewHolder extends RecyclerView.ViewHolder {
        public final C0BKK a;
        public final TextView b;
        public final View c;
        public TeenSearchHistoryLast d;
        public final Lazy e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TeenSearchHistoryLastViewHolder(View itemView, C0BKK c0bkk) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.a = c0bkk;
            this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l89);
            this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.z95);
            this.e = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS537S0200000_12(itemView, this, 84));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new DebounceOnClickListener() { // from class: X.0BKQ
                {
                    super(500L);
                }

                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    DmtDialog dmtDialog;
                    Dialog dialogShowDefaultDialog;
                    TeenSearchHistoryLast teenSearchHistoryLast = this.a.d;
                    if (teenSearchHistoryLast != null) {
                        int i = C0BKP.LIZ[teenSearchHistoryLast.ordinal()];
                        if (i != 1) {
                            if (i == 2 && (dmtDialog = (DmtDialog) this.a.e.getValue()) != null && (dialogShowDefaultDialog = dmtDialog.showDefaultDialog()) != null) {
                                C05PQ.LIZ(dialogShowDefaultDialog);
                                return;
                            }
                            return;
                        }
                        C0BKK c0bkk2 = this.a.a;
                        if (c0bkk2 == null) {
                            return;
                        }
                        c0bkk2.d = TeenSearchHistoryLast.TYPE_CLEAR_ALL;
                        MutableLiveData<Pair<List<C0BKJ>, TeenSearchHistoryLast>> mutableLiveData = c0bkk2.b;
                        TeenSearchHistoryManager.LIZ.getClass();
                        mutableLiveData.setValue(TuplesKt.to(TeenSearchHistoryManager.LIZIZ(), c0bkk2.d));
                        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("action_type", "show_all");
                        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                        c1298460jmj.onEvent("search_history", mapBuilder);
                    }
                }
            });
        }
    }

    @Override // X.AbstractC1018040cUR
    public final void LIZIZ(int i, RecyclerView.ViewHolder holder, Object obj, List payloads) {
        TeenSearchHistoryLast teenSearchHistoryLast;
        TeenSearchHistoryLastViewHolder teenSearchHistoryLastViewHolder;
        List items = (List) obj;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Object obj2 = items.get(i);
        if ((obj2 instanceof TeenSearchHistoryLast) && (teenSearchHistoryLast = (TeenSearchHistoryLast) obj2) != null && (holder instanceof TeenSearchHistoryLastViewHolder) && (teenSearchHistoryLastViewHolder = (TeenSearchHistoryLastViewHolder) holder) != null) {
            teenSearchHistoryLastViewHolder.d = teenSearchHistoryLast;
            if (teenSearchHistoryLast.getStateTextRes() != 0) {
                teenSearchHistoryLastViewHolder.b.setText(teenSearchHistoryLast.getStateTextRes());
                teenSearchHistoryLastViewHolder.b.setVisibility(0);
            } else {
                teenSearchHistoryLastViewHolder.b.setVisibility(8);
            }
            if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
                teenSearchHistoryLastViewHolder.c.setVisibility(0);
            } else {
                teenSearchHistoryLastViewHolder.c.setVisibility(8);
            }
        }
    }
}
