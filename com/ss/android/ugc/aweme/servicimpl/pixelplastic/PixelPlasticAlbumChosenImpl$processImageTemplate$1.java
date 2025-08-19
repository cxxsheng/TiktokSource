package com.ss.android.ugc.aweme.servicimpl.pixelplastic;

import android.content.Intent;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticAlbumChosenImpl$processImageTemplate$1", f = "PixelPlasticAlbumChosenImpl.kt", i = {0, 0, 1, 1}, l = {246, 287}, m = "invokeSuspend", n = {"$this$launch", "allTask", "tarotTaskResult", "dialogUpdate"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes32.dex */
public final class PixelPlasticAlbumChosenImpl$processImageTemplate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Intent $data;
    public final /* synthetic */ CKGenericTemplateModel $model;
    public final /* synthetic */ PixelPlasticModel $pixelPlasticModel;
    public final /* synthetic */ List<PixelRequireMaterial> $requireList;
    public final /* synthetic */ int $resultCode;
    public final /* synthetic */ ArrayList<MediaModel> $selectMediaModel;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ PixelPlasticAlbumChosenImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PixelPlasticAlbumChosenImpl$processImageTemplate$1(List<PixelRequireMaterial> list, PixelPlasticAlbumChosenImpl pixelPlasticAlbumChosenImpl, ArrayList<MediaModel> arrayList, CKGenericTemplateModel cKGenericTemplateModel, PixelPlasticModel pixelPlasticModel, int i, Intent intent, Continuation<? super PixelPlasticAlbumChosenImpl$processImageTemplate$1> continuation) {
        super(2, continuation);
        this.$requireList = list;
        this.this$0 = pixelPlasticAlbumChosenImpl;
        this.$selectMediaModel = arrayList;
        this.$model = cKGenericTemplateModel;
        this.$pixelPlasticModel = pixelPlasticModel;
        this.$resultCode = i;
        this.$data = intent;
    }

    public static final void invokeSuspend$addAigc() {
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PixelPlasticAlbumChosenImpl$processImageTemplate$1 pixelPlasticAlbumChosenImpl$processImageTemplate$1 = new PixelPlasticAlbumChosenImpl$processImageTemplate$1(this.$requireList, this.this$0, this.$selectMediaModel, this.$model, this.$pixelPlasticModel, this.$resultCode, this.$data, continuation);
        pixelPlasticAlbumChosenImpl$processImageTemplate$1.L$0 = obj;
        return pixelPlasticAlbumChosenImpl$processImageTemplate$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x011f A[RETURN] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticAlbumChosenImpl$processImageTemplate$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
