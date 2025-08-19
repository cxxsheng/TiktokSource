package com.ss.android.ugc.aweme.tools.infini.livephoto;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class InfiniAILivePhotoBottomLoadingPanelComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniAILivePhotoBottomLoadingPanelComponent$sceneActions$1$3(Object obj) {
        super(0, obj, InfiniAILivePhotoBottomLoadingPanelComponent.class, "clickCancel", "clickCancel()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009e  */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke2() {
        /*
            r6 = this;
            java.lang.Object r5 = r6.receiver
            com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoBottomLoadingPanelComponent r5 = (com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoBottomLoadingPanelComponent) r5
            X.0QfL r2 = r5.e
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoBottomLoadingPanelComponent.k
            r0 = 3
            r0 = r1[r0]
            java.lang.Object r3 = r2.getValue(r5, r0)
            X.0GfU r3 = (X.InterfaceC425450GfU) r3
            if (r3 == 0) goto L26
            kotlin.jvm.internal.ALambdaS840S0100000_9 r2 = new kotlin.jvm.internal.ALambdaS840S0100000_9
            r0 = 473(0x1d9, float:6.63E-43)
            r2.<init>(r5, r0)
            kotlin.jvm.internal.ALambdaS840S0100000_9 r1 = new kotlin.jvm.internal.ALambdaS840S0100000_9
            r0 = 474(0x1da, float:6.64E-43)
            r1.<init>(r5, r0)
            java.lang.String r0 = "ai_live_photo_cancel_panel"
            r3.ub1(r0, r2, r1)
        L26:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.getCreationData()
            java.lang.String r4 = X.C0TMK.LIZIZ(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.getCreationData()
            java.lang.String r3 = com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt.LJJIJ(r0)
            com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum r0 = com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum.Image
            java.lang.String r2 = r0.getValue()
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LJJIIJ(r0)
            if (r0 == 0) goto L52
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
            if (r0 == 0) goto L52
            java.lang.String r0 = r0.getEffectId()
            if (r0 != 0) goto L9a
        L52:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            java.util.List r0 = r0.getPackData()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            if (r0 == 0) goto L9e
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r1 = r0.getEditPageEffectData()
            if (r1 == 0) goto L9e
            com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel r0 = r1.getAigcInfoModel()
            if (r0 == 0) goto L84
            com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams r0 = r0.getAigcMobParams()
            if (r0 == 0) goto L84
            com.ss.android.ugc.aweme.aigc.model.monitor.AIGCCoreMobParams r0 = r0.getCoreMobParams()
            if (r0 == 0) goto L84
            java.lang.String r0 = r0.getStickerId()
            if (r0 != 0) goto L9a
        L84:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r1.getEditPageSlideEffectMobModel()
            if (r0 == 0) goto L9e
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = r0.getAiCreationEditModel()
            if (r0 == 0) goto L9e
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getBackupEffect()
            if (r0 == 0) goto L9e
            java.lang.String r0 = r0.getEffectId()
        L9a:
            com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerMobExtKt.LJIIIIZZ(r4, r3, r2, r0)
            return
        L9e:
            r0 = 0
            goto L9a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoBottomLoadingPanelComponent$sceneActions$1$3.invoke2():void");
    }
}
