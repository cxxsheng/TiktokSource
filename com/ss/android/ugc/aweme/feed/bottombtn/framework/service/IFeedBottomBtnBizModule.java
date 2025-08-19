package com.ss.android.ugc.aweme.feed.bottombtn.framework.service;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.List;

/* loaded from: classes13.dex */
public interface IFeedBottomBtnBizModule {
    List<String> LIZ(QModel qModel);

    boolean LIZIZ(VideoItemParams videoItemParams, String str);

    IFeedBottomBtnPresenter createPresenter(IFeedBottomBtnAbility iFeedBottomBtnAbility);

    View createView(Context context, ViewGroup viewGroup);
}
