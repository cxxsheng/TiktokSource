package com.ss.android.ugc.aweme.tools.infini.prepublish;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class SingleVideoPrePublishComponent$startPrePublish$1 extends FunctionReferenceImpl implements Function1<BaseShortVideoContext, Integer> {
    public SingleVideoPrePublishComponent$startPrePublish$1(Object obj) {
        super(1, obj, SingleVideoPrePublishComponent.class, "getRemuxErrorCode", "getRemuxErrorCode(Lcom/ss/android/ugc/aweme/shortvideo/BaseShortVideoContext;)I", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0073  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Integer invoke(com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r5) {
        /*
            r4 = this;
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object r3 = r4.receiver
            com.ss.android.ugc.aweme.tools.infini.prepublish.SingleVideoPrePublishComponent r3 = (com.ss.android.ugc.aweme.tools.infini.prepublish.SingleVideoPrePublishComponent) r3
            r3.getClass()
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.shortvideo.infini.CreationData
            if (r0 != 0) goto L16
            r0 = 0
        L11:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L16:
            X.0QfL r2 = r3.d
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.ss.android.ugc.aweme.tools.infini.prepublish.SingleVideoPrePublishComponent.q
            r0 = 2
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r3, r0)
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = (com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi) r0
            if (r0 == 0) goto L73
            X.0SwN r0 = r0.r5()
            if (r0 == 0) goto L73
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime r0 = r0.getEditor()
            if (r0 == 0) goto L73
            kotlin.jvm.functions.Function0<X.0SQl> r0 = r0.LJIJJ
            if (r0 == 0) goto L73
            java.lang.Object r3 = r0.invoke()
            X.0SQl r3 = (X.C725320SQl) r3
            if (r3 == 0) goto L73
            r0 = r5
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.CreationData) r0
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            java.util.List r0 = r0.getPackData()
            java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r2 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r2
            if (r2 == 0) goto L73
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0S2O r1 = r0.getPublishService()
            com.bytedance.ies.nle.editor_jni.INLEMediaRuntime r0 = r3.LJ()
            boolean r0 = r0.LJJIII()
            com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings r1 = r1.LJIIJ(r5, r2, r0)
            boolean r0 = r1 instanceof com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings
            if (r0 == 0) goto L73
            if (r1 == 0) goto L73
            com.bytedance.ies.nle.editor_jni.INLEExporter r0 = r3.LIZJ()
            int r0 = r0.LJLJLJ(r1)
            goto L11
        L73:
            r0 = -1
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.prepublish.SingleVideoPrePublishComponent$startPrePublish$1.invoke(com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext):java.lang.Integer");
    }
}
