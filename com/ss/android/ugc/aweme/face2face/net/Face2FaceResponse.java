package com.ss.android.ugc.aweme.face2face.net;

import X.C1361530lQS;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.face2face.bean.ApiBaseLogResponse;
import com.ss.android.ugc.aweme.face2face.v2.api.model.InstantShareMessageStruct;
import java.util.List;

/* loaded from: classes24.dex */
public class Face2FaceResponse extends ApiBaseLogResponse {

    @SerializedName("nearby_item_list")
    public List<C1361530lQS> b;

    @SerializedName("backup_item_list")
    public List<C1361530lQS> c;

    @SerializedName("notice_list")
    public List<Face2FaceNotice> d;

    @SerializedName("interval")
    public int e;

    @SerializedName("no_f2f_group")
    public boolean f;

    @SerializedName("share_inbox")
    public List<InstantShareMessageStruct> g;

    @SerializedName("need_back_up")
    public boolean h;

    @SerializedName("strategy")
    public int i;
    public boolean j;
}
