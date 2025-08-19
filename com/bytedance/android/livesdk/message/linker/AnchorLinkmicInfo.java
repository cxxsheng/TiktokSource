package com.bytedance.android.livesdk.message.linker;

import android.text.TextUtils;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class AnchorLinkmicInfo extends FlexModelBase<IAnchorLinkmicInfo> implements IAnchorLinkmicInfo {

    @SerializedName("use_backup_stream")
    public boolean isUseBackup;

    @SerializedName("linkmic_id_str")
    public String linkmicIdStr;

    @SerializedName("rtc_ext_info")
    public String rtcExtInfo;

    @Override // com.bytedance.android.livesdk.message.linker.IAnchorLinkmicInfo
    public String getRtcExtInfo() {
        return this.rtcExtInfo;
    }

    @Override // com.bytedance.android.livesdk.message.linker.IAnchorLinkmicInfo
    public boolean isUseBackup() {
        return this.isUseBackup;
    }

    public AnchorLinkmicInfo() {
        super(IAnchorLinkmicInfo.class);
    }

    @Override // com.bytedance.android.livesdk.message.linker.IAnchorLinkmicInfo
    public String getLinkmicIdStr() {
        if (TextUtils.isEmpty(this.linkmicIdStr)) {
            return "";
        }
        return this.linkmicIdStr;
    }

    @Override // com.bytedance.android.livesdk.message.linker.IAnchorLinkmicInfo
    public void setUseBackup(boolean z) {
        this.isUseBackup = z;
    }
}
