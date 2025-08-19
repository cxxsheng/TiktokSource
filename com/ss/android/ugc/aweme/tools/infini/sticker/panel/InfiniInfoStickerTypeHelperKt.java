package com.ss.android.ugc.aweme.tools.infini.sticker.panel;

import X.C0L8U;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C3165014m;
import X.InterfaceC729650Scy;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes10.dex */
public final class InfiniInfoStickerTypeHelperKt {
    public static final boolean LIZJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (CreationReviewerExtKt.LLZZLLIL(creationData)) {
            return true;
        }
        if (CreationReviewerExtKt.j(creationData)) {
            return ABManager.getInstance().getBooleanValue(true, "image_mode_support_mention_hashtag", 31744, false);
        }
        if (ABManager.getInstance().getBooleanValue(true, "multi_photo_sticker_panel_align_to_slides", 31744, false) && ABManager.getInstance().getBooleanValue(true, "image_mode_support_mention_hashtag", 31744, false)) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(CreationData creationData, InterfaceC729650Scy interfaceC729650Scy) {
        boolean zLIZ;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (CreationReviewerExtKt.LLZZLLIL(creationData)) {
            zLIZ = true;
        } else {
            zLIZ = C3165014m.LIZ();
        }
        if (zLIZ) {
            if ((interfaceC729650Scy != null && !interfaceC729650Scy.t40()) || !C0L8U.LIZ() || CreationReviewerExtKt.LLLIZZ(creationData) || creationData.getEditorData().getProjectStickerData().isShowRedPackSticker() || C2268221DjV.LIZ().getAccountService().isChildrenMode() || ComplianceServiceProvider.teenModeService().isTeenModeON() || Intrinsics.areEqual(creationData.getEditReportModel().getShootWay(), "shopping_comment") || CreationReviewerExtKt.LLLILZLLLI(creationData)) {
                return false;
            }
            String shootWay = creationData.getEditReportModel().getShootWay();
            if (shootWay != null && StringsKt__StringsJVMKt.startsWith$default(shootWay, "diary_lite", false, 2, null)) {
                return false;
            }
            CommentVideoModel commentVideoModel = creationData.getCommentVideoModel();
            if ((commentVideoModel == null || commentVideoModel.getType() != 5) && !Intrinsics.areEqual(creationData.getEditReportModel().getShootWay(), "cmt_upload") && !C2317371Fga.LJIJI.isOverSeaUser()) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0157  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZ(com.ss.android.ugc.effectmanager.effect.model.Effect r5, com.ss.android.ugc.aweme.shortvideo.infini.CreationData r6, X.InterfaceC729650Scy r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.sticker.panel.InfiniInfoStickerTypeHelperKt.LIZ(com.ss.android.ugc.effectmanager.effect.model.Effect, com.ss.android.ugc.aweme.shortvideo.infini.CreationData, X.0Scy, boolean):boolean");
    }
}
