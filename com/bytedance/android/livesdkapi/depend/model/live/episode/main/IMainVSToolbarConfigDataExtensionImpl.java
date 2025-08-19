package com.bytedance.android.livesdkapi.depend.model.live.episode.main;

import X.C07WH;
import X.C0A1P;
import X.C21248617yr;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes34.dex */
public class IMainVSToolbarConfigDataExtensionImpl extends ModelExtensionBase<IVSToolbarConfigData, IMainVSToolbarConfigData> implements IMainVSToolbarConfigData, C07WH {
    public String extra;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainVSToolbarConfigDataExtensionImpl(IVSToolbarConfigData flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData
    public final IImageModel getBottomIcon() {
        return getFlexInstance().getBottomIcon();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData
    public final int getDisplayType() {
        return getFlexInstance().getDisplayType();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData
    public final IImageModel getDynamicBottomIcon() {
        return getFlexInstance().getDynamicBottomIcon();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData
    public final IImageModel getDynamicIcon() {
        return getFlexInstance().getDynamicIcon();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData
    public final IImageModel getIcon() {
        return getFlexInstance().getIcon();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData
    public final String getSchema() {
        return getFlexInstance().getSchema();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData
    public final int getToolbarType() {
        return getFlexInstance().getToolbarType();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData
    public final IImageModel getVerticalIcon() {
        return getFlexInstance().getVerticalIcon();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData
    public final void setDisplayType(int i) {
        getFlexInstance().setDisplayType(i);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData
    public final void setToolbarType(int i) {
        getFlexInstance().setToolbarType(i);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData
    public final void setVerticalIcon(IImageModel iImageModel) {
        getFlexInstance().setVerticalIcon(iImageModel);
    }

    public IMainVSToolbarConfigDataExtensionImpl() {
        this((IVSToolbarConfigData) ((FlexModel) C21248617yr.LIZLLL(IVSToolbarConfigData.class)));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainVSToolbarConfigData
    public String getExtra() {
        FlexDataNode dataNode = getDataNode();
        IMainVSToolbarConfigData.Companion.getClass();
        return (String) dataNode.get(C0A1P.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainVSToolbarConfigData
    public void setExtra(String str) {
        FlexDataNode dataNode = getDataNode();
        IMainVSToolbarConfigData.Companion.getClass();
        dataNode.set(C0A1P.LIZIZ, str);
    }
}
