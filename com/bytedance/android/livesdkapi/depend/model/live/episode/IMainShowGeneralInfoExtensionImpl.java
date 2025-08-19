package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C07WH;
import X.C21248617yr;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IMainShowGeneralInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IMainShowGeneralInfoExtensionImpl extends ModelExtensionBase<IShowGeneralInfo, IMainShowGeneralInfo> implements IMainShowGeneralInfo, C07WH {
    public IImageModel firstFrame;
    public NullableCachedModelProperty<IImageModel> firstFrameDelegate;
    public boolean isCommerceReplay;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IMainShowGeneralInfo
    public IImageModel getFirstFrame() {
        return this.firstFrameDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IMainShowGeneralInfo
    public void setFirstFrame(IImageModel iImageModel) {
        this.firstFrameDelegate.setValue(iImageModel);
    }

    public IMainShowGeneralInfoExtensionImpl() {
        this((IShowGeneralInfo) ((FlexModel) C21248617yr.LIZLLL(IShowGeneralInfo.class)));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IMainShowGeneralInfo
    public boolean isCommerceReplay() {
        FlexDataNode dataNode = getDataNode();
        IMainShowGeneralInfo.Companion.getClass();
        return ((Boolean) dataNode.get(IMainShowGeneralInfo.Companion.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainShowGeneralInfoExtensionImpl(IShowGeneralInfo flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IMainShowGeneralInfo.Companion.getClass();
        this.firstFrameDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), IMainShowGeneralInfo.Companion.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IMainShowGeneralInfo
    public void setCommerceReplay(boolean z) {
        FlexDataNode dataNode = getDataNode();
        IMainShowGeneralInfo.Companion.getClass();
        dataNode.set(IMainShowGeneralInfo.Companion.LIZIZ, Boolean.valueOf(z));
    }
}
