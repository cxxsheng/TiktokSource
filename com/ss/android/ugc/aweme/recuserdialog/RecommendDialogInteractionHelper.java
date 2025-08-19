package com.ss.android.ugc.aweme.recuserdialog;

import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* loaded from: classes33.dex */
public final class RecommendDialogInteractionHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZLLL() {
        return RelationService.INSTANCE.getGuideLightInteractionAfterFollowRecUserCard().LIZIZ();
    }

    public static boolean LIZIZ() {
        if (LIZLLL() && !((Boolean) RecommendUserDialogOnlineDisableSettings.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(User user) {
        Set of = SetsKt__SetsKt.setOf((Object[]) new Integer[]{1, 2});
        if (user != null && of.contains(Integer.valueOf(user.getRelationClientStruct().getRecommendUserCellType()))) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZ(com.ss.android.ugc.aweme.recuser.core.api.resp.RecommendList r28, java.util.List r29, kotlin.jvm.functions.Function1 r30) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.recuserdialog.RecommendDialogInteractionHelper.LIZ(com.ss.android.ugc.aweme.recuser.core.api.resp.RecommendList, java.util.List, kotlin.jvm.functions.Function1):java.util.List");
    }
}
