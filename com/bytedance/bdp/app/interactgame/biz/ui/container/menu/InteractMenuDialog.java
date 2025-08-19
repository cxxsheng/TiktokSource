package com.bytedance.bdp.app.interactgame.biz.ui.container.menu;

import X.AbstractC484980ItJ;
import android.app.Application;
import android.graphics.drawable.Drawable;
import com.bytedance.bdp.app.interactgame.biz.debug.InteractDebugLocalDataHelper;
import com.bytedance.bdp.app.interactgame.biz.render.InteractViewService;
import com.bytedance.bdp.app.interactgame.biz.ui.container.menu.InteractMenuService;
import com.bytedance.bdp.app.miniapp.business.debug.contextservice.SwitchManager;
import com.bytedance.bdp.appbase.base.launchcache.meta.GameExtra;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.titlemenu.BdpMenuItem;
import com.tt.miniapp.titlemenu.BdpNewMenuDialog;
import com.tt.miniapp.titlemenu.MenuHelper;
import com.tt.miniapp.titlemenu.item.BaseAboutMenuItem;
import com.tt.miniapp.titlemenu.item.BaseFavoriteMenuItem;
import com.tt.miniapp.titlemenu.item.BaseRestartMenuItem;
import com.tt.miniapp.titlemenu.item.BaseVConsoleMenuItem;
import com.tt.miniapp.util.ChannelUtil;
import com.tt.miniapp.util.ProcessUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class InteractMenuDialog extends BdpNewMenuDialog {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tt.miniapp.titlemenu.MenuDialog
    public void initMenuItemList() {
        this.mAllMenuItemList.clear();
        List<BdpMenuItem> list = this.mAllMenuItemList;
        final BdpAppContext bdpAppContext = this.mAppContext;
        list.add(new BaseFavoriteMenuItem(bdpAppContext) { // from class: X.0ItU
            @Override // com.tt.miniapp.titlemenu.item.MenuItemAdapter
            public final void dismissMenuDialog() {
                ((InteractMenuService) getAppContext().getService(InteractMenuService.class)).dismissDialog();
            }
        });
        List<BdpMenuItem> list2 = this.mAllMenuItemList;
        final BdpAppContext bdpAppContext2 = this.mAppContext;
        list2.add(new BaseRestartMenuItem(bdpAppContext2) { // from class: X.0ItT
            @Override // com.tt.miniapp.titlemenu.item.MenuItemAdapter
            public final void dismissMenuDialog() {
                ((InteractMenuService) getAppContext().getService(InteractMenuService.class)).dismissDialog();
            }

            @Override // com.tt.miniapp.titlemenu.item.BaseRestartMenuItem, com.tt.miniapp.titlemenu.BdpMenuItem
            public final void onItemClick() {
                EcoCoreEvent.Companion.builder("mp_restart_miniapp", getAppContext(), null, null).flush();
                dismissMenuDialog();
                ((LaunchAppService) getAppContext().getService(LaunchAppService.class)).restartApp(false, "restart menu item");
            }
        });
        List<BdpMenuItem> list3 = this.mAllMenuItemList;
        final BdpAppContext bdpAppContext3 = this.mAppContext;
        list3.add(new BaseAboutMenuItem(bdpAppContext3) { // from class: X.0ItS
            @Override // com.tt.miniapp.titlemenu.item.MenuItemAdapter
            public final void dismissMenuDialog() {
                ((InteractMenuService) getAppContext().getService(InteractMenuService.class)).dismissDialog();
            }

            @Override // com.tt.miniapp.titlemenu.item.BaseAboutMenuItem, com.tt.miniapp.titlemenu.BdpMenuItem
            public final void onItemClick() {
                MenuHelper.INSTANCE.mpMenuClickEvent(getAppContext(), "mp_about_btn_click");
                dismissMenuDialog();
                ((InteractViewService) getAppContext().getService(InteractViewService.class)).getInnerInteractAppView().LIZLLL();
            }
        });
        List<BdpMenuItem> list4 = this.mAllMenuItemList;
        final BdpAppContext bdpAppContext4 = this.mAppContext;
        list4.add(new BaseVConsoleMenuItem(bdpAppContext4) { // from class: X.0ItI
            @Override // com.tt.miniapp.titlemenu.item.MenuItemAdapter
            public final void dismissMenuDialog() {
                ((InteractMenuService) getAppContext().getService(InteractMenuService.class)).dismissDialog();
            }

            @Override // com.tt.miniapp.titlemenu.item.BaseVConsoleMenuItem, com.tt.miniapp.titlemenu.BdpMenuItem
            public final void onItemClick() {
                SwitchManager switchManager = (SwitchManager) getAppContext().getService(SwitchManager.class);
                if (switchManager.isVConsoleSwitchOn()) {
                    MenuHelper.INSTANCE.mpMenuClickEvent(getAppContext(), "mp_debug_close_click");
                    switchManager.setVConsoleSwitchOn(false);
                } else {
                    MenuHelper.INSTANCE.mpMenuClickEvent(getAppContext(), "mp_debug_open_click");
                    switchManager.setVConsoleSwitchOn(true);
                }
                Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
                Intrinsics.checkNotNullExpressionValue(hostApplication, "getInst().getService(Bdp…ass.java).hostApplication");
                if (ProcessUtil.checkProcessExist(hostApplication, hostApplication.getPackageName())) {
                    ((LaunchAppService) getAppContext().getService(LaunchAppService.class)).restartApp(false, "v-console");
                    dismissMenuDialog();
                } else {
                    ProcessUtils.killCurrentMiniAppProcess();
                }
            }
        });
        List<BdpMenuItem> list5 = this.mAllMenuItemList;
        final BdpAppContext mAppContext = this.mAppContext;
        Intrinsics.checkNotNullExpressionValue(mAppContext, "mAppContext");
        list5.add(new AbstractC484980ItJ(mAppContext) { // from class: X.0Ir9
            @Override // com.tt.miniapp.titlemenu.BdpMenuItem
            public final String getId() {
                return "feedback";
            }

            @Override // com.tt.miniapp.titlemenu.BdpMenuItem
            public final boolean isItemVisible() {
                return true;
            }

            @Override // com.tt.miniapp.titlemenu.BdpMenuItem
            public final Drawable getIcon() {
                return this.applicationContext.getDrawable(R.drawable.__res_0x7f08466b);
            }

            @Override // com.tt.miniapp.titlemenu.BdpMenuItem
            public final String getLabel() {
                return this.applicationContext.getString(R.string.__res_0x7f1159a8);
            }

            @Override // com.tt.miniapp.titlemenu.BdpMenuItem
            public final void onItemClick() throws JSONException {
                boolean z;
                dismissMenuDialog();
                BdpAppContext appContext = getAppContext();
                Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
                JSONObject jSONObject = new JSONObject();
                MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
                if (metaInfo != null) {
                    z = metaInfo.isLandScape;
                } else {
                    z = false;
                }
                jSONObject.put("is_landscape", z);
                C480870Img.LIZ(appContext, 1, jSONObject);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mAppContext);
                Intrinsics.checkNotNullParameter(mAppContext, "appContext");
            }
        });
        List<BdpMenuItem> list6 = this.mAllMenuItemList;
        final BdpAppContext mAppContext2 = this.mAppContext;
        Intrinsics.checkNotNullExpressionValue(mAppContext2, "mAppContext");
        list6.add(new AbstractC484980ItJ(mAppContext2) { // from class: X.0Ir7
            @Override // com.tt.miniapp.titlemenu.BdpMenuItem
            public final String getId() {
                return "report";
            }

            @Override // com.tt.miniapp.titlemenu.BdpMenuItem
            public final boolean isItemVisible() {
                return true;
            }

            @Override // com.tt.miniapp.titlemenu.BdpMenuItem
            public final Drawable getIcon() {
                return this.applicationContext.getDrawable(R.drawable.__res_0x7f084100);
            }

            @Override // com.tt.miniapp.titlemenu.BdpMenuItem
            public final String getLabel() {
                return this.applicationContext.getString(R.string.__res_0x7f115a89);
            }

            @Override // com.tt.miniapp.titlemenu.BdpMenuItem
            public final void onItemClick() throws JSONException {
                String str;
                String str2;
                boolean z;
                GameExtra gameExtra;
                String developerInfo;
                dismissMenuDialog();
                BdpAppContext appContext = getAppContext();
                Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
                JSONObject jSONObject = new JSONObject();
                MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
                String str3 = "";
                if (metaInfo == null || (str = metaInfo.appName) == null) {
                    str = "";
                }
                jSONObject.put("from_app_name", str);
                MetaInfo metaInfo2 = getAppContext().getAppInfo().getMetaInfo();
                if (metaInfo2 == null || (str2 = metaInfo2.appId) == null) {
                    str2 = "";
                }
                jSONObject.put("from_app_id", str2);
                MetaInfo metaInfo3 = getAppContext().getAppInfo().getMetaInfo();
                if (metaInfo3 != null && (gameExtra = metaInfo3.gameExtra) != null && (developerInfo = gameExtra.getDeveloperInfo()) != null) {
                    str3 = developerInfo;
                }
                jSONObject.put("developer_info", str3);
                MetaInfo metaInfo4 = getAppContext().getAppInfo().getMetaInfo();
                if (metaInfo4 != null) {
                    z = metaInfo4.isLandScape;
                } else {
                    z = false;
                }
                jSONObject.put("is_landscape", z);
                C480870Img.LIZ(appContext, 2, jSONObject);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mAppContext2);
                Intrinsics.checkNotNullParameter(mAppContext2, "appContext");
            }
        });
        List<BdpMenuItem> list7 = this.mAllMenuItemList;
        final BdpAppContext mAppContext3 = this.mAppContext;
        Intrinsics.checkNotNullExpressionValue(mAppContext3, "mAppContext");
        list7.add(new AbstractC484980ItJ(mAppContext3) { // from class: X.0Ir8
            @Override // com.tt.miniapp.titlemenu.BdpMenuItem
            public final String getId() {
                return "local_test";
            }

            @Override // com.tt.miniapp.titlemenu.BdpMenuItem
            public final String getLabel() {
                return "测试";
            }

            @Override // com.tt.miniapp.titlemenu.BdpMenuItem
            public final boolean isItemVisible() {
                return ChannelUtil.isLocalTest();
            }

            @Override // com.tt.miniapp.titlemenu.BdpMenuItem
            public final Drawable getIcon() {
                return this.applicationContext.getDrawable(R.drawable.__res_0x7f08466b);
            }

            @Override // com.tt.miniapp.titlemenu.BdpMenuItem
            public final void onItemClick() throws JSONException {
                String str;
                String str2;
                dismissMenuDialog();
                BdpAppContext appContext = getAppContext();
                Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
                JSONObject jSONObject = new JSONObject();
                MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
                String str3 = "";
                if (metaInfo == null || (str = metaInfo.appName) == null) {
                    str = "";
                }
                jSONObject.put("from_app_name", str);
                MetaInfo metaInfo2 = getAppContext().getAppInfo().getMetaInfo();
                if (metaInfo2 != null && (str2 = metaInfo2.appId) != null) {
                    str3 = str2;
                }
                jSONObject.put("from_app_id", str3);
                boolean zLIZIZ = false;
                if (InteractDebugLocalDataHelper.LIZ(InteractDebugLocalDataHelper.INSTANCE, "delay_type").length() == 0) {
                    zLIZIZ = C472670IYs.LIZIZ(getAppContext().getAppInfo().getMetaInfo());
                }
                jSONObject.put("is_landscape", zLIZIZ);
                C480870Img.LIZ(appContext, -1, jSONObject);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mAppContext3);
                Intrinsics.checkNotNullParameter(mAppContext3, "appContext");
            }
        });
        ArrayList arrayList = new ArrayList();
        for (String str : getEssentialMenuItemIdList()) {
            Iterator<BdpMenuItem> it = this.mAllMenuItemList.iterator();
            while (true) {
                if (it.hasNext()) {
                    BdpMenuItem next = it.next();
                    if (Intrinsics.areEqual(next.getId(), str)) {
                        arrayList.add(next);
                        break;
                    }
                }
            }
        }
        this.mMenuItemList = new ArrayList(this.mAllMenuItemList);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            if (!this.mMenuItemList.contains(next2)) {
                this.mMenuItemList.add(next2);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractMenuDialog(BdpAppContext appContext, int i, boolean z) {
        super(appContext, i, z, "");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
