package com.bytedance.android.livesdkapi.depend.model.live.matchroom.main;

import X.C07WH;
import X.C21248617yr;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.IEpisodeBasicInfo;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.main.IMainEpisodeBasicInfo;
import com.bytedance.android.livesdkapi.depend.model.live.vs.MultiTab;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IMainEpisodeBasicInfoExtensionImpl extends ModelExtensionBase<IEpisodeBasicInfo, IMainEpisodeBasicInfo> implements IMainEpisodeBasicInfo, C07WH {
    public Boolean isUgc;
    public MultiTab replaysTabs;
    public NullableCachedModelProperty<MultiTab> replaysTabsDelegate;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.matchroom.main.IMainEpisodeBasicInfo
    public MultiTab getReplaysTabs() {
        return this.replaysTabsDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.matchroom.main.IMainEpisodeBasicInfo
    public void setReplaysTabs(MultiTab multiTab) {
        this.replaysTabsDelegate.setValue(multiTab);
    }

    public IMainEpisodeBasicInfoExtensionImpl() {
        this((IEpisodeBasicInfo) ((FlexModel) C21248617yr.LIZLLL(IEpisodeBasicInfo.class)));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.matchroom.main.IMainEpisodeBasicInfo
    public Boolean isUgc() {
        FlexDataNode dataNode = getDataNode();
        IMainEpisodeBasicInfo.Companion.getClass();
        return (Boolean) dataNode.get(IMainEpisodeBasicInfo.Companion.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.matchroom.main.IMainEpisodeBasicInfo
    public void setUgc(Boolean bool) {
        FlexDataNode dataNode = getDataNode();
        IMainEpisodeBasicInfo.Companion.getClass();
        dataNode.set(IMainEpisodeBasicInfo.Companion.LIZJ, bool);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainEpisodeBasicInfoExtensionImpl(IEpisodeBasicInfo flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IMainEpisodeBasicInfo.Companion.getClass();
        this.replaysTabsDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), IMainEpisodeBasicInfo.Companion.LIZIZ, null);
    }
}
