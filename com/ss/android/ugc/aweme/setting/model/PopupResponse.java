package com.ss.android.ugc.aweme.setting.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes17.dex */
public class PopupResponse extends BaseResponse {

    @SerializedName("popups")
    public List<PopupSetting> popups;

    public final List<PopupSetting> LJJLIIIJLJLI() {
        return this.popups;
    }
}
