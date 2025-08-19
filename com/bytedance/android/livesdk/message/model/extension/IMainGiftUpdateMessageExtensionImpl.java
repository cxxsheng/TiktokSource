package com.bytedance.android.livesdk.message.model.extension;

import X.C07WH;
import X.C21248617yr;
import X.C2476409gN;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.gift.model.IGiftSortStrategy;
import com.bytedance.android.livesdk.message.model.IGiftUpdateMessage;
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
public class IMainGiftUpdateMessageExtensionImpl extends ModelExtensionBase<IGiftUpdateMessage, IMainGiftUpdateMessage> implements IMainGiftUpdateMessage, C07WH {
    public final List<Long> updateAssetIds;
    public final List<Long> updateGiftIds;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainGiftUpdateMessageExtensionImpl(IGiftUpdateMessage flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.message.model.extension.IMainGiftUpdateMessage, com.bytedance.android.livesdk.message.model.IGiftUpdateMessage, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftUpdateMessage
    public final IGiftSortStrategy getGiftSortStrategy() {
        return getFlexInstance().getGiftSortStrategy();
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftUpdateMessage
    public final int getUpdateType() {
        return getFlexInstance().getUpdateType();
    }

    @Override // com.bytedance.android.livesdk.message.model.extension.IMainGiftUpdateMessage, com.bytedance.android.livesdk.message.model.IGiftUpdateMessage
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public IMainGiftUpdateMessageExtensionImpl() {
        this((IGiftUpdateMessage) ((FlexModel) C21248617yr.LIZLLL(IGiftUpdateMessage.class)));
    }

    @Override // com.bytedance.android.livesdk.message.model.extension.IMainGiftUpdateMessage
    public List<Long> getUpdateAssetIds() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IMainGiftUpdateMessage.Companion.getClass();
        return (List) dataNode.get(C2476409gN.LIZJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.message.model.extension.IMainGiftUpdateMessage
    public List<Long> getUpdateGiftIds() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IMainGiftUpdateMessage.Companion.getClass();
        return (List) dataNode.get(C2476409gN.LIZIZ, arrayList);
    }
}
