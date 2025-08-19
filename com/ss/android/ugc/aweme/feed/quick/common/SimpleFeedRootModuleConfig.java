package com.ss.android.ugc.aweme.feed.quick.common;

import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public final class SimpleFeedRootModuleConfig {
    public boolean LIZ = true;
    public boolean LIZIZ = true;
    public boolean LIZJ = true;
    public boolean LIZLLL = true;
    public final List<QUIModule> LJ = new ArrayList();
    public QIPresenter LJFF;

    public final SimpleFeedRootModuleConfig enableLongPress(boolean z) {
        this.LIZJ = z;
        return this;
    }

    public final SimpleFeedRootModuleConfig enablePinch(boolean z) {
        this.LIZLLL = z;
        return this;
    }

    public final SimpleFeedRootModuleConfig leftModuleVisible(boolean z) {
        this.LIZIZ = z;
        return this;
    }

    public final SimpleFeedRootModuleConfig rightModuleVisible(boolean z) {
        this.LIZ = z;
        return this;
    }
}
