package com.bytedance.unisus.uniservice.plugin;

import com.bytedance.unisus.proto.plugin.PackageInfo;
import com.bytedance.unisus.uniservice.ttpkg.PackageFile;

/* loaded from: classes4.dex */
public final class PluginInfo {
    public final PackageFile packageFile;
    public final PackageInfo.Type type;
    public final String version;

    public PluginInfo(long j, int i, String str) {
        this.version = str;
        this.type = PackageInfo.Type.values()[i];
        this.packageFile = new PackageFile(j);
    }
}
