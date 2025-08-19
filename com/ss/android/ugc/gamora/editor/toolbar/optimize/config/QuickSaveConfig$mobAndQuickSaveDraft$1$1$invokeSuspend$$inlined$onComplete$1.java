package com.ss.android.ugc.gamora.editor.toolbar.optimize.config;

import X.C719820S5h;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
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

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.toolbar.optimize.config.QuickSaveConfig$mobAndQuickSaveDraft$1$1$invokeSuspend$$inlined$onComplete$1", f = "QuickSaveConfig.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class QuickSaveConfig$mobAndQuickSaveDraft$1$1$invokeSuspend$$inlined$onComplete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Object $it;
    public int label;
    public final /* synthetic */ C719820S5h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickSaveConfig$mobAndQuickSaveDraft$1$1$invokeSuspend$$inlined$onComplete$1(Object obj, Continuation continuation, C719820S5h c719820S5h) {
        super(2, continuation);
        this.$it = obj;
        this.this$0 = c719820S5h;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QuickSaveConfig$mobAndQuickSaveDraft$1$1$invokeSuspend$$inlined$onComplete$1(this.$it, continuation, this.this$0);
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
            FragmentActivity fragmentActivityLJI = this.this$0.LJI();
            FragmentActivity fragmentActivityLJI2 = this.this$0.LJI();
            if (fragmentActivityLJI2 != null) {
                string = fragmentActivityLJI2.getString(R.string.__res_0x7f11658b);
            } else {
                string = null;
            }
            CreativeStyleToastFactory.LIZJ(fragmentActivityLJI, string);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
