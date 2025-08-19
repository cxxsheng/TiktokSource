package com.bytedance.android.livesdk.message.model;

import X.C259970A0q;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.chatroom.model.RoomTextBgStyle;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface RoomTextBg extends FlexModel<RoomTextBg> {
    public static final C259970A0q Companion = C259970A0q.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getDescription();

    RoomTextBgStyle getDescriptionStyle();

    long getId();

    String getShowId();

    String getTitle();

    RoomTextBgStyle getTitleStyle();

    long getVersion();

    void setDescription(String str);

    void setDescriptionStyle(RoomTextBgStyle roomTextBgStyle);

    void setId(long j);

    void setShowId(String str);

    void setTitle(String str);

    void setTitleStyle(RoomTextBgStyle roomTextBgStyle);

    void setVersion(long j);
}
