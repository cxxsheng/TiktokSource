package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;

@ABKey("edit_page_slip_support_generic_template_for_multi_image")
/* loaded from: classes10.dex */
public final class EditPageSupportSlipGenericTemplateForMultiImage {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(82));

    /* JADX WARN: Removed duplicated region for block: B:26:0x0080  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r5) {
        /*
            java.lang.String r0 = "creationData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.property.EditPageSupportSlipGenericTemplateForMultiImage.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r4 = 0
            if (r0 == 0) goto L33
            X.0KqQ r0 = com.ss.android.ugc.aweme.property.EditPageGenericTemplateConfig.LIZ
            kotlin.Lazy r3 = com.ss.android.ugc.aweme.property.EditPageGenericTemplateConfig.LIZIZ
            java.lang.Object r0 = r3.getValue()
            X.0KqQ r0 = (X.C534150KqQ) r0
            java.util.List r1 = r0.LIZIZ()
            r2 = 1
            if (r1 == 0) goto L34
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r5.getEditReportModel()
            java.lang.String r0 = r0.getShootWay()
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
            if (r0 != r2) goto L34
        L33:
            return r4
        L34:
            java.lang.Object r0 = r3.getValue()
            X.0KqQ r0 = (X.C534150KqQ) r0
            java.util.List r1 = r0.LIZ()
            if (r1 == 0) goto L53
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r5.getEditContextModel()
            int r0 = r0.getActivityVideoType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r1.contains(r0)
            if (r0 != r2) goto L53
            return r4
        L53:
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLLLJIL(r5)
            if (r0 != 0) goto L80
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLD(r5)
            if (r0 != 0) goto L80
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.j(r5)
            if (r0 == 0) goto L33
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLIFFJFJJ(r5)
            if (r0 == 0) goto L33
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r5.getEditorData()
            java.util.List r1 = r0.getPackData()
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto Lb6
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lb6
        L80:
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r5.getEditorData()
            java.util.List r0 = r0.getPackData()
            int r1 = r0.size()
            r0 = 30
            if (r1 > r0) goto L33
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLLZLLIL(r5)
            if (r0 != 0) goto L33
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r5.getEditReportModel()
            java.lang.String r1 = r0.getShootWay()
            java.lang.String r0 = "poi_comment"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L33
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r5.getEditReportModel()
            java.lang.String r0 = r0.getShootWay()
            boolean r0 = X.C701330RWe.LJJIJIL(r0)
            if (r0 != 0) goto L33
            r4 = 1
            return r4
        Lb6:
            java.util.Iterator r2 = r1.iterator()
        Lba:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L80
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r1 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r1
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJJJJJL(r1)
            if (r0 != 0) goto Lba
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJJJJLL(r1)
            if (r0 == 0) goto L33
            goto Lba
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.property.EditPageSupportSlipGenericTemplateForMultiImage.LIZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData):boolean");
    }
}
