package com.tt.miniapp.titlemenu.item;

import X.C488940Izh;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.business.apipermission.contextservice.ApiPermissionManager;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.change.BdpBreakingChangeService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.shortcut.ShortcutService;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutRequest;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.keys.Settings;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ShortcutMenuItem extends MiniAppMenuItemAdapter<BdpAppContext> {
    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "desktop";
    }

    @Override // com.tt.miniapp.titlemenu.item.MenuItemAdapter, com.tt.miniapp.titlemenu.BdpMenuItem
    public boolean isInteractOperation() {
        return true;
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public Drawable getIcon() {
        return this.applicationContext.getDrawable(R.drawable.__res_0x7f08467e);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public String getLabel() {
        return this.applicationContext.getString(R.string.__res_0x7f115928);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public void onItemClick() {
        dismissMenuDialog();
        ShortcutService shortcutService = (ShortcutService) getAppContext().getService(ShortcutService.class);
        shortcutService.installShortcut(new ShortcutRequest(2, shortcutService.getShortcutEntityFromContext()), null);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public boolean isItemVisible() {
        BdpAppContext appContext = getAppContext();
        BdpBreakingChangeService bdpBreakingChangeService = C488940Izh.LIZ;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if ((!TextUtils.equals(C488940Izh.LIZ.getNativeBreakingChangeType(appContext, "ShortcutMenuItem", BuiltinFetcher.BUILTIN_DIR), BuiltinFetcher.BUILTIN_DIR)) && oldShouldItemVisible()) {
            return true;
        }
        return false;
    }

    private boolean oldShouldItemVisible() {
        boolean z;
        boolean z2;
        String shortcutClassName = BdpAppInfoUtil.getInstance().getShortcutClassName();
        JSONObject settings = MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_SHORTCUT_CONFIG});
        if (settings != null) {
            if (settings.optInt("check_shortcut_menu_item", 1) == 1) {
                z = true;
                JSONArray jSONArrayOptJSONArray = settings.optJSONArray("white_list");
                if (jSONArrayOptJSONArray != null) {
                    String appId = getAppContext().getAppInfo().getAppId();
                    int i = 0;
                    while (true) {
                        if (i >= jSONArrayOptJSONArray.length()) {
                            break;
                        }
                        if (TextUtils.equals(appId, jSONArrayOptJSONArray.optString(i))) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("in white list,not should check api permission, appid: ");
                            sb.append(appId);
                            BdpLogger.i("ShortcutMenuItem", StringBuilderCache.release(sb));
                            z = false;
                            break;
                        }
                        i++;
                    }
                }
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        if (!((ApiPermissionManager) getAppContext().getService(ApiPermissionManager.class)).hasWhiteListApiPermission("addShortcut") && !((ApiPermissionManager) getAppContext().getService(ApiPermissionManager.class)).hasWhiteListApiPermission("buttonAddShortcut")) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!TextUtils.isEmpty(shortcutClassName)) {
            if (!z || z2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public ShortcutMenuItem(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
