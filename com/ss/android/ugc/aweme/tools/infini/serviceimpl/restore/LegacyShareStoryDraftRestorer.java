package com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore;

import X.AbstractC429590GmA;
import X.C0GFS;
import X.C0GJR;
import X.C0GJT;
import X.C2276561Dwx;
import X.C740460SuP;
import X.C750580TPp;
import X.C751530TTg;
import X.C751760TUd;
import X.C760210TlA;
import X.InterfaceC756950Tfu;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPassThroughData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.DraftRestorerFrom;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniEditActivity;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniProjectLegacyKt;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;

/* loaded from: classes11.dex */
public final class LegacyShareStoryDraftRestorer extends C0GJT {
    public final AwemeDraft LIZIZ;
    public final EditPreviewInfo LIZJ;

    @Override // X.C0GJT
    public final boolean LIZ() {
        List<EditVideoSegment> videoList;
        EditPreviewInfo editPreviewInfo = this.LIZJ;
        if (editPreviewInfo == null || (videoList = editPreviewInfo.getVideoList()) == null || videoList.size() <= 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyShareStoryDraftRestorer(C0GJR params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        AwemeDraft awemeDraft = params.LIZIZ;
        this.LIZIZ = awemeDraft;
        this.LIZJ = AwemeDraftExtension.LJIIIZ(awemeDraft);
    }

    @Override // X.C0GJT
    public final void LIZIZ(CreationData creationData) {
        Activity activity;
        InfiniPassThroughData passThroughData;
        Integer numValueOf;
        Context context = this.LIZ.LIZ;
        CreationData creationData2 = null;
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            CanvasVideoData canvasVideoDataLJIJJ = this.LIZIZ.LJIJJ();
            InfiniComposer infiniComposer = new InfiniComposer();
            infiniComposer.pack(new ALambdaS485S0200000_12(canvasVideoDataLJIJJ, creationData, 385));
            Intent intent = new Intent(activity, (Class<?>) InfiniEditActivity.class);
            if (creationData instanceof Parcelable) {
                creationData2 = creationData;
            }
            intent.putExtra("creation_data", (Parcelable) creationData2);
            intent.putExtra("infini_composer", infiniComposer);
            if (creationData != null && (passThroughData = creationData.getPassThroughData()) != null && (numValueOf = Integer.valueOf(passThroughData.getRequestCode())) != null && numValueOf.intValue() != -1) {
                LargeTransaction largeTransaction = LargeTransaction.LIZ;
                int iIntValue = numValueOf.intValue();
                boolean editBigIntentOpt = EditorPerfOptSwitch.LIZ().getEditBigIntentOpt();
                largeTransaction.getClass();
                LargeTransaction.LJIIJ(iIntValue, activity, intent, editBigIntentOpt);
            } else {
                LargeTransaction largeTransaction2 = LargeTransaction.LIZ;
                boolean editBigIntentOpt2 = EditorPerfOptSwitch.LIZ().getEditBigIntentOpt();
                largeTransaction2.getClass();
                LargeTransaction.LJIIIIZZ(activity, intent, editBigIntentOpt2);
            }
            activity.overridePendingTransition(0, 0);
            PerfStepMonitor.LIZ.pathStart("creative_tools_pref_path_edit_first_frame", new ALambdaS900S0100000_16(infiniComposer, 1109));
        }
    }

    @Override // X.C0GJT
    public final void LIZJ(final CreationData creationData, DraftRestorerFrom from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (creationData == null) {
            ToolsLogUtil.e(C0GFS.LIZIZ, "LegacyVideoDraftRestorer-processRestore: creationData fail");
            return;
        }
        InfiniProjectData editorData = creationData.getEditorData();
        Iterator it = CollectionsKt__CollectionsKt.arrayListOf(new C751530TTg(creationData, new LegacyShareStoryDraftRestorer$processRestore$1(new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore.LegacyShareStoryDraftRestorer$processRestore$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getShareToStoryModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setShareToStoryModel((ShareToStoryModel) obj);
            }
        })), new C750580TPp(creationData, new LegacyShareStoryDraftRestorer$processRestore$3(creationData)), new C760210TlA(new LegacyShareStoryDraftRestorer$processRestore$4(editorData)), new C751760TUd(new LegacyShareStoryDraftRestorer$processRestore$5(editorData)), new C740460SuP(new LegacyShareStoryDraftRestorer$processRestore$6(editorData.getAutoEnhanceInfo()))).iterator();
        while (it.hasNext()) {
            ((AbstractC429590GmA) it.next()).LIZJ(this.LIZIZ);
        }
        creationData.getPublishMobData().setUpgradeFromLegacy(true);
        if (from == DraftRestorerFrom.SAVE_LOCAL_FROM_DRAFT) {
            InterfaceC756950Tfu interfaceC756950TfuLIZ = InfiniProjectLegacyKt.LIZ(creationData, null);
            CanvasVideoData canvasVideoDataLJIJJ = this.LIZIZ.LJIJJ();
            InfiniComposer infiniComposer = new InfiniComposer();
            infiniComposer.pack(new ALambdaS485S0200000_12(canvasVideoDataLJIJJ, creationData, 385));
            interfaceC756950TfuLIZ.LJIILLIIL(infiniComposer, C2276561Dwx.LIZIZ(creationData));
        }
    }
}
