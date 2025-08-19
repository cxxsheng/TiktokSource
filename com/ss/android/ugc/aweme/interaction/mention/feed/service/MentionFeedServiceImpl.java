package com.ss.android.ugc.aweme.interaction.mention.feed.service;

import X.C2250361Cvn;
import X.C412990G1e;
import X.C413030G1i;
import X.C413050G1k;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.interaction.api.mentionfeed.IMentionFeedService;
import com.ss.android.ugc.aweme.interaction.mention.feed.model.MentionFeedDataExtension;
import com.ss.android.ugc.aweme.interaction.mention.feed.model.MentionFeedReplyModel;
import com.ss.android.ugc.aweme.interaction.mention.feed.model.MentionFeedSkyLightDataExtension;
import com.ss.android.ugc.aweme.interaction.mention.feed.ui.MentionFeedComponentExtension;
import com.ss.android.ugc.aweme.interaction.mention.feed.ui.MentionFeedUIExtension;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MentionFeedServiceImpl implements IMentionFeedService {
    public static volatile MentionFeedServiceImpl LIZ;

    public static MentionFeedServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (MentionFeedServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MentionFeedServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IMentionFeedService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMentionFeedService.class, false);
        if (serviceFromMap != null) {
            return (IMentionFeedService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mentionfeed.IMentionFeedService
    public final void LIZLLL(String str, String str2) {
        if (str != null && str2 != null) {
            MentionFeedReplyModel.LIZ(new MentionFeedReplyModel(), null, str, str2, null, 1, 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mentionfeed.IMentionFeedService
    public final void LJ(FragmentActivity context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putString("refer", "mention_feed");
        bundle.putBoolean("hide_top_bar", true);
        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
        detailFeedRouterBuildRoute.dataExtension(MentionFeedDataExtension.class, new C413050G1k());
        detailFeedRouterBuildRoute.uiExtension(MentionFeedUIExtension.class);
        detailFeedRouterBuildRoute.componentExtension(MentionFeedComponentExtension.class);
        detailFeedRouterBuildRoute.withParam(bundle);
        detailFeedRouterBuildRoute.open();
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mentionfeed.IMentionFeedService
    public final void LJI(Integer num, Integer num2, C412990G1e c412990G1e) {
        new MentionFeedReplyModel();
        MentionFeedReplyModel.LIZIZ(num, num2, c412990G1e);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mentionfeed.IMentionFeedService
    public final void LJFF(Context context, Bundle bundle, String aid, User fromUser, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(fromUser, "fromUser");
        C2250361Cvn.LIZJ(context, bundle, aid, fromUser, null, i);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mentionfeed.IMentionFeedService
    public final void LJII(FragmentActivity context, Bundle bundle, String aid, User fromUser, String cid) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(fromUser, "fromUser");
        Intrinsics.checkNotNullParameter(cid, "cid");
        C2250361Cvn.LIZJ(context, bundle, aid, fromUser, cid, 1);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mentionfeed.IMentionFeedService
    public final void LIZJ(Context context, Bundle bundle, String uid, String secUid, int i) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        C2250361Cvn.LIZ(3, bundle);
        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
        List<String> insertAidList = CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(insertAidList, "insertAidList");
        C413030G1i c413030G1i = new C413030G1i();
        c413030G1i.a = true;
        c413030G1i.b = insertAidList;
        c413030G1i.c = uid;
        c413030G1i.d = secUid;
        c413030G1i.e = null;
        c413030G1i.f = 3;
        c413030G1i.f1562m = i;
        detailFeedRouterBuildRoute.dataExtension(MentionFeedSkyLightDataExtension.class, c413030G1i);
        detailFeedRouterBuildRoute.uiExtension(MentionFeedUIExtension.class);
        detailFeedRouterBuildRoute.componentExtension(MentionFeedComponentExtension.class);
        DetailFeedParam detailFeedParam = new DetailFeedParam();
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf != null && (numValueOf.intValue() == 1 || numValueOf.intValue() == 2)) {
            str = "share";
        } else {
            str = "at";
        }
        HashMap<String, String> logExtra = detailFeedParam.logExtra;
        Intrinsics.checkNotNullExpressionValue(logExtra, "logExtra");
        logExtra.put("account_type", str);
        detailFeedParam.setMyProfile(false);
        detailFeedParam.setEventType("message");
        detailFeedParam.setPageType(32000);
        detailFeedParam.setEventRefer("message");
        detailFeedParam.setAccountType(str);
        detailFeedParam.setFeedType(i);
        detailFeedParam.setMentionPlayMethod(C2250361Cvn.LIZIZ(3));
        detailFeedParam.setIsInMentionFeed(true);
        detailFeedRouterBuildRoute.feedParam(detailFeedParam);
        detailFeedRouterBuildRoute.withParam(bundle);
        detailFeedRouterBuildRoute.open();
    }
}
