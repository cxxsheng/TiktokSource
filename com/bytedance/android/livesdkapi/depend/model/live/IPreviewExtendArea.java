package com.bytedance.android.livesdkapi.depend.model.live;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IPreviewExtendArea extends FlexModel<IPreviewExtendArea> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IActionConfig getActionCfg();

    List<IPart> getBottomPart();

    String getButtonPart();

    Integer getEnableClickableArea();

    IImageModel getExtendIcon();

    String getExtendPreText();

    String getExtendText();

    int getExtendType();

    String getExtra();

    String getExtraBusiness();

    Map<String, String> getExtraEnterRoom();

    int getIcontype();

    List<IPart> getMidPart();

    boolean getNeedDelimiter();

    Boolean getNoNeedPoll();

    String getPassThroughJson();

    List<IPart> getRightPart();

    Boolean getUseJson();

    int getUseMarquee();

    Integer getVersion();

    boolean useWithTitleConfig();
}
