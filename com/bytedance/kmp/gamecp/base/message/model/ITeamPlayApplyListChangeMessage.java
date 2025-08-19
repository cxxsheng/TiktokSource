package com.bytedance.kmp.gamecp.base.message.model;

import X.InterfaceC1638720sdX;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ITeamPlayApplyListChangeMessage extends FlexModel<ITeamPlayApplyListChangeMessage>, InterfaceC1638720sdX {
    @Override // 
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // 
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
