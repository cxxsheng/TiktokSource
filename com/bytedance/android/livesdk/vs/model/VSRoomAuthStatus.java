package com.bytedance.android.livesdk.vs.model;

import X.C0AC3;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes34.dex */
public interface VSRoomAuthStatus extends InterfaceC21248217yn<IRoomAuthStatus>, IRoomAuthStatus {
    public static final C0AC3 Companion = C0AC3.LIZ;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    long getInteractiveComponent();

    long getSeek();

    long getSelectionEntrance();

    boolean isEnableEpisodeInteractive();

    void setInteractiveComponent(long j);

    void setSeek(long j);

    void setSelectionEntrance(long j);
}
