package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.CompatADVEditorEffectLogicComponent$onLaunchFromComposerAtFirstTime$1", f = "CompatADVEditorEffectLogicApi.kt", i = {}, l = {298, 302}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class CompatADVEditorEffectLogicComponent$onLaunchFromComposerAtFirstTime$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<String> $idList;
    public int label;
    public final /* synthetic */ CompatADVEditorEffectLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompatADVEditorEffectLogicComponent$onLaunchFromComposerAtFirstTime$1(List<String> list, CompatADVEditorEffectLogicComponent compatADVEditorEffectLogicComponent, Continuation<? super CompatADVEditorEffectLogicComponent$onLaunchFromComposerAtFirstTime$1> continuation) {
        super(2, continuation);
        this.$idList = list;
        this.this$0 = compatADVEditorEffectLogicComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CompatADVEditorEffectLogicComponent$onLaunchFromComposerAtFirstTime$1(this.$idList, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r5 = 2
            r0 = 1
            if (r1 == 0) goto L18
            if (r1 == r0) goto L27
            if (r1 != r5) goto Led
            kotlin.ResultKt.throwOnFailure(r13)
        L11:
            java.util.List r13 = (java.util.List) r13
            if (r13 != 0) goto L45
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L18:
            kotlin.ResultKt.throwOnFailure(r13)
            r12.label = r0
            r0 = 60000(0xea60, double:2.9644E-319)
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r12)
            if (r0 != r6) goto L2a
            return r6
        L27:
            kotlin.ResultKt.throwOnFailure(r13)
        L2a:
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.MainCoroutineDispatcher r4 = r0.getImmediate()
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.CompatADVEditorEffectLogicComponent$onLaunchFromComposerAtFirstTime$1$result$1 r3 = new com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.CompatADVEditorEffectLogicComponent$onLaunchFromComposerAtFirstTime$1$result$1
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.CompatADVEditorEffectLogicComponent r2 = r12.this$0
            java.util.List<java.lang.String> r1 = r12.$idList
            r0 = 0
            r3.<init>(r2, r1, r0)
            r12.label = r5
            java.lang.Object r13 = kotlinx.coroutines.BuildersKt.withContext(r4, r3, r12)
            if (r13 != r6) goto L11
            return r6
        L45:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.util.Iterator r4 = r13.iterator()
        L4e:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L73
            java.lang.Object r3 = r4.next()
            r0 = r3
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r0
            java.lang.String r1 = r0.getEffectId()
            java.lang.Object r0 = r2.get(r1)
            if (r0 != 0) goto L6d
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.put(r1, r0)
        L6d:
            java.util.List r0 = (java.util.List) r0
            r0.add(r3)
            goto L4e
        L73:
            java.util.List<java.lang.String> r0 = r12.$idList
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.CompatADVEditorEffectLogicComponent r3 = r12.this$0
            java.util.Iterator r5 = r0.iterator()
        L7b:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lea
            java.lang.Object r0 = r5.next()
            java.lang.Object r0 = r2.get(r0)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L7b
            java.lang.Object r6 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.effectmanager.effect.model.Effect r6 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r6
            if (r6 == 0) goto L7b
            r7 = 0
            r9 = -2
            X.0QfK r4 = r3.e
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.CompatADVEditorEffectLogicComponent.j
            r0 = 5
            r0 = r1[r0]
            java.lang.Object r11 = r4.getValue(r3, r0)
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r11 = (com.ss.android.ugc.aweme.shortvideo.infini.CreationData) r11
            X.0Rpg r4 = X.C0SRQ.LJFF(r6, r7, r9, r11)
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectApplyType r0 = X.C0SRQ.LJI(r6)
            int r0 = r0.getType()
            r4.LJIIIIZZ = r0
            r0 = 0
            r4.LJIIJ = r0
            java.lang.String r0 = "热门"
            r4.LJIIIZ = r0
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r3.ik()
            X.0SwN r0 = r0.r5()
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime r0 = r0.getEditor()
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditorRuntime r0 = r0.LJI()
            r0.b5(r4)
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r3.ik()
            X.0SwN r0 = r0.r5()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r0.getData()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdvanceEditEffectData r0 = r0.getAdvanceEditEffectData()
            java.util.List r1 = r0.getAdvanceEditEffectList()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageAdvanceEditEffectMobModel r0 = X.C0SQZ.LIZ(r4)
            r1.add(r0)
            goto L7b
        Lea:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Led:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.CompatADVEditorEffectLogicComponent$onLaunchFromComposerAtFirstTime$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
