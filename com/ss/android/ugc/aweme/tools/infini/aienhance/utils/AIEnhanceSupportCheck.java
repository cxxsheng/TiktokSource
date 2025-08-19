package com.ss.android.ugc.aweme.tools.infini.aienhance.utils;

import X.C0TWZ;
import X.C760580Tll;
import X.InterfaceC741680SwN;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AIEnhanceSupportCheck {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(CreationData creationData, InterfaceC741680SwN curPack) {
        LivePhotoDraftModel livePhotoModel;
        LivePhotoDraftModel livePhotoModel2;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(curPack, "curPack");
        if (!((EnhanceBasicCommonConfig) LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(creationData, 407)).getValue()).getEnable() || !AIEnhanceSwitch.LJ() || ((curPack.getMode() != InfiniPackMode.SINGLE_IMAGE && ((!InfiniPackDataReviewerExtKt.LJJLIIIIJ(curPack.getData()) || curPack.getData().getOriginDataList().size() != 1) && !C0TWZ.LIZJ(creationData.getLivePhotoModel()) && !C760580Tll.LJI(curPack))) || (C0TWZ.LIZJ(creationData.getLivePhotoModel()) && (((livePhotoModel = creationData.getLivePhotoModel()) != null && livePhotoModel.getMode() == 1) || ((livePhotoModel2 = creationData.getLivePhotoModel()) != null && livePhotoModel2.getMode() == 2))))) {
            return false;
        }
        if ((C760580Tll.LJI(curPack) && (InfiniPackDataReviewerExtKt.LJJJJLI(curPack.getData()) || InfiniPackDataReviewerExtKt.LJJJJZ(curPack.getData()))) || CreationReviewerExtKt.LLZLL(creationData) || CreationReviewerExtKt.LLLFF(creationData)) {
            return false;
        }
        return true;
    }
}
