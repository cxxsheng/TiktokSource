package com.bytedance.bdp.app.miniapp.pkg.app;

import com.bytedance.unisus.proto.plugin.PackageInfo;
import com.bytedance.unisus.uniservice.plugin.PluginGroup;
import com.tt.miniapp.PluginContext;
import com.tt.miniapp.PluginManager;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS842S0100000_11;

/* loaded from: classes4.dex */
public final class MiniAppMetaInfo$pluginContextCache$1 implements Lazy<PluginContext> {
    public volatile PluginContext a;
    public final /* synthetic */ MiniAppMetaInfo b;

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    @Override // kotlin.Lazy
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final PluginContext getValue() {
        String str;
        PluginContext pluginContext = this.a;
        if (pluginContext == null) {
            MiniAppMetaInfo miniAppMetaInfo = this.b;
            synchronized (this) {
                pluginContext = this.a;
                if (pluginContext == null) {
                    int size = ((List) miniAppMetaInfo.LJJJIL.getValue()).size();
                    PackageInfo[] packageInfoArr = new PackageInfo[size];
                    for (int i = 0; i < size; i++) {
                        packageInfoArr[i] = ((XPluginPkgInfo) ((List) miniAppMetaInfo.LJJJIL.getValue()).get(i)).LIZ();
                    }
                    PluginManager.initXPlugin();
                    pluginContext = new PluginContext(miniAppMetaInfo.appId, packageInfoArr, (Map) miniAppMetaInfo.LJJJJJ.getValue());
                    pluginContext.curUniqueId = new ALambdaS842S0100000_11(miniAppMetaInfo, 87);
                    XPluginPkgInfo xPluginPkgInfo = (XPluginPkgInfo) miniAppMetaInfo.LJJJJI.getValue();
                    if (xPluginPkgInfo != null) {
                        PluginGroup pluginGroup = pluginContext.pluginGroup;
                        String str2 = xPluginPkgInfo.LIZ().id;
                        String[] strArr = xPluginPkgInfo.LIZ().urls;
                        if (strArr.length == 0 || (str = strArr[0]) == null) {
                            str = "";
                        }
                        pluginGroup.useRemotePlugin(str2, str);
                    }
                    this.a = pluginContext;
                }
            }
        }
        return pluginContext;
    }

    public MiniAppMetaInfo$pluginContextCache$1(MiniAppMetaInfo miniAppMetaInfo) {
        this.b = miniAppMetaInfo;
    }
}
