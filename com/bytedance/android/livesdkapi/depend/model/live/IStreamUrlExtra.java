package com.bytedance.android.livesdkapi.depend.model.live;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IStreamUrlExtra extends FlexModel<IStreamUrlExtra> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    AdaptionInfo getAdaptionInfo();

    int getAnchorInteractProfile();

    int getAudienceInteractProfile();

    int getBitrateAdaptStrategy();

    int getDefaultBitrate();

    int getFPS();

    float getGopSec();

    int getHeight();

    long getHeightFlex();

    int getMaxBitrate();

    int getMinBitrate();

    String getNgbPushUrl();

    String getNgbPushUrlPrefix();

    int getProfile();

    ISrConfig getSrConfig();

    int getWidth();

    long getWidthFlex();

    boolean isEnableH265();

    boolean isHardwareEncode();

    boolean isRoi();

    boolean isSwRoi();
}
