package com.ss.ugc.android.editor.components.album.viewmodel;

import X.C568720MCd;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.ss.ugc.android.editor.components.album.data.model.LocalMediaCategory;
import com.ss.ugc.android.editor.components.album.data.model.MediaItem;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.ugc.android.editor.components.album.viewmodel.MaterialDataViewModel$requestData$1", f = "MaterialDataViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MaterialDataViewModel$requestData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public int label;
    public final /* synthetic */ MaterialDataViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaterialDataViewModel$requestData$1(MaterialDataViewModel materialDataViewModel, Context context, Continuation<? super MaterialDataViewModel$requestData$1> continuation) {
        super(2, continuation);
        this.this$0 = materialDataViewModel;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MaterialDataViewModel$requestData$1(this.this$0, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<MediaItem> listLIZIZ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            MaterialDataViewModel materialDataViewModel = this.this$0;
            MutableLiveData<List<MediaItem>> mutableLiveData = materialDataViewModel.f;
            C568720MCd c568720MCd = materialDataViewModel.c;
            Context context = this.$context;
            LocalMediaCategory.Type type = materialDataViewModel.b;
            c568720MCd.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(type, "type");
            if (type == LocalMediaCategory.Type.ALL) {
                listLIZIZ = c568720MCd.LIZIZ(context, c568720MCd.LIZ, c568720MCd.LIZIZ);
            } else if (type == LocalMediaCategory.Type.IMAGE) {
                listLIZIZ = C568720MCd.LIZLLL(C568720MCd.LIZJ(c568720MCd, context, c568720MCd.LIZ), c568720MCd.LIZ.LIZ);
            } else if (type == LocalMediaCategory.Type.VIDEO) {
                listLIZIZ = C568720MCd.LIZLLL(C568720MCd.LIZJ(c568720MCd, context, c568720MCd.LIZIZ), c568720MCd.LIZIZ.LIZ);
            } else {
                listLIZIZ = c568720MCd.LIZIZ(context, c568720MCd.LIZ, c568720MCd.LIZIZ);
            }
            mutableLiveData.postValue(listLIZIZ);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
