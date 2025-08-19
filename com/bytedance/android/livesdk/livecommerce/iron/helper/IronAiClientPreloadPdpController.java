package com.bytedance.android.livesdk.livecommerce.iron.helper;

import X.C0OP6;
import X.C0OV6;
import X.C0OWG;
import X.C622090OLk;
import X.C623840OSd;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.ExtraController;
import java.util.HashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class IronAiClientPreloadPdpController {
    public List<? extends C0OP6> LIZ;
    public IPromotionJumpDispatcher LIZIZ;
    public C622090OLk LIZJ;
    public final String LIZLLL;

    public static boolean LIZ() {
        C0OWG c0owgLIZ;
        Lazy<HashSet<String>> lazy = ExtraController.f6860m;
        if (ControllerCenter.LJI(null, null).LJJJI() || (c0owgLIZ = C623840OSd.LIZ()) == null || !c0owgLIZ.isDialogShowing()) {
            return false;
        }
        return true;
    }

    public IronAiClientPreloadPdpController(C0OV6 roomContextController) {
        Intrinsics.checkNotNullParameter(roomContextController, "roomContextController");
        this.LIZLLL = roomContextController.LJJIIZI();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00d8 A[PHI: r0
      0x00d8: PHI (r0v39 java.lang.Object) = (r0v32 java.lang.Object), (r0v41 java.lang.Object) binds: [B:55:0x0109, B:42:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0159 A[PHI: r0
      0x0159: PHI (r0v17 java.lang.Object) = (r0v10 java.lang.Object), (r0v19 java.lang.Object) binds: [B:88:0x018b, B:75:0x0157] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.disposables.Disposable LIZJ(java.lang.String r7) {
        /*
            Method dump skipped, instructions count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.helper.IronAiClientPreloadPdpController.LIZJ(java.lang.String):io.reactivex.disposables.Disposable");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r9, X.C622060OLh r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.helper.IronAiClientPreloadPdpController.LIZIZ(java.lang.String, X.0OLh, java.lang.String):void");
    }
}
