package com.bytedance.android.livesdk.message.linker;

import X.C2435009Zh;
import X.C2566809ux;
import android.text.TextUtils;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiRtcInfo;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkmicInfoWithRtcInfoData extends FlexModelBase<ILinkmicInfoWithRtcInfoData> implements ILinkmicInfoWithRtcInfoData {

    @SerializedName("chorus_accompaniment_info")
    public C2435009Zh chorusAccompanimentInfo;

    @SerializedName("chorus_cdn_info")
    public C2566809ux chorusCDNInfo;

    @SerializedName("client_ui_info")
    public ClientUIInfo clientUIInfo;

    @SerializedName("function_type")
    public String functionType;

    @SerializedName("live_core_ext_info")
    public String liveCoreExtInfo;

    @SerializedName("main_anchor_linkmic_info")
    public AnchorLinkmicInfo mainAnchorLinkmicInfo;

    @SerializedName("multi_live_core_info")
    public MultiLiveCoreInfo multiLiveCoreInfo;

    @SerializedName("multi_rtc_info")
    public MultiRtcInfo multiRtcInfo;

    @SerializedName("play_modes")
    public List<Integer> playModes;

    @SerializedName(Scene.SCENE_SERVICE)
    public int scene;

    @SerializedName("sub_rtc_ext_info")
    public String subRtcExtInfo;

    @SerializedName("support_update_link_type")
    public boolean supportUpdateLinkType;

    @SerializedName("ui_layout")
    public int uiLayout;

    @SerializedName("vendor")
    public int vendor;

    @Override // com.bytedance.android.livesdk.message.linker.ILinkmicInfoWithRtcInfoData
    public C2435009Zh getChorusAccompanimentInfo() {
        return this.chorusAccompanimentInfo;
    }

    @Override // com.bytedance.android.livesdk.message.linker.ILinkmicInfoWithRtcInfoData
    public C2566809ux getChorusCDNInfo() {
        return this.chorusCDNInfo;
    }

    @Override // com.bytedance.android.livesdk.message.linker.ILinkmicInfoWithRtcInfoData
    public ClientUIInfo getClientUIInfo() {
        return this.clientUIInfo;
    }

    @Override // com.bytedance.android.livesdk.message.linker.ILinkmicInfoWithRtcInfoData
    public String getFunctionType() {
        return this.functionType;
    }

    @Override // com.bytedance.android.livesdk.message.linker.ILinkmicInfoWithRtcInfoData
    public String getLiveCoreExtInfo() {
        return this.liveCoreExtInfo;
    }

    @Override // com.bytedance.android.livesdk.message.linker.ILinkmicInfoWithRtcInfoData
    public AnchorLinkmicInfo getMainAnchorLinkmicInfo() {
        return this.mainAnchorLinkmicInfo;
    }

    @Override // com.bytedance.android.livesdk.message.linker.ILinkmicInfoWithRtcInfoData
    public IMultiLiveCoreInfoBridge getMultiLiveCoreInfo() {
        return this.multiLiveCoreInfo;
    }

    @Override // com.bytedance.android.livesdk.message.linker.ILinkmicInfoWithRtcInfoData
    public IMultiRtcInfoBridge getMultiRtcInfo() {
        return this.multiRtcInfo;
    }

    @Override // com.bytedance.android.livesdk.message.linker.ILinkmicInfoWithRtcInfoData
    public List<Integer> getPlayModes() {
        return this.playModes;
    }

    @Override // com.bytedance.android.livesdk.message.linker.ILinkmicInfoWithRtcInfoData
    public int getScene() {
        return this.scene;
    }

    @Override // com.bytedance.android.livesdk.message.linker.ILinkmicInfoWithRtcInfoData
    public String getSubRtcExtInfo() {
        return this.subRtcExtInfo;
    }

    @Override // com.bytedance.android.livesdk.message.linker.ILinkmicInfoWithRtcInfoData
    public int getUiLayout() {
        return this.uiLayout;
    }

    @Override // com.bytedance.android.livesdk.message.linker.ILinkmicInfoWithRtcInfoData
    public int getVendor() {
        return this.vendor;
    }

    @Override // com.bytedance.android.livesdk.message.linker.ILinkmicInfoWithRtcInfoData
    public boolean isSupportUpdateLinkType() {
        return this.supportUpdateLinkType;
    }

    public LinkmicInfoWithRtcInfoData() {
        super(ILinkmicInfoWithRtcInfoData.class);
    }

    @Override // com.bytedance.android.livesdk.message.linker.ILinkmicInfoWithRtcInfoData
    public boolean checkIsLegal() {
        AnchorLinkmicInfo anchorLinkmicInfo = this.mainAnchorLinkmicInfo;
        if (anchorLinkmicInfo != null && !TextUtils.isEmpty(anchorLinkmicInfo.linkmicIdStr) && !TextUtils.isEmpty(this.mainAnchorLinkmicInfo.rtcExtInfo)) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkmicInfoWithRtcInfoData{scene=");
        sb.append(this.scene);
        sb.append(", playModes=");
        sb.append(this.playModes);
        sb.append(", uiLayout=");
        sb.append(this.uiLayout);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
