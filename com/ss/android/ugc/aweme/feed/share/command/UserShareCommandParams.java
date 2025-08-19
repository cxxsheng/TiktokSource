package com.ss.android.ugc.aweme.feed.share.command;

import X.C1027220cjF;
import X.C1094460eTh;
import X.C1440650nU4;
import X.C20662215mT;
import X.C20668315nS;
import X.C785020Uk5;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV1;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.improve.pkg.UserSharePackage;
import com.ss.android.ugc.aweme.share.utils.SocialShareExt;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class UserShareCommandParams extends ShareCommandParams {
    public static final UserShareCommandParams INSTANCE = new UserShareCommandParams();

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final HashMap<String, String> LJIILJJIL(SharePackage sharePackage) {
        HashMap<String, String> paramHashMap;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        SocialShareExt socialShareExtLIZIZ = C20668315nS.LIZIZ(sharePackage);
        if (socialShareExtLIZIZ == null || (paramHashMap = socialShareExtLIZIZ.toParamHashMap()) == null) {
            return new HashMap<>();
        }
        return paramHashMap;
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final List<String> LJIIZILJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String nickname = ((UserSharePackage) sharePackage).a.getNickname();
        if (nickname == null) {
            nickname = "";
        }
        return CollectionsKt__CollectionsJVMKt.listOf(nickname);
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final CommandMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.improve.pkg.UserSharePackage");
        User user = ((UserSharePackage) sharePackage).a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://user/profile/");
        sb.append(user.getUid());
        sb.append("?sec_uid=");
        sb.append(user.getSecUid());
        C1440650nU4 c1440650nU4 = new C1440650nU4(StringBuilderCache.release(sb));
        UserShareCommandParams userShareCommandParams = INSTANCE;
        Map<String, String> mapLIZ = C1027220cjF.LIZIZ().getShareService().LIZ(sharePackage.getExtras().getString("ecom_share_track_params"), sharePackage.getItemType());
        userShareCommandParams.getClass();
        C1094460eTh.LIZ(c1440650nU4, mapLIZ);
        String strLJFF = PoiServiceImpl.LLJJJJLIIL().LJFF();
        if (strLJFF != null) {
            c1440650nU4.LIZLLL("life_share_ext", strLJFF);
        }
        String strLJ = c1440650nU4.LJ();
        Intrinsics.checkNotNullExpressionValue(strLJ, "toString(...)");
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.improve.pkg.UserSharePackage");
        String uid = ((UserSharePackage) sharePackage).a.getUid();
        if (uid == null) {
            uid = "";
        }
        return new CommandMessageV1(uid, new HashMap(), strLJ);
    }

    @Override // X.C1094460eTh
    public final void LJII(int i, SharePackage sharePackage, C20662215mT c20662215mT) {
        UserSharePackage userSharePackage;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_position", "attach");
        eventMapBuilderNewBuilder.appendParam("platform", sharePackage.getExtras().getString("click_button", ""));
        eventMapBuilderNewBuilder.appendParam("schema_type", i);
        User user = null;
        if ((sharePackage instanceof UserSharePackage) && (userSharePackage = (UserSharePackage) sharePackage) != null) {
            user = userSharePackage.a;
        }
        for (Map.Entry entry : C785020Uk5.LIZIZ(user).entrySet()) {
            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
        }
        eventMapBuilderNewBuilder.appendParam("share_id", C20668315nS.LIZJ(sharePackage));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("token_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.share.command.UserShareCommandParams", "com.ss.android.ugc.aweme.feed.share.command.UserShareCommandParams", "onSuccessMob", "(ILcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Lcom/ss/android/ugc/aweme/share/CommonShareCallBack;)V", "0");
    }
}
