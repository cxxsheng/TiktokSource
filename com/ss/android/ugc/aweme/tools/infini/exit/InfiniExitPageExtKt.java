package com.ss.android.ugc.aweme.tools.infini.exit;

import X.AbstractC756710TfW;
import X.C0SG4;
import X.C725290SQi;
import X.C727640SZj;
import X.InterfaceC730710Seg;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.port.in.edit.DataDiff$Stage;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.InfiniProjectStickerData;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniStickerCompileHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes10.dex */
public final class InfiniExitPageExtKt {
    public static final boolean LIZIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (creationData.fromDraft() && creationData.getPublishMobData().getPublishStage() == 57) {
            return true;
        }
        return false;
    }

    public static final void LIZJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (!CreationReviewerExtKt.LLLZZIL(creationData)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new InfiniExitPageExtKt$updateDraftForReeditDuringPublish$1(creationData, null), 2, null);
    }

    public static boolean LIZ(InterfaceC756950Tfu infiniProject, InterfaceC730710Seg interfaceC730710Seg, C0SG4 dataDiffService, boolean z, C727640SZj c727640SZj, int i) {
        if ((i & 8) != 0) {
            z = false;
        }
        AbstractC756710TfW diffStrategies = c727640SZj;
        if ((i & 16) != 0) {
            diffStrategies = C725290SQi.LIZIZ;
        }
        Intrinsics.checkNotNullParameter(infiniProject, "infiniProject");
        Intrinsics.checkNotNullParameter(dataDiffService, "dataDiffService");
        Intrinsics.checkNotNullParameter(diffStrategies, "diffStrategies");
        infiniProject.getData().getProjectStickerData().getFlashMobStickerStruct();
        if (z && interfaceC730710Seg != null) {
            InfiniStickerCompileHelper infiniStickerCompileHelper = InfiniStickerCompileHelper.LIZ;
            InfiniProjectStickerData projectStickerData = infiniProject.getData().getProjectStickerData();
            infiniStickerCompileHelper.getClass();
            InfiniStickerCompileHelper.LIZIZ(interfaceC730710Seg, projectStickerData);
        }
        for (InterfaceC741680SwN interfaceC741680SwN : infiniProject.LJJIJLIJ()) {
            interfaceC741680SwN.LJ();
            if (dataDiffService.LIZIZ(interfaceC741680SwN.getData(), DataDiff$Stage.INIT, diffStrategies)) {
                return true;
            }
        }
        return false;
    }
}
