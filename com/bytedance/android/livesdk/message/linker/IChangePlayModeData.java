package com.bytedance.android.livesdk.message.linker;

import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IChangePlayModeData extends FlexModel<IChangePlayModeData> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    ClientUIInfo getClientUIInfo();

    List<IAnchorLinkUserBridge> getLinkedUsers();

    Map<Long, IRoomLinkerContentBridge> getLinkerContentMap();

    String getLiveCoreExtInfo();

    IMultiLiveCoreInfoBridge getMultiLiveCoreInfo();

    IMultiRtcInfoBridge getMultiRtcInfo();

    List<Integer> getPlayModes();

    String getRtcExtInfo();

    long getVersion();
}
