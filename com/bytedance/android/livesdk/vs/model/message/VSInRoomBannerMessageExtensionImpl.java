package com.bytedance.android.livesdk.vs.model.message;

import X.C07WH;
import X.C21248617yr;
import com.bytedance.android.live.base.model.message.IInRoomBannerMessage;
import com.bytedance.android.livesdk.vs.model.message.VSInRoomBannerMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class VSInRoomBannerMessageExtensionImpl extends ModelExtensionBase<IInRoomBannerMessage, VSInRoomBannerMessage> implements VSInRoomBannerMessage, C07WH {
    public final int position;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VSInRoomBannerMessageExtensionImpl(IInRoomBannerMessage flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.live.base.model.message.IInRoomBannerMessage
    public final JsonObject extra() {
        return getFlexInstance().extra();
    }

    @Override // com.bytedance.android.live.base.model.message.IInRoomBannerMessage
    public final int getContainerType() {
        return getFlexInstance().getContainerType();
    }

    @Override // com.bytedance.android.live.base.model.message.IInRoomBannerMessage
    public final JsonObject getExtra() {
        return getFlexInstance().getExtra();
    }

    @Override // com.bytedance.android.live.base.model.message.IInRoomBannerMessage
    public final String getH5Url() {
        return getFlexInstance().getH5Url();
    }

    @Override // com.bytedance.android.live.base.model.message.IInRoomBannerMessage
    public final String getLynxUrl() {
        return getFlexInstance().getLynxUrl();
    }

    @Override // com.bytedance.android.live.base.model.message.IInRoomBannerMessage
    public final int getOperationType() {
        return getFlexInstance().getOperationType();
    }

    public VSInRoomBannerMessageExtensionImpl() {
        this((IInRoomBannerMessage) ((FlexModel) C21248617yr.LIZLLL(IInRoomBannerMessage.class)));
    }

    @Override // com.bytedance.android.livesdk.vs.model.message.VSInRoomBannerMessage, com.bytedance.android.live.base.model.message.IInRoomBannerMessage
    public int getPosition() {
        FlexDataNode dataNode = getDataNode();
        VSInRoomBannerMessage.Companion.getClass();
        return ((Integer) dataNode.get(VSInRoomBannerMessage.Companion.LIZIZ, 1)).intValue();
    }
}
