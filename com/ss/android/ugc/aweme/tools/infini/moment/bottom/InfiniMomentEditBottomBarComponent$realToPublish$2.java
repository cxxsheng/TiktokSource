package com.ss.android.ugc.aweme.tools.infini.moment.bottom;

import android.app.Activity;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerCompat;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS44S1300000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.moment.bottom.InfiniMomentEditBottomBarComponent$realToPublish$2", f = "InfiniMomentEditBottomBarComponent.kt", i = {}, l = {288}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class InfiniMomentEditBottomBarComponent$realToPublish$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CreationData $creationData;
    public final /* synthetic */ String $newPath;
    public final /* synthetic */ List<StickerItemModel> $stickerModels;
    public final /* synthetic */ List<String> $textList;
    public int label;
    public final /* synthetic */ InfiniMomentEditBottomBarComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniMomentEditBottomBarComponent$realToPublish$2(InfiniMomentEditBottomBarComponent infiniMomentEditBottomBarComponent, String str, CreationData creationData, List<? extends StickerItemModel> list, List<String> list2, Continuation<? super InfiniMomentEditBottomBarComponent$realToPublish$2> continuation) {
        super(2, continuation);
        this.this$0 = infiniMomentEditBottomBarComponent;
        this.$newPath = str;
        this.$creationData = creationData;
        this.$stickerModels = list;
        this.$textList = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniMomentEditBottomBarComponent$realToPublish$2(this.this$0, this.$newPath, this.$creationData, this.$stickerModels, this.$textList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
            Activity activity = this.this$0.getActivity();
            EditComposerCompat editComposerCompatEditor = CreationDslKt.editor(new ALambdaS44S1300000_12(this.$newPath, (String) this.$creationData, (CreationData) this.$stickerModels, (List<? extends StickerItemModel>) this.$textList, (List<String>) 28));
            PublishComposerCompat publishComposerCompatPublish = CreationDslKt.publish(new ALambdaS137S1100000_12(this.$newPath, this.$creationData, 102));
            BizDataCompat bizDataCompatBizData = CreationDslKt.bizData(new ALambdaS485S0200000_12(this.$creationData, (CreationData) this.$textList, (List<String>) 383));
            Callback callback = CreationDslKt.callback(new ALambdaS896S0100000_12(this.$creationData, 1065));
            this.label = 1;
            if (iComposerServiceComposerService.silentPublish(activity, editComposerCompatEditor, publishComposerCompatPublish, bizDataCompatBizData, callback, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
