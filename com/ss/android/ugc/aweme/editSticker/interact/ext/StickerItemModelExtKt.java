package com.ss.android.ugc.aweme.editSticker.interact.ext;

import X.C0S1Y;
import X.C410370FwG;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class StickerItemModelExtKt {
    public static final boolean LIZJ(StickerItemModel stickerItemModel) {
        Intrinsics.checkNotNullParameter(stickerItemModel, "<this>");
        if (stickerItemModel.type == -1) {
            return true;
        }
        return false;
    }

    public static final void LIZ(C0S1Y configure) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        AFLambdaS373S0000000_17 aFLambdaS373S0000000_17 = AFLambdaS373S0000000_17.get$arr$(3);
        configure.getClass();
        Intrinsics.checkNotNullParameter(aFLambdaS373S0000000_17, "<set-?>");
        configure.LIZ = aFLambdaS373S0000000_17;
    }

    public static final boolean LIZLLL(StickerItemModel stickerItemModel) {
        Intrinsics.checkNotNullParameter(stickerItemModel, "<this>");
        if (!LJ(stickerItemModel) && !LIZJ(stickerItemModel)) {
            return false;
        }
        return true;
    }

    public static final boolean LJ(StickerItemModel stickerItemModel) {
        Intrinsics.checkNotNullParameter(stickerItemModel, "<this>");
        if (stickerItemModel.type == 15 || stickerItemModel.type == 16) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(InfoStickerModel infoStickerModel) {
        Intrinsics.checkNotNullParameter(infoStickerModel, "<this>");
        if (C410370FwG.LIZ(infoStickerModel.stickers)) {
            return false;
        }
        for (StickerItemModel stickerItemModel : infoStickerModel.stickers) {
            Intrinsics.checkNotNull(stickerItemModel);
            if (!LIZJ(stickerItemModel)) {
                Intrinsics.checkNotNullParameter(stickerItemModel, "<this>");
                if (stickerItemModel.type == 1) {
                }
            }
            return true;
        }
        return false;
    }
}
