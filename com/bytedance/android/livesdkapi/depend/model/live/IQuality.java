package com.bytedance.android.livesdkapi.depend.model.live;

import X.InterfaceC20886516hY;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import java.io.Serializable;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes16.dex */
public interface IQuality extends FlexModel<IQuality>, Serializable, InterfaceC20886516hY {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC20886516hY
    int getDisable();

    String getEncodeFormat();

    int getFps();

    int getLevel();

    String getName();

    String getResolution();

    @Override // X.InterfaceC20886516hY
    String getSdkKey();

    String getSubName();

    boolean isEnable();
}
