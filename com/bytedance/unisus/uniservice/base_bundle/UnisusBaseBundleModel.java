package com.bytedance.unisus.uniservice.base_bundle;

import com.bytedance.unisus.proto.basebundle.BaseBundleInfo;
import java.io.File;

/* loaded from: classes4.dex */
public final class UnisusBaseBundleModel implements IBaseBundleModel {
    public final BaseBundleInfo info;

    @Override // com.bytedance.unisus.uniservice.base_bundle.IBaseBundleModel
    public IBaseBundleVersionInfo getVersionInfo() {
        return new UnisusBaseBundleVersionInfo(this.info);
    }

    public UnisusBaseBundleModel(BaseBundleInfo baseBundleInfo) {
        this.info = baseBundleInfo;
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.IBaseBundleModel
    public File getFile(String str) {
        return new File(this.info.dir, str);
    }
}
