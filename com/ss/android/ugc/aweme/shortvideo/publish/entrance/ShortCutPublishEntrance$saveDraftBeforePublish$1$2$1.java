package com.ss.android.ugc.aweme.shortvideo.publish.entrance;

import X.C0GGK;
import X.C0GUX;
import X.C2268221DjV;
import X.C2317371Fga;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt;
import com.ss.android.ugc.aweme.shortvideo.publish.SavePhotoStickerManager;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.publish.entrance.ShortCutPublishEntrance$saveDraftBeforePublish$1$2$1", f = "ShortCutPublishEntrance.kt", i = {}, l = {280}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ShortCutPublishEntrance$saveDraftBeforePublish$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Runnable $onFinish;
    public Object L$0;
    public int label;
    public final /* synthetic */ ShortCutPublishEntrance this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortCutPublishEntrance$saveDraftBeforePublish$1$2$1(ShortCutPublishEntrance shortCutPublishEntrance, Runnable runnable, Continuation<? super ShortCutPublishEntrance$saveDraftBeforePublish$1$2$1> continuation) {
        super(2, continuation);
        this.this$0 = shortCutPublishEntrance;
        this.$onFinish = runnable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortCutPublishEntrance$saveDraftBeforePublish$1$2$1(this.this$0, this.$onFinish, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Iterator<AwemeDraft> it;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                it = (Iterator) this.L$0;
                ResultKt.throwOnFailure(obj);
                ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C2317371Fga.LJJIII.LJLJL().LIZJ().LJ(this.this$0.getDraft());
            C2317371Fga.LJJIII.LJLJL().LIZJ().LIZ(this.this$0.getContext(), this.this$0.getDraft());
            new SavePhotoStickerManager(this.this$0.getContext(), new C0GUX(this.this$0.getContext(), this.this$0.getModel())).LIZ(this.this$0.getDraft());
            it = this.this$0.getDraftList().iterator();
        }
        while (it.hasNext()) {
            AwemeDraft next = it.next();
            if (!TextUtils.equals(this.this$0.getDraft().LJJIII(), next.LJJIII())) {
                C2268221DjV.LIZ().LJJLIIIJL();
                DraftSaveService draftSaveService = C0GGK.LIZIZ;
                SaveRequest saveRequestSave = SaveRequestKt.save(DraftSaveFrom.PUBLISH, AFLambdaS362S0000000_9.get$arr$(373));
                this.L$0 = it;
                this.label = 1;
                if (draftSaveService.mo961updateDraft0E7RQCE(next, saveRequestSave, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        this.$onFinish.run();
        return Unit.INSTANCE;
    }
}
