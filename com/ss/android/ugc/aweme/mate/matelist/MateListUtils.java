package com.ss.android.ugc.aweme.mate.matelist;

import X.C019C;
import X.C10YW;
import X.C10YZ;
import X.C19306410Yh;
import X.C19362310iI;
import X.C19391710n2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.friends.experiment.DoubleFollowListUiOptSettings;
import com.ss.android.ugc.aweme.mate.matelist.experiment.HideHomepageFriendTabSettings;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MateListUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJ() {
        return LIZIZ().contains("double_follow");
    }

    public static boolean LIZJ() {
        if (LJ() && ((Boolean) DoubleFollowListUiOptSettings.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    public static List LIZIZ() {
        C10YZ c10yzLIZ;
        Integer num;
        Map<String, C10YZ> map = C10YW.LIZ;
        User curUser = AccountProxyService.userService().getCurUser();
        int iIntValue = 0;
        if (curUser != null && (c10yzLIZ = C10YW.LIZ(curUser)) != null && (num = c10yzLIZ.LIZIZ) != null) {
            iIntValue = num.intValue();
        }
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                if (iIntValue != 3) {
                    if (iIntValue != 4) {
                        return CollectionsKt__CollectionsKt.emptyList();
                    }
                    return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"friend", "holder"});
                }
                return CollectionsKt__CollectionsJVMKt.listOf("holder");
            }
            return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"double_follow", "holder", "friend"});
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"double_follow", "holder"});
    }

    public static boolean LIZLLL() {
        C19362310iI c19362310iI = C19362310iI.LIZIZ;
        if (!c19362310iI.LJIIIIZZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not show homepage_mate_list, mate condition no pass, exp_hit:");
            sb.append(c19362310iI.LJII());
            LJI("mate_list", StringBuilderCache.release(sb));
        } else {
            if (!((Boolean) HideHomepageFriendTabSettings.LIZ.getValue()).booleanValue()) {
                return true;
            }
            LJI("mate_list", "not show homepage_mate_list, downgrade");
        }
        if (c19362310iI.LJII()) {
            LJI("mate_list", "not show homepage_old_friends_list, mate2.0 exp hit");
        } else {
            User curUser = AccountProxyService.userService().getCurUser();
            if (curUser != null && curUser.isBusinessAccount() && C019C.LIZ()) {
                LJI("mate_list", "not show homepage_old_friends_list, is BusinessAccount");
            } else {
                if (!((Boolean) HideHomepageFriendTabSettings.LIZ.getValue()).booleanValue()) {
                    return true;
                }
                LJI("mate_list", "not show homepage_old_friends_list, downgrade");
            }
        }
        return false;
    }

    public static C19306410Yh LIZ() {
        C10YZ c10yzLIZ;
        Integer num;
        C19306410Yh c19306410Yh = new C19306410Yh();
        List listLIZIZ = LIZIZ();
        int iIntValue = 0;
        if (!listLIZIZ.isEmpty()) {
            int iIndexOf = listLIZIZ.indexOf("holder");
            if (iIndexOf >= 0) {
                if (iIndexOf > 0) {
                    List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZIZ.subList(0, iIndexOf));
                    Intrinsics.checkNotNullParameter(mutableList, "<set-?>");
                    c19306410Yh.LIZ = mutableList;
                }
                int i = iIndexOf + 1;
                if (i < listLIZIZ.size()) {
                    List<String> mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZIZ.subList(i, listLIZIZ.size()));
                    Intrinsics.checkNotNullParameter(mutableList2, "<set-?>");
                    c19306410Yh.LIZIZ = mutableList2;
                }
            }
        } else if (C19391710n2.LIZIZ.LJIILLIIL().LJI()) {
            List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf("friend");
            Intrinsics.checkNotNullParameter(listListOf, "<set-?>");
            c19306410Yh.LIZ = listListOf;
        }
        Map<String, C10YZ> map = C10YW.LIZ;
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && (c10yzLIZ = C10YW.LIZ(curUser)) != null && (num = c10yzLIZ.LIZIZ) != null) {
            iIntValue = num.intValue();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getHomepageTabList order:");
        sb.append(iIntValue);
        sb.append(", ");
        StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("left:");
        sb3.append(CollectionsKt___CollectionsKt.joinToString$default(c19306410Yh.LIZ, null, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(242), 31, null));
        sb3.append(", ");
        sb2.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("right:");
        sb4.append(CollectionsKt___CollectionsKt.joinToString$default(c19306410Yh.LIZIZ, null, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(243), 31, null));
        sb2.append(StringBuilderCache.release(sb4));
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        RelationLog.i("mate_list_log", string);
        return c19306410Yh;
    }

    public static void LJFF(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        RelationLog.i("mate_list_page", msg);
    }

    public static void LJI(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        RelationLog.i(tag, msg);
    }
}
