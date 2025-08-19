package com.ss.android.ugc.aweme.feed.recommend.model;

import X.C019T;
import X.C19447010vx;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.recommend.postscript.FRPostscriptUtils;
import com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendLabelInfoUtils;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.ugc.aweme.FriendRecommendLabelUserStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class FRTagInfo {
    public static final /* synthetic */ int LIZLLL = 0;
    public final Aweme LIZ;
    public final List<FriendRecommendLabelUserStruct> LIZIZ;
    public final FriendRecommendLabelUserStruct LIZJ;

    public static final class Companion {
        public static FRTagInfo LIZ(Aweme aweme) {
            Object next;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            SocialLog socialLog = SocialLog.LIZ;
            socialLog.LIZLLL("FRTagInfo", "convert FRTagInfo");
            Set<String> set = FRPostscriptUtils.LIZ;
            List listLJ = FRPostscriptUtils.LJ(aweme, true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("userList = ");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(listLJ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS399S0000000_41.get$arr$(27), 30, null));
            socialLog.LIZLLL("FRTagInfo", StringBuilderCache.release(sb));
            boolean zLJIIIIZZ = FamiliarRecommendLabelInfoUtils.LJIIIIZZ(aweme);
            if (C19447010vx.LIZ()) {
                ArrayList arrayList = (ArrayList) listLJ;
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            String str = ((FriendRecommendLabelUserStruct) next).recommendPostscript;
                            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    FriendRecommendLabelUserStruct friendRecommendLabelUserStruct = (FriendRecommendLabelUserStruct) next;
                    Set<String> set2 = FRPostscriptUtils.LIZ;
                    if (FRPostscriptUtils.LJII(friendRecommendLabelUserStruct)) {
                        SocialLog socialLog2 = SocialLog.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("firstPostscript.isSelf = ");
                        sb2.append(FRPostscriptUtils.LJII(friendRecommendLabelUserStruct));
                        socialLog2.LIZLLL("FRTagInfo", StringBuilderCache.release(sb2));
                        return new FRTagInfo(aweme, listLJ, friendRecommendLabelUserStruct);
                    }
                    if (zLJIIIIZZ || (!C019T.LIZ() && FRPostscriptUtils.LJII(friendRecommendLabelUserStruct))) {
                        SocialLog socialLog3 = SocialLog.LIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("hasSelfRecommend = ");
                        sb3.append(zLJIIIIZZ);
                        sb3.append(", FRCanVisitPostscriptExp.isEnabled() = ");
                        sb3.append(C019T.LIZ());
                        sb3.append(", firstPostscript.isSelf = ");
                        sb3.append(FRPostscriptUtils.LJII(friendRecommendLabelUserStruct));
                        socialLog3.LIZLLL("FRTagInfo", StringBuilderCache.release(sb3));
                        return new FRTagInfo(aweme, listLJ, null);
                    }
                    if (friendRecommendLabelUserStruct != null) {
                        SocialLog socialLog4 = SocialLog.LIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("firstPostscript != null = ");
                        sb4.append(true);
                        socialLog4.LIZLLL("FRTagInfo", StringBuilderCache.release(sb4));
                        return new FRTagInfo(aweme, listLJ, friendRecommendLabelUserStruct);
                    }
                    SocialLog.LIZ.LIZLLL("FRTagInfo", "else");
                    return new FRTagInfo(aweme, listLJ, null);
                }
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("FRCanPostscriptExp.isEnabled() = ");
            sb5.append(C19447010vx.LIZ());
            sb5.append(", userList.isEmpty() = ");
            sb5.append(((ArrayList) listLJ).isEmpty());
            socialLog.LIZLLL("FRTagInfo", StringBuilderCache.release(sb5));
            return new FRTagInfo(aweme, listLJ, null);
        }
    }

    public FRTagInfo(Aweme aweme, List<FriendRecommendLabelUserStruct> userList, FriendRecommendLabelUserStruct friendRecommendLabelUserStruct) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(userList, "userList");
        this.LIZ = aweme;
        this.LIZIZ = userList;
        this.LIZJ = friendRecommendLabelUserStruct;
    }
}
