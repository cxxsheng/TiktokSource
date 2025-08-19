package com.ss.android.ugc.aweme.interest.model;

import X.C2268951Dkg;
import com.ss.android.ugc.aweme.interest.InterestLabel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class InterestPageParam implements QModel, Serializable {
    public final Lazy _tabManager$delegate;
    public final int defaultLandingTab;
    public final String enterFrom;
    public final String enterMethod;
    public final String eventType;
    public final List<InterestLabel> interestLabelList;
    public final boolean isMulti;
    public int selectTabPosition;
    public final String title;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public int modelType() {
        return 0;
    }

    public final int getDefaultLandingTab() {
        return this.defaultLandingTab;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final List<InterestLabel> getInterestLabelList() {
        return this.interestLabelList;
    }

    public final int getSelectTabPosition() {
        return this.selectTabPosition;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isMulti() {
        return this.isMulti;
    }

    public final C2268951Dkg getTabManager() {
        return (C2268951Dkg) this._tabManager$delegate.getValue();
    }

    public final void setSelectTabPosition(int i) {
        this.selectTabPosition = i;
    }

    public InterestPageParam(String enterMethod, String enterFrom, String eventType, boolean z, List<InterestLabel> interestLabelList, String title, int i) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(interestLabelList, "interestLabelList");
        Intrinsics.checkNotNullParameter(title, "title");
        this.enterMethod = enterMethod;
        this.enterFrom = enterFrom;
        this.eventType = eventType;
        this.isMulti = z;
        this.interestLabelList = interestLabelList;
        this.title = title;
        this.defaultLandingTab = i;
        this._tabManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 164));
    }
}
