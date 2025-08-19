package com.tt.miniapp.titlemenu.item;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.permission.PermissionSettingActivity;
import com.tt.miniapp.subscribe.MiniAppSubscribeMessageService;
import com.tt.miniapp.titlemenu.MenuHelper;
import com.tt.miniapphost.util.UIUtils;
import java.util.Map;

/* loaded from: classes4.dex */
public class SettingsMenuItem extends MiniAppMenuItemAdapter<BdpAppContext> {
    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "setting";
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public boolean isItemVisible() {
        return true;
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public Drawable getIcon() {
        return this.applicationContext.getDrawable(R.drawable.__res_0x7f084674);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public String getLabel() {
        return this.applicationContext.getString(R.string.__res_0x7f115ab9);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public void onItemClick() {
        MenuHelper.INSTANCE.mpMenuClickEvent(getAppContext(), "mp_settings_btn_click");
        dismissMenuDialog();
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        new BdpActivityResultRequest(currentActivity).startForResult(PermissionSettingActivity.genIntent(getAppContext(), currentActivity), new BdpActivityResultRequest.Callback() { // from class: com.tt.miniapp.titlemenu.item.SettingsMenuItem.2
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public void onActivityResult(int i, int i2, Intent intent) {
                if (i2 == 51 && intent != null) {
                    AuthorizeManager authorizeManager = ((AuthorizationService) SettingsMenuItem.this.getAppContext().getService(AuthorizationService.class)).getAuthorizeManager();
                    for (Map.Entry entry : ((Map) intent.getSerializableExtra("extra_change_permission_map")).entrySet()) {
                        authorizeManager.setGranted(((Integer) entry.getKey()).intValue(), ((Boolean) entry.getValue()).booleanValue());
                    }
                    InnerEventHelper.mpAuthoritySetting(SettingsMenuItem.this.getAppContext(), authorizeManager.isGranted(MiniAppPermissions.SCREEN_RECORD));
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("SettingsMenuItem", "change permission");
                    }
                }
            }
        });
        currentActivity.overridePendingTransition(UIUtils.getSlideInAnimation(), R.anim.microapp_i_stay_out);
    }

    public SettingsMenuItem(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        BdpPool.execute(new Runnable() { // from class: com.tt.miniapp.titlemenu.item.SettingsMenuItem.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                MiniAppSubscribeMessageService miniAppSubscribeMessageService = (MiniAppSubscribeMessageService) SettingsMenuItem.this.getAppContext().getService(MiniAppSubscribeMessageService.class);
                if (miniAppSubscribeMessageService != null) {
                    miniAppSubscribeMessageService.initSubscribeMessageCache();
                }
            }
        });
    }
}
