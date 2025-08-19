package com.bytedance.android.livesdk.vs.model.message;

import X.C07WH;
import X.C21248617yr;
import com.bytedance.android.live.base.model.message.IVSLinkRoomMessage;
import com.bytedance.android.livesdk.vs.model.message.VSLinkRoomMessage;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes34.dex */
public class VSLinkRoomMessageExtensionImpl extends ModelExtensionBase<IVSLinkRoomMessage, VSLinkRoomMessage> implements VSLinkRoomMessage, C07WH {
    public VSLinkedRoomInfo linkedRoomInfo;
    public NullableCachedModelProperty<VSLinkedRoomInfo> linkedRoomInfoDelegate;

    @Override // com.bytedance.android.livesdk.vs.model.message.VSLinkRoomMessage
    public VSLinkedRoomInfo getLinkedRoomInfo() {
        return this.linkedRoomInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.vs.model.message.VSLinkRoomMessage
    public void setLinkedRoomInfo(VSLinkedRoomInfo vSLinkedRoomInfo) {
        this.linkedRoomInfoDelegate.setValue(vSLinkedRoomInfo);
    }

    public VSLinkRoomMessageExtensionImpl() {
        this((IVSLinkRoomMessage) ((FlexModel) C21248617yr.LIZLLL(IVSLinkRoomMessage.class)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VSLinkRoomMessageExtensionImpl(IVSLinkRoomMessage flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        VSLinkRoomMessage.Companion.getClass();
        this.linkedRoomInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), VSLinkRoomMessage.Companion.LIZIZ, null);
    }
}
