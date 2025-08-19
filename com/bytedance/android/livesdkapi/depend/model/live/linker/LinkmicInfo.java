package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.LinkmicInfo")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class LinkmicInfo extends FlexModelBase<ILinkMicInfo> implements ILinkMicInfo {

    @SerializedName("joinable")
    public boolean isJoinable;

    @SerializedName("access_key")
    public String mAccessKey;

    @SerializedName("rtc_app_id")
    public String mAppId;

    @SerializedName("rtc_app_sign")
    public String mAppSign;

    @SerializedName("confluence_type")
    public int mConfluenceType;

    @SerializedName("link_mic_id")
    public long mInteractId;

    @SerializedName("linkmic_id_str")
    public String mInteractIdStr;

    @SerializedName("rtc_ext_info")
    public String mRtcInfo;

    @SerializedName("vendor")
    public int mVendor;

    public LinkmicInfo() {
        super(ILinkMicInfo.class);
    }
}
