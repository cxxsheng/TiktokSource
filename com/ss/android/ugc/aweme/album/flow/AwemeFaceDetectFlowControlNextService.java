package com.ss.android.ugc.aweme.album.flow;

import X.InterfaceC679930Qey;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class AwemeFaceDetectFlowControlNextService implements IFlowControlService {
    public final ArrayList<MediaModel> a;
    public final Creation b;
    public InterfaceC679930Qey c;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "AwemeFaceDetectFlowControlNextService";
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean isAsync() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean processFlow(Serializable serializable, IFlowResultCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final FlowPage getFlowPage() {
        return FlowPage.ALBUM;
    }

    public AwemeFaceDetectFlowControlNextService(ArrayList<MediaModel> selectMediaModel, Creation creation) {
        Intrinsics.checkNotNullParameter(selectMediaModel, "selectMediaModel");
        this.a = selectMediaModel;
        this.b = creation;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0017 A[PHI: r1
      0x0017: PHI (r1v9 java.lang.String) = (r1v1 java.lang.String), (r1v10 java.lang.String) binds: [B:10:0x0015, B:5:0x0007] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002c A[PHI: r1 r5
      0x002c: PHI (r1v4 java.lang.String) = (r1v3 java.lang.String), (r1v8 java.lang.String), (r1v8 java.lang.String), (r1v9 java.lang.String) binds: [B:25:0x005b, B:16:0x0024, B:18:0x002a, B:14:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x002c: PHI (r5v2 java.lang.String) = (r5v0 java.lang.String), (r5v4 java.lang.String), (r5v4 java.lang.String), (r5v5 java.lang.String) binds: [B:25:0x005b, B:16:0x0024, B:18:0x002a, B:14:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005b A[PHI: r1
      0x005b: PHI (r1v3 java.lang.String) = (r1v1 java.lang.String), (r1v9 java.lang.String) binds: [B:10:0x0015, B:12:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.services.composer.tools.FaceImageCheckResult r7, com.ss.android.ugc.aweme.im.IMRecognizeSenseEntryData r8) {
        /*
            r6 = this;
            r5 = 0
            if (r7 == 0) goto L9
            java.lang.String r1 = r7.getTitle()
            if (r1 != 0) goto L17
        L9:
            if (r8 == 0) goto L68
            com.ss.android.ugc.aweme.im.FacialGuessShootInfo r0 = r8.getSenseConfig()
            if (r0 == 0) goto L68
            java.lang.String r1 = r0.getAlbumFaceRecognizeFailTitle()
        L15:
            if (r7 == 0) goto L5b
        L17:
            java.lang.String r0 = r7.getSubtitle()
            if (r0 == 0) goto L5b
            r5 = r0
            if (r8 == 0) goto L2c
        L20:
            com.ss.android.ugc.aweme.im.FacialGuessShootInfo r0 = r8.getSenseConfig()
            if (r0 == 0) goto L2c
            java.lang.String r4 = r0.getAlbumFaceModelFailBtn()
            if (r4 != 0) goto L2e
        L2c:
            java.lang.String r4 = "重新选择"
        L2e:
            android.app.Activity r3 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()
            if (r3 == 0) goto L51
            X.1DRD r2 = new X.1DRD
            r2.<init>()
            X.1DSc r0 = r2.LIZ
            r0.LIZ = r5
            r0.LIZIZ = r1
            Y.ACListenerS114S0300000_48 r1 = new Y.ACListenerS114S0300000_48
            r0 = 0
            r1.<init>(r6, r7, r8, r0)
            r2.LIZIZ(r4, r1)
            r0 = 1435(0x59b, float:2.011E-42)
            X.0Gjb r0 = com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory.LIZ(r3, r0, r2)
            r0.show()
        L51:
            kotlin.jvm.internal.ALambdaS573S0200000_48 r1 = new kotlin.jvm.internal.ALambdaS573S0200000_48
            r0 = 7
            r1.<init>(r7, r8, r0)
            com.ss.android.ugc.aweme.utils.ThreadExtensionKt.LIZIZ(r1)
            return
        L5b:
            if (r8 == 0) goto L2c
            com.ss.android.ugc.aweme.im.FacialGuessShootInfo r0 = r8.getSenseConfig()
            if (r0 == 0) goto L20
            java.lang.String r5 = r0.getAlbumFaceRecognizeFailSubtitle()
            goto L20
        L68:
            r1 = r5
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.flow.AwemeFaceDetectFlowControlNextService.LIZ(com.ss.android.ugc.aweme.services.composer.tools.FaceImageCheckResult, com.ss.android.ugc.aweme.im.IMRecognizeSenseEntryData):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061  */
    /* JADX WARN: Type inference failed for: r6v2, types: [X.1DSU, java.lang.Runnable] */
    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.jvm.functions.Function0<kotlin.Unit> processFlowAsync(java.io.Serializable r27, final com.ss.android.ugc.aweme.services.composer.IFlowControlService.AsyncResultCallback r28) throws java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.flow.AwemeFaceDetectFlowControlNextService.processFlowAsync(java.io.Serializable, com.ss.android.ugc.aweme.services.composer.IFlowControlService$AsyncResultCallback):kotlin.jvm.functions.Function0");
    }
}
