package com.bytedance.android.livesdk.message.model;

import X.InterfaceC1626680sK7;
import X.InterfaceC1638720sdX;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IPrizeNoticeMessage extends FlexModel<IPrizeNoticeMessage>, InterfaceC1638720sdX {

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface IImageInfo extends FlexModel<IImageInfo> {
        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getAssetId();

    @Override // X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    Map<String, String> getExtra();

    IImageInfo getImageInfo();

    IImageModel getLandscapeBgImg();

    String getLandscapeContent();

    long getPlayPriority();

    int getSceneContextId();

    InterfaceC1626680sK7 getVideoCallback();

    void setAssetId(long j);

    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);

    void setVideoCallback(InterfaceC1626680sK7 interfaceC1626680sK7);
}
