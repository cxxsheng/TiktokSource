package com.ss.android.ugc.aweme.servicimpl.pixelplastic;

import X.C1876970ypo;
import X.C23436090d;
import X.C545170LJo;
import android.content.Intent;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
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
import kotlin.jvm.internal.ALambdaS0S0801000_37;
import kotlin.jvm.internal.ALambdaS114S0400000_37;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticAlbumChosenImpl$processVideoTemplate$1", f = "PixelPlasticAlbumChosenImpl.kt", i = {0, 0}, l = {392}, m = "invokeSuspend", n = {"pixelRequireList", "dialogUpdate"}, s = {"L$0", "L$1"})
/* loaded from: classes32.dex */
public final class PixelPlasticAlbumChosenImpl$processVideoTemplate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Intent $data;
    public final /* synthetic */ CKGenericTemplateModel $model;
    public final /* synthetic */ PixelPlasticModel $pixelPlasticModel;
    public final /* synthetic */ List<PixelRequireMaterial> $requireList;
    public final /* synthetic */ int $resultCode;
    public final /* synthetic */ List<MediaModel> $selectMediaModel;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ PixelPlasticAlbumChosenImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PixelPlasticAlbumChosenImpl$processVideoTemplate$1(Intent intent, List<PixelRequireMaterial> list, PixelPlasticAlbumChosenImpl pixelPlasticAlbumChosenImpl, CKGenericTemplateModel cKGenericTemplateModel, List<? extends MediaModel> list2, PixelPlasticModel pixelPlasticModel, int i, Continuation<? super PixelPlasticAlbumChosenImpl$processVideoTemplate$1> continuation) {
        super(2, continuation);
        this.$data = intent;
        this.$requireList = list;
        this.this$0 = pixelPlasticAlbumChosenImpl;
        this.$model = cKGenericTemplateModel;
        this.$selectMediaModel = list2;
        this.$pixelPlasticModel = pixelPlasticModel;
        this.$resultCode = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PixelPlasticAlbumChosenImpl$processVideoTemplate$1 pixelPlasticAlbumChosenImpl$processVideoTemplate$1 = new PixelPlasticAlbumChosenImpl$processVideoTemplate$1(this.$data, this.$requireList, this.this$0, this.$model, this.$selectMediaModel, this.$pixelPlasticModel, this.$resultCode, continuation);
        pixelPlasticAlbumChosenImpl$processVideoTemplate$1.L$0 = obj;
        return pixelPlasticAlbumChosenImpl$processVideoTemplate$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List parcelableArrayListExtra;
        Job jobAsync$default;
        Object objAwaitAll = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                jobAsync$default = (Job) this.L$1;
                parcelableArrayListExtra = (List) this.L$0;
                ResultKt.throwOnFailure(objAwaitAll);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objAwaitAll);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            parcelableArrayListExtra = this.$data.getParcelableArrayListExtra("pixel_require_material_data");
            if (parcelableArrayListExtra == null) {
                parcelableArrayListExtra = this.$requireList;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(C23436090d.LIZ(new ALambdaS510S0200000_37(this.this$0, this.$model, 69), coroutineScope));
            arrayList.add(C23436090d.LIZ(new ALambdaS114S0400000_37(this.this$0, (PixelPlasticAlbumChosenImpl) this.$model, (CKGenericTemplateModel) this.$selectMediaModel, (List<? extends MediaModel>) parcelableArrayListExtra, (List<PixelRequireMaterial>) 8), coroutineScope));
            jobAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new PixelPlasticAlbumChosenImpl$processVideoTemplate$1$dialogUpdate$1(this.this$0, parcelableArrayListExtra, this.$selectMediaModel, null), 3, null);
            jobAsync$default.start();
            this.L$0 = parcelableArrayListExtra;
            this.L$1 = jobAsync$default;
            this.label = 1;
            objAwaitAll = AwaitKt.awaitAll(arrayList, this);
            if (objAwaitAll == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List<C1876970ypo> list = (List) objAwaitAll;
        Job.DefaultImpls.cancel$default(jobAsync$default, (CancellationException) null, 1, (Object) null);
        for (C1876970ypo c1876970ypo : list) {
            if (c1876970ypo.LIZIZ == 0) {
                for (C1876970ypo c1876970ypo2 : list) {
                    if (c1876970ypo2.LIZIZ == 1) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PixelPlasticAlbumChosenImpl onChosenResult downloadResult:");
                        sb.append(c1876970ypo);
                        C545170LJo.LIZ(StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("PixelPlasticAlbumChosenImpl onChosenResult tarotTaskResult");
                        sb2.append(c1876970ypo2);
                        C545170LJo.LIZ(StringBuilderCache.release(sb2));
                        ThreadExtensionKt.LIZLLL(0L, new ALambdaS0S0801000_37(c1876970ypo, (C1876970ypo) this.$pixelPlasticModel, (PixelPlasticModel) this.this$0, (PixelPlasticAlbumChosenImpl) this.$model, (CKGenericTemplateModel) this.$resultCode, (int) c1876970ypo2, (C1876970ypo) this.$selectMediaModel, (List<? extends MediaModel>) this.$data, (Intent) parcelableArrayListExtra, (List<PixelRequireMaterial>) 1));
                        return Unit.INSTANCE;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
