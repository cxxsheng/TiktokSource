package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C419040GOl;
import X.C426490GhA;
import X.C429090GlM;
import X.InterfaceC426510GhC;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS138S1200000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCDraftRestoreHandler implements InterfaceC426510GhC {
    @Override // X.InterfaceC426510GhC
    public final void LIZJ() {
    }

    @Override // X.InterfaceC426510GhC
    public final void LIZLLL(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZ(C426490GhA params) {
        Integer numValueOf;
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        AIGCStickerModel aigcStickerModel = params.LIZ.LJJIJ().getAigcStickerModel();
        if (aigcStickerModel != null && (numValueOf = Integer.valueOf(aigcStickerModel.getTaskStatus())) != null) {
            if (numValueOf.intValue() == -1) {
                str = "生成失败，请重新尝试";
            } else if (numValueOf.intValue() == 1) {
                str = "努力生成中，完成将通知你";
            }
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS138S1200000_9(params, numValueOf, str, 7));
            return new C429090GlM(-500, null, null, false, -1, null, 48);
        }
        return C429090GlM.LJI;
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZIZ(C426490GhA c426490GhA, Function1<? super Integer, Unit> function1) {
        C419040GOl.LIZ(c426490GhA, function1);
        return C429090GlM.LJI;
    }
}
