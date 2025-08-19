package com.bytedance.ilasdk.internal;

import X.C1775490wC8;
import X.InterfaceC1776030wD0;
import com.bytedance.ilasdk.jni.LogSeverity;
import com.bytedance.ilasdk.jni.ModelNameInfo;
import com.bytedance.ilasdk.jni.ModelNameInfoVector;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS508S0200000_35;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ilasdk.internal.ModelManager$downloadModels$1", f = "ModelManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class ModelManager$downloadModels$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $modelPath;
    public final /* synthetic */ ModelNameInfoVector $model_names;
    public final /* synthetic */ Function0<Unit> $onCompleteCallback;
    public final /* synthetic */ Function0<Unit> $onFailedCallback;
    public int label;
    public final /* synthetic */ ModelManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModelManager$downloadModels$1(ModelManager modelManager, ModelNameInfoVector modelNameInfoVector, String str, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super ModelManager$downloadModels$1> continuation) {
        super(2, continuation);
        this.this$0 = modelManager;
        this.$model_names = modelNameInfoVector;
        this.$modelPath = str;
        this.$onFailedCallback = function0;
        this.$onCompleteCallback = function02;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ModelManager$downloadModels$1(this.this$0, this.$model_names, this.$modelPath, this.$onFailedCallback, this.$onCompleteCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.LJFF = false;
            ModelNameInfoVector modelNameInfoVector = this.$model_names;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(modelNameInfoVector, 10));
            Iterator<ModelNameInfo> it = modelNameInfoVector.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getModel_name_());
            }
            List list = CollectionsKt___CollectionsKt.toList(arrayList);
            ILASDKImpl.LIZIZ.getClass();
            C1775490wC8 c1775490wC8 = ILASDKImpl.LJIIJJI;
            if (c1775490wC8 != null) {
                int iSwigValue = LogSeverity.kLogInfo.swigValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downloadModels, model_names=");
                sb.append(list);
                sb.append(", model_path=");
                sb.append(this.$modelPath);
                c1775490wC8.print(iSwigValue, "ILA-ModelManager", StringBuilderCache.release(sb));
            }
            ALambdaS560S0200000_35 aLambdaS560S0200000_35 = new ALambdaS560S0200000_35(this.this$0, (ModelManager) this.$onFailedCallback, (Function0<Unit>) 27);
            ALambdaS560S0200000_35 aLambdaS560S0200000_352 = new ALambdaS560S0200000_35(this.this$0, (ModelManager) this.$onCompleteCallback, (Function0<Unit>) 26);
            ModelManager modelManager = this.this$0;
            modelManager.LJ = true;
            InterfaceC1776030wD0 interfaceC1776030wD0 = modelManager.LIZ;
            if (interfaceC1776030wD0 == null) {
                Object[] array = list.toArray(new String[0]);
                if (array != null) {
                    ModelFetcher.LIZ((String[]) array, aLambdaS560S0200000_352, new ALambdaS508S0200000_35((Function0) aLambdaS560S0200000_35, (Function0<Unit>) this.this$0, (ModelManager) 19));
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
            } else {
                interfaceC1776030wD0.LIZLLL(this.$modelPath, this.$model_names, aLambdaS560S0200000_352, new ALambdaS560S0200000_35((Function0) aLambdaS560S0200000_35, (Function0<Unit>) modelManager, (ModelManager) 25));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
