package com.bytedance.android.livesdk.vs.model;

import X.C07WH;
import X.C0ABZ;
import X.C21248617yr;
import com.bytedance.android.livesdkapi.depend.model.live.IBannerInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class VSBannerInfoExtensionImpl extends ModelExtensionBase<IBannerInfo, VSBannerInfo> implements VSBannerInfo, C07WH {
    public long containerType;
    public String h5Url;
    public String lynxUrl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VSBannerInfoExtensionImpl(IBannerInfo flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.vs.model.VSBannerInfo
    public boolean isLynxContainerEnabled() {
        if (getContainerType() == 1) {
            return true;
        }
        return false;
    }

    public VSBannerInfoExtensionImpl() {
        this((IBannerInfo) ((FlexModel) C21248617yr.LIZLLL(IBannerInfo.class)));
    }

    @Override // com.bytedance.android.livesdk.vs.model.VSBannerInfo
    public long getContainerType() {
        FlexDataNode dataNode = getDataNode();
        VSBannerInfo.Companion.getClass();
        return ((Long) dataNode.get(C0ABZ.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.vs.model.VSBannerInfo
    public String getH5Url() {
        FlexDataNode dataNode = getDataNode();
        VSBannerInfo.Companion.getClass();
        return (String) dataNode.get(C0ABZ.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.vs.model.VSBannerInfo
    public String getLynxUrl() {
        FlexDataNode dataNode = getDataNode();
        VSBannerInfo.Companion.getClass();
        return (String) dataNode.get(C0ABZ.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.vs.model.VSBannerInfo
    public void setH5Url(String str) {
        FlexDataNode dataNode = getDataNode();
        VSBannerInfo.Companion.getClass();
        dataNode.set(C0ABZ.LIZIZ, str);
    }

    @Override // com.bytedance.android.livesdk.vs.model.VSBannerInfo
    public void setLynxUrl(String str) {
        FlexDataNode dataNode = getDataNode();
        VSBannerInfo.Companion.getClass();
        dataNode.set(C0ABZ.LIZLLL, str);
    }

    @Override // com.bytedance.android.livesdk.vs.model.VSBannerInfo
    public void setContainerType(long j) {
        FlexDataNode dataNode = getDataNode();
        VSBannerInfo.Companion.getClass();
        dataNode.set(C0ABZ.LIZJ, Long.valueOf(j));
    }
}
