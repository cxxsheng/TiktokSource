package com.ss.android.ugc.aweme.servicimpl;

import X.C1FTD;
import X.C745360T5n;
import X.C748950TJi;
import com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.ugc.aweme.creative.PermissionModel;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PrivacyPermissionPublishBaseServiceImpl implements IPrivacyPermissionPublishBaseService {
    public static volatile PrivacyPermissionPublishBaseServiceImpl LIZ;

    public static PrivacyPermissionPublishBaseServiceImpl LJJIIZI() {
        if (LIZ == null) {
            synchronized (PrivacyPermissionPublishBaseServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PrivacyPermissionPublishBaseServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LJJIIJZLJL(C1FTD trackInfo, QuickStoryModel model) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        C748950TJi.LIZIZ.LJJIIJZLJL(trackInfo, model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final int LJI(C745360T5n consumerInfo, PermissionModel model) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        return C748950TJi.LIZIZ.LJI(consumerInfo, model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final List<User> LJIIIIZZ(C745360T5n consumerInfo, PermissionModel model) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        return C748950TJi.LIZIZ.LJIIIIZZ(consumerInfo, model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final List LJIIIZ(C745360T5n consumerInfo, EditPermissionModel model) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        return C748950TJi.LIZIZ.LJIIIZ(consumerInfo, model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final Integer LJIIZILJ(C745360T5n consumerInfo, QuickStoryModel model) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        return C748950TJi.LIZIZ.LJIIZILJ(consumerInfo, model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final List<User> LJIJI(C745360T5n consumerInfo, PermissionModel model) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        return C748950TJi.LIZIZ.LJIJI(consumerInfo, model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final List<String> LJJIIJ(C745360T5n consumerInfo, QuickStoryModel model) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        return C748950TJi.LIZIZ.LJJIIJ(consumerInfo, model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LJ(int i, C1FTD trackInfo, QuickStoryModel model) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        C748950TJi.LIZIZ.LJ(i, trackInfo, model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LJJI(int i, C1FTD trackInfo, PermissionModel model) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        C748950TJi.LIZIZ.LJJI(i, trackInfo, model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LIZ(C1FTD trackInfo, EditPermissionModel model, List diffExcludeUserList) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(diffExcludeUserList, "diffExcludeUserList");
        Intrinsics.checkNotNullParameter(model, "model");
        C748950TJi.LIZIZ.LIZ(trackInfo, model, diffExcludeUserList);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LJIJ(C1FTD trackInfo, PermissionModel model, List diffExcludeUserList) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(diffExcludeUserList, "diffExcludeUserList");
        Intrinsics.checkNotNullParameter(model, "model");
        C748950TJi.LIZIZ.LJIJ(trackInfo, model, diffExcludeUserList);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LJJIII(C1FTD trackInfo, QuickStoryModel model, List diffExcludeUserList) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(diffExcludeUserList, "diffExcludeUserList");
        Intrinsics.checkNotNullParameter(model, "model");
        C748950TJi.LIZIZ.LJJIII(trackInfo, model, diffExcludeUserList);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LJJIIZ(C1FTD trackInfo, EditPermissionModel model, List diffPartSeeUserList) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(diffPartSeeUserList, "diffPartSeeUserList");
        Intrinsics.checkNotNullParameter(model, "model");
        C748950TJi.LIZIZ.LJJIIZ(trackInfo, model, diffPartSeeUserList);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LJIILJJIL(int i, C1FTD trackInfo, PermissionModel originModel, List diffExcludeUserList, List diffPartSeeUserList, List diffDontShareUidList) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(diffExcludeUserList, "diffExcludeUserList");
        Intrinsics.checkNotNullParameter(diffPartSeeUserList, "diffPartSeeUserList");
        Intrinsics.checkNotNullParameter(diffDontShareUidList, "diffDontShareUidList");
        Intrinsics.checkNotNullParameter(originModel, "originModel");
        C748950TJi.LIZIZ.LJIILJJIL(i, trackInfo, originModel, diffExcludeUserList, diffPartSeeUserList, diffDontShareUidList);
    }
}
