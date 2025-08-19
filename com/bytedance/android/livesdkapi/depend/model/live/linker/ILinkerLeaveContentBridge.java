package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0A6B;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkerLeaveContentBridge extends FlexModel<ILinkerLeaveContentBridge> {
    public static final C0A6B Companion = new Object() { // from class: X.0A6B
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    /* synthetic */ int getLeaveSource();

    /* synthetic */ List<IAnchorLinkUserBridge> getLinkUsers();

    /* synthetic */ Map<Long, IRoomLinkerContentBridge> getLinkerContentMap();

    /* synthetic */ List<IAnchorLinkUserBridge> getPreOnlineUsers();

    String getUserId();

    String getUserIdStr();

    /* synthetic */ long getVersion();
}
