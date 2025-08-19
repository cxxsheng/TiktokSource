package com.ss.android.ugc.aweme.bizmodule.common.innerpush.model;

import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrouponInnerPushWidgetData extends BannerInfo {
    public final GrouponInnerPushStruct grouponInnerPushStruct;

    public final GrouponInnerPushStruct getGrouponInnerPushStruct() {
        return this.grouponInnerPushStruct;
    }

    public GrouponInnerPushWidgetData(GrouponInnerPushStruct grouponInnerPushStruct) {
        Intrinsics.checkNotNullParameter(grouponInnerPushStruct, "grouponInnerPushStruct");
        this.grouponInnerPushStruct = grouponInnerPushStruct;
    }
}
