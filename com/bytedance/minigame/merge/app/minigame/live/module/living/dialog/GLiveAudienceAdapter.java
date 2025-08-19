package com.bytedance.minigame.merge.app.minigame.live.module.living.dialog;

import X.C0XNL;
import X.C496360JRv;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.minigame.merge.app.minigame.live.module.living.GLiveDataHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.living.data.AudienceEntity;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GLiveAudienceAdapter extends RecyclerView.Adapter<AudienceItemHolder> implements View.OnClickListener {
    public final GLiveDataHelper dataHelper;
    public final OnItemClickListener listener;
    public List<AudienceEntity> mData;

    public interface OnItemClickListener {
        void onItemClick(AudienceEntity audienceEntity);
    }

    public static void com_bytedance_minigame_merge_appbase_ui_image_RoundedImageView_fork_by_sceneContext_setId(RoundedImageView roundedImageView, int i) {
        roundedImageView.setId(i);
        SceneContextHookUtil.setViewInvokePoint(roundedImageView, "com.bytedance.minigame.merge.app.minigame.live.module.living.dialog.GLiveAudienceAdapter.onCreateViewHolder()");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_minigame_merge_app_minigame_live_module_living_dialog_GLiveAudienceAdapter_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public static final class AudienceItemHolder extends RecyclerView.ViewHolder {
        public final View imgContainer;
        public final ImageView ivAvatar;
        public final ImageView ivFans;
        public final ImageView ivFocus;
        public final ImageView ivLevel;
        public final View layoutFans;
        public final TextView tvFans;
        public final TextView tvNick;
        public final TextView tvRank;
        public final TextView tvScore;

        public final View getImgContainer() {
            return this.imgContainer;
        }

        public final ImageView getIvAvatar() {
            return this.ivAvatar;
        }

        public final ImageView getIvFans() {
            return this.ivFans;
        }

        public final ImageView getIvFocus() {
            return this.ivFocus;
        }

        public final ImageView getIvLevel() {
            return this.ivLevel;
        }

        public final View getLayoutFans() {
            return this.layoutFans;
        }

        public final TextView getTvFans() {
            return this.tvFans;
        }

        public final TextView getTvNick() {
            return this.tvNick;
        }

        public final TextView getTvRank() {
            return this.tvRank;
        }

        public final TextView getTvScore() {
            return this.tvScore;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AudienceItemHolder(LinearLayout itemView, View.OnClickListener listener) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.tvRank = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qzm);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qzi);
            this.imgContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.ivAvatar = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qze);
            this.ivFocus = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qzh);
            this.tvNick = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qzl);
            this.ivLevel = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qzj);
            this.layoutFans = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qzt);
            this.ivFans = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qzu);
            this.tvFans = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qzv);
            this.tvScore = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qzn);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, listener);
        }
    }

    public final GLiveDataHelper getDataHelper() {
        return this.dataHelper;
    }

    public final OnItemClickListener getListener() {
        return this.listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mData.size();
    }

    public final void setData(List<AudienceEntity> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.mData = data;
        notifyDataSetChanged();
    }

    public void com_bytedance_minigame_merge_app_minigame_live_module_living_dialog_GLiveAudienceAdapter__onClick$___twin___(View view) {
        Object tag;
        if (view != null) {
            tag = view.getTag(R.id.qzm);
        } else {
            tag = null;
        }
        if (tag instanceof Integer) {
            this.listener.onItemClick(this.mData.get(((Number) tag).intValue()));
        }
    }

    public GLiveAudienceAdapter(GLiveDataHelper dataHelper, OnItemClickListener listener) {
        Intrinsics.checkNotNullParameter(dataHelper, "dataHelper");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.dataHelper = dataHelper;
        this.listener = listener;
        this.mData = new ArrayList();
    }

    public static void com_bytedance_minigame_merge_app_minigame_live_module_living_dialog_GLiveAudienceAdapter_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(GLiveAudienceAdapter gLiveAudienceAdapter, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_minigame_merge_app_minigame_live_module_living_dialog_GLiveAudienceAdapter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(gLiveAudienceAdapter, view);
        } else {
            OperateMonitor.onClick(view, gLiveAudienceAdapter.getClass().getName());
            com_bytedance_minigame_merge_app_minigame_live_module_living_dialog_GLiveAudienceAdapter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(gLiveAudienceAdapter, view);
        }
    }

    public static void com_bytedance_minigame_merge_app_minigame_live_module_living_dialog_GLiveAudienceAdapter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(GLiveAudienceAdapter gLiveAudienceAdapter, View view) {
        String simpleName;
        gLiveAudienceAdapter.com_bytedance_minigame_merge_app_minigame_live_module_living_dialog_GLiveAudienceAdapter__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(gLiveAudienceAdapter.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.mod.liv114.di.GLiveAudienceAdapter", "com_bytedance_minigame_merge_app_minigame_live_module_living_dialog_GLiveAudienceAdapter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public AudienceItemHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2569, parent, false);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qzi);
        RoundedImageView roundedImageView = new RoundedImageView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext());
        roundedImageView.setIsOval(true);
        com_bytedance_minigame_merge_appbase_ui_image_RoundedImageView_fork_by_sceneContext_setId(roundedImageView, R.id.qze);
        parent.getContext();
        int iLIZIZ = (int) C496360JRv.LIZIZ(40.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iLIZIZ, iLIZIZ);
        layoutParams.gravity = 48;
        viewGroup.addView(roundedImageView, 0, layoutParams);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        return new AudienceItemHolder((LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(AudienceItemHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.getImgContainer().setTag(R.id.qzm, Integer.valueOf(i));
        holder.getTvRank().setText(String.valueOf(this.mData.get(i).getRank()));
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    holder.getTvRank().setTextColor(1461065763);
                } else {
                    holder.getTvRank().setTextColor(-807168);
                }
            } else {
                holder.getTvRank().setTextColor(-39356);
            }
        } else {
            holder.getTvRank().setTextColor(-54987);
        }
        if (!this.dataHelper.isFollowed(this.mData.get(i))) {
            holder.getIvFocus().setImageResource(R.drawable.__res_0x7f0847d3);
        } else {
            holder.getIvFocus().setImageResource(R.drawable.__res_0x7f0847d2);
        }
        String avatar = this.mData.get(i).getAvatar();
        if (!TextUtils.isEmpty(avatar)) {
            BdpImageService bdpImageService = (BdpImageService) BdpManager.getInst().getService(BdpImageService.class);
            Context context = holder.getIvAvatar().getContext();
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(avatar);
            bdpLoadImageOptions.into(holder.getIvAvatar());
            bdpImageService.loadImage(context, bdpLoadImageOptions);
        }
        holder.getTvNick().setText(this.mData.get(i).getNick());
        String levelImage = this.mData.get(i).getLevelImage();
        if (!TextUtils.isEmpty(levelImage)) {
            holder.getIvLevel().setVisibility(0);
            BdpImageService bdpImageService2 = (BdpImageService) BdpManager.getInst().getService(BdpImageService.class);
            Context context2 = holder.getIvLevel().getContext();
            BdpLoadImageOptions bdpLoadImageOptions2 = new BdpLoadImageOptions(levelImage);
            bdpLoadImageOptions2.into(holder.getIvLevel());
            bdpImageService2.loadImage(context2, bdpLoadImageOptions2);
        } else {
            holder.getIvLevel().setVisibility(8);
        }
        String fansImg = this.mData.get(i).getFansImg();
        if (!TextUtils.isEmpty(fansImg)) {
            holder.getLayoutFans().setVisibility(0);
            BdpImageService bdpImageService3 = (BdpImageService) BdpManager.getInst().getService(BdpImageService.class);
            Context context3 = holder.getIvFans().getContext();
            BdpLoadImageOptions bdpLoadImageOptions3 = new BdpLoadImageOptions(fansImg);
            bdpLoadImageOptions3.into(holder.getIvFans());
            bdpImageService3.loadImage(context3, bdpLoadImageOptions3);
            holder.getTvFans().setText(this.mData.get(i).getFansClub());
        } else {
            holder.getLayoutFans().setVisibility(8);
        }
        holder.getTvScore().setText(this.mData.get(i).getScore());
    }
}
