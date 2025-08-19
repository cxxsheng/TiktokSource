package com.ss.android.ugc.aweme.favorites.ui;

import X.C0G0D;
import X.C1690690tzM;
import X.C1695730u7U;
import X.C19292310Sw;
import X.C1EAQ;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.favorites.model.LvCollectFeedDataExtension;
import com.ss.android.ugc.aweme.favorites.viewmodel.LvFeedCollectVM;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.Iterator;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public /* synthetic */ class MediumProfileFragment$getAdapter$1 extends FunctionReferenceImpl implements Function2<String, View, Unit> {
    public MediumProfileFragment$getAdapter$1(Object obj) {
        super(2, obj, MediumProfileFragment.class, "openDramaDetail", "openDramaDetail(Ljava/lang/String;Landroid/view/View;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, View view) {
        invoke2(str, view);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, View p1) {
        String str;
        String str2;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        MediumProfileFragment mediumProfileFragment = (MediumProfileFragment) this.receiver;
        Iterator<Aweme> it = ((LvFeedCollectVM) mediumProfileFragment.z.getValue()).b.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getAid(), p0)) {
                if (i >= 0) {
                    DetailFeedParam detailFeedParam = new DetailFeedParam();
                    detailFeedParam.setAid(p0);
                    detailFeedParam.setUid(mediumProfileFragment.p);
                    detailFeedParam.setSecUid(mediumProfileFragment.q);
                    detailFeedParam.setInitIndex(i);
                    detailFeedParam.setMyProfile(mediumProfileFragment.r);
                    if (mediumProfileFragment.r) {
                        str = "from_profile_self";
                    } else {
                        str = "from_profile_other";
                    }
                    detailFeedParam.setFrom(str);
                    detailFeedParam.setPreviousPage(mediumProfileFragment.e);
                    detailFeedParam.setTabName(mediumProfileFragment.d);
                    detailFeedParam.setFromPostList(false);
                    detailFeedParam.setNeedScroll(false);
                    if (mediumProfileFragment.r) {
                        str2 = "personal_homepage";
                    } else {
                        str2 = "others_homepage";
                    }
                    detailFeedParam.setEventType(str2);
                    detailFeedParam.extra = MapsKt__MapsKt.hashMapOf(TuplesKt.to("context_fragment_id", String.valueOf(mediumProfileFragment.hashCode())), TuplesKt.to("second_tab_name", UGCMonitor.TYPE_VIDEO));
                    detailFeedParam.setVideoType(16);
                    detailFeedParam.setTabName(C19292310Sw.LIZIZ(16));
                    Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(((LvFeedCollectVM) mediumProfileFragment.z.getValue()).b, i);
                    Bundle arguments = mediumProfileFragment.getArguments();
                    if (aweme != null && aweme.isCopyRightLongVideo() && (lVideoBriefStruct = aweme.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && episodeInfoStructNew.seekTsType == 1) {
                        long jLJII = C0G0D.LJII(Long.valueOf(episodeInfoStructNew.seekTsMsec));
                        if (jLJII < 0 || jLJII > C1695730u7U.LJJJ(aweme)) {
                            jLJII = 0;
                        }
                        detailFeedParam.setVideoCurrentPosition(jLJII);
                        if (arguments != null) {
                            arguments.putLong("video_current_position", jLJII);
                        }
                    }
                    C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(p1, p1.getWidth(), p1.getHeight());
                    Intrinsics.checkNotNullExpressionValue(c1eaqLIZ, "makeClipRevealAnimation(...)");
                    DetailFeedRouter.Companion companion = DetailFeedRouter.Companion;
                    Context contextRequireContext = mediumProfileFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    DetailFeedRouter detailFeedRouterBuildRoute = companion.buildRoute(contextRequireContext);
                    detailFeedRouterBuildRoute.feedParam(detailFeedParam);
                    detailFeedRouterBuildRoute.dataExtension(LvCollectFeedDataExtension.class, null);
                    detailFeedRouterBuildRoute.continuePlay(C1690690tzM.LIZJ(), -1L);
                    detailFeedRouterBuildRoute.withParam(mediumProfileFragment.getArguments());
                    detailFeedRouterBuildRoute.withBundleAnimation(c1eaqLIZ.toBundle());
                    detailFeedRouterBuildRoute.open();
                    return;
                }
                return;
            }
            i++;
        }
    }
}
