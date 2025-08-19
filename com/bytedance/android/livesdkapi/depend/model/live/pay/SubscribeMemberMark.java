package com.bytedance.android.livesdkapi.depend.model.live.pay;

import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class SubscribeMemberMark extends FlexModelBase<ISubscribeMemberMark> implements ISubscribeMemberMark {

    @SerializedName("subscribe_member_watch_free")
    public boolean subscribeMemberFree;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ISubscribeMemberMark
    public boolean getSubscribeMemberFree() {
        return this.subscribeMemberFree;
    }

    public SubscribeMemberMark() {
        super(ISubscribeMemberMark.class);
    }
}
