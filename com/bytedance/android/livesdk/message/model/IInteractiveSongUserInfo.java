package com.bytedance.android.livesdk.message.model;

import X.C269170Aa0;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IInteractiveSongUserInfo extends FlexModel<IInteractiveSongUserInfo> {
    public static final C269170Aa0 Companion = new Object() { // from class: X.0Aa0
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getAvatarThumbFlex();

    String getHighScoreSongCount();

    String getHighScoreSongCountFlex();

    long getHitMidiRecordABTest();

    String getIdString();

    String getKtvComponentLyricTextFirstLine();

    int getKtvComponentLyricTextSecondLine();

    String getKtvComponentLyricTextSecondLineFlex();

    int getKtvLyricTextFlex();

    String getKtvStageMicPosTagText();

    String getNickNameFlex();

    boolean isSupportHighRiskHandleVersion();

    void setAvatarThumbFlex(IImageModel iImageModel);

    void setHighScoreSongCountFlex(String str);

    void setIdString(String str);

    void setKtvComponentLyricTextSecondLineFlex(String str);

    void setKtvLyricTextFlex(int i);

    void setNickNameFlex(String str);
}
