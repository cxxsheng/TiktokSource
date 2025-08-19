package com.bytedance.android.livesdk.message.model;

import X.C0ADU;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.AssetMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class AssetMessage extends C0ADU implements FlexModel.Delegated<IAssetMessage>, IAssetMessage, Comparable<AssetMessage> {

    @SerializedName("asset_id")
    public long assetId;
    public final transient FlexModelDelegate<IAssetMessage> delegate = new FlexModelDelegate<>(IAssetMessage.class, this);

    @SerializedName("diy_item_info")
    public String diyItemInfo;

    @SerializedName("panel_display_text")
    public Text panelDisplayText;

    @SerializedName("play_priority")
    public int playPriority;

    @SerializedName("priority")
    public GiftIMPriority priority;

    @SerializedName("required_assets")
    public List<Integer> requiredAssets;

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene;

    @SerializedName("show_message")
    public boolean showMessage;

    @SerializedName("show_panel")
    public boolean showPanel;

    public boolean isLocal() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.message.model.IAssetMessage
    public long getAssetId() {
        return this.assetId;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IAssetMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.IAssetMessage
    public String getDiyItemInfo() {
        return this.diyItemInfo;
    }

    /* renamed from: getGiftIMPriority, reason: merged with bridge method [inline-methods] */
    public GiftIMPriority m311getGiftIMPriority() {
        return this.priority;
    }

    @Override // com.bytedance.android.livesdk.message.model.IAssetMessage
    public IGiftIMPriority getGiftPriority() {
        return this.priority;
    }

    @Override // com.bytedance.android.livesdk.message.model.IAssetMessage
    public Text getPanelDisplayText() {
        return this.panelDisplayText;
    }

    @Override // com.bytedance.android.livesdk.message.model.IAssetMessage
    public int getPlayPriority() {
        return this.playPriority;
    }

    @Override // com.bytedance.android.livesdk.message.model.IAssetMessage
    public List<Integer> getRequiredAssets() {
        return this.requiredAssets;
    }

    @Override // com.bytedance.android.livesdk.message.model.IAssetMessage
    public String getScene() {
        return this.scene;
    }

    @Override // com.bytedance.android.livesdk.message.model.IAssetMessage
    public boolean getShowMessage() {
        return this.showMessage;
    }

    @Override // com.bytedance.android.livesdk.message.model.IAssetMessage
    public boolean getShowPanel() {
        return this.showPanel;
    }

    public boolean isShowMessage() {
        return this.showMessage;
    }

    public boolean isShowPanel() {
        return this.showPanel;
    }

    @Override // com.bytedance.android.livesdk.message.model.IAssetMessage
    public boolean isLocalExt() {
        return isLocal();
    }

    public AssetMessage() {
        this.type = MessageType.ASSET_MESSAGE;
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean canText() {
        if (getBaseMessage() != null && getBaseMessage().getDisplayText() != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.message.model.BaseLiveMessage, X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean supportDisplayText() {
        if (getBaseMessage() != null && getBaseMessage().supportDisplayText()) {
            return true;
        }
        return false;
    }

    public String getPriorityInfo() {
        if (this.priority != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AssetMessage: priority: ");
            sb.append(this.priority.priority);
            sb.append(" queue size: ");
            sb.append(this.priority.queueSizes);
            sb.append(" self: ");
            sb.append(this.priority.selfQueuePriority);
            return StringBuilderCache.release(sb);
        }
        return "AssetMessage: invalid configure";
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AssetMessage{assetId=");
        sb.append(this.assetId);
        sb.append(", playPriority=");
        sb.append(this.playPriority);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.message.model.IAssetMessage
    @SerializedName("asset_id")
    public void setAssetId(long j) {
        this.assetId = j;
    }

    @SerializedName("priority")
    public void setGiftIMPriority(GiftIMPriority giftIMPriority) {
        this.priority = giftIMPriority;
    }

    @SerializedName("panel_display_text")
    public void setPanelDisplayText(Text text) {
        this.panelDisplayText = text;
    }

    @SerializedName("show_message")
    public void setShowMessage(boolean z) {
        this.showMessage = z;
    }

    @SerializedName("show_panel")
    public void setShowPanel(boolean z) {
        this.showPanel = z;
    }

    @Override // java.lang.Comparable
    public int compareTo(AssetMessage assetMessage) {
        return assetMessage.playPriority - this.playPriority;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IAssetMessage>> R castTo(Class<R> cls) {
        return (R) getDelegate().castTo(cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IAssetMessage>> R castToOrNull(Class<R> cls) {
        return (R) getDelegate().castToOrNull(cls);
    }
}
