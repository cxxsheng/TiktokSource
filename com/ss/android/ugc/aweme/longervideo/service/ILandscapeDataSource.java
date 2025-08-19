package com.ss.android.ugc.aweme.longervideo.service;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewpager.AsyncQListDataSource;
import com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource;

/* loaded from: classes45.dex */
public interface ILandscapeDataSource extends QListDataSource {

    public static final class DefaultImpls {
        public static boolean checkItemValid(ILandscapeDataSource iLandscapeDataSource, Aweme aweme) {
            return false;
        }

        public static AsyncQListDataSource getAsyncQListDataSource(ILandscapeDataSource iLandscapeDataSource) {
            return null;
        }
    }

    boolean checkItemValid(Aweme aweme);

    LandscapeListData getInputListData();

    LandscapeListData getOutputListData();

    void setInputListData(LandscapeListData landscapeListData);

    void setOutputListData(LandscapeListData landscapeListData);
}
