package com.ss.android.ugc.aweme.feed.quick.helper;

import X.C1EWA;
import java.io.Serializable;

/* loaded from: classes46.dex */
public interface IArticleHalfScreenPanelCallback extends Serializable {
    public static final C1EWA Companion = new Object() { // from class: X.1EWA
    };

    String getSource();

    boolean isAddMask();

    void onPanelClose();

    void onPanelShow();

    void onShowHeightPercentChange(float f);
}
