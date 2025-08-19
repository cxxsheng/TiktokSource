package com.ss.android.ugc.aweme.teen.creation.edit;

import X.C717400RyJ;
import X.C722170SEi;
import android.content.Intent;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.teen.creation.edit.PublishPresenter$publishWorksActually$1", f = "PublishPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class PublishPresenter$publishWorksActually$1 extends SuspendLambda implements Function2<Intent, Continuation<? super Boolean>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ PublishPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishPresenter$publishWorksActually$1(PublishPresenter publishPresenter, Continuation<? super PublishPresenter$publishWorksActually$1> continuation) {
        super(2, continuation);
        this.this$0 = publishPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PublishPresenter$publishWorksActually$1 publishPresenter$publishWorksActually$1 = new PublishPresenter$publishWorksActually$1(this.this$0, continuation);
        publishPresenter$publishWorksActually$1.L$0 = obj;
        return publishPresenter$publishWorksActually$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Intent intent, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(intent, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Intent intent = (Intent) this.L$0;
            intent.putExtra("extra_from_teen_publish", true);
            intent.putExtra("sticker_id", this.this$0.f12946m);
            InfoStickerModel infoStickerModel = C717400RyJ.LIZ;
            Intrinsics.checkNotNull(infoStickerModel, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("infosticker_model", (Parcelable) infoStickerModel);
            intent.putExtra("extract_model", this.this$0.n);
            intent.putExtra("extra_import_video_voice_volume", 1.0f);
            String str = C722170SEi.LIZJ;
            if (str == null) {
                str = "";
            }
            intent.putExtra("last_group_id", str);
            intent.putExtra("content_source", "shoot");
            intent.putExtra("shoot_mode", 15);
            return Boxing.boxBoolean(true);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
