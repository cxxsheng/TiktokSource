package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.FilterWord")
/* loaded from: classes51.dex */
public class FilterWordToutiao {

    @SerializedName("id")
    public String id;

    @SerializedName("is_selected")
    public boolean isSelected;

    @SerializedName("name")
    public String name;
}
