package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.utils;

import X.C676260QXt;
import X.C677850Qbc;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import java.io.Serializable;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.utils.AIProfileMultiPortraitIMJumper$deleteLoraRecord$1$2$1$1$1", f = "AIProfileMultiPortraitIMJumper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIProfileMultiPortraitIMJumper$deleteLoraRecord$1$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentActivity $activity;
    public final /* synthetic */ AigcGenerationStruct $data;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIProfileMultiPortraitIMJumper$deleteLoraRecord$1$2$1$1$1(FragmentActivity fragmentActivity, AigcGenerationStruct aigcGenerationStruct, Continuation<? super AIProfileMultiPortraitIMJumper$deleteLoraRecord$1$2$1$1$1> continuation) {
        super(2, continuation);
        this.$activity = fragmentActivity;
        this.$data = aigcGenerationStruct;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIProfileMultiPortraitIMJumper$deleteLoraRecord$1$2$1$1$1(this.$activity, this.$data, continuation);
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
            FragmentActivity fragmentActivity = this.$activity;
            C677850Qbc c677850Qbc = new C677850Qbc();
            c677850Qbc.LIZ.LIZ = this.$activity.getString(R.string.__res_0x7f110498);
            c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
            CreativeStyleToastFactory.LIZ(fragmentActivity, c677850Qbc).show();
            FragmentActivity fragmentActivity2 = this.$activity;
            Intent intent = new Intent();
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(this.$data);
            Intrinsics.checkNotNull(listListOf, "null cannot be cast to non-null type java.io.Serializable");
            intent.putExtra("extra_delete_record_list", (Serializable) listListOf);
            fragmentActivity2.setResult(-1, intent);
            this.$activity.finish();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
