package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.C0ALH;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.RankListAwardMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class RankListAwardMessage extends AbstractC2434109Yy implements FlexModel.Delegated<IRankListAwardMessage>, IRankListAwardMessage {

    @SerializedName("asset_image")
    public ImageModel assetImage;
    public final transient FlexModelDelegate<IRankListAwardMessage> delegate = new FlexModelDelegate<>(IRankListAwardMessage.class, this);

    @SerializedName("effect_open")
    public boolean effectOpen;

    @SerializedName("asset_id")
    public int giftAssetId;

    @SerializedName("star_activity_grade_medal")
    public C0ALH gradeMedal;

    @SerializedName("play_priority")
    public long playPriority;

    @SerializedName("rank")
    public int rank;

    @SerializedName("rank_type")
    public int rankType;

    @SerializedName("scheme_url")
    public String scheme;

    @SerializedName("text")
    public Text text;

    @Override // com.bytedance.android.livesdk.message.model.IRankListAwardMessage
    public IImageModel getAssetImage() {
        return this.assetImage;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IRankListAwardMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.IRankListAwardMessage
    public boolean getEffectOpen() {
        return this.effectOpen;
    }

    @Override // com.bytedance.android.livesdk.message.model.IRankListAwardMessage
    public int getGiftAssetId() {
        return this.giftAssetId;
    }

    @Override // com.bytedance.android.livesdk.message.model.IRankListAwardMessage
    public C0ALH getGradeMedal() {
        return this.gradeMedal;
    }

    @Override // com.bytedance.android.livesdk.message.model.IRankListAwardMessage
    public int getRank() {
        return this.rank;
    }

    @Override // com.bytedance.android.livesdk.message.model.IRankListAwardMessage
    public int getRankType() {
        return this.rankType;
    }

    @Override // com.bytedance.android.livesdk.message.model.IRankListAwardMessage
    public String getScheme() {
        return this.scheme;
    }

    @Override // com.bytedance.android.livesdk.message.model.IRankListAwardMessage
    public IText getText() {
        return this.text;
    }

    public boolean isEffectOpen() {
        return this.effectOpen;
    }

    public RankListAwardMessage() {
        this.type = MessageType.DAILY_RANK_AWARD;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RankListAwardMessage{, giftAssetId=");
        sb.append(this.giftAssetId);
        sb.append(", effectOpen=");
        sb.append(this.effectOpen);
        sb.append(", rankType=");
        sb.append(this.rankType);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setEffectOpen(boolean z) {
        this.effectOpen = z;
    }

    public void setGiftAssetId(int i) {
        this.giftAssetId = i;
    }

    public void setRankType(int i) {
        this.rankType = i;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IRankListAwardMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IRankListAwardMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
