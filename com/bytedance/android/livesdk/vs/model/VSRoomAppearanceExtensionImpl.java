package com.bytedance.android.livesdk.vs.model;

import X.C07WH;
import X.C21248617yr;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.vs.model.VSRoomAppearance;
import com.bytedance.android.livesdkapi.depend.model.live.IContentTag;
import com.bytedance.android.livesdkapi.depend.model.live.IHeadBubble;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAppearance;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSToolbarConfigData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class VSRoomAppearanceExtensionImpl extends ModelExtensionBase<IRoomAppearance, VSRoomAppearance> implements VSRoomAppearance, C07WH {
    public final List<VSToolbarConfigData> toolbarConfigList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VSRoomAppearanceExtensionImpl(IRoomAppearance flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAppearance
    public final IImageModel getBlurImage() {
        return getFlexInstance().getBlurImage();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAppearance
    public final IHeadBubble getBubble() {
        return getFlexInstance().getBubble();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAppearance
    public final List<? extends IContentTag> getContentTags() {
        return getFlexInstance().getContentTags();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAppearance
    public final IImageModel getCoverDynamicMask() {
        return getFlexInstance().getCoverDynamicMask();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAppearance
    public final IImageModel getHorizontalBackground() {
        return getFlexInstance().getHorizontalBackground();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAppearance
    public final int getMTopRightShowType() {
        return getFlexInstance().getMTopRightShowType();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAppearance
    public final long getPreviewStyle() {
        return getFlexInstance().getPreviewStyle();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAppearance
    public final List<? extends IVSToolbarConfigData> getToolbarConfigListFlex() {
        return getFlexInstance().getToolbarConfigListFlex();
    }

    public VSRoomAppearanceExtensionImpl() {
        this((IRoomAppearance) ((FlexModel) C21248617yr.LIZLLL(IRoomAppearance.class)));
    }

    @Override // com.bytedance.android.livesdk.vs.model.VSRoomAppearance
    public List<VSToolbarConfigData> getToolbarConfigList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        VSRoomAppearance.Companion.getClass();
        return (List) dataNode.get(VSRoomAppearance.Companion.LIZIZ, arrayList);
    }
}
