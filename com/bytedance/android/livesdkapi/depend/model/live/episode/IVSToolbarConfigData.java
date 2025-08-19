package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C1943007cX;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes34.dex */
public interface IVSToolbarConfigData extends FlexModel<IVSToolbarConfigData> {
    public static final C1943007cX Companion = new Object() { // from class: X.07cX
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getBottomIcon();

    int getDisplayType();

    IImageModel getDynamicBottomIcon();

    IImageModel getDynamicIcon();

    IImageModel getIcon();

    String getSchema();

    int getToolbarType();

    IImageModel getVerticalIcon();

    void setDisplayType(int i);

    void setToolbarType(int i);

    void setVerticalIcon(IImageModel iImageModel);
}
