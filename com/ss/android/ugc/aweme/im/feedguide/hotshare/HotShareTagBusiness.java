package com.ss.android.ugc.aweme.im.feedguide.hotshare;

import X.C03XB;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.tag.ITagBusiness;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HotShareTagBusiness implements ITagBusiness {
    public static volatile HotShareTagBusiness LIZIZ;
    public final int LIZ = 100;

    public static HotShareTagBusiness LJ() {
        if (LIZIZ == null) {
            synchronized (HotShareTagBusiness.class) {
                if (LIZIZ == null) {
                    LIZIZ = new HotShareTagBusiness();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.ITagBusiness
    public final boolean LIZIZ(C03XB c03xb) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.ITagBusiness
    public final boolean LIZJ(C03XB c03xb) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.ITagBusiness
    public final int getType() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.ITagBusiness
    public final boolean LIZLLL(C03XB tagContext) {
        Intrinsics.checkNotNullParameter(tagContext, "tagContext");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.ITagBusiness
    public final void LIZ(C03XB c03xb) {
        String groupIdForMob;
        String str = c03xb.LIZIZ;
        Aweme aweme = c03xb.LIZ;
        String authorUid = null;
        if (aweme != null) {
            groupIdForMob = aweme.getGroupIdForMob();
        } else {
            groupIdForMob = null;
        }
        Aweme aweme2 = c03xb.LIZ;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (IMExtensionsKt.isNonNullOrEmpty(str)) {
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
        }
        if (IMExtensionsKt.isNonNullOrEmpty(groupIdForMob)) {
            eventMapBuilderNewBuilder.appendParam("group_id", groupIdForMob);
        }
        if (IMExtensionsKt.isNonNullOrEmpty(authorUid)) {
            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hot_share_anchor_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.feedguide.hotshare.HotShareTagBusiness", "com.ss.android.ugc.aweme.im.feedguide.hotshare.HotShareTagBusiness", "logHotShareAnchorEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
