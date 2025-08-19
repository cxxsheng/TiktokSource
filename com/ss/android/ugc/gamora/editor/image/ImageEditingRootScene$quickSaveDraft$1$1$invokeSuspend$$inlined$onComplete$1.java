package com.ss.android.ugc.gamora.editor.image;

import X.C0S8C;
import X.C0S8H;
import android.app.Activity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.edit.EditPerfMobHelper;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene$quickSaveDraft$1$1$invokeSuspend$$inlined$onComplete$1", f = "ImageEditingRootScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ImageEditingRootScene$quickSaveDraft$1$1$invokeSuspend$$inlined$onComplete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Object $it;
    public final /* synthetic */ boolean $willJumpOut$inlined;
    public int label;
    public final /* synthetic */ ImageEditingRootScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditingRootScene$quickSaveDraft$1$1$invokeSuspend$$inlined$onComplete$1(Object obj, Continuation continuation, boolean z, ImageEditingRootScene imageEditingRootScene) {
        super(2, continuation);
        this.$it = obj;
        this.$willJumpOut$inlined = z;
        this.this$0 = imageEditingRootScene;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageEditingRootScene$quickSaveDraft$1$1$invokeSuspend$$inlined$onComplete$1(this.$it, continuation, this.$willJumpOut$inlined, this.this$0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AwemeDraft awemeDraft = (AwemeDraft) this.$it;
            if (this.$willJumpOut$inlined) {
                Activity activity = this.this$0.getActivity();
                if (activity != null) {
                    C0S8H c0s8h = C0S8H.LIZ;
                    C0S8C c0s8c = new C0S8C(activity, this.this$0.LLLIIL(), false, false, awemeDraft, null);
                    c0s8h.getClass();
                    C0S8H.LIZ(c0s8c);
                    ((EditPerfMobHelper) this.this$0.f13843t.getValue()).LIZIZ("save_draft");
                }
            } else if (this.this$0.getActivity() != null) {
                Activity activity2 = this.this$0.getActivity();
                Activity activity3 = this.this$0.getActivity();
                if (activity3 != null) {
                    string = activity3.getString(R.string.__res_0x7f11658b);
                } else {
                    string = null;
                }
                CreativeStyleToastFactory.LIZJ(activity2, string);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
