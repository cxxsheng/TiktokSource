package com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.framework;

import X.C390130FBg;
import X.C394760FTb;
import X.C394840FTj;
import X.C394860FTl;
import X.C394870FTm;
import Y.ACListenerS9S0300000_8;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.ServiceAccount;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.Subcategory;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.view.CommonSubscribeSubcategoryChannelView;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.viewmodel.CommonSubscribeManageDetailViewModel;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.ALambdaS231S0300000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class CommonSubscribeSubcategoryAdapter extends RecyclerView.Adapter<C394860FTl> {
    public final List<Subcategory> a;
    public final CommonSubscribeManageDetailViewModel b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public final void LLLLIL(C394840FTj c394840FTj) {
        ServiceAccount value = this.b.Yk1().getValue();
        LLLLJI(c394840FTj.LIZ, c394840FTj.LIZIZ);
        this.b.Zk1(new C390130FBg(null, null, value.getId(), c394840FTj.LIZJ, 6));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1547, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C394860FTl(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public CommonSubscribeSubcategoryAdapter(List<Subcategory> data, CommonSubscribeManageDetailViewModel viewModel) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = data;
        this.b = viewModel;
        WeakReference<FragmentActivity> weakReference = viewModel.a;
        if (weakReference != null && (fragmentActivity = weakReference.get()) != null) {
            ((LiveData) viewModel.f10363m.getValue()).observe(fragmentActivity, new C394870FTm(new ALambdaS892S0100000_8(this, 166)));
        }
    }

    public static void LLLLJI(C394860FTl c394860FTl, Subcategory subcategory) {
        String str;
        if (!subcategory.getUnSubCanSet()) {
            DuxTextView duxTextView = c394860FTl.c;
            if (duxTextView != null) {
                ViewExtensionsKt.makeGone(duxTextView);
            }
            DuxImageView duxImageView = c394860FTl.d;
            if (duxImageView != null) {
                ViewExtensionsKt.makeGone(duxImageView);
            }
            CommonSubscribeSubcategoryChannelView commonSubscribeSubcategoryChannelView = c394860FTl.f;
            if (commonSubscribeSubcategoryChannelView != null) {
                ViewExtensionsKt.makeGone(commonSubscribeSubcategoryChannelView);
                return;
            }
            return;
        }
        DuxTextView duxTextView2 = c394860FTl.c;
        if (duxTextView2 != null) {
            if (C394760FTb.LIZJ(subcategory)) {
                str = "接收";
            } else {
                str = "不接收";
            }
            duxTextView2.setText(str);
        }
        CommonSubscribeSubcategoryChannelView commonSubscribeSubcategoryChannelView2 = c394860FTl.f;
        if (commonSubscribeSubcategoryChannelView2 != null) {
            commonSubscribeSubcategoryChannelView2.L1(subcategory, true);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C394860FTl holder = (C394860FTl) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Subcategory subcategory = this.a.get(i);
        if (i + 1 == getItemCount()) {
            View view = holder.e;
            if (view != null) {
                view.setVisibility(8);
            }
        } else {
            View view2 = holder.e;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        }
        DuxTextView duxTextView = holder.b;
        if (duxTextView != null) {
            duxTextView.setText(subcategory.getName());
        }
        if (subcategory.getUnSubCanSet()) {
            View view3 = holder.a;
            if (view3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS9S0300000_8(this, holder, subcategory, 0));
            }
            CommonSubscribeSubcategoryChannelView commonSubscribeSubcategoryChannelView = holder.f;
            if (commonSubscribeSubcategoryChannelView != null) {
                commonSubscribeSubcategoryChannelView.H1(subcategory, "common_subscribe_manage_detail", true, new ALambdaS231S0300000_8(this, holder, subcategory, 17));
            }
        }
        LLLLJI(holder, subcategory);
    }
}
