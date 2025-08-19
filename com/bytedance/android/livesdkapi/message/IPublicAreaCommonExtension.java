package com.bytedance.android.livesdkapi.message;

import X.C0A7A;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IPublicAreaCommonExtension extends InterfaceC21248217yn<IPublicAreaCommon>, IPublicAreaCommon {
    public static final C0A7A Companion = C0A7A.LIZ;

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    boolean getNeedFilterDisplay();

    void setNeedFilterDisplay(boolean z);
}
