package com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom;

import X.C421110GWk;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.AICreationLoraCustomPanelComponent$clickFinish$3", f = "AICreationLoraCustomPanelComponent.kt", i = {0, 0}, l = {402}, m = "invokeSuspend", n = {"model", "imageUrl"}, s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
public final class AICreationLoraCustomPanelComponent$clickFinish$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<C421110GWk> $allKeywords;
    public final /* synthetic */ Ref.ObjectRef<String> $lokiParamStr;
    public final /* synthetic */ boolean $needGenerateSticker;
    public final /* synthetic */ String $negativeKeywordsString;
    public final /* synthetic */ String $resourceType;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ AICreationLoraCustomPanelComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationLoraCustomPanelComponent$clickFinish$3(AICreationLoraCustomPanelComponent aICreationLoraCustomPanelComponent, List<C421110GWk> list, String str, Ref.ObjectRef<String> objectRef, boolean z, String str2, Continuation<? super AICreationLoraCustomPanelComponent$clickFinish$3> continuation) {
        super(2, continuation);
        this.this$0 = aICreationLoraCustomPanelComponent;
        this.$allKeywords = list;
        this.$negativeKeywordsString = str;
        this.$lokiParamStr = objectRef;
        this.$needGenerateSticker = z;
        this.$resourceType = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AICreationLoraCustomPanelComponent$clickFinish$3 aICreationLoraCustomPanelComponent$clickFinish$3 = new AICreationLoraCustomPanelComponent$clickFinish$3(this.this$0, this.$allKeywords, this.$negativeKeywordsString, this.$lokiParamStr, this.$needGenerateSticker, this.$resourceType, continuation);
        aICreationLoraCustomPanelComponent$clickFinish$3.L$0 = obj;
        return aICreationLoraCustomPanelComponent$clickFinish$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0173 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0174  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r54) {
        /*
            Method dump skipped, instructions count: 679
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.AICreationLoraCustomPanelComponent$clickFinish$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
