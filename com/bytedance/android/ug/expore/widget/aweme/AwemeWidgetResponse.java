package com.bytedance.android.ug.expore.widget.aweme;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;

/* loaded from: classes17.dex */
public final class AwemeWidgetResponse extends BaseResponse implements Serializable {

    @SerializedName("data")
    public final AwemeWidgetInfo data;

    public final AwemeWidgetInfo getData() {
        return this.data;
    }
}
