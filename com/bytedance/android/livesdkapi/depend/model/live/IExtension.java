package com.bytedance.android.livesdkapi.depend.model.live;

import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes16.dex */
public interface IExtension extends FlexModel<IExtension> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IClip getCameraClip();

    IClip getCameraClipCustom();

    int getCameraHidden();

    int getCameraHorizontalHidden();

    ILiveCoreSDKData.ICameraHorizontalPosition getCameraHorizontalPosition();

    int getCameraHorizontalType();

    int getCameraVerticalType();

    int getDisplayMode();

    IClip getGameClip();

    int getGameHidden();

    String getGameRoomIdStr();

    int getLayout();

    String getMultiViewData();
}
