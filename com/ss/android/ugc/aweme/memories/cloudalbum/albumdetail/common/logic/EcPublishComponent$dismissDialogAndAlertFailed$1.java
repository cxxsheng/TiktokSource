package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcPublishComponent$dismissDialogAndAlertFailed$1", f = "EcPublishComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EcPublishComponent$dismissDialogAndAlertFailed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $failReason;
    public int label;
    public final /* synthetic */ EcPublishComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcPublishComponent$dismissDialogAndAlertFailed$1(int i, EcPublishComponent ecPublishComponent, Continuation<? super EcPublishComponent$dismissDialogAndAlertFailed$1> continuation) {
        super(2, continuation);
        this.$failReason = i;
        this.this$0 = ecPublishComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcPublishComponent$dismissDialogAndAlertFailed$1(this.$failReason, this.this$0, continuation);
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
            if (Boxing.boxInt(this.$failReason) != null) {
                int i = this.$failReason;
                if (i != 1) {
                    if (i != 2) {
                        FragmentActivity fragmentActivity = this.this$0.d;
                        CreativeStyleToastFactory.LIZJ(fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f111553));
                    } else {
                        FragmentActivity fragmentActivity2 = this.this$0.d;
                        CreativeStyleToastFactory.LIZJ(fragmentActivity2, fragmentActivity2.getString(R.string.__res_0x7f111555));
                    }
                } else {
                    FragmentActivity fragmentActivity3 = this.this$0.d;
                    CreativeStyleToastFactory.LIZJ(fragmentActivity3, fragmentActivity3.getString(R.string.__res_0x7f111554));
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
