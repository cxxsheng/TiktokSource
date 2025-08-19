package com.ss.android.ugc.aweme.feed.share.command;

import X.C20662215mT;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV1;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.share.improve.pkg.ChallengeSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ChallengeCommandParams extends ShareCommandParams {
    public static final ChallengeCommandParams INSTANCE = new ChallengeCommandParams();

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final List<String> LJIIZILJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String challengeName = ((ChallengeSharePackage) sharePackage).a.getChallengeName();
        if (challengeName == null) {
            challengeName = "";
        }
        return CollectionsKt__CollectionsJVMKt.listOf(challengeName);
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final CommandMessage LJIIJ(SharePackage sharePackage) {
        String strRelease;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.improve.pkg.ChallengeSharePackage");
        ChallengeSharePackage challengeSharePackage = (ChallengeSharePackage) sharePackage;
        Challenge challenge = challengeSharePackage.a;
        if (ISearchService.Companion.LIZ(ISearchService.LIZ).LJLLILLLL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("topic/detail?id=");
            sb.append(challenge.getCid());
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("challenge/detail/");
            sb2.append(challenge.getCid());
            strRelease = StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("sslocal://");
        sb3.append(strRelease);
        String strRelease2 = StringBuilderCache.release(sb3);
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.improve.pkg.ChallengeSharePackage");
        String cid = challengeSharePackage.a.getCid();
        if (cid == null) {
            cid = "";
        }
        return new CommandMessageV1(cid, new HashMap(), strRelease2);
    }

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Challenge challenge = ((ChallengeSharePackage) sharePackage).a;
        String string = sharePackage.getExtras().getString("from_group_id", "");
        String string2 = sharePackage.getExtras().getString("click_button", "");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tag_id", challenge.getCid());
        eventMapBuilderNewBuilder.appendParam("platform", string2);
        eventMapBuilderNewBuilder.appendParam("share_mode", "token");
        eventMapBuilderNewBuilder.appendParam("enter_method", "normal_share");
        eventMapBuilderNewBuilder.appendParam("from_group_id", string);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_tag", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.share.command.ChallengeCommandParams", "com.ss.android.ugc.aweme.feed.share.command.ChallengeCommandParams", "onClickMob", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Lcom/ss/android/ugc/aweme/share/CommonShareCallBack;)V", "0");
    }
}
