package com.bytedance.android.livesdk.vs.model;

import X.C0ABZ;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.model.live.IBannerInfo;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface VSBannerInfo extends InterfaceC21248217yn<IBannerInfo>, IBannerInfo {
    public static final C0ABZ Companion = C0ABZ.LIZ;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBannerInfo, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBannerInfo, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getContainerType();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    String getH5Url();

    String getLynxUrl();

    boolean isLynxContainerEnabled();

    void setContainerType(long j);

    void setH5Url(String str);

    void setLynxUrl(String str);
}
