package com.ss.android.ugc.aweme.feed.bottombtn.framework.service;

import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import java.util.Map;

/* loaded from: classes13.dex */
public interface IFeedBottomBtnPresenter extends QIPresenter {

    public static final class DefaultImpls {
        public static Map<String, String> provideShowTrackParams(IFeedBottomBtnPresenter iFeedBottomBtnPresenter) {
            return null;
        }
    }

    void N(String str);

    Map<String, String> provideShowTrackParams();
}
