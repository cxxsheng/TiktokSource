package com.ss.android.ugc.aweme.servicimpl.aicreation.lora.duet;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* loaded from: classes2.dex */
public /* synthetic */ class MultiLoraDuetPanelComponent$sceneActions$1$2 extends AdaptedFunctionReference implements Function1<Integer, Unit> {
    public MultiLoraDuetPanelComponent$sceneActions$1$2(Object obj) {
        super(1, obj, MultiLoraDuetPanelComponent.class, "clickNext", "clickNext(I)Z", 8);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(int r24) {
        /*
            r23 = this;
            r0 = r23
            java.lang.Object r7 = r0.receiver
            com.ss.android.ugc.aweme.servicimpl.aicreation.lora.duet.MultiLoraDuetPanelComponent r7 = (com.ss.android.ugc.aweme.servicimpl.aicreation.lora.duet.MultiLoraDuetPanelComponent) r7
            r7.getClass()
            android.app.Activity r0 = X.C2274291DtI.LJ(r7)
            r0.finish()
            android.app.Activity r4 = com.ss.android.ugc.aweme.utils.ActivityStack.getValidTopActivity()
            boolean r0 = r4 instanceof androidx.fragment.app.FragmentActivity
            r15 = 0
            if (r0 == 0) goto Ldc
            androidx.fragment.app.FragmentActivity r4 = (androidx.fragment.app.FragmentActivity) r4
            if (r4 == 0) goto Ldc
            r0 = 0
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(r0)
            com.ss.android.ugc.aweme.im.service.service.IExternalSTService r3 = r0.getAIGroupPhotoService()
            com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraBusinessParams r0 = r7.s0()
            com.ss.android.ugc.aweme.aicreation.lora.model.AIMultiPortraitShareParam r0 = r0.g
            java.lang.String r8 = ""
            if (r0 == 0) goto L3a
            com.ss.android.ugc.aweme.services.external.IAIGCLoraService$MultiPortraitMobParam r0 = r0.d
            if (r0 == 0) goto L3a
            java.lang.String r10 = r0.getEnterFrom()
            if (r10 != 0) goto L3b
        L3a:
            r10 = r8
        L3b:
            com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraBusinessParams r0 = r7.s0()
            com.ss.android.ugc.aweme.aicreation.lora.model.AIMultiPortraitShareParam r0 = r0.g
            if (r0 == 0) goto L4d
            com.ss.android.ugc.aweme.services.external.IAIGCLoraService$MultiPortraitMobParam r0 = r0.d
            if (r0 == 0) goto L4d
            java.lang.String r11 = r0.getEnterMethod()
            if (r11 != 0) goto L4e
        L4d:
            r11 = r8
        L4e:
            com.ss.android.ugc.aweme.im.service.service.IExternalSTService$ShareSource r12 = com.ss.android.ugc.aweme.im.service.service.IExternalSTService.ShareSource.CAMERA
            r13 = 0
            com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraBusinessParams r0 = r7.s0()
            java.lang.String r6 = r0.a
            if (r6 != 0) goto L5a
            r6 = r8
        L5a:
            com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraBusinessParams r0 = r7.s0()
            com.ss.android.ugc.aweme.aicreation.lora.model.AIMultiPortraitShareParam r0 = r0.g
            if (r0 == 0) goto L66
            java.lang.String r5 = r0.c
            if (r5 != 0) goto L67
        L66:
            r5 = r8
        L67:
            com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraBusinessParams r0 = r7.s0()
            com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCustomBusinessParams r0 = r0.f
            r2 = r24
            if (r0 == 0) goto L96
            com.ss.android.ugc.aweme.aicreation.MultiLoraTemplateList r0 = r0.k
            if (r0 == 0) goto L96
            java.util.List<com.ss.android.ugc.aweme.aicreation.MultiLoraTemplateItem> r0 = r0.a
            if (r0 == 0) goto L96
            java.util.Iterator r9 = r0.iterator()
        L7d:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto Ldd
            java.lang.Object r1 = r9.next()
            r0 = r1
            com.ss.android.ugc.aweme.aicreation.MultiLoraTemplateItem r0 = (com.ss.android.ugc.aweme.aicreation.MultiLoraTemplateItem) r0
            int r0 = r0.a
            if (r0 != r2) goto L7d
        L8e:
            com.ss.android.ugc.aweme.aicreation.MultiLoraTemplateItem r1 = (com.ss.android.ugc.aweme.aicreation.MultiLoraTemplateItem) r1
            if (r1 == 0) goto L96
            java.lang.String r1 = r1.b
            if (r1 != 0) goto L97
        L96:
            r1 = r8
        L97:
            r21 = 1
            com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraBusinessParams r0 = r7.s0()
            java.lang.String r0 = r0.b
            if (r0 == 0) goto La2
            r8 = r0
        La2:
            java.lang.String r0 = "lora_style_id"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r8)
            java.util.Map r22 = kotlin.collections.MapsKt.mapOf(r0)
            com.ss.android.ugc.aweme.im.service.service.IExternalSTService$AIPhotoEffectModel r14 = new com.ss.android.ugc.aweme.im.service.service.IExternalSTService$AIPhotoEffectModel
            r16 = r14
            r19 = r2
            r20 = r1
            r18 = r5
            r17 = r6
            r16.<init>(r17, r18, r19, r20, r21, r22)
            com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraBusinessParams r0 = r7.s0()
            com.ss.android.ugc.aweme.aicreation.lora.model.AIMultiPortraitShareParam r0 = r0.g
            if (r0 == 0) goto Lc5
            java.lang.String r15 = r0.a
        Lc5:
            com.ss.android.ugc.aweme.im.service.service.IExternalSTService$AIGroupPhotoStartParams r9 = new com.ss.android.ugc.aweme.im.service.service.IExternalSTService$AIGroupPhotoStartParams
            r16 = r13
            r9.<init>(r10, r11, r12, r13, r14, r15, r16)
            X.0MHG r3 = (X.C0MHG) r3
            r3.LIZ(r4, r9)
            kotlin.jvm.internal.ALambdaS24S0001000_9 r1 = new kotlin.jvm.internal.ALambdaS24S0001000_9
            r0 = 2
            r1.<init>(r2, r0)
            java.lang.String r0 = "click_lora_invite_friends_button"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r1)
        Ldc:
            return
        Ldd:
            r1 = r15
            goto L8e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.lora.duet.MultiLoraDuetPanelComponent$sceneActions$1$2.invoke(int):void");
    }
}
