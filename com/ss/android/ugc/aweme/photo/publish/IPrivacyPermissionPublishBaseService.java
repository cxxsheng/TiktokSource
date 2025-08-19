package com.ss.android.ugc.aweme.photo.publish;

import X.C1FTD;
import X.C745360T5n;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.ugc.aweme.creative.PermissionModel;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import java.util.List;

/* loaded from: classes11.dex */
public interface IPrivacyPermissionPublishBaseService {
    void LIZ(C1FTD c1ftd, EditPermissionModel editPermissionModel, List list);

    void LJ(int i, C1FTD c1ftd, QuickStoryModel quickStoryModel);

    int LJI(C745360T5n c745360T5n, PermissionModel permissionModel);

    List<User> LJIIIIZZ(C745360T5n c745360T5n, PermissionModel permissionModel);

    List LJIIIZ(C745360T5n c745360T5n, EditPermissionModel editPermissionModel);

    void LJIILJJIL(int i, C1FTD c1ftd, PermissionModel permissionModel, List list, List list2, List list3);

    Integer LJIIZILJ(C745360T5n c745360T5n, QuickStoryModel quickStoryModel);

    void LJIJ(C1FTD c1ftd, PermissionModel permissionModel, List list);

    List<User> LJIJI(C745360T5n c745360T5n, PermissionModel permissionModel);

    void LJJI(int i, C1FTD c1ftd, PermissionModel permissionModel);

    void LJJIII(C1FTD c1ftd, QuickStoryModel quickStoryModel, List list);

    List<String> LJJIIJ(C745360T5n c745360T5n, QuickStoryModel quickStoryModel);

    void LJJIIJZLJL(C1FTD c1ftd, QuickStoryModel quickStoryModel);

    void LJJIIZ(C1FTD c1ftd, EditPermissionModel editPermissionModel, List list);
}
