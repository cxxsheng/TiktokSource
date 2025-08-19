package com.bytedance.android.livesdkapi.depend.model.live.matchroom.main;

import X.C07WH;
import X.C0A8C;
import X.C21248617yr;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.IMatchRoomInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IMainMatchRoomInfoExtensionImpl extends ModelExtensionBase<IMatchRoomInfo, IMainMatchRoomInfo> implements IMainMatchRoomInfo, C07WH {
    public Map<Long, Long> matchHostChannel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainMatchRoomInfoExtensionImpl(IMatchRoomInfo flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.matchroom.IMatchRoomInfo
    public final List<IImageModel> backgroundImageUrlList() {
        return getFlexInstance().backgroundImageUrlList();
    }

    public IMainMatchRoomInfoExtensionImpl() {
        this((IMatchRoomInfo) ((FlexModel) C21248617yr.LIZLLL(IMatchRoomInfo.class)));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.matchroom.main.IMainMatchRoomInfo
    public Map<Long, Long> getMatchHostChannel() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IMainMatchRoomInfo.Companion.getClass();
        return (Map) dataNode.get(C0A8C.LIZIZ, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.matchroom.main.IMainMatchRoomInfo
    public void setMatchHostChannel(Map<Long, Long> map) {
        FlexDataNode dataNode = getDataNode();
        IMainMatchRoomInfo.Companion.getClass();
        dataNode.set(C0A8C.LIZIZ, map);
    }
}
