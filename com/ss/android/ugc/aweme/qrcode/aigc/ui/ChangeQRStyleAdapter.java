package com.ss.android.ugc.aweme.qrcode.aigc.ui;

import X.C0LXZ;
import X.C511530Jv2;
import X.C548690LXc;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM;
import com.ss.android.ugc.aweme.qrcode.aigc.vm.ManageBtnState;
import com.ss.android.ugc.aweme.qrcode.data.QRStyleItemBean;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ChangeQRStyleAdapter extends BaseAdapter<QRStyleItemBean> {
    public final C548690LXc x;
    public Function1<? super QRStyleItemBean, Unit> y;

    public ChangeQRStyleAdapter(C548690LXc config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.x = config;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        int i2;
        List listEmptyList = this.mItems;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        QRStyleItemBean qRStyleItemBean = (QRStyleItemBean) CollectionsKt___CollectionsKt.getOrNull(listEmptyList, i);
        if (qRStyleItemBean != null && qRStyleItemBean.isCreateCell()) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        return i2 ^ 1;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        QRStyleItemView qRStyleItemView;
        Intrinsics.checkNotNullParameter(holder, "holder");
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        List listEmptyList = this.mItems;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        QRStyleItemBean qRStyleItemBean = (QRStyleItemBean) CollectionsKt___CollectionsKt.getOrNull(listEmptyList, i);
        if (qRStyleItemBean != null && (itemView instanceof QRStyleItemView) && (qRStyleItemView = (QRStyleItemView) itemView) != null) {
            qRStyleItemView.LIZIZ(qRStyleItemBean, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.ss.android.ugc.aweme.qrcode.aigc.ui.QRStyleItemView] */
    /* JADX WARN: Type inference failed for: r4v3, types: [android.view.View] */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        ChangeQRStyleFragmentVM vm;
        MutableLiveData<ManageBtnState> mutableLiveData;
        final C0LXZ view;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        if (i != 0) {
            if (i != 1) {
                view = new View(context);
            } else {
                Intrinsics.checkNotNull(context);
                ?? qRStyleItemView = new QRStyleItemView(context);
                qRStyleItemView.LIZ(this.x);
                qRStyleItemView.setOnClickEvent(new ALambdaS897S0100000_13(this, 614));
                view = qRStyleItemView;
            }
        } else {
            Intrinsics.checkNotNull(context);
            C0LXZ c0lxz = new C0LXZ(context);
            C548690LXc config = this.x;
            Intrinsics.checkNotNullParameter(config, "config");
            c0lxz.c = config;
            boolean z = c0lxz.d;
            view = c0lxz;
            if (!z) {
                LifecycleOwner lifecycleOwner = config.LIZ;
                if (lifecycleOwner != null && (vm = c0lxz.getVm()) != null && (mutableLiveData = vm.e) != null) {
                    mutableLiveData.observe(lifecycleOwner, new C511530Jv2(new ALambdaS897S0100000_13(c0lxz, 623)));
                }
                c0lxz.d = true;
                view = c0lxz;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, -2));
        return new RecyclerView.ViewHolder(view) { // from class: X.0LXa
        };
    }
}
