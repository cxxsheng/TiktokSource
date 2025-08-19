package com.ss.android.ugc.aweme.tools.infini.core;

import X.C0T5T;
import X.C1898460zOT;
import X.C2268221DjV;
import X.C753190TZq;
import X.C765560Ttn;
import X.InterfaceC765520Ttj;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPassThroughData;
import com.ss.android.ugc.aweme.shortvideo.infini.SingleCreationModel;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.singlecreation.SCreationPageTag;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.ALambdaS21S0000100_16;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class EditPageLauncher {
    @Deprecated(message = "不建议使用", replaceWith = @ReplaceWith(expression = "com.ss.android.ugc.aweme.shortvideo.navigation.CameraClientNavigator.openEditPage", imports = {}))
    public static void LIZIZ(C753190TZq launcherParams) {
        String shootWay;
        InfiniPassThroughData passThroughData;
        Integer numValueOf;
        Integer numValueOf2;
        InfiniPassThroughData passThroughData2;
        EditReportModel editReportModel;
        Intrinsics.checkNotNullParameter(launcherParams, "launcherParams");
        if (!launcherParams.LJI) {
            C0T5T.LJ(new ALambdaS849S0100000_18(launcherParams, 439));
            CreationData creationData = launcherParams.LIZIZ;
            if (creationData != null) {
                creationData.setFromDraft(false);
            }
        }
        InterfaceC765520Ttj interfaceC765520TtjLJJLJLI = C2268221DjV.LIZ().LJJLJLI();
        Activity activity = launcherParams.LIZ;
        String enterEditType = launcherParams.LJFF;
        if (enterEditType == null) {
            InfiniComposer infiniComposer = launcherParams.LIZJ;
            if (infiniComposer != null) {
                enterEditType = infiniComposer.getEnterEditType();
            } else {
                enterEditType = null;
            }
        }
        CreationData creationData2 = launcherParams.LIZIZ;
        if (creationData2 != null && (editReportModel = creationData2.getEditReportModel()) != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        boolean zLJFF = interfaceC765520TtjLJJLJLI.LJFF(activity, enterEditType, shootWay);
        CreationData creationData3 = launcherParams.LIZIZ;
        if (creationData3 != null) {
            creationData3.setSingleCreationModel(new SingleCreationModel(zLJFF));
        }
        if (zLJFF) {
            CreationData creationData4 = launcherParams.LIZIZ;
            if (creationData4 != null && (passThroughData2 = creationData4.getPassThroughData()) != null) {
                numValueOf2 = Integer.valueOf(passThroughData2.getRequestCode());
            } else {
                numValueOf2 = null;
            }
            InfiniComposer infiniComposer2 = launcherParams.LIZJ;
            if (infiniComposer2 != null) {
                PerfStepMonitor.LIZ.pathStart("creative_tools_pref_path_edit_first_frame", new ALambdaS21S0000100_16(infiniComposer2.getFirstFrameStartTime(), 21));
            }
            Activity context = launcherParams.LIZ;
            Bundle bundle = new Bundle();
            LIZ(bundle, launcherParams);
            Intrinsics.checkNotNullParameter(context, "context");
            C1898460zOT c1898460zOT = C1898460zOT.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("single_creation launchVideoEdit args: ");
            sb.append(bundle);
            ToolsLogUtil.i(c1898460zOT, StringBuilderCache.release(sb));
            C765560Ttn.LJ(null, context, bundle, SCreationPageTag.EDIT, numValueOf2);
            launcherParams.LIZ.overridePendingTransition(0, 0);
            return;
        }
        Intent intent = new Intent(launcherParams.LIZ, (Class<?>) InfiniEditActivity.class);
        InfiniComposer infiniComposer3 = launcherParams.LIZJ;
        if (infiniComposer3 != null) {
            PerfStepMonitor.LIZ.pathStart("creative_tools_pref_path_edit_first_frame", new ALambdaS21S0000100_16(infiniComposer3.getFirstFrameStartTime(), 21));
        }
        Bundle bundle2 = new Bundle();
        LIZ(bundle2, launcherParams);
        intent.putExtras(bundle2);
        CreationData creationData5 = launcherParams.LIZIZ;
        if (creationData5 != null && (passThroughData = creationData5.getPassThroughData()) != null && (numValueOf = Integer.valueOf(passThroughData.getRequestCode())) != null && numValueOf.intValue() != -1) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            Activity activity2 = launcherParams.LIZ;
            int iIntValue = numValueOf.intValue();
            boolean editBigIntentOpt = EditorPerfOptSwitch.LIZ().getEditBigIntentOpt();
            largeTransaction.getClass();
            LargeTransaction.LJIIJ(iIntValue, activity2, intent, editBigIntentOpt);
        } else {
            LargeTransaction largeTransaction2 = LargeTransaction.LIZ;
            Activity activity3 = launcherParams.LIZ;
            boolean editBigIntentOpt2 = EditorPerfOptSwitch.LIZ().getEditBigIntentOpt();
            largeTransaction2.getClass();
            LargeTransaction.LJIIIIZZ(activity3, intent, editBigIntentOpt2);
        }
        launcherParams.LIZ.overridePendingTransition(0, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.os.Bundle r3, X.C753190TZq r4) {
        /*
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r1 = r4.LIZIZ
            boolean r0 = r1 instanceof android.os.Parcelable
            r2 = 0
            if (r0 != 0) goto L8
            r1 = r2
        L8:
            java.lang.String r0 = "creation_data"
            r3.putParcelable(r0, r1)
            java.lang.String r1 = r4.LIZLLL
            java.lang.String r0 = "creation_id"
            r3.putString(r0, r1)
            com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer r1 = r4.LIZJ
            java.lang.String r0 = "infini_composer"
            r3.putSerializable(r0, r1)
            boolean r0 = com.ss.android.ugc.aweme.property.ToolsVqMobUpdate.LIZ()
            if (r0 == 0) goto L2d
            com.ss.ugc.aweme.creative.VideoQualityParams r1 = r4.LJ
            boolean r0 = r1 instanceof android.os.Parcelable
            if (r0 == 0) goto L28
            r2 = r1
        L28:
            java.lang.String r0 = "infini_video_quality_params"
            r3.putParcelable(r0, r2)
        L2d:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r4.LIZIZ
            if (r0 == 0) goto L3e
            boolean r0 = X.C706840RhH.LIZIZ(r0)
            r1 = 1
            if (r0 != r1) goto L3e
        L38:
            java.lang.String r0 = "extra_sc_scene_hide_view"
            r3.putBoolean(r0, r1)
            return
        L3e:
            r1 = 0
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.core.EditPageLauncher.LIZ(android.os.Bundle, X.0TZq):void");
    }
}
