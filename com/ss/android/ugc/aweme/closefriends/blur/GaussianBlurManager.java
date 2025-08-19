package com.ss.android.ugc.aweme.closefriends.blur;

import X.C1402430mUQ;
import X.C1402540mUb;
import X.C1405120mYl;
import X.C2306581FAf;
import X.C382480EsN;
import X.C8284035j;
import X.InterfaceC1400690mRc;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class GaussianBlurManager {
    public static String LIZ;
    public static String LIZIZ;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(179));

    public static Map LIZJ() {
        return (Map) LIZJ.getValue();
    }

    public static boolean LIZLLL(InterfaceC1400690mRc interfaceC1400690mRc) {
        IMomentPost iMomentPostLIZLLL;
        if (interfaceC1400690mRc != null && (iMomentPostLIZLLL = C1402540mUb.LIZLLL(interfaceC1400690mRc)) != null) {
            return LJ(iMomentPostLIZLLL);
        }
        return false;
    }

    public static boolean LIZ(String str) {
        if (!TextUtils.equals(str, AccountProxyService.userService().getCurUserId()) && C8284035j.LIZ()) {
            return true;
        }
        return false;
    }

    public static String LIZIZ(Aweme aweme) {
        String authorUid;
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null || authorUid.length() == 0 || Intrinsics.areEqual(aweme.getAid(), LIZ) || C1405120mYl.LIZIZ.LIZ(aweme)) {
            return "0";
        }
        Intrinsics.checkNotNull(authorUid, "null cannot be cast to non-null type kotlin.String");
        if (!LJFF(authorUid)) {
            return "0";
        }
        return ProfileManager.VERSION;
    }

    public static boolean LJ(IMomentPost iMomentPost) {
        String uid;
        if (iMomentPost == null || (uid = iMomentPost.author().getUid()) == null || Intrinsics.areEqual(uid, LIZIZ) || Intrinsics.areEqual(iMomentPost.id(), LIZ) || C2306581FAf.LIZ(iMomentPost.LJIIL())) {
            return false;
        }
        return LJFF(uid);
    }

    public static boolean LJFF(String str) {
        if (!LIZ(str)) {
            return false;
        }
        if (LIZJ().containsKey(str)) {
            Boolean bool = (Boolean) LIZJ().get(str);
            if (bool == null) {
                return false;
            }
            return bool.booleanValue();
        }
        return !LJII(str);
    }

    @Deprecated(message = "use aweme params")
    public static boolean LJI(C1402430mUQ c1402430mUQ) {
        String authorUid;
        if (c1402430mUQ == null) {
            return false;
        }
        String strLIZIZ = c1402430mUQ.LIZIZ();
        Aweme aweme = c1402430mUQ.LIZ;
        String aid = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        if (strLIZIZ != null && strLIZIZ.length() != 0 && authorUid != null && authorUid.length() != 0 && !c1402430mUQ.LJIILJJIL()) {
            Aweme aweme2 = c1402430mUQ.LIZ;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            }
            if (!Intrinsics.areEqual(aid, LIZ) && !C1405120mYl.LIZIZ.LIZ(c1402430mUQ.LIZ)) {
                Intrinsics.checkNotNull(authorUid, "null cannot be cast to non-null type kotlin.String");
                return LJFF(authorUid);
            }
        }
        return false;
    }

    public static boolean LJII(String str) {
        Integer numValueOf;
        CloseFriendsRelationService closeFriendsRelationService = CloseFriendsRelationService.LIZIZ;
        C382480EsN c382480EsNLJFF = closeFriendsRelationService.LJFF(str);
        if (c382480EsNLJFF != null) {
            numValueOf = Integer.valueOf(c382480EsNLJFF.LIZJ);
        } else {
            numValueOf = null;
        }
        if (closeFriendsRelationService.getTwoWayCloseFriendEnable()) {
            if ((numValueOf == null || (numValueOf.intValue() != 3 && numValueOf.intValue() != 1)) && (!closeFriendsRelationService.LIZLLL() || numValueOf == null || numValueOf.intValue() != 2)) {
                return false;
            }
        } else {
            if (closeFriendsRelationService.LIZLLL()) {
                if (numValueOf != null) {
                    if (numValueOf.intValue() == 3 || numValueOf.intValue() == 1 || numValueOf.intValue() == 2) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            if (c382480EsNLJFF != null && c382480EsNLJFF.LIZIZ) {
                return true;
            }
            return false;
        }
        return true;
    }
}
