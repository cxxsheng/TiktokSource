package com.ss.android.ugc.aweme.editSticker.model;

import X.C0S1Y;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class StickerItemModelExtensionKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(33));
    public static final int[] LIZIZ = {7, 8, 9, 18, 19, 24, 26};

    public static final boolean LIZJ(StickerItemModel stickerItemModel) {
        int i;
        Intrinsics.checkNotNullParameter(stickerItemModel, "<this>");
        if (ArraysKt___ArraysKt.contains(LIZIZ, stickerItemModel.type) || (i = stickerItemModel.type) == 4 || i == 22 || i == 21) {
            return true;
        }
        return false;
    }

    public static final boolean LIZ(StickerMobParams stickerMobParams) {
        boolean z;
        if (!Intrinsics.areEqual(stickerMobParams.getStickerType(), "time") && !Intrinsics.areEqual(stickerMobParams.getStickerType(), "date") && !Intrinsics.areEqual(stickerMobParams.getStickerType(), "temp")) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public static boolean LIZIZ(StickerItemModel stickerItemModel) {
        int i;
        Function1<? super StickerItemModel, Boolean> predicate = ((C0S1Y) LIZ.getValue()).LIZ;
        Intrinsics.checkNotNullParameter(stickerItemModel, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        if (!predicate.invoke(stickerItemModel).booleanValue() || (i = stickerItemModel.type) == 2 || i == 13 || stickerItemModel.type == 1000 || LIZJ(stickerItemModel)) {
            return false;
        }
        return true;
    }
}
