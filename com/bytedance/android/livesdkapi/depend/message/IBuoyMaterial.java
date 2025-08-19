package com.bytedance.android.livesdkapi.depend.message;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBuoyMaterial extends FlexModel<IBuoyMaterial> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getAdvanScatterDecoA();

    IImageModel getAdvanScatterDecoB();

    IImageModel getBuoyBall();

    IImageModel getBuoyTailing();

    IImageModel getUnivScatterDecoA();

    IImageModel getUnivScatterDecoB();

    IImageModel getUnivScatterDecoC();
}
