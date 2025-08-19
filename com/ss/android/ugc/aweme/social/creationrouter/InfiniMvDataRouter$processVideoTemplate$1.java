package com.ss.android.ugc.aweme.social.creationrouter;

import X.C1876970ypo;
import X.C1879630yu6;
import X.C23436090d;
import X.C545170LJo;
import android.content.Intent;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS114S0400000_37;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS6S0800000_37;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.creationrouter.InfiniMvDataRouter$processVideoTemplate$1", f = "InfiniMvDataRouter.kt", i = {0, 0}, l = {186}, m = "invokeSuspend", n = {"pixelRequireList", "dialogUpdate"}, s = {"L$0", "L$1"})
/* loaded from: classes32.dex */
public final class InfiniMvDataRouter$processVideoTemplate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Intent $data;
    public final /* synthetic */ CKGenericTemplateModel $model;
    public final /* synthetic */ PixelPlasticModel $pixelPlasticModel;
    public final /* synthetic */ List<PixelRequireMaterial> $requireList;
    public final /* synthetic */ List<C1879630yu6> $selectMediaModel;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ InfiniMvDataRouter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniMvDataRouter$processVideoTemplate$1(List<PixelRequireMaterial> list, InfiniMvDataRouter infiniMvDataRouter, CKGenericTemplateModel cKGenericTemplateModel, List<? extends C1879630yu6> list2, PixelPlasticModel pixelPlasticModel, Intent intent, Continuation<? super InfiniMvDataRouter$processVideoTemplate$1> continuation) {
        super(2, continuation);
        this.$requireList = list;
        this.this$0 = infiniMvDataRouter;
        this.$model = cKGenericTemplateModel;
        this.$selectMediaModel = list2;
        this.$pixelPlasticModel = pixelPlasticModel;
        this.$data = intent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InfiniMvDataRouter$processVideoTemplate$1 infiniMvDataRouter$processVideoTemplate$1 = new InfiniMvDataRouter$processVideoTemplate$1(this.$requireList, this.this$0, this.$model, this.$selectMediaModel, this.$pixelPlasticModel, this.$data, continuation);
        infiniMvDataRouter$processVideoTemplate$1.L$0 = obj;
        return infiniMvDataRouter$processVideoTemplate$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<PixelRequireMaterial> list;
        Job jobAsync$default;
        Object objAwaitAll = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                jobAsync$default = (Job) this.L$1;
                list = (List) this.L$0;
                ResultKt.throwOnFailure(objAwaitAll);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objAwaitAll);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            list = this.$requireList;
            ArrayList arrayList = new ArrayList();
            arrayList.add(C23436090d.LIZ(new ALambdaS510S0200000_37(this.this$0, this.$model, 75), coroutineScope));
            arrayList.add(C23436090d.LIZ(new ALambdaS114S0400000_37(this.this$0, (InfiniMvDataRouter) this.$model, (CKGenericTemplateModel) this.$selectMediaModel, (List<? extends C1879630yu6>) list, (List<PixelRequireMaterial>) 9), coroutineScope));
            jobAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new InfiniMvDataRouter$processVideoTemplate$1$dialogUpdate$1(this.this$0, list, this.$selectMediaModel, null), 3, null);
            jobAsync$default.start();
            this.L$0 = list;
            this.L$1 = jobAsync$default;
            this.label = 1;
            objAwaitAll = AwaitKt.awaitAll(arrayList, this);
            if (objAwaitAll == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List<C1876970ypo> list2 = (List) objAwaitAll;
        Job.DefaultImpls.cancel$default(jobAsync$default, (CancellationException) null, 1, (Object) null);
        for (C1876970ypo c1876970ypo : list2) {
            if (c1876970ypo.LIZIZ == 0) {
                for (C1876970ypo c1876970ypo2 : list2) {
                    if (c1876970ypo2.LIZIZ == 1) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PixelPlasticAlbumChosenImpl onChosenResult downloadResult:");
                        sb.append(c1876970ypo);
                        C545170LJo.LIZ(StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("PixelPlasticAlbumChosenImpl onChosenResult tarotTaskResult");
                        sb2.append(c1876970ypo2);
                        C545170LJo.LIZ(StringBuilderCache.release(sb2));
                        ThreadExtensionKt.LIZLLL(0L, new ALambdaS6S0800000_37(c1876970ypo, (C1876970ypo) this.$pixelPlasticModel, (PixelPlasticModel) this.this$0, (InfiniMvDataRouter) this.$model, (CKGenericTemplateModel) c1876970ypo2, (C1876970ypo) this.$selectMediaModel, (List<? extends C1879630yu6>) list, (List<PixelRequireMaterial>) this.$data, (Intent) 1));
                        return Unit.INSTANCE;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
