package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0AAL;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkerUpdateLinkTypeForceOpenCameraContent extends FlexModel<ILinkerUpdateLinkTypeForceOpenCameraContent> {
    public static final C0AAL Companion = C0AAL.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getFromOpenId();

    Long getFromUserId();

    Integer getLinkType();

    ILinkmicMediaInfoBridge getLinkmicMediaInfo();

    String getToOpenId();

    Long getToUserId();

    String getToast();
}
