package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.RoomCartV2")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class RoomCartV2 extends FlexModelBase<IRoomCartV2> implements IRoomCartV2 {

    @SerializedName("show_cart")
    public int showCart;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomCartV2
    public int getShowCart() {
        return this.showCart;
    }

    public RoomCartV2() {
        super(IRoomCartV2.class);
    }
}
