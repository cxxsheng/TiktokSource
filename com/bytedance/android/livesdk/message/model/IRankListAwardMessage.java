package com.bytedance.android.livesdk.message.model;

import X.C0ALH;
import X.C953200anr;
import X.InterfaceC1638720sdX;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes16.dex */
public interface IRankListAwardMessage extends FlexModel<IRankListAwardMessage>, InterfaceC1638720sdX {
    public static final C953200anr Companion = new Object() { // from class: X.0anr
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getAssetImage();

    @Override // X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    boolean getEffectOpen();

    int getGiftAssetId();

    C0ALH getGradeMedal();

    int getRank();

    int getRankType();

    String getScheme();

    IText getText();

    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
