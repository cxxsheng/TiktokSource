package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0CAM;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface ILinkerLinkedListChangeContent extends FlexModel<ILinkerLinkedListChangeContent> {
    public static final C0CAM Companion = new Object() { // from class: X.0CAM
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    /* synthetic */ List<IAnchorLinkUserBridge> getLinkUsers();

    /* synthetic */ Map<Long, IRoomLinkerContentBridge> getLinkerContentMap();

    /* synthetic */ List<IAnchorLinkUserBridge> getPreOnlineUsers();

    /* synthetic */ int getPushType();

    int getUpdateMode();

    /* synthetic */ long getVersion();

    boolean isTimerPush();
}
