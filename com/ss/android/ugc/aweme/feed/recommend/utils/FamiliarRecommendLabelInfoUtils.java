package com.ss.android.ugc.aweme.feed.recommend.utils;

import X.AnonymousClass1164;
import X.C0UY4;
import X.C20276514Fk;
import androidx.core.util.Pair;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.experiment.DailyWeeklyAndRecommendGuideTagShowConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.RelationLabelExtra;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.feed.recommend.experiment.FamiliarRecommendTagFromSelectAppExp;
import com.ss.android.ugc.aweme.feed.recommend.postscript.FRPostscriptUtils;
import com.ss.ugc.aweme.FriendRecommendInfoStruct;
import com.ss.ugc.aweme.FriendRecommendLabelUserStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class FamiliarRecommendLabelInfoUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZLLL() {
        Integer value;
        MutableLiveData<Integer> mutableLiveDataLJIJ = AnonymousClass1164.LIZIZ.LJIIJJI().LJIJ();
        if (mutableLiveDataLJIJ != null && (value = mutableLiveDataLJIJ.getValue()) != null && value.intValue() == 1) {
            return "fans";
        }
        return "mutual";
    }

    public static boolean LIZ(Aweme aweme) {
        AwemeStatus status;
        if (aweme != null && (status = aweme.getStatus()) != null && status.allowSelfRecommendToFriend) {
            return true;
        }
        return false;
    }

    public static boolean LJFF(Aweme aweme) {
        RelationDynamicLabel relationLabel;
        if (aweme != null && (relationLabel = aweme.getRelationLabel()) != null && relationLabel.getType() == 75) {
            return true;
        }
        return false;
    }

    public static boolean LJIIIIZZ(Aweme aweme) {
        Integer num;
        if (aweme != null && (num = aweme.userRecommendStatus) != null && num.intValue() == 2) {
            return true;
        }
        return false;
    }

    public static boolean LJIIJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (((C0UY4) DailyWeeklyAndRecommendGuideTagShowConfig.LIZIZ.getValue()).LIZJ() == DailyWeeklyAndRecommendGuideTagShowConfig.LIZ.LIZJ() || !C20276514Fk.LIZIZ(aweme.getFeedLabelCandidate()) || LJI(aweme, false)) {
            return false;
        }
        return true;
    }

    public static String LIZIZ(Aweme aweme) {
        List<RelationLabelUser> userList;
        List<RelationLabelUser> userList2;
        FriendRecommendInfoStruct friendRecommendInfoStruct;
        List<FriendRecommendLabelUserStruct> list;
        if (!LJFF(aweme) || aweme == null) {
            return null;
        }
        Set<String> set = FRPostscriptUtils.LIZ;
        if (FRPostscriptUtils.LJI(aweme)) {
            if (LJIIIIZZ(aweme) && ((friendRecommendInfoStruct = aweme.friendRecommendInfo) == null || (list = friendRecommendInfoStruct.labelUserList) == null || list.isEmpty())) {
                return "0";
            }
            return "3";
        }
        RelationDynamicLabel relationLabel = aweme.getRelationLabel();
        if (relationLabel == null || (userList = relationLabel.getUserList()) == null || userList.isEmpty()) {
            return null;
        }
        RelationDynamicLabel relationLabel2 = aweme.getRelationLabel();
        if (relationLabel2 != null && (userList2 = relationLabel2.getUserList()) != null) {
            Iterator<T> it = userList2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(String.valueOf(((RelationLabelUser) next).getUid()), AccountProxyService.userService().getCurUserId())) {
                    if (next == null || userList2.size() != 1) {
                        break;
                    }
                    return "0";
                }
            }
        }
        return "3";
    }

    public static boolean LJII(Aweme aweme) {
        RelationDynamicLabel relationLabel;
        List<RelationLabelUser> userList;
        String string;
        FriendRecommendInfoStruct friendRecommendInfoStruct;
        Set<String> set = FRPostscriptUtils.LIZ;
        if (FRPostscriptUtils.LJI(aweme)) {
            if (LJIIIIZZ(aweme) && aweme != null && (friendRecommendInfoStruct = aweme.friendRecommendInfo) != null && friendRecommendInfoStruct.primaryLabelUser != null) {
                return true;
            }
            return false;
        }
        if (aweme != null && (relationLabel = aweme.getRelationLabel()) != null && relationLabel.getType() == 75 && (userList = relationLabel.getUserList()) != null) {
            if ((userList instanceof Collection) && userList.isEmpty()) {
                return false;
            }
            for (RelationLabelUser relationLabelUser : userList) {
                if (relationLabelUser != null) {
                    string = Long.valueOf(relationLabelUser.getUid()).toString();
                } else {
                    string = null;
                }
                if (Intrinsics.areEqual(string, AccountProxyService.userService().getCurUserId())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static boolean LJIIIZ(Aweme aweme) {
        RelationDynamicLabel relationLabel;
        List<RelationLabelUser> userList;
        RelationLabelExtra extra;
        FriendRecommendInfoStruct friendRecommendInfoStruct;
        List<FriendRecommendLabelUserStruct> list;
        Set<String> set = FRPostscriptUtils.LIZ;
        if (FRPostscriptUtils.LJI(aweme)) {
            if (LJIIIIZZ(aweme)) {
                if (aweme == null || (friendRecommendInfoStruct = aweme.friendRecommendInfo) == null || (list = friendRecommendInfoStruct.labelUserList) == null || list.isEmpty()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        if (LJII(aweme) && aweme != null && (relationLabel = aweme.getRelationLabel()) != null && (userList = relationLabel.getUserList()) != null && userList.size() == 1 && (extra = relationLabel.getExtra()) != null && extra.getCount() == 1) {
            return true;
        }
        return false;
    }

    public static Pair LIZJ(Aweme aweme) {
        List<RelationLabelUser> userList;
        List<FriendRecommendLabelUserStruct> list;
        String strJoinToString$default;
        Set<String> set = FRPostscriptUtils.LIZ;
        if (FRPostscriptUtils.LJI(aweme)) {
            FriendRecommendInfoStruct friendRecommendInfoStruct = aweme.friendRecommendInfo;
            if (friendRecommendInfoStruct != null && (list = friendRecommendInfoStruct.labelUserList) != null && (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS399S0000000_41.get$arr$(28), 30, null)) != null && !StringsKt__StringsKt.isBlank(strJoinToString$default)) {
                return new Pair(1, strJoinToString$default);
            }
            return new Pair(null, null);
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        RelationDynamicLabel relationLabel = aweme.getRelationLabel();
        if (relationLabel != null && (userList = relationLabel.getUserList()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(userList, 10));
            Iterator<T> it = userList.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((RelationLabelUser) it.next()).getUid()));
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (!Intrinsics.areEqual(next, curUserId)) {
                    arrayList2.add(next);
                }
            }
            List list2 = CollectionsKt___CollectionsKt.toList(arrayList2);
            if (list2 != null && !list2.isEmpty()) {
                return new Pair(1, CollectionsKt___CollectionsKt.joinToString$default(list2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            }
        }
        return new Pair(null, null);
    }

    public static String LJ(Aweme aweme, boolean z) {
        RelationDynamicLabel relationLabel;
        List<RelationLabelUser> userList;
        FriendRecommendInfoStruct friendRecommendInfoStruct;
        List<FriendRecommendLabelUserStruct> list;
        String strJoinToString$default;
        if (LJFF(aweme)) {
            Set<String> set = FRPostscriptUtils.LIZ;
            if (FRPostscriptUtils.LJI(aweme)) {
                StringBuilder sb = new StringBuilder();
                if (z && LJIIIIZZ(aweme)) {
                    sb.append(AccountProxyService.userService().getCurUserId());
                }
                if (aweme != null && (friendRecommendInfoStruct = aweme.friendRecommendInfo) != null && (list = friendRecommendInfoStruct.labelUserList) != null && (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS399S0000000_41.get$arr$(29), 30, null)) != null && strJoinToString$default.length() != 0) {
                    if (sb.length() > 0) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                    sb.append(strJoinToString$default);
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
            if (aweme != null && (relationLabel = aweme.getRelationLabel()) != null && (userList = relationLabel.getUserList()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : userList) {
                    RelationLabelUser relationLabelUser = (RelationLabelUser) obj;
                    if (z || !Intrinsics.areEqual(String.valueOf(relationLabelUser.getUid()), AccountProxyService.userService().getCurUserId())) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Long.valueOf(((RelationLabelUser) it.next()).getUid()));
                }
                String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                if (strJoinToString$default2 != null) {
                    return strJoinToString$default2;
                }
                return "";
            }
            return "";
        }
        return "";
    }

    public static boolean LJI(Aweme aweme, boolean z) {
        FriendRecommendInfoStruct friendRecommendInfoStruct;
        String str;
        if (!((Boolean) FamiliarRecommendTagFromSelectAppExp.LIZ.getValue()).booleanValue()) {
            return false;
        }
        if (z && LJIIIIZZ(aweme) && LJFF(aweme)) {
            return false;
        }
        Object obj = null;
        if (aweme == null || (friendRecommendInfoStruct = aweme.friendRecommendInfo) == null || (str = friendRecommendInfoStruct.recommendUserAppList) == null) {
            return false;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
            if (listSplit$default2.size() == 2) {
                arrayList.add(new Pair(listSplit$default2.get(0), listSplit$default2.get(1)));
            }
        }
        if (!(!arrayList.isEmpty()) || arrayList.size() != 1) {
            return false;
        }
        Pair pair = (Pair) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        if (pair != null) {
            obj = pair.second;
        }
        if (!Intrinsics.areEqual(obj, "568863")) {
            return false;
        }
        return true;
    }
}
