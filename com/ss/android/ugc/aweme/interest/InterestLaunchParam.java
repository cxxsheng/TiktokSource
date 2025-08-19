package com.ss.android.ugc.aweme.interest;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class InterestLaunchParam implements Serializable {
    public final int defaultLandingTab;
    public final String enterFrom;
    public final String enterMethod;
    public final String eventType;
    public final List<InterestLabel> interestLabelList;
    public final boolean isMulti;
    public final String title;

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

    public final String getTitle() {
        return this.title;
    }

    public final boolean isMulti() {
        return this.isMulti;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterMethod:");
        sb.append(this.enterMethod);
        sb.append(", enterFrom:");
        sb.append(this.enterFrom);
        sb.append(", eventType:");
        sb.append(this.eventType);
        sb.append(", isMulti:");
        sb.append(this.isMulti);
        sb.append(", interestLabelList:");
        sb.append(this.interestLabelList);
        sb.append(", title:");
        sb.append(this.title);
        sb.append(", defaultLandingTab:");
        sb.append(this.defaultLandingTab);
        sb.append(", ");
        return StringBuilderCache.release(sb);
    }

    public InterestLaunchParam(String enterMethod, String enterFrom, String eventType, boolean z, List<InterestLabel> interestLabelList, String title, int i) {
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
    }
}
