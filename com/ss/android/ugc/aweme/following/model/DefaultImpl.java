package com.ss.android.ugc.aweme.following.model;

import X.C0XO9;
import com.ss.android.ugc.aweme.following.experiment.FollowingCategoryItemSettings;
import com.ss.android.ugc.aweme.following.experiment.FollowingRelationCategoryLayoutOptExperiment;
import com.ss.android.ugc.aweme.following.experiment.FollowingRelationUnfollowManageExperiment;
import com.ss.android.ugc.aweme.following.experiment.FollowingRelationUnfollowManageOpt;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public final class DefaultImpl implements IFollowItemService {
    public static volatile DefaultImpl LIZ;

    public static DefaultImpl LIZ() {
        if (LIZ == null) {
            synchronized (DefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new DefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.following.model.IFollowItemService
    public final List<C0XO9> items() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C0XO9("有更新", "更新", "aweme://following/recent_update", "recent", FollowingCategoryItemSettings.LIZIZ("recent"), FollowingCategoryItemSettings.LIZ("recent")));
        arrayList.add(new C0XO9("直播中", "直播", FollowingCategoryLiveSettings.LIZIZ, "living", FollowingCategoryItemSettings.LIZIZ("living"), FollowingCategoryItemSettings.LIZ("living")));
        arrayList.add(new C0XO9("有上新", "上新", FollowingCategoryNewProductSettings.LIZIZ, "purchase", FollowingCategoryItemSettings.LIZIZ("purchase"), FollowingCategoryItemSettings.LIZ("purchase")));
        boolean z = true;
        int iLIZ = 0;
        if (((Boolean) FollowingRelationUnfollowManageExperiment.LIZ.getValue()).booleanValue() && ((Boolean) FollowingRelationCategoryLayoutOptExperiment.LIZ.getValue()).booleanValue()) {
            String str = FollowingCategoryUnfollowSettings.LIZIZ;
            if (!FollowingRelationUnfollowManageOpt.LIZ() || !FollowingCategoryItemSettings.LIZIZ("unfollow")) {
                z = false;
            }
            if (FollowingRelationUnfollowManageOpt.LIZ()) {
                iLIZ = FollowingCategoryItemSettings.LIZ("unfollow");
            }
            arrayList.add(new C0XO9("批量管理", "管理", str, "unfollow", z, iLIZ));
        }
        arrayList.add(new C0XO9("分组", "", "aweme://following/group", "group", FollowingCategoryItemSettings.LIZIZ("group"), FollowingCategoryItemSettings.LIZ("group")));
        return arrayList;
    }
}
