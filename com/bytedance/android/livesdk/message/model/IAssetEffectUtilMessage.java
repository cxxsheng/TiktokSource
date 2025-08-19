package com.bytedance.android.livesdk.message.model;

import X.C1638950sdu;
import X.InterfaceC1638630sdO;
import X.InterfaceC1638720sdX;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.IEffectUtilImageInfo;
import com.bytedance.android.livesdk.gift.model.IEffectUtilTextInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface IAssetEffectUtilMessage extends FlexModel<IAssetEffectUtilMessage>, InterfaceC1638720sdX, InterfaceC1638630sdO {
    public static final C1638950sdu Companion = new Object() { // from class: X.0sdu
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getAssetId();

    @Override // X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    String getDressId();

    String getFinishSelfSchema();

    /* synthetic */ IBaseUser getFromUser();

    /* synthetic */ long getGiftTimeStamp();

    List<IEffectUtilImageInfo> getImageList();

    @Override // X.InterfaceC1638630sdO
    /* synthetic */ String getLogId();

    /* synthetic */ Map<Integer, Long> getMaps();

    long getPrice();

    long getPriority();

    IText getText();

    long getTextHeight();

    List<IEffectUtilTextInfo> getTextList();

    Map<String, ITextPiece> getTextPieceOverrides();

    long getTextWidth();

    /* synthetic */ IBaseUser getToUser();

    String getTracking();

    boolean isLocalExt();

    void setAssetId(long j);

    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);

    /* synthetic */ void setFromUser(IBaseUser iBaseUser);

    /* synthetic */ void setGiftTimeStamp(long j);

    /* synthetic */ void setLogId(String str);

    /* synthetic */ void setMaps(Map<Integer, Long> map);

    /* synthetic */ void setTimeStampMap(int i, long j);

    /* synthetic */ void setToUser(IBaseUser iBaseUser);
}
