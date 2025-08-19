package com.bytedance.android.livesdk.message.model;

import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class OrderInfo extends FlexModelBase<IOrderInfo> implements IOrderInfo {

    @SerializedName("has_added")
    public boolean hasAdded;

    @SerializedName("order_count")
    public long orderCount;

    @SerializedName("score")
    public long score;

    @SerializedName("top_user")
    public InteractiveSongUserInfo topUser;

    @Override // com.bytedance.android.livesdk.message.model.IOrderInfo
    public IInteractiveSongUserInfo getTopUserFlex() {
        return this.topUser;
    }

    public OrderInfo() {
        super(IOrderInfo.class);
        this.topUser = new InteractiveSongUserInfo();
        this.score = 0L;
        this.orderCount = 0L;
        this.hasAdded = false;
    }

    @Override // com.bytedance.android.livesdk.message.model.IOrderInfo
    public void setTopUserFlex(IInteractiveSongUserInfo iInteractiveSongUserInfo) {
        this.topUser = (InteractiveSongUserInfo) iInteractiveSongUserInfo;
    }
}
