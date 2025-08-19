package com.bytedance.android.livesdk.message.linker;

import X.C2435009Zh;
import X.C2566809ux;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes52.dex */
public interface ILinkmicInfoWithRtcInfoData extends FlexModel<ILinkmicInfoWithRtcInfoData> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    boolean checkIsLegal();

    C2435009Zh getChorusAccompanimentInfo();

    C2566809ux getChorusCDNInfo();

    ClientUIInfo getClientUIInfo();

    String getFunctionType();

    String getLiveCoreExtInfo();

    IAnchorLinkmicInfo getMainAnchorLinkmicInfo();

    IMultiLiveCoreInfoBridge getMultiLiveCoreInfo();

    IMultiRtcInfoBridge getMultiRtcInfo();

    List<Integer> getPlayModes();

    int getScene();

    String getSubRtcExtInfo();

    int getUiLayout();

    int getVendor();

    boolean isSupportUpdateLinkType();
}
