package com.tt.miniapp.titlemenu.item;

import android.graphics.drawable.Drawable;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.PluginManager;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ExitXPluginDebugMenuItem extends MiniAppMenuItemAdapter<BdpAppContext> {
    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public String getId() {
        return "exit_xplugin_debug";
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public Drawable getIcon() {
        return this.applicationContext.getDrawable(R.drawable.__res_0x7f084669);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public String getLabel() {
        String string = this.applicationContext.getString(R.string.__res_0x7f115997);
        Intrinsics.checkNotNullExpressionValue(string, "applicationContext.getSt…app_m_exit_xplugin_debug)");
        return string;
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public void onItemClick() {
        PluginManager.clearDebugXPlugin().map(new ALambdaS948S0100000_11(this, 619)).start();
        dismissMenuDialog();
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public boolean isItemVisible() {
        if (getAppContext().getAppInfo().getMetaInfo() instanceof MiniAppMetaInfo) {
            MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
            Intrinsics.checkNotNull(metaInfo, "null cannot be cast to non-null type com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo");
            return ((Boolean) ((MiniAppMetaInfo) metaInfo).LJJJJJL.getValue()).booleanValue();
        }
        return false;
    }

    public ExitXPluginDebugMenuItem(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
