package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C21248617yr;
import X.C2568209vB;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.IToolBarExclusionComponent;
import com.bytedance.android.live.base.model.message.IToolbarControllerMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IRevToolbarControllerMessageExtensionImpl extends ModelExtensionBase<IToolbarControllerMessage, IRevToolbarControllerMessage> implements IRevToolbarControllerMessage, C07WH {
    public ICommonMessageData commonData;
    public NullableCachedModelProperty<ICommonMessageData> commonDataDelegate;

    @Override // com.bytedance.android.livesdk.message.model.IRevToolbarControllerMessage, X.InterfaceC1638720sdX
    public ICommonMessageData getCommonData() {
        return this.commonDataDelegate.getValue();
    }

    @Override // com.bytedance.android.live.base.model.message.IToolbarControllerMessage
    public final int getComponentType() {
        return getFlexInstance().getComponentType();
    }

    @Override // com.bytedance.android.live.base.model.message.IToolbarControllerMessage
    public final int getEventType() {
        return getFlexInstance().getEventType();
    }

    @Override // com.bytedance.android.live.base.model.message.IToolbarControllerMessage
    public final String getExtraData() {
        return getFlexInstance().getExtraData();
    }

    @Override // com.bytedance.android.live.base.model.message.IToolbarControllerMessage
    public final int getGroupId() {
        return getFlexInstance().getGroupId();
    }

    @Override // com.bytedance.android.live.base.model.message.IToolbarControllerMessage
    public final List<IToolBarExclusionComponent> getHighList() {
        return getFlexInstance().getHighList();
    }

    @Override // com.bytedance.android.live.base.model.message.IToolbarControllerMessage
    public final IImageModel getIcon() {
        return getFlexInstance().getIcon();
    }

    @Override // com.bytedance.android.live.base.model.message.IToolbarControllerMessage
    public final List<IToolBarExclusionComponent> getLowList() {
        return getFlexInstance().getLowList();
    }

    @Override // com.bytedance.android.live.base.model.message.IToolbarControllerMessage
    public final String getMsgLogId() {
        return getFlexInstance().getMsgLogId();
    }

    @Override // com.bytedance.android.live.base.model.message.IToolbarControllerMessage
    public final int getOpType() {
        return getFlexInstance().getOpType();
    }

    @Override // com.bytedance.android.live.base.model.message.IToolbarControllerMessage
    public final String getSchema() {
        return getFlexInstance().getSchema();
    }

    @Override // com.bytedance.android.live.base.model.message.IToolbarControllerMessage
    public final long getShowType() {
        return getFlexInstance().getShowType();
    }

    @Override // com.bytedance.android.live.base.model.message.IToolbarControllerMessage
    public final String getText() {
        return getFlexInstance().getText();
    }

    @Override // com.bytedance.android.livesdk.message.model.IRevToolbarControllerMessage
    public void setCommonData(ICommonMessageData iCommonMessageData) {
        this.commonDataDelegate.setValue(iCommonMessageData);
    }

    public IRevToolbarControllerMessageExtensionImpl() {
        this((IToolbarControllerMessage) ((FlexModel) C21248617yr.LIZLLL(IToolbarControllerMessage.class)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IRevToolbarControllerMessageExtensionImpl(IToolbarControllerMessage flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IRevToolbarControllerMessage.Companion.getClass();
        this.commonDataDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C2568209vB.LIZIZ, null);
    }
}
