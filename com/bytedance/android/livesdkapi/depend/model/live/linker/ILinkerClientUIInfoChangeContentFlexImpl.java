package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C07WH;
import X.C0A6K;
import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkerClientUIInfoChangeContentFlexImpl extends FlexModelBase<ILinkerClientUIInfoChangeContent> implements ILinkerClientUIInfoChangeContent, C07WH {
    public final ClientUIInfo clientUIInfo;
    public NullableCachedModelProperty<ClientUIInfo> clientUIInfoDelegate;
    public final List<IAnchorLinkUserBridge> linkedListUsers;
    public final Map<Long, RoomLinkerContent> linkerContentMap;
    public final Long uiLayout;
    public final Long version;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerClientUIInfoChangeContent
    public ClientUIInfo getClientUIInfo() {
        return this.clientUIInfoDelegate.getValue();
    }

    public ILinkerClientUIInfoChangeContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkerClientUIInfoChangeContent.class));
        ILinkerClientUIInfoChangeContent.Companion.getClass();
        this.clientUIInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0A6K.LJFF, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerClientUIInfoChangeContent
    public List<IAnchorLinkUserBridge> getLinkedListUsers() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkerClientUIInfoChangeContent.Companion.getClass();
        return (List) dataNode.get(C0A6K.LIZLLL, arrayList);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerClientUIInfoChangeContent
    public Map<Long, RoomLinkerContent> getLinkerContentMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        ILinkerClientUIInfoChangeContent.Companion.getClass();
        return (Map) dataNode.get(C0A6K.LJ, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerClientUIInfoChangeContent
    public Long getUiLayout() {
        FlexDataNode dataNode = getDataNode();
        ILinkerClientUIInfoChangeContent.Companion.getClass();
        return (Long) dataNode.get(C0A6K.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerClientUIInfoChangeContent
    public Long getVersion() {
        FlexDataNode dataNode = getDataNode();
        ILinkerClientUIInfoChangeContent.Companion.getClass();
        return (Long) dataNode.get(C0A6K.LIZJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkerClientUIInfoChangeContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILinkerClientUIInfoChangeContent.Companion.getClass();
        this.clientUIInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0A6K.LJFF, null);
        getDataNode().initWith(reader, C0A6K.LJI);
    }
}
