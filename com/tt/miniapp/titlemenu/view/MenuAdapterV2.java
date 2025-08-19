package com.tt.miniapp.titlemenu.view;

import X.C0XNL;
import android.animation.AnimatorSet;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.titlemenu.BdpMenuItem;
import com.tt.miniapp.titlemenu.MenuHelper;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class MenuAdapterV2 extends RecyclerView.Adapter<MenuItemViewHolder> {
    public int maxHeight;
    public final List<BdpMenuItem<BdpAppContext>> menuItems;
    public RecyclerView recyclerView;

    public final int getMaxHeight() {
        return this.maxHeight;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.menuItems.size();
    }

    public final void setMaxHeight(int i) {
        this.maxHeight = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MenuAdapterV2(List<? extends BdpMenuItem<BdpAppContext>> menuItems) {
        Intrinsics.checkNotNullParameter(menuItems, "menuItems");
        this.menuItems = menuItems;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.recyclerView = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.recyclerView = null;
    }

    public final class MenuItemViewHolder extends RecyclerView.ViewHolder {
        public final MenuItemViewV2 menuItemView;
        public final /* synthetic */ MenuAdapterV2 this$0;

        public final void updateData(final BdpMenuItem<BdpAppContext> item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.menuItemView.setIcon(item.getIcon());
            this.menuItemView.setAlpha(item.getTransparency());
            this.menuItemView.setLabel(item.getLabel());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.menuItemView, new View.OnClickListener() { // from class: com.tt.miniapp.titlemenu.view.MenuAdapterV2$MenuItemViewHolder$updateData$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_titlemenu_view_MenuAdapterV2$MenuItemViewHolder$updateData$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_tt_miniapp_titlemenu_view_MenuAdapterV2$MenuItemViewHolder$updateData$1__onClick$___twin___(View view) {
                    Event.Builder builder = Event.builder("mp_more_selected_btn_click", item.getAppContext(), null, null);
                    builder.kv("btn_type", item.getId());
                    builder.flush();
                    item.onItemClick();
                }

                public static void com_tt_miniapp_titlemenu_view_MenuAdapterV2$MenuItemViewHolder$updateData$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(MenuAdapterV2$MenuItemViewHolder$updateData$1 menuAdapterV2$MenuItemViewHolder$updateData$1, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_titlemenu_view_MenuAdapterV2$MenuItemViewHolder$updateData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(menuAdapterV2$MenuItemViewHolder$updateData$1, view);
                    } else {
                        OperateMonitor.onClick(view, menuAdapterV2$MenuItemViewHolder$updateData$1.getClass().getName());
                        com_tt_miniapp_titlemenu_view_MenuAdapterV2$MenuItemViewHolder$updateData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(menuAdapterV2$MenuItemViewHolder$updateData$1, view);
                    }
                }

                public static void com_tt_miniapp_titlemenu_view_MenuAdapterV2$MenuItemViewHolder$updateData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(MenuAdapterV2$MenuItemViewHolder$updateData$1 menuAdapterV2$MenuItemViewHolder$updateData$1, View view) {
                    String simpleName;
                    menuAdapterV2$MenuItemViewHolder$updateData$1.com_tt_miniapp_titlemenu_view_MenuAdapterV2$MenuItemViewHolder$updateData$1__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(menuAdapterV2$MenuItemViewHolder$updateData$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.tt.m.tit2.v.MenuAdapterV2$MenuItemViewHolder$updateData$1", "com_tt_miniapp_titlemenu_view_MenuAdapterV2$MenuItemViewHolder$updateData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MenuItemViewHolder(MenuAdapterV2 menuAdapterV2, MenuItemViewV2 menuItemView) {
            super(menuItemView);
            Intrinsics.checkNotNullParameter(menuItemView, "menuItemView");
            this.this$0 = menuAdapterV2;
            this.menuItemView = menuItemView;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(final MenuItemViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.updateData(this.menuItems.get(i));
        TimonTransmit.android_view_View_post(holder.itemView, new Runnable() { // from class: com.tt.miniapp.titlemenu.view.MenuAdapterV2.onBindViewHolder.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                holder.itemView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                int measuredHeight = holder.itemView.getMeasuredHeight();
                if (measuredHeight > this.getMaxHeight()) {
                    this.setMaxHeight(measuredHeight);
                    RecyclerView recyclerView = this.recyclerView;
                    if (recyclerView != null) {
                        MenuItemViewHolder menuItemViewHolder = holder;
                        AnimatorSet animatorSet = new AnimatorSet();
                        MenuHelper menuHelper = MenuHelper.INSTANCE;
                        View view = menuItemViewHolder.itemView;
                        Intrinsics.checkNotNullExpressionValue(view, "holder.itemView");
                        animatorSet.playTogether(menuHelper.createChangeHeightAnimator(recyclerView, recyclerView.getPaddingTop() + measuredHeight + recyclerView.getPaddingBottom(), 100L), menuHelper.createChangeHeightAnimator(view, measuredHeight, 100L));
                        animatorSet.start();
                    }
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public MenuItemViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "parent.context");
        return new MenuItemViewHolder(this, new MenuItemViewV2(context));
    }
}
