package com.ss.android.ugc.aweme.horizon.presenter;

import com.bytedance.android.horizon.presenter.IHorizonViewPresenter;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;

/* loaded from: classes28.dex */
public interface ICommonHorizonViewPresenter extends IHorizonViewPresenter {
    void bindModel(CommonHorizonModel commonHorizonModel);

    boolean isDynamicPresenter();

    boolean isMeetCondition(CommonHorizonModel commonHorizonModel);

    void onClipProgressFull(int i);

    void setCurrentPosition(int i, boolean z, long j, boolean z2, boolean z3);
}
