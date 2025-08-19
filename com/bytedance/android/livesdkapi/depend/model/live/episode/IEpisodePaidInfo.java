package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public interface IEpisodePaidInfo extends FlexModel<IEpisodePaidInfo> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getFeedFreeDuration();

    long getFreeDuration();

    List<? extends IVSFreeViewRange> getFreeViewRanges();

    List<? extends IItemDetail> getItemsDetail();

    int getPaidType();

    IEpisodeVideo getVideoInfo();

    int getViewRight();

    boolean isIsDelivery();
}
