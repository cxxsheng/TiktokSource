package com.bytedance.android.livesdkapi.depend.model.live.circleinfo;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.data.CircleInfo")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class CircleInfo extends FlexModelBase<ICircleInfo> implements ICircleInfo {

    @SerializedName("cover_img")
    public ImageModel circleCover;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String circleDesc;

    @SerializedName("id")
    public long circleId;

    @SerializedName("name")
    public String circleName;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.circleinfo.ICircleInfo
    public IImageModel getCircleCover() {
        return this.circleCover;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.circleinfo.ICircleInfo
    public String getCircleDesc() {
        return this.circleDesc;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.circleinfo.ICircleInfo
    public long getCircleId() {
        return this.circleId;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.circleinfo.ICircleInfo
    public String getCircleName() {
        return this.circleName;
    }

    public CircleInfo() {
        super(ICircleInfo.class);
    }
}
