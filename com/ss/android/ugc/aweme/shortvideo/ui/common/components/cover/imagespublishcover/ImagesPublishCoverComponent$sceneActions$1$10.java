package com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class ImagesPublishCoverComponent$sceneActions$1$10 extends FunctionReferenceImpl implements Function1<Integer, Boolean> {
    public ImagesPublishCoverComponent$sceneActions$1$10(Object obj) {
        super(1, obj, ImagesPublishCoverComponent.class, "interceptDelete", "interceptDelete(I)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
        return invoke(num.intValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean invoke(int r7) {
        /*
            r6 = this;
            java.lang.Object r4 = r6.receiver
            com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverComponent r4 = (com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverComponent) r4
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r5 = r4.a1()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r5.getEditorData()
            java.util.List r0 = r0.getPackData()
            java.lang.Object r0 = r0.get(r7)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            boolean r0 = X.C760300TlJ.LIZIZ(r0)
            r3 = 1
            if (r0 == 0) goto L2b
            android.app.Activity r1 = X.C2274291DtI.LJ(r4)
            java.lang.String r0 = "请保留文字内容"
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZJ(r1, r0)
        L26:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            return r0
        L2b:
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r5.getEditorData()
            java.util.List r0 = r0.getPackData()
            int r2 = r0.size()
            r0 = 2
            r1 = 0
            if (r2 != r0) goto L85
            if (r7 != 0) goto L76
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r5.getEditorData()
            java.util.List r0 = r0.getPackData()
            java.lang.Object r2 = r0.get(r3)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r2 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r2
        L4b:
            java.util.List r0 = r2.getOriginDataList()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData) r0
            if (r0 == 0) goto L74
            com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode r1 = r0.getType()
        L5b:
            com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode r0 = com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode.VIDEO
            if (r1 != r0) goto L85
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJJJZ(r2)
            if (r0 != 0) goto L85
            android.app.Activity r1 = X.C2274291DtI.LJ(r4)
            java.lang.String r0 = "暂不支持只保留一个视频"
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZJ(r1, r0)
            java.lang.String r0 = "can_not_change_to_single_video"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJ(r0)
            goto L26
        L74:
            r1 = 0
            goto L5b
        L76:
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r5.getEditorData()
            java.util.List r0 = r0.getPackData()
            java.lang.Object r2 = r0.get(r1)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r2 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r2
            goto L4b
        L85:
            r3 = 0
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverComponent$sceneActions$1$10.invoke(int):java.lang.Boolean");
    }
}
