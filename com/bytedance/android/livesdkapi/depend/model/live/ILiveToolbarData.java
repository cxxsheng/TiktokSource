package com.bytedance.android.livesdkapi.depend.model.live;

import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.model.live.toolbar.ToolbarExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.toolbar.ToolbarPermutation;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface ILiveToolbarData extends FlexModel<ILiveToolbarData> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    ToolbarExtraInfo getExtraInfo();

    List<IToolbarComponentData> getLandScapeTop();

    Integer getMaxCount();

    int getMaxCountLandscape();

    List<IToolbarComponentData> getMorePanelDataList();

    ToolbarPermutation getRules();

    Map<Integer, IToolbarComponentSkin> getSkinResource();

    List<IToolbarComponentData> getToolbarDataList();

    void setToolbarDataList(List<? extends IToolbarComponentData> list);
}
