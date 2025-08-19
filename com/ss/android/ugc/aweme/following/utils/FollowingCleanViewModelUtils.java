package com.ss.android.ugc.aweme.following.utils;

import X.C19343010fB;
import X.C556160Lkp;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.BasicUserService;
import com.ss.android.ugc.aweme.userservice.api.SyncConfig;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class FollowingCleanViewModelUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!list.isEmpty()) {
            C556160Lkp.LIZ.LJJJJJ();
            BasicUserService basicUserService = BasicUserService.LIZ;
            C19343010fB c19343010fB = SyncConfig.Companion;
            AFLambdaS396S0000000_38 aFLambdaS396S0000000_38 = AFLambdaS396S0000000_38.get$arr$(217);
            c19343010fB.getClass();
            basicUserService.LJ(C19343010fB.LIZ(aFLambdaS396S0000000_38), list);
        }
    }

    public static List LIZ(List list, List loadMoreList) {
        Intrinsics.checkNotNullParameter(loadMoreList, "loadMoreList");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (Object obj : list) {
                if (obj instanceof User) {
                    String uid = ((User) obj).getUid();
                    if (uid == null) {
                        uid = "";
                    }
                    hashSet.add(uid);
                }
                arrayList.add(obj);
            }
        }
        for (Object obj2 : loadMoreList) {
            if (obj2 instanceof User) {
                String uid2 = ((User) obj2).getUid();
                if (uid2 == null) {
                    uid2 = "";
                }
                if (hashSet.add(uid2)) {
                    arrayList.add(obj2);
                }
            } else {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
