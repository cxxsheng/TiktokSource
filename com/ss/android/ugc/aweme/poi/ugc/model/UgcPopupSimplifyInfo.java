package com.ss.android.ugc.aweme.poi.ugc.model;

import X.C20605815dN;
import X.C368240EPb;
import java.io.Serializable;

/* loaded from: classes38.dex */
public abstract class UgcPopupSimplifyInfo implements Serializable {
    public static final C20605815dN Companion = new Object() { // from class: X.15dN
    };
    public boolean isSelected;

    public abstract String getId();

    public abstract String getName();

    public abstract String getPoiScore();

    public abstract String getScoreDistanceText();

    public abstract C368240EPb getScoreInfo();

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }
}
