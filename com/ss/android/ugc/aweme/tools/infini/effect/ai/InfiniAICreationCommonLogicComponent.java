package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C0GKE;
import X.C1G59;
import X.C417920GKd;
import X.C418320GLr;
import X.C418540GMn;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC418310GLq;
import X.InterfaceC680210QfQ;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionCommonEffectId;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.property.AigcLoraBannerSupportMsgEffect;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.utils.AVChallengeUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.creative.PublishModel;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS91S1200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes2.dex */
public final class InfiniAICreationCommonLogicComponent extends LogicComponent<C0GKE> implements C0GKE, InterfaceC1882870yzK, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public Disposable b;
    public final C680150QfK c;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniAICreationCommonLogicComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.c.getValue(this, d[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniAICreationCommonLogicComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.a.LIZLLL(InterfaceC418310GLq.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC418310GLq.class, new ALambdaS893S0100000_9(this, 798));
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        Disposable disposable;
        super.onDestroy();
        Disposable disposable2 = this.b;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.b) != null) {
            disposable.dispose();
        }
    }

    @Override // X.C0GKE
    public final void bn(Effect effect) {
        Disposable disposable;
        Intrinsics.checkNotNullParameter(effect, "effect");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("applyEffectChallenge start: ");
        sb.append(effect.getEffectId());
        sb.append(' ');
        sb.append(C418540GMn.LJIIJ(effect));
        sb.append(' ');
        sb.append(effect.getName());
        C417920GKd.LIZ(StringBuilderCache.release(sb));
        if (effect.getChallenge() != null) {
            ALambdaS893S0100000_9 aLambdaS893S0100000_9 = new ALambdaS893S0100000_9(this, 796);
            List<String> challenge = effect.getChallenge();
            if (challenge != null) {
                ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("applyEffectChallenge effect challenge ");
                sb2.append(effect.getChallenge());
                C1G59.LJIILJJIL(aIGCSyncEffect, "aigc_unify", StringBuilderCache.release(sb2));
                this.b = AVChallengeUtils.LIZ(challenge, new ALambdaS893S0100000_9((Function1) aLambdaS893S0100000_9, 797));
            } else {
                aLambdaS893S0100000_9.invoke(null);
                Disposable disposable2 = this.b;
                if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.b) != null) {
                    disposable.dispose();
                }
                this.b = null;
            }
        } else {
            C417920GKd.LIZ("effect don't bind challenge");
            if (C418540GMn.LJJJIL(effect) || CreationReviewerExtKt.LLJJLIIIJLLLLLLLZ(getCreationData())) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("add effect name Challenge ");
                sb3.append(effect.getId());
                sb3.append(' ');
                sb3.append(effect.getName());
                C417920GKd.LIZ(StringBuilderCache.release(sb3));
                if (!AigcLoraBannerSupportMsgEffect.LIZ.contains(effect.getEffect_id()) && !AigcUgcFusionCommonEffectId.LIZ.contains(effect.getEffect_id())) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append('#');
                    sb4.append(StringsKt__StringsJVMKt.replace$default(effect.getName(), " ", "", false, 4, (Object) null));
                    String strRelease = StringBuilderCache.release(sb4);
                    PublishModel publishModel = getCreationData().getPublishModel();
                    if (publishModel.getTextExtra() == null) {
                        publishModel.setTextExtra(new ArrayList());
                    }
                    String fixChain = publishModel.getFixChain();
                    if (fixChain == null || !StringsKt__StringsJVMKt.startsWith$default(fixChain, strRelease, false, 2, null)) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(strRelease);
                        String fixChain2 = publishModel.getFixChain();
                        String str = " ";
                        if (fixChain2 == null) {
                            fixChain2 = " ";
                        }
                        sb5.append(fixChain2);
                        publishModel.setFixChain(StringBuilderCache.release(sb5));
                        publishModel.setDisableDeleteTitleChain(false);
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append(strRelease);
                        String text = publishModel.getText();
                        if (text != null) {
                            str = text;
                        }
                        sb6.append(str);
                        publishModel.setText(StringBuilderCache.release(sb6));
                        for (TextExtraStruct textExtraStruct : publishModel.getTextExtra()) {
                            textExtraStruct.setStart(textExtraStruct.getStart() + strRelease.length());
                            textExtraStruct.setEnd(textExtraStruct.getEnd() + strRelease.length());
                        }
                        List<TextExtraStruct> textExtra = publishModel.getTextExtra();
                        TextExtraStruct textExtraStruct2 = new TextExtraStruct();
                        textExtraStruct2.setType(1);
                        textExtraStruct2.setSubType(10);
                        textExtraStruct2.setStart(0);
                        textExtraStruct2.setEnd(strRelease.length() - 1);
                        textExtra.add(textExtraStruct2);
                    }
                } else {
                    C417920GKd.LIZ("ugc banner id return");
                }
            }
        }
        C417920GKd.LIZ("applyChallenge: >> end");
    }

    public InfiniAICreationCommonLogicComponent(ObjectContainer diContainer, C418320GLr initData) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(initData, "initData");
        this.a = diContainer;
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
    }

    public final void s0(Function1 function1, String str, Function0 function0) {
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("applyEffectChallenge ");
        sb.append(str);
        sb.append(" start fetch effect");
        C1G59.LJIILJJIL(aIGCSyncEffect, "main_aigc_unify", StringBuilderCache.release(sb));
        AICreationEffectDownloader.LIZ.LIZJ(str, new ALambdaS91S1200000_9(this, (InfiniAICreationCommonLogicComponent) str, (String) function1, (Function1<? super Effect, Unit>) 38), new ALambdaS91S1200000_9(this, (InfiniAICreationCommonLogicComponent) str, (String) function0, (Function0<Unit>) 39));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0037 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0092 -> B:12:0x0035). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00a9 -> B:12:0x0035). Please report as a decompilation issue!!! */
    @Override // X.C0GKE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LR(int r12, java.lang.String r13, long r14, kotlin.coroutines.Continuation r16) {
        /*
            r11 = this;
            r3 = r16
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationCommonLogicComponent$applyEffectChallengeWithFixDelay$1
            if (r0 == 0) goto Lb2
            r8 = r3
            com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationCommonLogicComponent$applyEffectChallengeWithFixDelay$1 r8 = (com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationCommonLogicComponent$applyEffectChallengeWithFixDelay$1) r8
            int r2 = r8.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lb2
            int r2 = r2 - r1
            r8.label = r2
        L14:
            java.lang.Object r2 = r8.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r6 = 2
            r5 = 1
            if (r0 == 0) goto Lac
            if (r0 == r5) goto L6d
            if (r0 != r6) goto Lbc
            int r1 = r8.I$1
            long r14 = r8.J$0
            int r12 = r8.I$0
            java.lang.Object r13 = r8.L$1
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r4 = r8.L$0
            com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationCommonLogicComponent r4 = (com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationCommonLogicComponent) r4
            kotlin.ResultKt.throwOnFailure(r2)
        L35:
            if (r1 > r12) goto Lb9
            r8.L$0 = r4     // Catch: java.lang.Exception -> L83
            r8.L$1 = r13     // Catch: java.lang.Exception -> L83
            r8.I$0 = r12     // Catch: java.lang.Exception -> L83
            r8.J$0 = r14     // Catch: java.lang.Exception -> L83
            r8.I$1 = r1     // Catch: java.lang.Exception -> L83
            r8.label = r5     // Catch: java.lang.Exception -> L83
            kotlin.coroutines.SafeContinuation r3 = new kotlin.coroutines.SafeContinuation     // Catch: java.lang.Exception -> L83
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r8)     // Catch: java.lang.Exception -> L83
            r3.<init>(r0)     // Catch: java.lang.Exception -> L83
            kotlin.jvm.internal.ALambdaS482S0200000_9 r2 = new kotlin.jvm.internal.ALambdaS482S0200000_9     // Catch: java.lang.Exception -> L83
            r0 = 207(0xcf, float:2.9E-43)
            r2.<init>(r4, r3, r0)     // Catch: java.lang.Exception -> L83
            com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationCommonLogicComponent$applyEffectChallengeWithFixDelay$2$2 r0 = new com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationCommonLogicComponent$applyEffectChallengeWithFixDelay$2$2     // Catch: java.lang.Exception -> L83
            r0.<init>()     // Catch: java.lang.Exception -> L83
            r4.s0(r2, r13, r0)     // Catch: java.lang.Exception -> L83
            java.lang.Object r2 = r3.getOrThrow()     // Catch: java.lang.Exception -> L83
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()     // Catch: java.lang.Exception -> L83
            if (r2 != r0) goto L68
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r8)     // Catch: java.lang.Exception -> L83
        L68:
            if (r2 != r7) goto L6b
            return r7
        L6b:
            r10 = r1
            goto L7e
        L6d:
            int r10 = r8.I$1
            long r14 = r8.J$0
            int r12 = r8.I$0
            java.lang.Object r13 = r8.L$1
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r4 = r8.L$0
            com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationCommonLogicComponent r4 = (com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationCommonLogicComponent) r4
            kotlin.ResultKt.throwOnFailure(r2)     // Catch: java.lang.Exception -> L81
        L7e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> L81
            return r0
        L81:
            r9 = move-exception
            goto L85
        L83:
            r9 = move-exception
            r10 = r1
        L85:
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.t.inf.ef.ai.InfiniAICreationCommonLogicComponent"
            java.lang.String r0 = "applyEffectChallengeWithFixDelay"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r9, r1, r0, r3, r2)
            int r1 = r10 + 1
            if (r10 > r12) goto L35
            java.lang.String r0 = "fetchEffect failed fixedDelay try again"
            X.C417920GKd.LIZ(r0)
            r8.L$0 = r4
            r8.L$1 = r13
            r8.I$0 = r12
            r8.J$0 = r14
            r8.I$1 = r1
            r8.label = r6
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r14, r8)
            if (r0 != r7) goto L35
            return r7
        Lac:
            kotlin.ResultKt.throwOnFailure(r2)
            r4 = r11
            r1 = 1
            goto L35
        Lb2:
            com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationCommonLogicComponent$applyEffectChallengeWithFixDelay$1 r8 = new com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationCommonLogicComponent$applyEffectChallengeWithFixDelay$1
            r8.<init>(r11, r3)
            goto L14
        Lb9:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lbc:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationCommonLogicComponent.LR(int, java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
