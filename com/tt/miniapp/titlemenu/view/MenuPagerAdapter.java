package com.tt.miniapp.titlemenu.view;

import X.C0XNL;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.titlemenu.BdpMenuItem;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class MenuPagerAdapter extends PagerAdapter {
    public final List<BdpMenuItem> mAllMenus;
    public final Context mContext;
    public List<BdpMenuItem> mVisibleMenus;
    public final int mPageMaxCount = 10;
    public final int mColCount = 5;

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object obj) {
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public boolean isDoubleLine() {
        if (this.mVisibleMenus.size() > this.mColCount) {
            return true;
        }
        return false;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void notifyDataSetChanged() {
        this.mVisibleMenus = getVisibleMenuItemList(this.mAllMenus);
        super.notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return (int) Math.ceil(this.mVisibleMenus.size() / this.mPageMaxCount);
    }

    private List<BdpMenuItem> getVisibleMenuItemList(List<BdpMenuItem> list) {
        ArrayList arrayList = new ArrayList();
        for (BdpMenuItem bdpMenuItem : list) {
            if (bdpMenuItem.isItemVisible()) {
                arrayList.add(bdpMenuItem);
            }
        }
        return arrayList;
    }

    public MenuPagerAdapter(Context context, List<BdpMenuItem> list) {
        this.mContext = context;
        this.mAllMenus = list;
        this.mVisibleMenus = getVisibleMenuItemList(list);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i) == null) {
            ArrayList arrayList = new ArrayList();
            int i2 = this.mPageMaxCount;
            int i3 = (i + 1) * i2;
            for (int i4 = i * i2; i4 < this.mVisibleMenus.size() && i4 < i3; i4++) {
                final BdpMenuItem bdpMenuItem = this.mVisibleMenus.get(i4);
                MenuItemView menuItemView = new MenuItemView(this.mContext);
                menuItemView.setIcon(bdpMenuItem.getIcon());
                menuItemView.setLabel(bdpMenuItem.getLabel());
                menuItemView.setLabelColor(bdpMenuItem.getLabelColor());
                menuItemView.setAlpha(bdpMenuItem.getTransparency());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(menuItemView, new View.OnClickListener() { // from class: com.tt.miniapp.titlemenu.view.MenuPagerAdapter.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        com_tt_miniapp_titlemenu_view_MenuPagerAdapter$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                    }

                    public void com_tt_miniapp_titlemenu_view_MenuPagerAdapter$1__onClick$___twin___(View view) {
                        EcoCoreEvent.Builder builder = EcoCoreEvent.builder("mp_more_selected_btn_click", bdpMenuItem.getAppContext(), null, null);
                        builder.kv("btn_type", bdpMenuItem.getId());
                        builder.flush();
                        bdpMenuItem.onItemClick();
                    }

                    public static void com_tt_miniapp_titlemenu_view_MenuPagerAdapter$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            com_tt_miniapp_titlemenu_view_MenuPagerAdapter$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                        } else {
                            OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                            com_tt_miniapp_titlemenu_view_MenuPagerAdapter$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                        }
                    }

                    public static void com_tt_miniapp_titlemenu_view_MenuPagerAdapter$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                        String simpleName;
                        anonymousClass1.com_tt_miniapp_titlemenu_view_MenuPagerAdapter$1__onClick$___twin___(view);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(anonymousClass1.toString());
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
                            CatcherTrace.reportThrowable(e, "c.tt.m.tit2.v.MenuPagerAdapter$1", "com_tt_miniapp_titlemenu_view_MenuPagerAdapter$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                arrayList.add(menuItemView);
            }
            MenuPageLayout menuPageLayout = new MenuPageLayout(this.mContext, arrayList, this.mColCount);
            int iDip2Px = (int) UIUtils.dip2Px(this.mContext, 16.0f);
            if (!arrayList.isEmpty()) {
                IMenuItemView iMenuItemView = (IMenuItemView) arrayList.get(0);
                iDip2Px -= (iMenuItemView.getItemWidth() - iMenuItemView.getIconWidth()) / 2;
            }
            menuPageLayout.setPadding(iDip2Px, 0, iDip2Px, 0);
            viewGroup.addView(menuPageLayout, new ViewGroup.LayoutParams(-1, -2));
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, (View) obj);
    }
}
