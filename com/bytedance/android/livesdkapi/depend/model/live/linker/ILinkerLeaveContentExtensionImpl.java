package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C07WH;
import X.C21248617yr;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContent;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkerLeaveContentExtensionImpl extends ModelExtensionBase<ILinkerLeaveContentBridge, ILinkerLeaveContent> implements ILinkerLeaveContent, C07WH {
    public final ClientUIInfo clientUiInfo;
    public NullableCachedModelProperty<ClientUIInfo> clientUiInfoDelegate;
    public final List<IAnchorLinkUserBridge> linkUsers;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContent
    public ClientUIInfo getClientUiInfo() {
        return this.clientUiInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContent, com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge
    public final int getLeaveSource() {
        return getFlexInstance().getLeaveSource();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContent, com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge
    public final Map<Long, IRoomLinkerContentBridge> getLinkerContentMap() {
        return getFlexInstance().getLinkerContentMap();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContent, com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge
    public final List<IAnchorLinkUserBridge> getPreOnlineUsers() {
        return getFlexInstance().getPreOnlineUsers();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge
    public final String getUserId() {
        return getFlexInstance().getUserId();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge
    public final String getUserIdStr() {
        return getFlexInstance().getUserIdStr();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContent, com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge
    public final long getVersion() {
        return getFlexInstance().getVersion();
    }

    public ILinkerLeaveContentExtensionImpl() {
        this((ILinkerLeaveContentBridge) ((FlexModel) C21248617yr.LIZLLL(ILinkerLeaveContentBridge.class)));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContent, com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge
    public List<IAnchorLinkUserBridge> getLinkUsers() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkerLeaveContent.Companion.getClass();
        return (List) dataNode.get(ILinkerLeaveContent.Companion.LIZIZ, arrayList);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkerLeaveContentExtensionImpl(ILinkerLeaveContentBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        ILinkerLeaveContent.Companion.getClass();
        this.clientUiInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), ILinkerLeaveContent.Companion.LIZJ, null);
    }
}
