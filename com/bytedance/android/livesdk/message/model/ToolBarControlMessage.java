package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.message.IToolBarExclusionComponent;
import com.bytedance.android.live.base.model.message.IToolbarControllerMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

@ProtoMessage("webcast.im.ToolBarControlMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class ToolBarControlMessage extends AbstractC2434109Yy implements FlexModel.Delegated<IToolbarControllerMessage>, IToolbarControllerMessage {

    @SerializedName("component_type")
    public int componentType;

    @SerializedName("event_type")
    public int eventType;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extraData;

    @SerializedName("group_id")
    public int groupId;

    @SerializedName("high_priority_exclusion_list")
    public List<IToolBarExclusionComponent> highList;

    @SerializedName("icon")
    public ImageModel icon;

    @SerializedName("low_priority_exclusion_list")
    public List<IToolBarExclusionComponent> lowList;

    @SerializedName("op_type")
    public int opType;

    @SerializedName("schema_url")
    public String schema;

    @SerializedName("text")
    public String text;
    public final transient FlexModelDelegate<IToolbarControllerMessage> delegate = new FlexModelDelegate<>(IToolbarControllerMessage.class, this);

    @SerializedName("show_type")
    public int showType = 0;

    @Override // com.bytedance.android.live.base.model.message.IToolbarControllerMessage
    public long getShowType() {
        return this.showType;
    }

    @Override // com.bytedance.android.live.base.model.message.IToolbarControllerMessage
    public int getComponentType() {
        return this.componentType;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IToolbarControllerMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.live.base.model.message.IToolbarControllerMessage
    public int getEventType() {
        return this.eventType;
    }

    @Override // com.bytedance.android.live.base.model.message.IToolbarControllerMessage
    public String getExtraData() {
        return this.extraData;
    }

    @Override // com.bytedance.android.live.base.model.message.IToolbarControllerMessage
    public int getGroupId() {
        return this.groupId;
    }

    @Override // com.bytedance.android.live.base.model.message.IToolbarControllerMessage
    public List<IToolBarExclusionComponent> getHighList() {
        return this.highList;
    }

    @Override // com.bytedance.android.live.base.model.message.IToolbarControllerMessage
    public IImageModel getIcon() {
        return this.icon;
    }

    @Override // com.bytedance.android.live.base.model.message.IToolbarControllerMessage
    public List<IToolBarExclusionComponent> getLowList() {
        return this.lowList;
    }

    @Override // com.bytedance.android.live.base.model.message.IToolbarControllerMessage
    public int getOpType() {
        return this.opType;
    }

    @Override // com.bytedance.android.live.base.model.message.IToolbarControllerMessage
    public String getSchema() {
        return this.schema;
    }

    @Override // com.bytedance.android.live.base.model.message.IToolbarControllerMessage
    public String getText() {
        return this.text;
    }

    public ToolBarControlMessage() {
        this.type = MessageType.TOOLBAR_CONTROL_MESSAGE;
    }

    @Override // com.bytedance.android.live.base.model.message.IToolbarControllerMessage
    public String getMsgLogId() {
        if (getBaseMessage() != null) {
            return getBaseMessage().getLogId();
        }
        return "";
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IToolbarControllerMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IToolbarControllerMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
