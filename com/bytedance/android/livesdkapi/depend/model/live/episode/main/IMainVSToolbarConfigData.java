package com.bytedance.android.livesdkapi.depend.model.live.episode.main;

import X.C0A1P;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes34.dex */
public interface IMainVSToolbarConfigData extends InterfaceC21248217yn<IVSToolbarConfigData>, IVSToolbarConfigData {
    public static final C0A1P Companion = C0A1P.LIZ;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getExtra();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    void setExtra(String str);
}
