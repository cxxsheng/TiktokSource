package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.adapter;

import X.C1437605dD;
import X.C1748690vUu;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.CircleOptions;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.FansGroupOperationBannerConf;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.FansGroupOperationBannerInfo;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.view.FansGroupBannerRecyclerView;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.OperationBannerViewHolder;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class OperationBannerAdapter extends RecyclerView.Adapter<OperationItemViewHolder> {
    public final FansGroupBannerRecyclerView a;
    public FansGroupOperationBannerConf b;
    public final Lazy c;
    public long d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<FansGroupOperationBannerInfo> listLIZ;
        List<FansGroupOperationBannerInfo> listLIZ2;
        FansGroupOperationBannerConf fansGroupOperationBannerConf = this.b;
        if (fansGroupOperationBannerConf != null && (listLIZ2 = fansGroupOperationBannerConf.LIZ()) != null && listLIZ2.size() > 1) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        FansGroupOperationBannerConf fansGroupOperationBannerConf2 = this.b;
        if (fansGroupOperationBannerConf2 == null || (listLIZ = fansGroupOperationBannerConf2.LIZ()) == null) {
            return 0;
        }
        return listLIZ.size();
    }

    public OperationBannerAdapter(FansGroupBannerRecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.a = recyclerView;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 299));
        this.d = PageSessionHandleDelay.DEFAULT;
    }

    public static final class OperationItemViewHolder extends RecyclerView.ViewHolder {
        public final RemoteImageView a;
        public final String b;
        public final Lazy c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OperationItemViewHolder(RemoteImageView imageView, String enterFrom) {
            super(imageView);
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            this.a = imageView;
            this.b = enterFrom;
            this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 298));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        List<FansGroupOperationBannerInfo> listLIZ;
        FansGroupOperationBannerInfo fansGroupOperationBannerInfo;
        FansGroupOperationBannerConf fansGroupOperationBannerConf;
        List<FansGroupOperationBannerInfo> listLIZ2;
        OperationItemViewHolder holder = (OperationItemViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        FansGroupOperationBannerConf fansGroupOperationBannerConf2 = this.b;
        String strLIZ = null;
        if (fansGroupOperationBannerConf2 != null) {
            listLIZ = fansGroupOperationBannerConf2.LIZ();
        } else {
            listLIZ = null;
        }
        if (C1748690vUu.LIZIZ(listLIZ) && (fansGroupOperationBannerConf = this.b) != null && (listLIZ2 = fansGroupOperationBannerConf.LIZ()) != null) {
            FansGroupOperationBannerConf fansGroupOperationBannerConf3 = this.b;
            Intrinsics.checkNotNull(fansGroupOperationBannerConf3);
            List<FansGroupOperationBannerInfo> listLIZ3 = fansGroupOperationBannerConf3.LIZ();
            Intrinsics.checkNotNull(listLIZ3);
            fansGroupOperationBannerInfo = listLIZ2.get(i % listLIZ3.size());
        } else {
            fansGroupOperationBannerInfo = null;
        }
        holder.getClass();
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(holder.a);
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.cornersRadius(DuxUnitExtensionKt.LJFF(8));
        frescoLoadParams.LJJ = builderNewBuilder.build();
        if (fansGroupOperationBannerInfo != null) {
            strLIZ = fansGroupOperationBannerInfo.LIZ();
        }
        frescoLoadParams.LIZLLL = strLIZ;
        frescoLoadParams.setCallerId("cause_OperationItemViewHolder");
        ImFrescoHelper.loadFresco(frescoLoadParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS16S0200000_2(holder, fansGroupOperationBannerInfo, 708));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.__res_0x7f0d1695, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.ui.RemoteImageView");
        RemoteImageView remoteImageView = (RemoteImageView) viewInflate;
        int i2 = OperationBannerViewHolder.l;
        Intrinsics.checkNotNull(context);
        Rect rectLIZ = C1437605dD.LIZ(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, new ViewGroup.LayoutParams(rectLIZ.width(), rectLIZ.height()));
        return new OperationItemViewHolder(remoteImageView, this.a.getEnterFrom());
    }
}
