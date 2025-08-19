package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class MarkDetail extends FlexModelBase<IMarkDetail> implements IMarkDetail {

    @SerializedName("item_mark_list_v1")
    public List<String> itemMarkList1;

    @SerializedName("item_mark_list_v2")
    public List<String> item_MarkList2;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IMarkDetail
    public List<String> getItemMarkList1() {
        return this.itemMarkList1;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IMarkDetail
    public List<String> getItem_MarkList2() {
        return this.item_MarkList2;
    }

    public MarkDetail() {
        super(IMarkDetail.class);
    }
}
