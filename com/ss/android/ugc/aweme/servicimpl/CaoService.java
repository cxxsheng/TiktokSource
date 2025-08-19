package com.ss.android.ugc.aweme.servicimpl;

import X.C0RYG;
import X.C0S1H;
import X.C1114490f00;
import X.C2268221DjV;
import X.C427270GiQ;
import X.C629802Qz;
import X.C677870Qbe;
import X.C751210TSa;
import X.C756580TfJ;
import android.app.Activity;
import com.aweme.storage.autoclean.CommonExpireAutoCleanV2;
import com.bytedance.ies.ckresource_combined_impl.gson.GsonUtils;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.mediachoose.MediaQueryBusinessManager;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.external.ICaoService;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.storage.test.CleanTask;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.test.EditTask;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.android.davinciresource.DavinciResourceLibraryLoader;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS57S0010000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class CaoService implements ICaoService {
    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public final void launchAlbum(int i) {
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public final void aggregateAndUploadResult() {
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public final void cleanAllResourceFile() {
        CleanTask.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public final void cleanTempCache() {
        CleanTask.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public final void launchVideo() {
        EditTask.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public final void cleanAllDraft() {
        C756580TfJ.LIZ.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.tools.draftui.draftbox.datapreview.DraftTask$cleanAllDraft$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C427270GiQ.LIZ.getClass();
                boolean zLIZLLL = ((C751210TSa) C427270GiQ.LIZ()).LIZLLL();
                C2268221DjV.LIZ().LJLL().LIZLLL().LIZ();
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS57S0010000_9(zLIZLLL, 0));
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public final void launchFirstDraft() {
        C756580TfJ.LIZ.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.tools.draftui.draftbox.datapreview.DraftTask$launchFirstDraft$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS840S0100000_9(DraftServiceOld.LIZ.LIZIZ(false, false), (List<? extends Effect>) 297));
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public final void launchImage() {
        EditTask.LIZ(5);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public final void cleanCommon() {
        Activity topActivity = ActivityStack.getTopActivity();
        Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
        CommonExpireAutoCleanV2.LIZLLL(topActivity);
        Activity topActivity2 = ActivityStack.getTopActivity();
        Intrinsics.checkNotNullExpressionValue(topActivity2, "getTopActivity(...)");
        C629802Qz.LIZJ(topActivity2);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public final String getAllDraftData() {
        String json = GsonProtectorUtils.toJson(GsonUtils.LIZIZ.getINSTANCE(), DraftServiceOld.LIZ.LIZIZ(false, false));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public final String getVENative() {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity instanceof VEVideoPublishEditActivity) {
            VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) topActivity;
            if (vEVideoPublishEditActivity.getEditor() instanceof C1114490f00) {
                C0S1H editor = vEVideoPublishEditActivity.getEditor();
                Intrinsics.checkNotNull(editor, "null cannot be cast to non-null type com.ss.android.ugc.asve.editor.ASNLEEditor");
                INLEPlayer iNLEPlayerLJIIIIZZ = ((C1114490f00) editor).LLJJIJI().LIZIZ.LJIIIIZZ();
                if (iNLEPlayerLJIIIIZZ instanceof NLEPlayerPublic) {
                    return ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).LJZI();
                }
                return "";
            }
            return "";
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public final String getVEPublicAPI() {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity instanceof VEVideoPublishEditActivity) {
            VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) topActivity;
            if (vEVideoPublishEditActivity.getEditor() instanceof C1114490f00) {
                C0S1H editor = vEVideoPublishEditActivity.getEditor();
                Intrinsics.checkNotNull(editor, "null cannot be cast to non-null type com.ss.android.ugc.asve.editor.ASNLEEditor");
                INLEPlayer iNLEPlayerLJIIIIZZ = ((C1114490f00) editor).LLJJIJI().LIZIZ.LJIIIIZZ();
                if (iNLEPlayerLJIIIIZZ instanceof NLEPlayerPublic) {
                    return ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).LJZL();
                }
                return "";
            }
            return "";
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0093 A[PHI: r1
      0x0093: PHI (r1v10 java.lang.String) = (r1v9 java.lang.String), (r1v21 java.lang.String) binds: [B:33:0x006c, B:18:0x0043] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getNLEModel() throws java.lang.InterruptedException {
        /*
            r7 = this;
            android.app.Activity r6 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()
            boolean r1 = r6 instanceof com.ss.android.ugc.aweme.tools.infini.core.InfiniEditActivity
            r3 = 0
            java.lang.String r0 = ""
            if (r1 == 0) goto L46
            com.ss.android.ugc.aweme.tools.infini.core.InfiniEditActivity r6 = (com.ss.android.ugc.aweme.tools.infini.core.InfiniEditActivity) r6
            com.ss.android.ugc.aweme.tools.infini.core.InfiniEditPageScene r1 = r6.d
            if (r1 != 0) goto L17
            java.lang.String r1 = "rootScene"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = r3
        L17:
            X.0m4k r1 = com.bytedance.als.dsl.AlsDSLKt.LIZLLL(r1)
            com.bytedance.objectcontainer.ObjectContainer r2 = r1.LJFF()
            if (r2 == 0) goto L45
            java.lang.Class<com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi> r1 = com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi.class
            java.lang.Object r1 = r2.LJII(r3, r1)
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r1 = (com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi) r1
            X.0SwN r1 = r1.r5()
            if (r1 == 0) goto L45
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime r1 = r1.getEditor()
            if (r1 == 0) goto L45
            com.bytedance.ies.nle.editor_jni.NLEEditor r1 = r1.LIZ
            if (r1 == 0) goto L45
            com.bytedance.ies.nle.editor_jni.NLEModel r1 = r1.LJIIIZ()
            if (r1 == 0) goto L45
            java.lang.String r1 = r1.toString()
            if (r1 != 0) goto L93
        L45:
            return r0
        L46:
            boolean r1 = r6 instanceof com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity
            if (r1 == 0) goto L6f
            com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity r6 = (com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity) r6
            X.0S1H r2 = r6.getEditor()
            boolean r1 = r2 instanceof X.C1114490f00
            if (r1 == 0) goto L45
            X.0f00 r2 = (X.C1114490f00) r2
            if (r2 == 0) goto L45
            X.0RqG r1 = r2.LLJJIJI()
            if (r1 == 0) goto L45
            com.bytedance.ies.nle.editor_jni.INLEMediaSession r1 = r1.LIZIZ
            if (r1 == 0) goto L45
            com.bytedance.ies.nle.editor_jni.NLEModel r1 = r1.getDataSource()
            if (r1 == 0) goto L45
            java.lang.String r1 = r1.toString()
            if (r1 != 0) goto L93
            return r0
        L6f:
            boolean r1 = r6 instanceof com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity
            if (r1 == 0) goto L45
            java.util.concurrent.CountDownLatch r5 = new java.util.concurrent.CountDownLatch
            r1 = 1
            r5.<init>(r1)
            kotlin.jvm.internal.Ref$ObjectRef r4 = new kotlin.jvm.internal.Ref$ObjectRef
            r4.<init>()
            r4.element = r0
            r2 = 0
            kotlin.jvm.internal.ALambdaS292S0300000_18 r1 = new kotlin.jvm.internal.ALambdaS292S0300000_18
            r0 = 1
            r1.<init>(r6, r5, r4, r0)
            com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt.runOnUiThread(r7, r2, r1)
            r5.await()
            T r0 = r4.element
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L93:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.CaoService.getNLEModel():java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public final void launchInfini() {
        ArrayList arrayList = new ArrayList();
        MediaQueryBusinessManager.LIZIZ.getClass();
        MediaQueryBusinessManager mediaQueryBusinessManagerLIZ = C677870Qbe.LIZ();
        Activity topActivity = ActivityStack.getTopActivity();
        Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
        String fileLocalUriPath = null;
        int i = 0;
        int i2 = 0;
        for (MediaModel mediaModel : mediaQueryBusinessManagerLIZ.LIZIZ(topActivity, 3, 1, new C0RYG(null, 0L, 0L, "DESC", null, null, false, false, 1015), 8)) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            MediaModel mediaModel2 = mediaModel;
            if (i2 == 2) {
                fileLocalUriPath = mediaModel2.getFileLocalUriPath();
            } else {
                arrayList.add(mediaModel2.getFileLocalUriPath());
            }
            i2 = i3;
        }
        MediaQueryBusinessManager.LIZIZ.getClass();
        MediaQueryBusinessManager mediaQueryBusinessManagerLIZ2 = C677870Qbe.LIZ();
        Activity topActivity2 = ActivityStack.getTopActivity();
        Intrinsics.checkNotNullExpressionValue(topActivity2, "getTopActivity(...)");
        for (MediaModel mediaModel3 : mediaQueryBusinessManagerLIZ2.LIZ(topActivity2, 2, 1, new C0RYG(null, 0L, 0L, "DESC", null, null, false, false, 1015), 8)) {
            int i4 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(mediaModel3.getFileLocalUriPath());
            i = i4;
        }
        if (fileLocalUriPath != null) {
            arrayList.add(fileLocalUriPath);
        }
        ActivityStack.getTopActivity();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public final void launchImage(int i) {
        EditTask.LIZ(i);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public final void getOfflineTemplateIds(int i) {
        new Object() { // from class: X.0zVO
            /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.Unit] */
            static {
                C1G2S.LIZ.LIZ();
                synchronized (new Object() { // from class: X.0zVP
                }) {
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        CallResult callResult = callScope.getCallResult();
                        C1902740zVN.LIZIZ.LIZ();
                        callResult.value = Unit.INSTANCE;
                    }
                    callScope.getCallResult();
                }
                DavinciResourceLibraryLoader.INSTANCE.loadLibrary();
            }
        }.getClass();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public final void launchInfini(ArrayList<String> paths) {
        Intrinsics.checkNotNullParameter(paths, "paths");
        ActivityStack.getTopActivity();
    }
}
