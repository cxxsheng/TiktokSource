package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.livesdk.gift.model.IBannerInRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class BannerInRoom extends FlexModelBase<IBannerInRoom> implements IBannerInRoom {

    @SerializedName("action_type")
    public int actionType;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("frame_type")
    public int frameType;

    @SerializedName("height")
    public int height;

    @SerializedName("id")
    public long id;

    @SerializedName("image")
    public IImageModel image;

    @SerializedName("priority")
    public int priority;

    @SerializedName("schema_url")
    public String schemaUrl;

    @SerializedName("text")
    public String text;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("tracking_type")
    public List<String> trackingTypes;

    @SerializedName("uid")
    public long uid;

    @SerializedName("width")
    public int width;

    @Override // com.bytedance.android.livesdk.gift.model.IBannerInRoom
    public int getActionType() {
        return this.actionType;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IBannerInRoom
    public String getExtra() {
        return this.extra;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IBannerInRoom
    public int getFrameType() {
        return this.frameType;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IBannerInRoom
    public int getHeight() {
        return this.height;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IBannerInRoom
    public long getId() {
        return this.id;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IBannerInRoom
    public IImageModel getImage() {
        return this.image;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IBannerInRoom
    public int getPriority() {
        return this.priority;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IBannerInRoom
    public String getSchemaUrl() {
        return this.schemaUrl;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IBannerInRoom
    public String getText() {
        return this.text;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IBannerInRoom
    public String getTitle() {
        return this.title;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IBannerInRoom
    public List<String> getTrackingTypes() {
        return this.trackingTypes;
    }

    public long getUid() {
        return this.uid;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IBannerInRoom
    public int getWidth() {
        return this.width;
    }

    public BannerInRoom() {
        super(IBannerInRoom.class);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BannerInRoom{id=");
        sb.append(this.id);
        sb.append(", title='");
        sb.append(this.title);
        sb.append('\'');
        sb.append(", image=");
        sb.append(this.image);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", schemaUrl='");
        sb.append(this.schemaUrl);
        sb.append('\'');
        sb.append(", text='");
        sb.append(this.text);
        sb.append('\'');
        sb.append(", actionType=");
        sb.append(this.actionType);
        sb.append(", priority=");
        sb.append(this.priority);
        sb.append(", frameType=");
        sb.append(this.frameType);
        sb.append(", extra='");
        sb.append(this.extra);
        sb.append('\'');
        sb.append(", uid=");
        sb.append(this.uid);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IBannerInRoom
    public void setActionType(int i) {
        this.actionType = i;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IBannerInRoom
    public void setHeight(int i) {
        this.height = i;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setPriority(int i) {
        this.priority = i;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IBannerInRoom
    public void setSchemaUrl(String str) {
        this.schemaUrl = str;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IBannerInRoom
    public void setText(String str) {
        this.text = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IBannerInRoom
    public void setTrackingTypes(List<String> list) {
        this.trackingTypes = list;
    }

    public void setUid(long j) {
        this.uid = j;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IBannerInRoom
    public void setWidth(int i) {
        this.width = i;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IBannerInRoom
    public void setImage(IImageModel iImageModel) {
        this.image = (IImageModel) ModelUtilsKt.LIZ(IImageModel.class, iImageModel);
    }
}
