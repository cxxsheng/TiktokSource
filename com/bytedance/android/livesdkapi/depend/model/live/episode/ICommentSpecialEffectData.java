package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public interface ICommentSpecialEffectData extends FlexModel<ICommentSpecialEffectData> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getCommentSpecialEffectType();

    String getEffectTypeSdkKey();

    String getMEffectTypeSdkKey();

    int getMMaxCommentCountPerEffect();

    List<? extends ITimeRange> getMaskedOffsetList();

    int getMaxCommentCountPerEffect();

    long getSpecialEffectInterval();

    boolean isSupportSpecialEffectComment();

    void setCommentSpecialEffectType(int i);

    void setEffectTypeSdkKey(String str);

    void setMaxCommentCountPerEffect(int i);

    void setSpecialEffectInterval(long j);
}
